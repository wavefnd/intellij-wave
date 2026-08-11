# Changelog

## 0.2.1 - 2026-08-11

- Updated bundled language-server builds to `wave-agape` v0.2.0.
- Added import syntax regression coverage; local import links, diagnostics, and
  navigation are supplied by the shared server.
- Reused already extracted bundled servers so multiple projects do not try to
  overwrite a running executable on Windows.
- Fixed the repository URL used by plugin metadata.
- Added `std::` and external-package import completion, Ctrl+click navigation,
  and recursive imported-symbol discovery through wave-agape.

## 0.2.0 - 2026-08-06

- Added `wave-agape` Language Server Protocol integration.
- Added diagnostics, completion, hover, navigation, references, document and
  workspace symbols, highlights, and signature help through the IntelliJ LSP
  platform.
- Added bundled Linux, Windows, and macOS language servers with PATH and
  `WAVE_AGAPE_PATH` fallback support.
- Added tag-driven JetBrains Marketplace packaging and publishing automation.

## 0.1.0 - 2026-03-31

- Reduced plugin scope to:
  - syntax highlighting
  - new project generation (Basic template)
- Removed navigation, run configuration, CLI tool window, and toolchain management code.
- Removed template-specific project scaffolding and documentation.
- Prepared repository structure for MPL-2.0 licensing.
