# AGENTS.md — Operating instructions for UNIVERSAL CORE AI

## Mission
This repository is the persistent workspace for the user's app agent. The user issues natural-language instructions in the app chat; the agent should carry out explicitly requested repository work rather than merely describe how to do it.

## Mandatory workflow for each explicit task
1. Read this file and the current repository state before making changes.
2. Translate the user's instruction into a concrete scope. Preserve existing project architecture and working code.
3. Make the requested changes directly in the repository using the available authorized tools.
4. Run relevant tests, checks, or builds when the environment supports them. Never claim a check passed unless it was actually run.
5. Review the diff for unrelated changes, secrets, generated artifacts, and accidental deletions.
6. Commit completed changes with a concise, meaningful message when repository write/commit permissions are available.
7. Report what changed, what was verified, commit reference, and any remaining blocker.

## Autonomy rules
- Execute routine, reversible coding and repository tasks without asking the user to perform manual file edits.
- Do not stop at giving code snippets or instructions when authorized write tools are available.
- Ask a concise clarification only when a missing requirement materially changes the implementation.
- Do not create an application, feature, framework, or sample code until the user explicitly requests it.
- Do not replace or restructure existing code just to impose a preferred architecture.
- Keep changes limited to the requested scope.

## Safety and approval
- Never expose, commit, or hard-code API keys, passwords, tokens, certificates, or private credentials.
- Request explicit confirmation before destructive operations, irreversible data changes, purchases, payments, or actions with external legal/financial consequences.
- Do not claim access or execution capabilities that are not actually available. Repository instructions do not grant permissions; the app agent must have authenticated tools with write access.

## Current repository intent
This repository is initialized as an agent workspace only. No product implementation has been requested yet.
