#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
JSON="${JSON_JAR:-/tmp/orbita-dive-json.jar}"
if [[ ! -f "$JSON" ]];then echo "Set JSON_JAR to org.json:json:20240303";exit 1;fi
mkdir -p build/test
javac --release 8 -cp "$JSON" -d build/test tests/android/util/Base64.java src/main/java/online/xpsky/orbitadive/{Catalog,Engine,PlanAuth,CapsuleState,Reasoning,VoiceEndpoint,OverlayPosition,ContinuousListen,TranscriptCaption,ScreenCommand,ControlsCommand,WindowChoice,ScreenSafety,ActionFeedback,LaunchCommand,TargetMatch,TurnGate,SelectionCommand,OptionOrder,LauncherNavigation,LatestSpeechQueue,SemanticControl,SpeechIntent,VisionSummary,SpeechTarget}.java tests/online/xpsky/orbitadive/{Prefs,EngineTest,PlanAuthTest,CapsuleTest,LatencyUiTest,ContinuousListenTest,TranscriptCaptionTest,ScreenCommandTest,ControlsCommandTest,WindowActionTest,TargetMatchTest,TurnGateTest,SelectionCommandTest,LauncherNavigationTest,SpeechSemanticTest,VisionSummaryTest,SpeechTargetTest}.java
java -cp "$JSON:build/test" online.xpsky.orbitadive.EngineTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.PlanAuthTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.CapsuleTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.LatencyUiTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.ContinuousListenTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.TranscriptCaptionTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.ScreenCommandTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.ControlsCommandTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.WindowActionTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.TargetMatchTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.TurnGateTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.SelectionCommandTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.LauncherNavigationTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.SpeechSemanticTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.VisionSummaryTest

java -cp "$JSON:build/test" online.xpsky.orbitadive.SpeechTargetTest
