# CLAUDE.md

このリポジトリでClaude Codeが作業するときのルール。

## 開発環境（指定バージョン）

| 項目 | バージョン |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.130 |
| Java | 25（`build.gradle` の toolchain で指定） |
| Gradle | Wrapper 9.2.1（`gradlew` を使う。グローバルの gradle は使わない） |
| ModDevGradle | 2.0.149 |

- バージョンを上げるときは、MOD本体の変更と混ぜずに単独のPRにする。`gradle.properties` には完全なバージョンを書く（範囲指定しない）。
- 26.1 から Minecraft は難読化されていない。Mojang の本来のクラス名・メソッド名で読める（Parchment は不要）。
- 1.21.x 向けの情報（ブログ・古いMODのコード）は API が変わっていることが多い。そのまま使わず、26.1.2 のクラスを確認してから書く。

## ビルドと起動

Gradle は `JAVA_HOME` の Java で動くので、`JAVA_HOME` が Java 25 を指していること。

```
./gradlew build        # ビルド。成果物は build/libs/<mod_id>-<version>.jar
./gradlew runClient    # 開発用クライアントを起動
./gradlew runServer    # 開発用サーバーを起動
./gradlew runData      # データ生成（src/generated/resources に出力）
```

- 新しいMODを作ったら、まず `gradle.properties` の `mod_id` / `mod_name` / `mod_group_id` と、`src/main/java/com/example/examplemod/` のパッケージ名・`@Mod` の値をそのMOD用に変える。
- PRを出す前に `./gradlew build` が通ることを確認する（Actions の Build でも同じことをする）。

## 絶対ルール（例外なし）

このリポジトリ（MOD本体を含む）で作業するときは、必ず次の3手順を守る。

1. **ブランチを切る**。`main` に直接コミット・push しない。
2. **細かくコミットする**。1コミット1目的。
3. **PR を作る**。マージの扱いは DevDocuments の `rules/claude-workflow.md` の条件に従う。

詳しくは DevDocuments の `rules/branch-commit-pr.md`（https://github.com/MCDEV-AI-KH/DevDocuments、非公開）。

## 作業の始め方

- 開発作業は、着手前に DevDocuments（`MCDEV-AI-KH/DevDocuments`）を clone した場所で `git pull --rebase` し、`rules/claude-workflow.md` と `rules/branch-commit-pr.md` を読む。
- clone 直後に一度だけ `git config core.hooksPath .githooks` を実行する。`main` へのローカルコミットを止める pre-commit が有効になる。
- `.claude/settings.json` の hook は、`main` 上での `git commit` / `git push` / `git merge` を止める。止められたら、ブランチを切ってやり直す。

## ブランチ

- ブランチ名: `<種類>/<短い説明>`（例: `feat/custom-ore`, `fix/crash-on-load`）
  - 種類: `feat`（機能追加）/ `fix`（バグ修正）/ `refactor` / `docs` / `chore`

## コミット

- 1コミット1目的。メッセージは日本語でよい。
- 形式: `<種類>: <何をしたか>`（例: `fix: ワールド読み込み時のNPEを修正`）

## PRの書き方

`gh pr create` で作成し、本文は `.github/pull_request_template.md` の見出しに沿って書く。

- **タイトル**: コミットと同じ形式。何が変わるか一目でわかるように。
- **概要**: 何を・なぜ変えたか。2〜3行。
- **関連Issue**: `Closes #番号` を書く（マージ時にIssueが自動で閉じる）。
- **変更内容**: 箇条書き。ファイル単位ではなく「挙動」単位で書く。
- **動作確認**: 実際に何をして確認したか。確認していない項目は「未確認」と正直に書く。
  - ビルドが通ったか / ゲーム内で確認したか / 確認したバージョン
- **スクショ・動画**: 見た目が変わる場合は添付する。
- **レビューしてほしい点**: 迷ったところ、自信がないところ。
- 1つのPRに無関係な変更を混ぜない。大きくなりそうなら分割する。

## マージ

- **Claude Code はマージしない。マージは人（エンジニアなら誰でもよい）が行う**（Claude Code が作った PR でも同じ）。PR の URL を伝えて、マージを依頼する。`gh pr merge` は実行しない。
- マージ方法は **merge commit**（Create a merge commit）。squash・rebase は使わない。ブランチの細かいコミットと分岐を main の履歴に残すため。
- マージを依頼してよい条件: main との競合がない / CI（Actions の Build）が成功 / Draft ではない / PR の「動作確認」が埋まっている（未確認は「未確認」と書く）。

## Issueの書き方

`gh issue create` で作成し、`.github/ISSUE_TEMPLATE/` のテンプレートに沿って書く。

- **バグ**: 何が起きたか / 期待した動作 / 再現手順（番号付き）/ 環境（MC・ローダー・MODのバージョン）/ ログ（`latest.log` や crash-report の該当部分をコードブロックで）
- **機能要望**: 何をしたいか / なぜ必要か / 実装案（あれば）
- タイトルは「〇〇すると△△になる」のように、状況がわかる具体的な文にする。
- 作業中に見つけた別の問題は、今のPRで直さずIssueにして残す。

## Discord

- 作業報告はPRに書けばよい（GitHub通知が自動でDiscordの #github通知 に流れる）。別途報告は不要。
