#!/usr/bin/env bash
# main への git commit / push / merge を止める PreToolUse hook（CLAUDE.md の絶対ルール）。
# stdin に Claude Code のツール入力（JSON）が渡される。禁止のときは exit 2 で止める。
input=$(cat)
cmd=$(printf '%s' "$input" | sed -n 's/.*"command"[[:space:]]*:[[:space:]]*"\(.*\)".*/\1/p' | head -n 1)
case "$cmd" in
  *"git commit"*|*"git push"*|*"git merge"*) ;;
  *) exit 0 ;;
esac
dir="${CLAUDE_PROJECT_DIR:-$PWD}"
branch=$(git -C "$dir" branch --show-current 2>/dev/null)
if [ "$branch" = "main" ]; then
  echo "main への commit / push / merge は禁止です（CLAUDE.md の絶対ルール）。chore/... などのブランチを切ってから作業してください。" >&2
  exit 2
fi
exit 0
