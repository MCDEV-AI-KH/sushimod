# mod-template のフォルダ構成（ブラウザ Claude に渡す用）

ブラウザ Claude は、手元のリポジトリを見られない。だからこのファイルを **Project にファイルとして添付する**（DevDocuments の [setup/browser-claude-brief.md](https://github.com/MCDEV-AI-KH/DevDocuments/blob/main/setup/browser-claude-brief.md) と一緒に渡す）。
Claude は、これを見て「どのファイルを、どのパスに置くか」を判断する。

- 対象: https://github.com/MCDEV-AI-KH/mod-template から「Use this template」で作った MOD
- 環境: Minecraft 26.1.2 / NeoForge 26.1.2.130 / Java 25 / Gradle 9.2.1 / ModDevGradle 2.0.149
- パスは、26.1.2 の本体 jar と NeoForge のソースで確かめたもの（2026-12-03）

---

## 1. 全体の階層（テンプレートそのまま）

```
<リポジトリ名>/
├─ build.gradle                 … ビルドの設定（ModDevGradle・Java 25・起動設定）。基本は触らない
├─ settings.gradle              … プラグインの取得先。触らない
├─ gradle.properties            … バージョンと MOD の情報。新しい MOD で最初に書き換える
├─ gradlew / gradlew.bat        … Gradle Wrapper。ビルド・起動はこれを使う
├─ gradle/wrapper/              … Wrapper の本体。触らない
├─ README.md                    … MOD の説明（MOD に合わせて書き換える）
├─ CLAUDE.md                    … Claude Code 用のルール（ブラウザ Claude も内容は同じルールに従う）
├─ docs/                       … このリポジトリの資料（この構成の説明など）。要件定義などもここに置く
├─ TEMPLATE_LICENSE.txt         … 元の MDK のライセンス
├─ .gitignore / .gitattributes  … Git の設定。触らない
├─ .githooks/pre-commit         … main への直接コミットを止める。clone 後に一度 `git config core.hooksPath .githooks`
├─ .claude/                     … Claude Code 用の設定。ブラウザ Claude では使わない。消さない
├─ .github/
│  ├─ workflows/build.yml          … push・PR のたびに `./gradlew build` を GitHub 上で実行する
│  ├─ workflows/close-external-prs.yml … メンバー以外の PR を自動で閉じる
│  ├─ pull_request_template.md     … PR 本文のひな形
│  └─ ISSUE_TEMPLATE/              … Issue のひな形
└─ src/main/
   ├─ java/com/example/examplemod/   … Java のコード（サンプル。下の「2.」で名前を変える）
   │  ├─ ExampleMod.java       … MOD 本体（@Mod のクラス）。登録はここから始まる
   │  ├─ ExampleModClient.java … クライアント（画面側）だけで動く処理
   │  └─ Config.java           … 設定ファイルのサンプル
   ├─ resources/assets/examplemod/   … 見た目のファイル（言語・モデル・テクスチャ）
   │  └─ lang/en_us.json       … 英語の表示名
   └─ templates/META-INF/neoforge.mods.toml … MOD の情報。`${mod_id}` などはビルド時に gradle.properties の値が入る
```

ビルドすると増えるフォルダ（Git には入れない）: `build/`（成果物は `build/libs/`）, `run/`（`runClient` のゲームのデータ）, `.gradle/`

---

## 2. 新しい MOD にするとき、変える場所

`mod_id` は小文字・数字・`_` だけ。次の **5か所を同じ値にそろえる**。1つでもずれると、起動しないかテクスチャが出ない。

1. `gradle.properties` の `mod_id` / `mod_name` / `mod_group_id`
2. Java のフォルダ: `src/main/java/com/example/examplemod/` → `mod_group_id` に合わせたフォルダ
3. Java の `package` 行と、`@Mod` のクラスの `MODID` 定数
4. `src/main/resources/assets/examplemod/` → `assets/<mod_id>/`
5. 言語ファイルのキー（`item.examplemod.〜` → `item.<mod_id>.〜`）

例（寿司MOD）:

| 場所 | 値 |
|---|---|
| `mod_id` | `sushimod` |
| `mod_name` | `Sushi MOD` |
| `mod_group_id` | `com.mcdevai.sushimod` |
| Java のフォルダ | `src/main/java/com/mcdevai/sushimod/` |
| `@Mod` のクラス | `SushiMod.java`（`MODID = "sushimod"`） |
| assets | `src/main/resources/assets/sushimod/` |

テンプレートのサンプル（`example_block`・`example_item`・`example_tab`・`Config.java` の中身）は、MOD に要らなければ消してよい。消すときは、登録のコードと言語ファイルのキーも一緒に消す。

---

## 3. 中身を足すときのファイルの置き場所

`<mod_id>` は自分の MOD の ID、`<名前>` はアイテムなどの ID（例: `maguro_sushi`）。

### Java（登録）
- アイテム・ブロックは `DeferredRegister` で登録する（`ExampleMod.java` のサンプルと同じ書き方）。
- 登録した名前（例: `"maguro_sushi"`）が、そのまま下のファイル名になる。

### 見た目: `src/main/resources/assets/<mod_id>/`

```
assets/<mod_id>/
├─ lang/en_us.json               … 英語名  例: "item.sushimod.maguro_sushi": "Tuna Sushi"
├─ lang/ja_jp.json               … 日本語名 例: "item.sushimod.maguro_sushi": "まぐろ寿司"
├─ items/<名前>.json              … アイテムの見た目の定義（26.1 では必須。無いと見た目が出ない）
├─ models/item/<名前>.json        … アイテムのモデル
└─ textures/item/<名前>.png       … テクスチャ（16×16）
```

`items/<名前>.json`（バニラの `items/salmon.json` と同じ形）:
```json
{
  "model": {
    "type": "minecraft:model",
    "model": "sushimod:item/maguro_sushi"
  }
}
```

`models/item/<名前>.json`（平らなアイテム）:
```json
{
  "parent": "minecraft:item/generated",
  "textures": {
    "layer0": "sushimod:item/maguro_sushi"
  }
}
```

### データ: `src/main/resources/data/<mod_id>/`

```
data/<mod_id>/
├─ recipe/<名前>.json            … レシピ（フォルダ名は単数形の recipe）
├─ tags/item/<タグ名>.json        … アイテムのタグ（フォルダ名は単数形の item）
└─ loot_modifiers/<名前>.json     … 釣りなどのドロップに追加する（NeoForge の仕組み）
```

レシピの例（形を問わないクラフト。小麦＋生鮭）:
```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    "minecraft:wheat",
    "minecraft:salmon"
  ],
  "result": {
    "id": "sushimod:maguro_sushi"
  }
}
```

- 1.21 より前の情報では `recipes/`・`tags/items/` と複数形になっている。**26.1.2 では単数形**。
- 釣りのドロップは、バニラでは `minecraft:gameplay/fishing` の中の `fish` / `junk` / `treasure` に分かれている。`loot_modifiers` の JSON の中身は、26.1.2 の NeoForge で書き方を確かめてから書く（推測で書かない）。

---

## 4. 寿司MOD を作ったあとの姿（例）

```
src/main/
├─ java/com/mcdevai/sushimod/
│  ├─ SushiMod.java            … @Mod。アイテムの登録・クリエイティブタブへの追加
│  └─ SushiModClient.java      … 要らなければ消してよい
├─ resources/
│  ├─ assets/sushimod/
│  │  ├─ lang/en_us.json
│  │  ├─ lang/ja_jp.json
│  │  ├─ items/maguro_sushi.json
│  │  ├─ models/item/maguro_sushi.json
│  │  └─ textures/item/maguro_sushi.png
│  └─ data/sushimod/
│     ├─ recipe/maguro_sushi.json
│     └─ loot_modifiers/maguro_sushi_from_fishing.json
└─ templates/META-INF/neoforge.mods.toml   … description を MOD の説明に変える
```

---

## 5. ブラウザ Claude へのお願い（この構成で作業するとき）

- ファイルを出すときは、**リポジトリの一番上からのパス** を先頭に書いて、全文を出す（例: `src/main/resources/assets/sushimod/lang/ja_jp.json`）。
- `build.gradle`・`settings.gradle`・`gradle/wrapper/`・`.github/`・`.githooks/`・`.claude/` は、頼まれない限り変えない。
- バージョン（`gradle.properties` の `minecraft_version` / `neo_version`）は変えない。変えたいときは先に聞く。
- 26.1.2 で確かめていない API（クラス名・メソッド名）は推測で書かず、「未確認」と書く。

## 参考（人向け）

- テンプレートの中身が変わったら、この資料も直す。
- 26.1.2 の実例: [KH_vehicle](https://github.com/MCDEV-AI-KH/KH_vehicle)（`items/`・`models/item/`・`lang/` が上と同じ形で入っている）
