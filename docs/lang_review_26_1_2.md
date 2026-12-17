# Language review 26.1.2

Review of the existing 12 non-English language files against `en_us.json`:
no keys were missing from or extra to `en_us.json`; the fixes below correct
clearly wrong, machine-like, inconsistent or untranslated values. Keys only
present in other files and all existing keys were preserved.

## es_es

- `tooltip.fauna_plus.cures_wither`: `Cura Wither` -> `Cura el marchitamiento`
- `item.fauna_plus.horseshoe_crab_blood`: `Sangre de cacerola` -> `Sangre de cacerola de mar`

## es_mx

- `tooltip.fauna_plus.cures_wither`: `Cura Wither` -> `Cura el marchitamiento`

## pt_br

- `tooltip.fauna_plus.cures_wither`: `Cura o Wither` -> `Cura o Definhamento`

## fr_fr

- `item.fauna_plus.venisonraw`: `Venisson cru` -> `Venaison crue`
- `item.fauna_plus.venisoncooked`: `Venisson cuit` -> `Venaison cuite`
- `tooltip.fauna_plus.cures_wither`: `Soigne le Wither` -> `Soigne le flétrissement`

## de_de

- `item.fauna_plus.calamari_raw`: `Rohes Kalmari` -> `Roher Kalmar`
- `item.fauna_plus.calamari_cooked`: `Gebratenes Kalmari` -> `Gebratener Kalmar`
- `tooltip.fauna_plus.cures_wither`: `Heilt Wither` -> `Heilt Verwelkung`
- `item.fauna_plus.shark_spawn_egg`: `Haie-Spawn-Ei` -> `Hai-Spawn-Ei`

## it_it

- `tooltip.fauna_plus.cures_wither`: `Cura il Wither` -> `Cura l'Avvizzimento`
- `entity.fauna_plus.whale.type.bottlenose`: `Ipersiodonte boreale` -> `Iperodonte boreale`

## ru_ru

- `entity.fauna_plus.whale.type.bottlenose`: `Клюворыл` -> `Высоколобый бутылконос`

## pl_pl

- `item.fauna_plus.gazelle_spawn_egg`: `Jajo przyzywania gazi` -> `Jajo przyzywania gazeli`
- `block.fauna_plus.gazellehead_chinkara`: `Głowa gazi chinkara` -> `Głowa gazeli chinkara`
- `block.fauna_plus.gazellehead_erlanger`: `Głowa gazi Erlangera` -> `Głowa gazeli Erlangera`
- `block.fauna_plus.gazellehead_springbok`: `Głowa gazi płoszącej` -> `Głowa gazeli springbok`
- `entity.fauna_plus.lammergeier`: `Ścierwadło` -> `Orłosęp`
- `item.fauna_plus.lammergeier_spawn_egg`: `Jajo przyzywania ścierwadła` -> `Jajo przyzywania orłosępa`
- `entity.fauna_plus.horseshoecrab`: `Podkowka` -> `Skrzypłocz`
- `item.fauna_plus.horseshoecrab_spawn_egg`: `Jajo przyzywania podkowki` -> `Jajo przyzywania skrzypłocza`
- `item.fauna_plus.horseshoecrab_bucket`: `Wiadro z podkowką` -> `Wiadro ze skrzypłoczem`
- `item.fauna_plus.horseshoe_crab_blood`: `Krew podkowki` -> `Krew skrzypłocza`
- `item.fauna_plus.antler`: `Paroże` -> `Poroże`
- `tooltip.fauna_plus.cures_wither`: `Leczy Withera` -> `Leczy uschnięcie`
- `entity.fauna_plus.whale.type.blue`: `Pływacz niebieski` -> `Płetwal błękitny`
- `entity.fauna_plus.butterfly.type.purple_emperor`: `Cesarz purpurowy` -> `Mieniak tęczowiec`
- `entity.fauna_plus.shark.type.bull`: `Żarłacz tawny` -> `Żarłacz byczy`

## ja_jp

