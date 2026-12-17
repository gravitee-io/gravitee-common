# [6.0.0](https://github.com/gravitee-io/gravitee-common/compare/5.3.3...6.0.0) (2026-12-17)


* feat!: remove FreeMarkerComponent and the freemarker dependency ([a49258b](https://github.com/gravitee-io/gravitee-common/commit/a49258be9fbb865ee109fb3e66cfcbc252d2f3a3))


### BREAKING CHANGES

* io.gravitee.common.templating.FreeMarkerComponent is removed
and org.freemarker:freemarker is no longer a transitive dependency. Use
io.gravitee.apim.reporter.common.templating.FreeMarkerComponent, or declare
freemarker directly.

Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>

## [5.3.3](https://github.com/gravitee-io/gravitee-common/compare/5.3.2...5.3.3) (2026-12-17)


### Bug Fixes

* **deps:** bump freemarker to 2.3.35 ([fdd9cd4](https://github.com/gravitee-io/gravitee-common/commit/fdd9cd49d44b8704bc048fba3d6ac03976c4bf1b))

## [5.3.2](https://github.com/gravitee-io/gravitee-common/compare/5.3.1...5.3.2) (2026-12-07)


### Bug Fixes

* **certificate:** parse client certificate headers that keep '+' unencoded ([0070c8f](https://github.com/gravitee-io/gravitee-common/commit/0070c8f7ec94dee5abf61d216ec26a8a620fd0f3))

## [5.3.1](https://github.com/gravitee-io/gravitee-common/compare/5.3.0...5.3.1) (2026-12-04)


### Bug Fixes

* **keystore:** load EC private keys from PEM ([391f6c4](https://github.com/gravitee-io/gravitee-common/commit/391f6c4d4ddfacb0f90e43da0e7fa6597f13c5cd))

# [5.3.0](https://github.com/gravitee-io/gravitee-common/compare/5.2.2...5.3.0) (2026-11-20)


### Features

* **sse:** frame a whole buffer into events synchronously ([e9616a3](https://github.com/gravitee-io/gravitee-common/commit/e9616a3ab3879cc2168a4edb77905b137856ceac))

## [5.2.2](https://github.com/gravitee-io/gravitee-common/compare/5.2.1...5.2.2) (2026-10-22)


### Bug Fixes

* **sse:** rewrite event data without a regex over the whole event ([bc2b0ae](https://github.com/gravitee-io/gravitee-common/commit/bc2b0ae8b0da3eaa5ecf1c1a31a1493300ad570e))

## [5.2.1](https://github.com/gravitee-io/gravitee-common/compare/5.2.0...5.2.1) (2026-10-14)


### Bug Fixes

* **sse:** parse event streams in linear time, CRLF and UTF-8 safe ([4a12530](https://github.com/gravitee-io/gravitee-common/commit/4a1253010d2cfad17746c995ad3909e7808c17b9))
* **sse:** split buffers on spec blank lines and keep bytes intact ([a0672e7](https://github.com/gravitee-io/gravitee-common/commit/a0672e7becb868797a911037183e165a2e698114))

# [5.2.0](https://github.com/gravitee-io/gravitee-common/compare/5.1.0...5.2.0) (2026-08-26)


### Features

* **http:** add RequestPathNormalizer from the APIM gateway ([7f8163b](https://github.com/gravitee-io/gravitee-common/commit/7f8163b4a6156ab4cfbf271279dde39f9967ed7a))

# [5.1.0](https://github.com/gravitee-io/gravitee-common/compare/5.0.0...5.1.0) (2026-08-12)


### Features

* make keystore utils FIPS compliant ([8bfcf3a](https://github.com/gravitee-io/gravitee-common/commit/8bfcf3aaadede329da573e85dff77bd3ad53bff8))

# [5.0.0](https://github.com/gravitee-io/gravitee-common/compare/4.9.1...5.0.0) (2026-06-17)


### Bug Fixes

* **deps:** update gravitee orb ([0a33574](https://github.com/gravitee-io/gravitee-common/commit/0a335749befd44744f306e38a545777532780810))
* **deps:** update gravitee-parent and formatting ([67cc367](https://github.com/gravitee-io/gravitee-common/commit/67cc3672f3c5cb30f2b0a245573c4a944ebb94f2))


### Features

* upgrade to vert.x 5 ([5900f9f](https://github.com/gravitee-io/gravitee-common/commit/5900f9f7d21e1af28c259ddad849cf3bebcb77d6))


### BREAKING CHANGES

* upgrade to vert.x 5

## [4.9.1](https://github.com/gravitee-io/gravitee-common/compare/4.9.0...4.9.1) (2026-03-25)


### Bug Fixes

* add Private Network Access header constants (APIM-13215) ([62de7fb](https://github.com/gravitee-io/gravitee-common/commit/62de7fb576547905063e871cbbe3d73a2ab43125))

# [4.9.0](https://github.com/gravitee-io/gravitee-common/compare/4.8.0...4.9.0) (2026-02-05)


### Features

* add PKCS7 utility class ([954fabc](https://github.com/gravitee-io/gravitee-common/commit/954fabc96ffe2d7068ff4e0febc767676abb1e11))

# [4.8.0](https://github.com/gravitee-io/gravitee-common/compare/4.7.3...4.8.0) (2025-12-12)


### Bug Fixes

* allow use cr lf / cr / lf as separator ([fe3d241](https://github.com/gravitee-io/gravitee-common/commit/fe3d241320905fc2338ed2c53be92c46b7481fd9))
* **sse:** include event separator in SSE event extraction ([18f575b](https://github.com/gravitee-io/gravitee-common/commit/18f575b0bf6a4929e846429202fc416d961fd9f7))


### Features

* improve ServerEvent to change only data into event buffer ([2311d9c](https://github.com/gravitee-io/gravitee-common/commit/2311d9c9a88b7d144389fcdadf96d0d6061fc111))
* move BufferImpl & BufferFactoryImpl from APIM into common ([add19d0](https://github.com/gravitee-io/gravitee-common/commit/add19d0f55bea39ebec9474efcf30b3571911e39))
* move ServerEvent & ChunkToSseEvent from llm-proxy-reactor ([826b46a](https://github.com/gravitee-io/gravitee-common/commit/826b46a1b0f195cdb7fb7bfdc8dab3ce420db66e))

# [4.8.0-alpha.3](https://github.com/gravitee-io/gravitee-common/compare/4.8.0-alpha.2...4.8.0-alpha.3) (2025-12-04)


### Bug Fixes

* **sse:** include event separator in SSE event extraction ([2b72723](https://github.com/gravitee-io/gravitee-common/commit/2b727239f4fa1483751c1579f0ae8dade4609876))

# [4.8.0-alpha.2](https://github.com/gravitee-io/gravitee-common/compare/4.8.0-alpha.1...4.8.0-alpha.2) (2025-11-28)


### Bug Fixes

* allow use cr lf / cr / lf as separator ([4faeccb](https://github.com/gravitee-io/gravitee-common/commit/4faeccb51c23fe092226c9bcfd9ccb34203a183b))

# [4.8.0-alpha.1](https://github.com/gravitee-io/gravitee-common/compare/4.7.3...4.8.0-alpha.1) (2025-11-26)


### Features

* improve ServerEvent to change only data into event buffer ([cff8c8d](https://github.com/gravitee-io/gravitee-common/commit/cff8c8d2387666625458e997872eec40c361cbd2))
* move BufferImpl & BufferFactoryImpl from APIM into common ([39967af](https://github.com/gravitee-io/gravitee-common/commit/39967af81d38d9d619eeaedfa31cf9ea2dbc562c))
* move ServerEvent & ChunkToSseEvent from llm-proxy-reactor ([c95ef2c](https://github.com/gravitee-io/gravitee-common/commit/c95ef2c35c65c8560614ba160636c8138058be53))

## [4.7.3](https://github.com/gravitee-io/gravitee-common/compare/4.7.2...4.7.3) (2025-09-24)


### Bug Fixes

* gravitee circleci version update ([c3a0a52](https://github.com/gravitee-io/gravitee-common/commit/c3a0a529349090fa725092461ef04a46078186f4))

## [4.7.2](https://github.com/gravitee-io/gravitee-common/compare/4.7.1...4.7.2) (2025-09-22)


### Bug Fixes

* gravitee-parent version update ([ed37678](https://github.com/gravitee-io/gravitee-common/commit/ed376785c4d6664b4d4980d6869d3c4fed080377))

## [4.7.1](https://github.com/gravitee-io/gravitee-common/compare/4.7.0...4.7.1) (2025-09-22)


### Bug Fixes

* handle flatten base64 cert body in header ([01e9714](https://github.com/gravitee-io/gravitee-common/commit/01e9714ce338ba73443ca647f505535ddcef8531))

# [4.7.0](https://github.com/gravitee-io/gravitee-common/compare/4.6.1...4.7.0) (2025-04-22)


### Features

* add retryCompletable ([4f9966c](https://github.com/gravitee-io/gravitee-common/commit/4f9966c6dc64a7c007d15007be91d1ac07367d00))
* add retryLinear method ([fd4d687](https://github.com/gravitee-io/gravitee-common/commit/fd4d687658dbb91a46a418fdcaa553d5fbecfbf2))

## [4.6.1](https://github.com/gravitee-io/gravitee-common/compare/4.6.0...4.6.1) (2025-03-21)


### Bug Fixes

* make get by list of string from EL ([8daf98b](https://github.com/gravitee-io/gravitee-common/commit/8daf98b7898757da6876fa6918cd292be4b97a2b))

# [4.6.0](https://github.com/gravitee-io/gravitee-common/compare/4.5.1...4.6.0) (2024-11-26)


### Features

* rx helper backoff retry with max attempt ([d5f91f5](https://github.com/gravitee-io/gravitee-common/commit/d5f91f5df548752bd053357b7a4140523a6191d9))

## [4.5.1](https://github.com/gravitee-io/gravitee-common/compare/4.5.0...4.5.1) (2024-07-03)


### Bug Fixes

* **Page:** fix error in typing of map() ([b82ce0c](https://github.com/gravitee-io/gravitee-common/commit/b82ce0cd26d5354c0d5431940ec9a1b22003fe6a))

# [4.5.0](https://github.com/gravitee-io/gravitee-common/compare/4.4.0...4.5.0) (2024-07-03)


### Features

* **Page:** add map() method to simplify usage ([a1de0b3](https://github.com/gravitee-io/gravitee-common/commit/a1de0b39431e5b3d12961eb981ce4e155d0624a9))

# [4.4.0](https://github.com/gravitee-io/gravitee-common/compare/4.3.1...4.4.0) (2024-06-13)


### Features

* add unsubscribe method for EventManager ([8483a9f](https://github.com/gravitee-io/gravitee-common/commit/8483a9f513ffc46c6ac0f68844cb291bc05dd206))

## [4.3.1](https://github.com/gravitee-io/gravitee-common/compare/4.3.0...4.3.1) (2024-06-07)


### Bug Fixes

* make lombok dependency provided ([5a3d129](https://github.com/gravitee-io/gravitee-common/commit/5a3d12913e25e28e4b66bba31203815065b26ce6))

# [4.3.0](https://github.com/gravitee-io/gravitee-common/compare/4.2.0...4.3.0) (2024-05-16)


### Features

* add SizeUtils ([e0e83eb](https://github.com/gravitee-io/gravitee-common/commit/e0e83ebf4a33b71cf3a1303b0177ed54727379a9))

# [4.2.0](https://github.com/gravitee-io/gravitee-common/compare/4.1.0...4.2.0) (2024-03-27)


### Features

* allow to filter retryable exception ([038f94c](https://github.com/gravitee-io/gravitee-common/commit/038f94c9785470ea4e25e27aa33d0e324916ef8a))

# [4.1.0](https://github.com/gravitee-io/gravitee-common/compare/4.0.0...4.1.0) (2024-03-27)


### Features

* add exponential backoff retry ([48fd342](https://github.com/gravitee-io/gravitee-common/commit/48fd342d554f893efa98df32e0b4e3cf9bcb0bea))

# [4.0.0](https://github.com/gravitee-io/gravitee-common/compare/3.4.1...4.0.0) (2024-03-11)


### Code Refactoring

* remove VertxProxyOptionsUtils and gravitee-node dependency ([4d30d36](https://github.com/gravitee-io/gravitee-common/commit/4d30d3679d73a6b8def6a0af7f7b9b049c61b64f))


### BREAKING CHANGES

* Remove VertxProxyOptionsUtils, please use the one from gravitee-node from version 5.9.0
https://gravitee.atlassian.net/browse/APIM-3800

## [3.4.1](https://github.com/gravitee-io/gravitee-common/compare/3.4.0...3.4.1) (2024-03-07)


### Bug Fixes

* **deps:** update bcprov-jdk15on to bcprov-jdk18on ([b4c1eb6](https://github.com/gravitee-io/gravitee-common/commit/b4c1eb69f20dd2d87400f25eca4522b7325441ff))

# [3.4.0](https://github.com/gravitee-io/gravitee-common/compare/3.3.3...3.4.0) (2024-02-02)


### Features

* introduce CronTrigger class ([c8d821d](https://github.com/gravitee-io/gravitee-common/commit/c8d821dd5d3f4f1adde0bda849ebbd232b0c1b76))

## [3.3.3](https://github.com/gravitee-io/gravitee-common/compare/3.3.2...3.3.3) (2023-09-12)


### Bug Fixes

* allow to extract non-encoded certificate ([702a807](https://github.com/gravitee-io/gravitee-common/commit/702a8072cb95c4d1c71ad4f8bd4c0fcfa457b581))

## [3.3.2](https://github.com/gravitee-io/gravitee-common/compare/3.3.1...3.3.2) (2023-09-12)


### Bug Fixes

* **freemarker:** pass class loader explicitely ([0620025](https://github.com/gravitee-io/gravitee-common/commit/0620025caeee5081cb8668b78fca00fa5c1d0954))

## [3.3.1](https://github.com/gravitee-io/gravitee-common/compare/3.3.0...3.3.1) (2023-09-12)


### Bug Fixes

* improving environment hasMatching feature ([248636a](https://github.com/gravitee-io/gravitee-common/commit/248636a45dbe82ba9e5bf25f1420fc6d34aeb5e8))

# [3.3.0](https://github.com/gravitee-io/gravitee-common/compare/3.2.1...3.3.0) (2023-09-08)


### Features

* add reusable freemarker templating component ([b28b5f1](https://github.com/gravitee-io/gravitee-common/commit/b28b5f154ed31d5ceb951bc7a12f62b8b83f9033))

## [3.2.1](https://github.com/gravitee-io/gravitee-common/compare/3.2.0...3.2.1) (2023-09-07)


### Bug Fixes

* return false when given matching tags is null or empty ([4d3b206](https://github.com/gravitee-io/gravitee-common/commit/4d3b20612c5b4678e4accc0e008ea4534dacb912))

# [3.2.0](https://github.com/gravitee-io/gravitee-common/compare/3.1.0...3.2.0) (2023-09-05)


### Features

* add util class to extract certificate and deal with thumbprint ([8190941](https://github.com/gravitee-io/gravitee-common/commit/81909412a086618ee59ce841dd45b9d97ccab7e9))

# [3.1.0](https://github.com/gravitee-io/gravitee-common/compare/3.0.0...3.1.0) (2023-08-31)


### Features

* parse semicolon as a normal char for query parameters ([6a28430](https://github.com/gravitee-io/gravitee-common/commit/6a28430a7736b691db4ef8567a20451e218f5624))

# [3.0.0](https://github.com/gravitee-io/gravitee-common/compare/2.2.0...3.0.0) (2023-08-28)


### chore

* **deps:** update gravitee-parent ([db20ebc](https://github.com/gravitee-io/gravitee-common/commit/db20ebc99432f84444198b3565d747d5ed4fc738))


### Features

* add utility method to get list from an object ([22f267e](https://github.com/gravitee-io/gravitee-common/commit/22f267e44b0996f03d89bd81fb4e65265b556656))


### BREAKING CHANGES

* **deps:** require Java17

# [2.2.0](https://github.com/gravitee-io/gravitee-common/compare/2.1.1...2.2.0) (2023-08-18)


### Features

* initialize a keystore from PEM certifcates (files and content) ([8352886](https://github.com/gravitee-io/gravitee-common/commit/83528869f4ceaa622a190152d1d6a59430b58d8e))

## [2.1.1](https://github.com/gravitee-io/gravitee-common/compare/2.1.0...2.1.1) (2023-05-17)


### Bug Fixes

* do not allow trailing hyphen in ID ([5fd81dd](https://github.com/gravitee-io/gravitee-common/commit/5fd81ddea6d388cdee711e4ac05a8ceaaead8349))

# [2.1.0](https://github.com/gravitee-io/gravitee-common/compare/2.0.0...2.1.0) (2023-03-17)


### Bug Fixes

* create private method to deal with empty string ([2281473](https://github.com/gravitee-io/gravitee-common/commit/2281473688a38d2b931d02dbd0da403817d73c56))
* **deps:** upgrade gravitee-bom ([5f84a78](https://github.com/gravitee-io/gravitee-common/commit/5f84a784fbc6e76fb17a194aceda21e8951f3b45))
* remove the use of Spring framework ([d107040](https://github.com/gravitee-io/gravitee-common/commit/d10704046343cebd0e878d4521b7dd229efe16ff))


### Features

* add retry on predicate capabilities ([50e68a8](https://github.com/gravitee-io/gravitee-common/commit/50e68a83169c972d966eded3b85f6d4f82d33973))
* add uri isAbsolute util function ([2c30a06](https://github.com/gravitee-io/gravitee-common/commit/2c30a0691859ac5680f68aedddcac25b70163ac8))
* implement duration parser to manage simple and iso8601 format ([7b562cb](https://github.com/gravitee-io/gravitee-common/commit/7b562cb8d580fe0f70bfbbbb46c6896527928560))

# [2.1.0-alpha.5](https://github.com/gravitee-io/gravitee-common/compare/2.1.0-alpha.4...2.1.0-alpha.5) (2023-01-23)


### Bug Fixes

* create private method to deal with empty string ([c8dbfa7](https://github.com/gravitee-io/gravitee-common/commit/c8dbfa7201db5d6df04757129c637b5834624b0f))

# [2.1.0-alpha.4](https://github.com/gravitee-io/gravitee-common/compare/2.1.0-alpha.3...2.1.0-alpha.4) (2023-01-20)


### Bug Fixes

* remove the use of Spring framework ([cbc5fc8](https://github.com/gravitee-io/gravitee-common/commit/cbc5fc8283303d0b28f9c540200a37aa24e79f92))

# [2.1.0-alpha.3](https://github.com/gravitee-io/gravitee-common/compare/2.1.0-alpha.2...2.1.0-alpha.3) (2023-01-16)


### Features

* implement duration parser to manage simple and iso8601 format ([d26a6ae](https://github.com/gravitee-io/gravitee-common/commit/d26a6aea55c5110775c3e700beedba8ccf7ab039))

# [2.1.0-alpha.2](https://github.com/gravitee-io/gravitee-common/compare/2.1.0-alpha.1...2.1.0-alpha.2) (2023-01-12)


### Features

* add retry on predicate capabilities ([606d7c9](https://github.com/gravitee-io/gravitee-common/commit/606d7c94fb71b5058c633482b7b04e297f54a742))

# [2.1.0-alpha.1](https://github.com/gravitee-io/gravitee-common/compare/2.0.0...2.1.0-alpha.1) (2023-01-11)


### Features

* add uri isAbsolute util function ([33768d8](https://github.com/gravitee-io/gravitee-common/commit/33768d80bfd6955ec62d60ac986a0d9402492c7f))

# [2.0.0](https://github.com/gravitee-io/gravitee-common/compare/1.28.0...2.0.0) (2022-12-09)


### Bug Fixes

* missing backpressure on retry ([664f659](https://github.com/gravitee-io/gravitee-common/commit/664f659d1b984bb609f4a283e4786c9a45f7846e))
* use passwordToCharArray to properly handle password ([84867ac](https://github.com/gravitee-io/gravitee-common/commit/84867ac1b3717f0a460c3328d9335c5df72e36f3))


### chore

* bump to rxJava3 ([90b65d2](https://github.com/gravitee-io/gravitee-common/commit/90b65d2730765cf57e3a1945fd3853f48bc4e4c4))


### Features

* add rx helpers method to retry a flowable with delay between attempts ([a30cad0](https://github.com/gravitee-io/gravitee-common/commit/a30cad0662b9aad20cd729189b5c5e9674650f71))


### BREAKING CHANGES

* rxJava3 required

# [2.0.0-alpha.4](https://github.com/gravitee-io/gravitee-common/compare/2.0.0-alpha.3...2.0.0-alpha.4) (2022-12-06)


### Bug Fixes

* missing backpressure on retry ([664f659](https://github.com/gravitee-io/gravitee-common/commit/664f659d1b984bb609f4a283e4786c9a45f7846e))

# [2.0.0-alpha.3](https://github.com/gravitee-io/gravitee-common/compare/2.0.0-alpha.2...2.0.0-alpha.3) (2022-11-25)


### Features

* add rx helpers method to retry a flowable with delay between attempts ([a30cad0](https://github.com/gravitee-io/gravitee-common/commit/a30cad0662b9aad20cd729189b5c5e9674650f71))

# [2.0.0-alpha.2](https://github.com/gravitee-io/gravitee-common/compare/2.0.0-alpha.1...2.0.0-alpha.2) (2022-11-15)


### Bug Fixes

* use passwordToCharArray to properly handle password ([84867ac](https://github.com/gravitee-io/gravitee-common/commit/84867ac1b3717f0a460c3328d9335c5df72e36f3))

# [2.0.0-alpha.1](https://github.com/gravitee-io/gravitee-common/compare/1.28.0...2.0.0-alpha.1) (2022-10-18)


### chore

* bump to rxJava3 ([90b65d2](https://github.com/gravitee-io/gravitee-common/commit/90b65d2730765cf57e3a1945fd3853f48bc4e4c4))


### BREAKING CHANGES

* rxJava3 required

# [1.28.0](https://github.com/gravitee-io/gravitee-common/compare/1.27.0...1.28.0) (2022-10-04)


### Features

* add RxHelper.mergeWithFirst method ([84a70ce](https://github.com/gravitee-io/gravitee-common/commit/84a70ceba01be3b6bf621e8636d541d8c3c4bfde))

# [1.27.0](https://github.com/gravitee-io/gravitee-common/compare/1.26.1...1.27.0) (2022-06-10)


### Features

* **jupiter:** mutualize LazyJWT for reusability ([5f89228](https://github.com/gravitee-io/gravitee-common/commit/5f89228af480f1ef565475ae6f5e33f0f4fb681b))

## [1.26.1](https://github.com/gravitee-io/gravitee-common/compare/1.26.0...1.26.1) (2022-05-19)


### Bug Fixes

* init vertx proxy options from node configuration ([c8715b1](https://github.com/gravitee-io/gravitee-common/commit/c8715b12ca2376c2161c1dea86f465033dea1faa))

# [1.26.0](https://github.com/gravitee-io/gravitee-common/compare/1.25.0...1.26.0) (2022-05-12)


### Features

* add vertx proxy options util ([7ebf64d](https://github.com/gravitee-io/gravitee-common/commit/7ebf64d31ae36843e60a8b8383135de4c427cafd))
