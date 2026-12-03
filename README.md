# mod-template

MCDEV-AI-KH のMOD用テンプレートリポジトリ。新しいMODは「Use this template」から作成する。

- 環境: **Minecraft 26.1.2 / NeoForge 26.1.2.130 / Java 25 / Gradle 9.2.1**（公式MDK [MDK-26.1.2-ModDevGradle](https://github.com/NeoForgeMDKs/MDK-26.1.2-ModDevGradle) がベース）
- 使い方: `JAVA_HOME` を Java 25 にして `./gradlew runClient`。新しいMODでは `gradle.properties` の `mod_id` などを変える
- 開発ルール・ビルド方法: [CLAUDE.md](CLAUDE.md)
- フォルダ構成・ファイルの置き場所: [docs/folder-structure.md](docs/folder-structure.md)（ブラウザ Claude にはこれを添付する）
- 資料（要件定義など）は `docs/` に置く
- push・PRのたびに `.github/workflows/build.yml` でビルドを確認する
- PRテンプレート: `.github/pull_request_template.md`
- Issueテンプレート: `.github/ISSUE_TEMPLATE/`
- メンバー以外のPRは `.github/workflows/close-external-prs.yml` で自動クローズ