- `entity.fauna_plus.coyote.message.currently_hostile`: `このコヨーテは現在手なずけることができません。` -> `このコヨーテは現在敵対的で、手なずけることができません。`
- `entity.fauna_plus.shark.type.blue`: `ヨワリ` -> `ヨシキリザメ`
- `entity.fauna_plus.octopus.type.blue_ringed`: `ヒメダコ` -> `ヒョウモンダコ`
- `entity.fauna_plus.jellyfish.type.white_spotted`: `ビワクラゲ` -> `シロボシクラゲ`
- `entity.fauna_plus.jellyfish.type.japanese_sea_nettle`: `ニホンカチクラゲ` -> `アカクラゲ`
- `item.fauna_plus.turkey_egg`: `七面鳥の卵` -> `シチメンチョウの卵`
- `entity.fauna_plus.turkey_egg`: `七面鳥の卵` -> `シチメンチョウの卵`

## ko_kr

- `entity.fauna_plus.eel_saltwater.type.moray`: `먹장어` -> `곰치`
- `entity.fauna_plus.whale.type.false_killer`: `큰참돌고래` -> `작은범고래`
- `entity.fauna_plus.whale.type.pilot`: `골무참돌고래` -> `들쇠고래`
- `entity.fauna_plus.whale.type.right`: `흑고래` -> `참고래`
- `entity.fauna_plus.shark.type.blue`: `파란상어` -> `청상아리`
- `entity.fauna_plus.shark.type.tiger`: `호랑이상어` -> `뱀상어`
- `entity.fauna_plus.shark.type.goblin`: `고블린상어` -> `마귀상어`
- `entity.fauna_plus.octopus.type.common`: `무늬문어` -> `참문어`
- `entity.fauna_plus.octopus.type.blue_ringed`: `무늬낙지` -> `파란고리문어`
- `entity.fauna_plus.jellyfish.type.moon`: `보름달해파리` -> `보름달물해파리`

## zh_cn

No fixes.

## zh_tw

No fixes.


## Second review (qwen3.8-flash)

Reconstructed from the review log (the run was cut off before it wrote this section). Only ja_jp, ko_kr, zh_cn, zh_tw, pl_pl were reviewed.

### ja_jp

- `entity.fauna_plus.eel_saltwater.type.conger`: "コンガー" -> "アナゴ"
- `entity.fauna_plus.dragonfly.type.green_darner`: "ギンヤンマ" -> "アメリカギンヤンマ"
- `entity.fauna_plus.shark.type.whitetip`: "シロヒレザメ" -> "ヨゴレ"
- `entity.fauna_plus.whale.type.bottlenose`: "ヨドリクジラ" -> "キタトックリクジラ"
- `item.fauna_plus.blubber`: "獣脂" -> "クジラの脂身"
- `item.fauna_plus.turkey_leg_raw`: "生の七面鳥のモモ肉" -> "生のシチメンチョウのモモ肉"
- `item.fauna_plus.turkey_leg_cooked`: "焼いた七面鳥のモモ肉" -> "焼いたシチメンチョウのモモ肉"
- `tooltip.fauna_plus.cures_wither`: "ウィザーを治す" -> "衰弱を治す"
- `entity.fauna_plus.squid_colossal`: "オオソデイカ" -> "ダイオウホウズキイカ"
- `item.fauna_plus.squid_colossal_spawn_egg`: "オオソデイカのスポーンエッグ" -> "ダイオウホウズキイカのスポーンエッグ"
- `advancement.fauna_plus.big_squid_target_player.description.1`: "ダイオウイカかオオソデイカに狙われる\n" -> "ダイオウイカかダイオウホウズキイカに狙われる\n"
- `advancement.fauna_plus.jellyfish_killed.title`: "危険な立方体に死を" -> "危険なキューブに死を"
- `advancement.fauna_plus.jellyfish_sting.title`: "フレンドリーじゃない立方体" -> "フレンドリーじゃないキューブ"

### ko_kr

- `entity.fauna_plus.lamprey`: "칠성대" -> "칠성장어"
- `item.fauna_plus.lamprey_spawn_egg`: "칠성대 생성 알" -> "칠성장어 생성 알"
- `item.fauna_plus.lamprey_bucket`: "칠성대가 담긴 양동이" -> "칠성장어가 담긴 양동이"
- `entity.fauna_plus.shark.type.whitetip`: "흰지느러미상어" -> "장완흉상어"
- `entity.fauna_plus.squid_colossal`: "왕대왕오징어" -> "콜로살오징어"
- `item.fauna_plus.squid_colossal_spawn_egg`: "왕대왕오징어 생성 알" -> "콜로살오징어 생성 알"
- `tooltip.fauna_plus.nectar`: "화밀" -> "꽃꿀"
- `tooltip.fauna_plus.cures_wither`: "위더를 치료함" -> "시듦을 치료함"
- `advancement.fauna_plus.big_squid_target_player.description.1`: "대왕오징어나 왕대왕오징어의 표적이 되세요\n" -> "대왕오징어나 콜로살오징어의 표적이 되세요\n"

