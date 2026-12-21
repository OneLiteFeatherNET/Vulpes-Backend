# Changelog

## [3.9.1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.9.0...v3.9.1) (2026-12-21)


### Bug Fixes

* **service:** keep the order of list pages stable across requests ([#318](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/318)) ([f685120](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/f685120df0473e5364e4576acae9c3416fb5e2c6))

## [3.9.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.8.0...v3.9.0) (2026-12-15)


### Features

* **project:** return the pack icon id ([#316](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/316)) ([7dfdf48](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/7dfdf4813b1bde40eb7faead107dd0d740fb2323))


### Bug Fixes

* **deps:** update dependency com.google.errorprone:error_prone_core to v2.53.0 ([#304](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/304)) ([5e3385e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/5e3385e86c7c2277cc1937a3b13b33f99b988d1d))
* **deps:** update dependency com.google.errorprone:error_prone_core to v2.54.0 ([#317](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/317)) ([18bbb67](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/18bbb6789101f3735fbf4a2c77fa65dbe1a53a6e))
* **deps:** update dependency net.datafaker:datafaker to v3 ([#311](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/311)) ([c01d818](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/c01d8186fe6b1736178ad87d9d6d1f3a82c4b4bc))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.2.0.final ([#307](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/307)) ([d5d0d72](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d5d0d72ea08cc8fb01ad20d9b2db4f89ab46a7f9))
* **item:** return the timestamps of a created item ([#310](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/310)) ([0b0b0fc](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/0b0b0fc161db085420206796d1dfea93339bcece))

## [3.8.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.7.0...v3.8.0) (2026-11-17)


### Features

* **blockstate:** add controller and dto handling ([#300](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/300)) ([98aeb27](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/98aeb27fa8bfa131fffff7ee8e8a6abed726bf1c))
* **sound:** support new fields from the sound model ([#298](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/298)) ([4de7e99](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/4de7e990c6627b2d0339ec68fb42bf326dd68b7d))


### Bug Fixes

* **deps:** update dependency com.google.errorprone:error_prone_core to v2.52.0 ([#264](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/264)) ([64531c8](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/64531c866f7afaacea5e81e7873001b236ebe2f8))
* **deps:** update dependency com.uber.nullaway:nullaway to v0.14.4 ([#299](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/299)) ([a49bca6](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a49bca61ddbd1eb7593a709272e3289b2516da16))
* **project:** start the content export in a fresh transaction ([#287](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/287)) ([2323f29](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/2323f2918d56e7ea4dda0ef6dd7934444a590a0d))

## [3.7.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.6.0...v3.7.0) (2026-11-09)


### Features

* **item:** reject duplicate custom model data per item model ([#282](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/282)) ([e570dd7](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/e570dd78d673623707fee8c51361176bfc144368))
* **project:** export the complete content of a project in one request ([#286](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/286)) ([6e5dc64](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6e5dc64cb05b74a2916647594435e75b6693c004))
* **sound:** upload sound files as project assets and link them to sound sources ([#291](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/291)) ([35534ef](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/35534ef8127215ddc0a6ed21c9070a09805ab7de))
* **validation:** restrict font lines to the private use area ([#288](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/288)) ([047a4e3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/047a4e3874706ff2b233b25cb2a1f22982a6a6a5))
* **validation:** restrict the characters of project and model keys ([#284](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/284)) ([6e25f0e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6e25f0e3e95e9e0c253ca66fe7679aa6e1d1958e))


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v3.10.0 ([#290](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/290)) ([56710a1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/56710a1a3ff6804376b09486d611dc602c43759c))
* **font:** persist the mapper of a font request ([#279](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/279)) ([46ddc68](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/46ddc680b132a3eadea8c0f4c661377cc6cc8522))
* **sound:** return the preload flag of a sound source ([#281](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/281)) ([4c66631](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/4c6663194baf3da4bac543ae5d55576a600114a8))
* **validation:** reject strings longer than their column ([#283](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/283)) ([ac53c05](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ac53c05bd3876b7db155850398058e8d03fbc3de))

## [3.6.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.5.0...v3.6.0) (2026-11-05)


### Features

* **font:** add the texture asset of a font ([#274](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/274)) ([e626ce9](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/e626ce92c8910a9271196e98d331ecbad1cc76fd))
* **pack:** add icon upload logic ([#276](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/276)) ([561a6b4](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/561a6b4d37db8c9b1dcd9e1745114b192837d1ed))


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v3.9.0 ([#272](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/272)) ([921eb77](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/921eb779d12397a01d3db386752d8ad620dde1a3))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.9.1 ([#275](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/275)) ([7a9b2fa](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/7a9b2fa2b61d3b4f8160f5b8748c70247e31e838))

## [3.5.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.4.0...v3.5.0) (2026-11-03)


### Features

* **pack:** manage the pack.mcmeta content of a project per pack type ([#270](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/270)) ([462ec2f](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/462ec2f27a1cb3a3108fbaab02472259c3925662))


### Bug Fixes

* **asset:** configure a single asset store per environment ([#271](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/271)) ([da18acf](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/da18acf6ce95341c02bf3fb0c80c20a700018df6))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.8.0 ([#268](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/268)) ([33ca19d](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/33ca19dda95959d8b1dec310ffa6ff79bd00064a))

## [3.4.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.3.0...v3.4.0) (2026-11-02)


### Features

* **asset:** store project assets in s3 when configured ([#265](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/265)) ([b7acf9c](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/b7acf9c7cfc95f1778b5b624ba2bb67a40795f6d))

## [3.3.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.2.0...v3.3.0) (2026-11-02)


### Features

* **asset:** reject stale replacements and keep asset revisions ([#242](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/242)) ([bb40f81](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/bb40f8146c42e111ec6350f181d6ae452d5f7383))
* **asset:** upload project assets and store them with vulpes model ([#253](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/253)) ([0597b35](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/0597b35d00c47ca53f7662d7428d5649354c4bb6))
* **attribute:** add endpoint to get one by an provided id ([#235](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/235)) ([9b2c68d](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/9b2c68d6f85537f6f00674289a32dd7ccd4e6330))
* **expression:** allow projects to define their own functions ([#263](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/263)) ([a27a1a5](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a27a1a5403c8093b4cdfc8d3fefb71154c224ebf))
* **expression:** describe the evalex catalog and validate expressions live ([#262](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/262)) ([895d26a](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/895d26a3fef2c5e86e554b31a36a6a0cbeac23eb))
* **expression:** store, validate and evaluate evalex expressions ([#261](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/261)) ([f4d0fc3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/f4d0fc34c029ddae5aac5a9a4e30730186b3b34f))


### Bug Fixes

* **controller:** verify ownership of enchantment and font character updates and keep lore indices unique ([#246](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/246)) ([62a5331](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/62a5331719b9a5fc6ab863e21d806afe59dcdd3c))
* **deps:** update dependency com.google.errorprone:error_prone_core to v2.51.0 ([#257](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/257)) ([ae9f6c3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ae9f6c3e384bf94bd58c40c2a7bef38a9ecef19a))
* **deps:** update dependency com.uber.nullaway:nullaway to v0.14.3 ([#255](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/255)) ([20880fc](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/20880fced358bfa7a9cbe127c0058a8893817046))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.3.0 ([#248](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/248)) ([4471e75](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/4471e75086b34f0a91e6e5fedd9391f2edf0a87f))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.4.0 ([#249](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/249)) ([7c798c4](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/7c798c4399b869c2a8103084f01575771968a6cb))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.5.0 ([#251](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/251)) ([735b5af](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/735b5afcb35c408edeb84b7d98e0d398584371a4))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.6.0 ([#259](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/259)) ([21f8e80](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/21f8e807a98ead55ea9c8dd811c2981841bf061d))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.7.0 ([#260](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/260)) ([29c0b7b](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/29c0b7bc1e794622da6490fce4f60d9dfda31372))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.1.6.final ([#258](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/258)) ([5043a88](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/5043a88b5561c46d649ed1c576831991b63afb39))
* **exception:** answer a validated type without introspection as a server error ([#252](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/252)) ([6f0704d](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6f0704d9e1a224d76e7d39c71d63479a51f97d61))

## [3.2.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.1.3...v3.2.0) (2026-10-18)


### Features

* **attribute:** store minimum value, sync flag and translation key ([#233](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/233)) ([a999456](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a999456e580094f0a4eb9a8aeec0b7c7436c725d))

## [3.1.3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.1.2...v3.1.3) (2026-10-18)


### Bug Fixes

* **copy:** return the timestamps of a copy ([#228](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/228)) ([a27ea7c](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a27ea7c72bbefdef2d97b776962576956f3f1ccd))
* **seed:** validate seed data with the create group like the API ([#231](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/231)) ([6d5a2d6](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6d5a2d61abc69120f8912e9fb4535a216a0eb872))
* **validation:** run the attribute maximum and font provider constraints ([#227](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/227)) ([4edb019](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/4edb0197560fcb2c621d9e65a81cab0571401f7d))

## [3.1.2](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.1.1...v3.1.2) (2026-10-18)


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v3.1.2 ([#223](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/223)) ([6698a28](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6698a28c5b36cec79eef527abd7b69fa54408ad5))
* require a key when creating or updating models ([#220](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/220)) ([d940efc](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d940efc00ecfa2526c3dc255db05e18073db6aa5))
* **validation:** align font height and sound pitch with the model ([#225](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/225)) ([e3edcc3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/e3edcc3e472ba90da7d69570ada11503af5124a6))
* **validation:** validate the request body of the sub resource endpoints ([#226](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/226)) ([ae2b766](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ae2b76622c0408e2e37ff5cb7e28f6d06f22fb8b))

## [3.1.1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.1.0...v3.1.1) (2026-10-14)


### Bug Fixes

* **cors:** allow patch and 127.0.0.1 for the local ui ([#218](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/218)) ([ac1ee0e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ac1ee0ef384fd2b4b01ae1bb0ccf6de5b0f446ad))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3.1.1 ([#222](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/222)) ([d26be43](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d26be436bae5b62006d7a8f60cb61d9e220727e4))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.1.5.final ([#221](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/221)) ([986dae1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/986dae113049cceafa18588b24d892946d1d689c))

## [3.1.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.0.2...v3.1.0) (2026-10-08)


### Features

* **advancement:** replace notification with advancement ([#216](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/216)) ([05b4eb4](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/05b4eb481fb85715d08d2109958577b3447cfcf6))
* **dev:** add data seeder for manual UI testing ([#201](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/201)) ([0775350](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/077535090b14a1536d66974ebd9b8e44759a578a))
* **entity:** expose the comment field ([#206](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/206)) ([bf501ed](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/bf501edf69db178ffae9aabdee4d5b41e867c4d2))
* **item:** add component support ([#210](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/210)) ([d86ba48](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d86ba48e2aa0a3199d7d85a898188731c765e8b6))
* **item:** add endpoints for the data components of an item ([d86ba48](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d86ba48e2aa0a3199d7d85a898188731c765e8b6))
* **item:** switch to data components ([#212](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/212)) ([2b15c9a](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/2b15c9ad0f3f020e37315da4d951212b0e670f79))
* **model:** add ability to copy models ([#199](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/199)) ([14356a4](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/14356a460fd7e689beaa9b3b9a2fda062a63a7c6))


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v2.4.0 ([#205](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/205)) ([845cb9a](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/845cb9a1f7d1d8db7fedaa91ef70618e887d8e4b))
* **deps:** update dependency net.onelitefeather:vulpes-model to v2.5.0 ([#209](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/209)) ([d2132d7](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/d2132d7fbacf4db5b12f9e7109a68231a49d9a5e))
* **deps:** update dependency net.onelitefeather:vulpes-model to v3 ([#211](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/211)) ([a2b0594](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a2b05943ad3042e1debfa93cd2a550bd7988289f))
* **entity:** return the stored timestamps after create and update ([#208](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/208)) ([899c2ba](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/899c2ba8ad996781186f6cac7fe3864edd839a60))

## [3.0.2](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.0.1...v3.0.2) (2026-09-21)


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v2.3.1 ([#197](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/197)) ([daeeda9](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/daeeda99e930122e998bfcabda065f39fa99bd8c))

## [3.0.1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v3.0.0...v3.0.1) (2026-09-21)


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v2.3.0 ([#196](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/196)) ([5523103](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/5523103170be5456928feafbe9772a61c6f227c9))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.1.4.final ([#195](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/195)) ([1247196](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/1247196837643cb00f040cfbfd4c97f6cd9d6c6e))
* **dto:** add missing date fields ([#193](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/193)) ([292470e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/292470e45d5c3eb82f9a08caf704fbed30d2a4d9))

## [3.0.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.6.1...v3.0.0) (2026-09-14)


### ⚠ BREAKING CHANGES

* answer every error with RFC 9457 problem details ([#184](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/184))

### Features

* answer every error with RFC 9457 problem details ([#184](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/184)) ([7e5dfda](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/7e5dfda545a205da6b5ec834a4ef2359e9596dda))
* **db:** migrate to PostgreSQL and update dialect ([#186](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/186)) ([0bae47e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/0bae47efdb8b492209297d52fb2b1be176401d7a))
* **dimension:** add controller implementation ([#190](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/190)) ([46d5503](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/46d550300dfddb6e7c26c9117181be546aaa2a0e))


### Bug Fixes

* **deps:** update dependency net.onelitefeather:vulpes-model to v2.1.0 ([#189](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/189)) ([6f2eac1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/6f2eac13526d57b6215aa1ead48578d90bbef09a))
* **deps:** update dependency net.onelitefeather:vulpes-model to v2.2.0 ([#192](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/192)) ([8471376](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/84713760c90bd5cdd9d6d9b470f89257382e2eb4))
* **docker:** update volume path ([28e5713](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/28e571303f5d21fdab109ca1452d7821a4d60cc0))
* **model:** update variableName to key ([3cf4f77](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/3cf4f772f00e28e7201e34f45c4342f676139698))

## [2.6.1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.6.0...v2.6.1) (2026-08-27)


### Bug Fixes

* **ci:** publish the Helm chart only after the image ([#181](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/181)) ([05c3430](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/05c3430641d81b9eda429ba25439ed75f2f4ee7a))
* **font:** add missing update endpoint ([#183](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/183)) ([9d416c9](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/9d416c953bb1154517630a65a0384f554061eb5d))

## [2.6.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.5.0...v2.6.0) (2026-08-24)


### Features

* **helm:** publish a chart alongside the image ([#179](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/179)) ([f41ee56](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/f41ee56587ed7ca3984066e3ed0bd9acf01800e4))

## [2.5.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.4.1...v2.5.0) (2026-08-24)


### Features

* add project controller and service ([#165](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/165)) ([5f299d7](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/5f299d7c5743a607249ec638b2d8cb8295b75c08))
* add project entity usage ([#176](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/176)) ([69dd75d](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/69dd75d1882925b4502f9176f414dc82fd336697))
* **service:** add crud service structure ([#163](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/163)) ([cd22f2e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/cd22f2eea6de371b5b80487ff5214f5904759d30))


### Bug Fixes

* **deps:** update datafaker ([#151](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/151)) ([ebb3ed2](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ebb3ed2b1a9aa2f29413108d26a1dd84878cf630))
* **deps:** update dependency net.onelitefeather:vulpes-model to v1.8.0 ([#166](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/166)) ([a4481c1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/a4481c1cb948c095437da77e6b3dbf12f1287ad3))
* **deps:** update dependency net.onelitefeather:vulpes-model to v1.8.1 ([#172](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/172)) ([57fabcb](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/57fabcba124a25ac7044d6573c4f25fff506daf0))
* **deps:** update dependency net.onelitefeather:vulpes-model to v1.8.2 ([#173](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/173)) ([b5e0f99](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/b5e0f99dfac7c1c12c914f2d7f28d7a4716a2285))
* **deps:** update dependency net.onelitefeather:vulpes-model to v2 ([#175](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/175)) ([19c04ea](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/19c04ea9859a7931603f8124737101375821abe1))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.1.2.final ([#155](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/155)) ([dee40ee](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/dee40ee6396b71b66907c95bb7ce99f8e8616111))
* **deps:** update dependency org.hibernate.validator:hibernate-validator to v9.1.3.final ([#158](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/158)) ([17b568c](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/17b568cc0eed8224d1d1e77273f926b44ee63887))
* **item:** separate reorder handling from lore dto ([#167](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/167)) ([2d05d22](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/2d05d22bc5be03f02822598604de7c1b8b0bc4a9))

## [2.4.1](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.4.0...v2.4.1) (2026-06-22)


### Bug Fixes

* **deps:** update hibernate validator ([#146](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/146)) ([b73390e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/b73390ef375fa310df946cec891a354fddbe14af))
* **publish:** publish only the thin jar ([e66bf5e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/e66bf5e2648372afb5c95d809dbe4bfda6f7add5))
* **publish:** publish only the thin jar (drop dist tar/zip) ([#148](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/148)) ([e66bf5e](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/e66bf5e2648372afb5c95d809dbe4bfda6f7add5))

## [2.4.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.3.0...v2.4.0) (2026-06-22)


### Features

* **discovery:** add Micronaut Kubernetes service discovery client ([0f3fc6f](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/0f3fc6f23e9dcd7f98bdfc8072d4d46e2217c3f7))
* enable Kubernetes service discovery client ([#144](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/144)) ([0f3fc6f](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/0f3fc6f23e9dcd7f98bdfc8072d4d46e2217c3f7))

## [2.3.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.2.0...v2.3.0) (2026-06-22)


### Features

* enable /health and /prometheus management endpoints ([#141](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/141)) ([dc87f28](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/dc87f289a53ea94650adbde23de61fc96883258b))

## [2.2.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.1.0...v2.2.0) (2026-06-22)


### Features

* OpenTelemetry tracing + JSON logging for Grafana Loki ([#137](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/137)) ([ba42293](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/ba422930f98489b68109e19c8a1f93e3c13614f7))


### Bug Fixes

* **deps:** update logstash.logback.encoder to v9 ([#138](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/138)) ([3ddd892](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/3ddd892bef7192f67a833e90ed9b99c530137b5f))

## [2.1.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v2.0.0...v2.1.0) (2026-06-21)


### Features

* **ci:** publish snapshots and build docker images on every main push ([#134](https://github.com/OneLiteFeatherNET/Vulpes-Backend/issues/134)) ([08c16fa](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/08c16fa3d25d0777cb50810f8711240bd1c6ed3e))
* **config:** update release-please config for Java projects ([62293b3](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/62293b34fb3880084cce998b3de1d47b0b342d9d))

## [2.0.0](https://github.com/OneLiteFeatherNET/Vulpes-Backend/compare/v1.1.4...v2.0.0) (2026-06-19)


### ⚠ BREAKING CHANGES

* **ci:** trigger build

### Features

* **ci:** trigger build ([1d61dfd](https://github.com/OneLiteFeatherNET/Vulpes-Backend/commit/1d61dfdf32b07af045783683022c842e2b04aee0))
