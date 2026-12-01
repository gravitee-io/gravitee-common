/*
 * Copyright © 2015 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.gravitee.common.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import io.gravitee.gateway.api.http.HttpHeaders;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Optional;
import java.util.stream.Stream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.slf4j.LoggerFactory;

/**
 * @author Guillaume LAMIRAND (guillaume.lamirand at graviteesource.com)
 * @author GraviteeSource Team
 */
class CertificateUtilsTest {

    private static final String CLIENT_CERT_HEADER = "X-ClientCert";
    private static final String CLIENT_CERT_THUMBPRINT = "2oHrNOqScxD8EHkb7_GYmnNvWqGj5M31Dqsrk3Jl2Yk";
    private String clientCertificate;
    private X509Certificate clientX509Certificate;
    private String rawBase64Certificate;

    @BeforeEach
    public void beforeEach() throws URISyntaxException, IOException, CertificateException {
        clientCertificate = Files.readString(Paths.get(CertificateUtilsTest.class.getResource("/client.crt").toURI()));

        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        clientX509Certificate = (X509Certificate) certificateFactory.generateCertificate(
            new ByteArrayInputStream(clientCertificate.getBytes())
        );

        rawBase64Certificate = Files.readString(
            Paths.get(CertificateUtilsTest.class.getResource("/expected_flatten_b64_body.txt").toURI())
        );
    }

    @Test
    void should_return_empty_certificate_without_header() {
        HttpHeaders httpHeaders = HttpHeaders.create();
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).isEmpty();
    }

    @Test
    void should_extract_encoded_certificate_from_header() {
        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, URLEncoder.encode(clientCertificate, StandardCharsets.UTF_8));
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).isNotEmpty();
        X509Certificate certificate = certificateOptional.get();
        assertThat(certificate).isEqualTo(clientX509Certificate);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("encodedCertificateHeaders")
    void should_extract_certificate_from_encoded_header(String encoding, String headerValue) {
        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, headerValue);
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).contains(clientX509Certificate);
    }

    static Stream<Arguments> encodedCertificateHeaders() throws URISyntaxException, IOException {
        String leaf = readResource("/client.crt");
        String chain = leaf + "\n" + readResource("/keystores/ca.pem");
        return Stream.of(
            Arguments.of("unencoded plus", encodeWithSafePlusEqualsSlash(leaf)),
            Arguments.of("chain with unencoded plus", encodeWithSafePlusEqualsSlash(chain)),
            Arguments.of("tab separated", URLEncoder.encode(leaf.replace("\n", "\t"), StandardCharsets.UTF_8)),
            Arguments.of("crlf line endings", URLEncoder.encode(leaf.replace("\n", "\r\n"), StandardCharsets.UTF_8)),
            Arguments.of("percent encoded", URLEncoder.encode(leaf, StandardCharsets.UTF_8).replace("+", "%20"))
        );
    }

    @Test
    void should_keep_plus_unencoded_in_aws_alb_style_header() {
        assertThat(encodeWithSafePlusEqualsSlash(clientCertificate)).contains("+").doesNotContain("%2B");
    }

    @Test
    void should_extract_non_encoded_certificate_preceded_by_text_from_header() {
        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, "Bag Attributes: 100% client\n" + clientCertificate);
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).contains(clientX509Certificate);
    }

    @Test
    void should_log_both_decoding_errors_when_certificate_cannot_be_parsed() {
        Logger logger = (Logger) LoggerFactory.getLogger(CertificateUtils.class);
        Level previousLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            HttpHeaders httpHeaders = HttpHeaders.create();
            httpHeaders.set(CLIENT_CERT_HEADER, "This+is+not+a+valid+certificate");

            assertThat(CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER)).isEmpty();
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(previousLevel);
        }
        assertThat(appender.list)
            .singleElement()
            .satisfies(event -> assertThat(event.getThrowableProxy().getSuppressed()).hasSize(1));
    }

    @Test
    void should_extract_non_encoded_certificate_from_header() {
        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, clientCertificate);
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).isNotEmpty();
        X509Certificate certificate = certificateOptional.get();
        assertThat(certificate).isEqualTo(clientX509Certificate);
    }

    @Test
    void should_extract_raw_base64_certificate_from_header() {
        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, rawBase64Certificate);
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).isNotEmpty();
        X509Certificate certificate = certificateOptional.get();
        assertThat(certificate).isEqualTo(clientX509Certificate);
    }

    @Test
    void should_handle_invalid_certificate() {
        String invalidCertificate = "This is not a valid certificate";

        HttpHeaders httpHeaders = HttpHeaders.create();
        httpHeaders.set(CLIENT_CERT_HEADER, invalidCertificate);
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractCertificate(httpHeaders, CLIENT_CERT_HEADER);

        assertThat(certificateOptional).isEmpty();
    }

    @Test
    void should_return_empty_certificate_without_ssl_session() {
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractPeerCertificate(null);
        assertThat(certificateOptional).isEmpty();
    }

    @Test
    void should_extract_certificate_from_ssl_session() throws SSLPeerUnverifiedException {
        SSLSession sslSession = mock(SSLSession.class);
        when(sslSession.getPeerCertificates()).thenReturn(new Certificate[] { clientX509Certificate });
        Optional<X509Certificate> certificateOptional = CertificateUtils.extractPeerCertificate(sslSession);

        assertThat(certificateOptional).isNotEmpty();
        X509Certificate certificate = certificateOptional.get();
        assertThat(certificate).isEqualTo(clientX509Certificate);
    }

    @Test
    void should_return_null_when_generating_thumbprint_with_wrong_certificate() {
        String thumbprint = CertificateUtils.generateThumbprint(null, "SHA-256");
        assertThat(thumbprint).isNull();
    }

    @Test
    void should_return_null_when_generating_thumbprint_with_wrong_algo() {
        String thumbprint = CertificateUtils.generateThumbprint(clientX509Certificate, "wrong");
        assertThat(thumbprint).isNull();
    }

    @Test
    void should_generate_valid_thumbprint() {
        String thumbprint = CertificateUtils.generateThumbprint(clientX509Certificate, "SHA-256");
        assertThat(thumbprint).isEqualTo(CLIENT_CERT_THUMBPRINT);
    }

    private static String readResource(String name) throws URISyntaxException, IOException {
        return Files.readString(Paths.get(CertificateUtilsTest.class.getResource(name).toURI()));
    }

    /**
     * URL-encodes the PEM the way AWS Application Load Balancers forward it: spaces become %20 and '+', '=' and '/' are kept as is.
     */
    private static String encodeWithSafePlusEqualsSlash(String pem) {
        return URLEncoder.encode(pem, StandardCharsets.UTF_8)
            .replace("+", "%20")
            .replace("%2B", "+")
            .replace("%3D", "=")
            .replace("%2F", "/");
    }
}