## Second review, part 2 (qwen3.8-flash): zh_cn, zh_tw, pl_pl

### zh_cn

- `entity.fauna_plus.badgerdirt`: "獾土" -> "獾的泥块"
- `entity.fauna_plus.butterfly.type.red_admiral`: "红蛱蝶" -> "优红蛱蝶"
- `entity.fauna_plus.dragonfly.type.blue_dasher`: "蓝蜻蜓" -> "长翼厚蜻"
- `entity.fauna_plus.dragonfly.type.green_darner`: "绿晏蜓" -> "绿伟蜓"
- `entity.fauna_plus.dragonfly.type.yellow_winged_darter`: "黄翅蜻" -> "黄斑赤蜻"
- `entity.fauna_plus.shark.type.hammerhead`: "锤头鲨" -> "双髻鲨"
- `tooltip.fauna_plus.golden_goose_egg`: "金色的！也许你可以把它熔化来换取资源？" -> "金色的！也许你能把它熔了换点资源？"
- `advancement.fauna_plus.animal_head_all.title.2`: " 大猎物猎人" -> "大猎物猎人"
- `advancement.fauna_plus.boar_killed_player.description.2`: "培根报仇了。" -> "培根复仇了。"
- `advancement.fauna_plus.collect_bug.description.1`: "获得一瓶蝴蝶和一瓶蜻蜓\n" -> "收集一只瓶装蝴蝶和一只瓶装蜻蜓\n"
- `advancement.fauna_plus.octopus_save_player.description.1`: "给章鱼喂鱼和它交朋友，并让它从攻击者手中救下你\n" -> "给章鱼喂鱼来与它交朋友，并让它从攻击者手中救下你\n"
- `advancement.fauna_plus.squirrel_kill_100.title`: "长期虐待者" -> "虐待成瘾者"

### zh_tw

- `entity.fauna_plus.barracuda`: "梭魚" -> "金梭魚"
- `item.fauna_plus.barracuda_spawn_egg`: "梭魚 生怪蛋" -> "金梭魚 生怪蛋"
- `item.fauna_plus.barracuda_bucket`: "梭魚桶" -> "金梭魚桶"
- `entity.fauna_plus.dragonfly.type.green_darner`: "綠晏蜓" -> "碧偉蜓"
- `entity.fauna_plus.eel_saltwater.type.moray`: "海鱔" -> "鯙"
- `advancement.fauna_plus.animal_head_all.title.2`: " 大獵物獵人" -> " 大型獵物獵人"
- `advancement.fauna_plus.animal_head_variants.title`: "大獵物獵人" -> "大型獵物獵人"
- `entity.fauna_plus.dragonfly.type.blue_dasher`: "藍蜻蜓" -> "長翼厚蜻"
- `advancement.fauna_plus.badger_attack.title`: "被獾盯上了" -> "被獾糾纏上了"
- `advancement.fauna_plus.collect_bug.description.2`: "全部抓到手！" -> "全部收服吧！"
- `advancement.fauna_plus.jellyfish_sting.description.2`: "你該聽媽媽的話，別碰水母！還有，不，拜託你，別在螫傷處尿尿！" -> "你該聽媽媽的話，別碰水母！還有，拜託，千萬別對著螫傷處尿尿！"
- `advancement.fauna_plus.octopus_save_player.description.1`: "給章魚餵魚和牠交朋友，並讓牠從攻擊者手中救下你\n" -> "餵章魚吃魚來和牠交朋友，並讓牠從攻擊者手中救下你\n"
- `advancement.fauna_plus.tame_lammergeier.description.2`: "還有任何擋你路的人！" -> "還有所有擋你路的人！"

### pl_pl

