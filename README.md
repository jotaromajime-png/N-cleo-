# UNIVERSAL CORE AI

Android chat client intended to be the command interface for an agent that plans and executes user-authorized actions through a connected backend.

## Current scaffold
- Kotlin + Jetpack Compose chat interface
- HTTP POST client contract to an HTTPS agent backend
- Chat history (last 20 messages) sent as role/content JSON
- Displays backend reply and execution status
- Internet permission enabled; cleartext HTTP disabled

## Backend contract
Configure `CORE_API_URL` in `app/build.gradle.kts` to your deployed HTTPS endpoint. The app sends:
```json
{
  "message": "user command",
  "history": [{"role": "user", "content": "..."}, {"role": "assistant", "content": "..."}],
  "client": "android"
}
```
The endpoint should return JSON such as:
```json
{"reply":"Task summary","execution_status":"completed"}
```

## Agent requirements (design constraint)
The backend must implement intent interpretation, task planning, tool/action execution, state tracking, bounded retries, result verification, and transparent reporting. Require confirmation for destructive, financial, privacy-sensitive, or externally consequential actions. Keep API keys and tool credentials server-side; never embed secrets in the Android app.

## Build
Open in Android Studio; use JDK 17 and Android SDK 35. Configure the backend URL before expecting live agent responses.