- `item.fauna_plus.squirrel_spawn_egg`: "Jajo przyzywające wiewiórki" -> "Jajo przyzywające wiewiórkę"
- `item.fauna_plus.gazelle_spawn_egg`: "Jajo przyzywające gazeli" -> "Jajo przyzywające gazelę"
- `item.fauna_plus.goose_spawn_egg`: "Jajo przyzywające gęsi" -> "Jajo przyzywające gęś"
- `item.fauna_plus.hoatzin_spawn_egg`: "Jajo przyzywające hoatzina" -> "Jajo przyzywające hoacyna"
- `item.fauna_plus.quetzal_spawn_egg`: "Jajo przyzywające kwetzala" -> "Jajo przyzywające kwezala"
- `item.fauna_plus.arapaima_spawn_egg`: "Jajo przyzywające arapaimy" -> "Jajo przyzywające arapaimę"
- `item.fauna_plus.barracuda_spawn_egg`: "Jajo przyzywające barrakudy" -> "Jajo przyzywające barrakudę"
- `item.fauna_plus.piranha_spawn_egg`: "Jajo przyzywające piranii" -> "Jajo przyzywające piranię"
- `item.fauna_plus.jellyfish_spawn_egg`: "Jajo przyzywające meduzy" -> "Jajo przyzywające meduzę"
- `item.fauna_plus.dragonfly_spawn_egg`: "Jajo przyzywające ważki" -> "Jajo przyzywające ważkę"
- `item.fauna_plus.octopus_spawn_egg`: "Jajo przyzywające ośmiornicy" -> "Jajo przyzywające ośmiornicę"
- `item.fauna_plus.flying_fish_spawn_egg`: "Jajo przyzywające latającej ryby" -> "Jajo przyzywające rybę latającą"
- `entity.fauna_plus.hoatzin`: "Hoatzin" -> "Hoacyn"
- `entity.fauna_plus.quetzal`: "Kwetzal" -> "Kwezal"
- `item.fauna_plus.quetzal_feather`: "Pióro kwetzala" -> "Pióro kwezala"
- `block.fauna_plus.trillium`: "Trillium" -> "Trójlist"
- `entity.fauna_plus.flying_fish`: "Latająca ryba" -> "Ryba latająca"
- `entity.fauna_plus.shark.type.basking`: "Rekin olbrzymi" -> "Długoszpar"
- `entity.fauna_plus.whale.type.bottlenose`: "Wieloryb butlonos" -> "Butlogłów północny"
- `entity.fauna_plus.whale.type.false_killer`: "Mała orka" -> "Szablogrzbiet"
- `entity.fauna_plus.jellyfish.type.japanese_sea_nettle`: "Japońska kobianka" -> "Japońska meduza kompasowa"
- `item.fauna_plus.pheasant_egg`: "Jajo bażanta" -> "Jajko bażanta"
- `entity.fauna_plus.pheasant_egg`: "Jajo bażanta" -> "Jajko bażanta"
- `item.fauna_plus.turkey_egg`: "Jajo indyka" -> "Jajko indyka"
- `entity.fauna_plus.turkey_egg`: "Jajo indyka" -> "Jajko indyka"
- `item.fauna_plus.goose_egg`: "Jajo gęsi" -> "Jajko gęsi"
- `entity.fauna_plus.goose_egg`: "Jajo gęsi" -> "Jajko gęsi"
- `item.fauna_plus.golden_goose_egg`: "Złote jajo gęsi" -> "Złote jajko gęsi"
- `entity.fauna_plus.golden_goose_egg`: "Złote jajo gęsi" -> "Złote jajko gęsi"
- `tooltip.fauna_plus.golden_goose_egg`: "Złote! Może możesz je przetopić na surowce?" -> "Złote! Może uda ci się je przetopić na surowce?"
- `entity.fauna_plus.feralwolf.message.wear_head`: "Musisz nosić smoczą głowę, aby oswoić tego wilka." -> "Musisz nosić głowę smoka, aby oswoić tego wilka."
- `tooltip.fauna_plus.cures_wither`: "Leczy uschnięcie" -> "Leczy obumieranie"
- `advancement.fauna_plus.jellyfish_killed.description.2`: "Mimo ostrzeżeń mamy twoja głupia upartość się opłaciła" -> "Mimo ostrzeżeń mamy, twoja głupia upartość się opłaciła"
- `advancement.fauna_plus.octopus_save_player.description.1`: "Zaprzyjaźnij się z ośmiornicą, dając jej rybę, i niech uratuje cię przed napastnikiem\n" -> "Zaprzyjaźnij się z ośmiornicą, dając jej ryby, i spraw, by uratowała cię przed napastnikiem\n"
