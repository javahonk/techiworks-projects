# shotkit: real windows (VS Code, Chrome, any program) on a virtual screen of the GitHub computer, and pictures of them.
# In go.sh:  . ./kit.sh; kit_start; kit_code; kit_web; then ide/web/win lines (see README.md). Pictures land in out/.
K=/tmp/kit; D=/tmp/demo; O=$PWD/out; JOB=$PWD; mkdir -p $K $D $O; export DISPLAY=:99 S=${S:-2}
say(){ echo "[$(date +%M:%S)] $*"; }
kit_start(){ sudo apt-get update -qq >/dev/null 2>&1; sudo apt-get install -y -qq xvfb xdotool imagemagick openbox x11-utils fonts-dejavu fonts-liberation ${APT:-} >/dev/null 2>&1
  Xvfb :99 -screen 0 2600x2200x24 >/dev/null 2>&1 & sleep 2; mkdir -p ~/.config/openbox; openbox >/dev/null 2>&1 & sleep 1; say "screen ready"; }
# --- VS Code -----------------------------------------------------------------------------------------------
kit_code(){ curl -sSL -o $K/code.deb https://update.code.visualstudio.com/latest/linux-deb-x64/stable; echo "code code/add-microsoft-repo boolean false" | sudo debconf-set-selections; sudo apt-get install -y -qq $K/code.deb >/dev/null 2>&1
  CODE="code --no-sandbox --disable-gpu --user-data-dir $K/vs --extensions-dir $K/ext"; for e in "$@"; do $CODE --install-extension $e 2>&1 | tail -1; done
  cp /usr/bin/script $K/bash   # keeps a copy of all that the terminals show in $K/term.log
  cat > $K/bashrc <<'RC'
PS1='\n\W$ '; PROMPT_COMMAND='echo x >> /tmp/kit/prompts'; HISTFILE=
RC
  mkdir -p $K/vs/User; cat > $K/vs/User/keybindings.json <<'JSON'
[ {"key":"ctrl+alt+t","command":"workbench.action.terminal.focus"}, {"key":"ctrl+alt+m","command":"workbench.action.toggleMaximizedPanel"}, {"key":"ctrl+alt+n","command":"notifications.clearAll"},
  {"key":"ctrl+alt+h","command":"workbench.action.toggleSidebarVisibility"}, {"key":"ctrl+alt+u","command":"workbench.action.increaseViewHeight"}, {"key":"ctrl+alt+d","command":"workbench.action.decreaseViewHeight"},
  {"key":"ctrl+alt+r","command":"workbench.action.increaseViewWidth"}, {"key":"ctrl+alt+l","command":"workbench.action.decreaseViewWidth"}, {"key":"ctrl+alt+p","command":"workbench.actions.view.problems"}, {"key":"ctrl+alt+e","command":"workbench.view.explorer"},
  {"key":"ctrl+alt+k","command":"workbench.action.terminal.scrollToTop"}, {"key":"ctrl+alt+j","command":"workbench.action.terminal.scrollUp"}, {"key":"ctrl+alt+c","command":"workbench.action.closePanel"}, {"key":"ctrl+alt+b","command":"workbench.action.alignPanelJustify"}, {"key":"ctrl+alt+g","command":"workbench.action.alignPanelCenter"}, {"key":"ctrl+alt+w","command":"workbench.action.terminal.new"}, {"key":"ctrl+alt+q","command":"workbench.action.terminal.focusPrevious"}, {"key":"ctrl+alt+i","command":"editor.action.showHover"}, {"key":"ctrl+alt+1","command":"workbench.action.focusFirstEditorGroup"}, {"key":"ctrl+alt+x","command":"editor.action.marker.next"} ]
JSON
  say "VS Code $(code --version --no-sandbox --user-data-dir $K/vs | head -1)"; }
code_settings(){ # code_settings '"extra.setting": value,'
  cat > $K/vs/User/settings.json <<JSON
{ $1 "workbench.startupEditor":"none","security.workspace.trust.enabled":false,"telemetry.telemetryLevel":"off","update.mode":"none","update.showReleaseNotes":false,"extensions.ignoreRecommendations":true,"extensions.autoCheckUpdates":false,"chat.disableAIFeatures":true,"chat.commandCenter.enabled":false,
 "workbench.secondarySideBar.defaultVisibility":"hidden","workbench.colorTheme":"Default Light Modern","window.autoDetectColorScheme":false,"window.titleBarStyle":"custom","window.menuBarVisibility":"compact","window.commandCenter":false,"workbench.layoutControl.enabled":false,"workbench.statusBar.visible":false,
 "workbench.activityBar.location":"hidden","breadcrumbs.enabled":false,"editor.minimap.enabled":false,"editor.lineNumbersMinChars":2,"editor.glyphMargin":${GLYPH:-false},"editor.folding":false,"editor.fontSize":15,"terminal.integrated.fontSize":14,"terminal.integrated.lineHeight":1.15,"editor.scrollBeyondLastLine":false,"editor.occurrencesHighlight":"off","editor.stickyScroll.enabled":false,
 "terminal.integrated.stickyScroll.enabled":false,"explorer.compactFolders":false,"explorer.openEditors.visible":0,"outline.showFiles":false,"git.enabled":false,"files.exclude":{"**/typescript":true,"**/__pycache__":true},"terminal.integrated.initialHint":false,"terminal.integrated.shellIntegration.enabled":false,"terminal.integrated.scrollback":5000,"python.useEnvironmentsExtension":false,"python.terminal.activateEnvironment":false,"files.autoSave":"off",
 "terminal.integrated.tabs.enabled":false,"terminal.integrated.commandsToSkipShell":["workbench.action.terminal.focus","workbench.action.toggleMaximizedPanel","notifications.clearAll","workbench.action.toggleSidebarVisibility","workbench.action.increaseViewHeight","workbench.action.decreaseViewHeight","workbench.action.increaseViewWidth","workbench.action.decreaseViewWidth","workbench.actions.view.problems","workbench.view.explorer","workbench.action.terminal.scrollToTop","workbench.action.terminal.scrollUp","workbench.action.closePanel","workbench.action.alignPanelJustify","workbench.action.alignPanelCenter","workbench.action.terminal.new","workbench.action.terminal.focusPrevious","editor.action.showHover","workbench.action.focusFirstEditorGroup","editor.action.marker.next"],"terminal.integrated.tabs.title":"\${cwdFolder}","terminal.integrated.confirmOnExit":"never","terminal.integrated.confirmOnKill":"never","terminal.integrated.defaultProfile.linux":"demo","terminal.integrated.profiles.linux":{"demo":{"path":"$K/bash","args":["-qfa","-c","bash --noprofile --rcfile $K/bashrc","$K/term.log"]}} }
JSON
}
key(){ xdotool key --clearmodifiers "$1"; sleep ${2:-0.7}; }
typ(){ xdotool type --clearmodifiers --delay 25 "$1"; sleep 0.3; }
snap(){ [ -n "$IDE" ] && key ctrl+alt+n 0.2; xdotool mousemove 2590 2190; sleep 0.4; import -window ${W:-root} $O/$1.png && echo "picture $1 $(identify -format %wx%h $O/$1.png)"; }
prompts(){ wc -l < $K/prompts 2>/dev/null || echo 0; }
size(){ xdotool windowactivate --sync $W; xdotool windowmove $W 0 0; xdotool windowsize $W $(($1*S)) $(($2*S)); sleep 1.2; }
# ide_open <folder> <width> <height> <file[:line]>...   last file is in front. TREE=1 shows the file tree, SET='"a":b,' more settings, UP=n makes the terminal n steps higher
ide_open(){ IDE=1; local p=$1 w=$2 h=$3; shift 3; code_settings "${SET:-}"; rm -rf $K/vs/User/workspaceStorage $K/vs/User/globalStorage; $CODE --force-device-scale-factor=$S --new-window $p > $K/code.log 2>&1 & 
  W=; for i in $(seq 40); do sleep 0.7; W=$(xdotool search --onlyvisible --class code 2>/dev/null | tail -1); [ -n "$W" ] && break; done; sleep ${BOOT:-5}; size $w $h; key ctrl+alt+n 0.3
  for f in "$@"; do $CODE -r -g $p/$f >/dev/null 2>&1; sleep 1.8; done; if [ -n "$TREE" ]; then key ctrl+alt+b; key ctrl+alt+e 0.5; for i in $(seq ${NARROW:-2}); do key ctrl+alt+l 0.2; done; else key ctrl+alt+h; fi; }
# ide_run '<command>' [seconds or a test command that must succeed]
ide_term(){ key ctrl+alt+t 2.5; for i in $(seq ${UP:-0}); do key ctrl+alt+d 0.2; done; }
ide_run(){ local n=$(prompts) t=${2:-60}; typ "$1"; key Return 0.5; if [[ $t =~ ^[0-9]+$ ]]; then for i in $(seq $((t*2))); do [ $(prompts) -gt $n ] && break; sleep 0.5; done; [ $(prompts) -gt $n ] || say "no end after $t s: $1"; else for i in $(seq 90); do eval "$t" >/dev/null 2>&1 && break; sleep 1; done; fi; sleep 1.2; }
ide_close(){ IDE=; xdotool windowclose $W 2>/dev/null; pkill -f "user-data-dir $K/vs" 2>/dev/null; pkill -f $K/vs 2>/dev/null; sleep 1.5; rm -f $K/prompts; W=; }
ide_max(){ key ctrl+alt+g 1; key ctrl+alt+m 1; key ctrl+alt+n 0.3; }       # terminal over the whole window, and back
ide_new(){ key ctrl+alt+w 2.5; }     # one more terminal; ctrl+alt+q goes back to the one before
up(){ for i in $(seq $1); do key ctrl+alt+j 0.08; done; sleep 0.5; }   # terminal n lines up
# what the terminals showed is in $K/term.log: term_save <name> puts it as text into out/ and starts a new one
term_save(){ sed 's/\x1b\[[0-9;?]*[a-zA-Z]//g; s/\x1b\][^\x07]*\x07//g; s/\x1b[=>()][B0]*//g; s/\r//g' $K/term.log > $O/$1.txt; : > $K/term.log; }
# ide <picture> <folder> <file[:line]> '<command>' <width> <height> [wait]   all in one
ide(){ ide_open $2 $5 $6 $3; if [ -n "$4" ]; then ide_term; ide_run "$4" "${7:-60}"; fi; key ctrl+alt+n 0.3; snap $1; ide_close; }
# --- Chrome -------------------------------------------------------------------------------------------------
kit_web(){ cp $JOB/cdp.js $K/cdp.js; say "$(google-chrome --version)"; }
# web <picture> <address> <none|console|network|elements> <width> <height> ['JavaScript run in the page: clicks, typing'] ; DEV=px height of the tools, WEBWAIT=s, STAY=1 keeps the window
web(){ IDE=; local n=$1 u=$2 p=$3 w=$4 h=$5 js=$6 a=""; rm -rf $K/chrome; mkdir -p $K/chrome/Default; [ "$p" = none ] || a="--auto-open-devtools-for-tabs"
  echo '{"browser":{"has_seen_welcome_page":true,"custom_chrome_frame":true},"devtools":{"synced_preferences_sync_disabled":{},"preferences":{"currentDockState":"\"bottom\"","panel-selectedTab":"\"'$p'\"","panel-selected-tab":"\"'$p'\"","inspector-view.split-view-state":"{\"horizontal\":{\"size\":'$((${DEV:-260}))'}}","InspectorView.splitViewState":"{\"horizontal\":{\"size\":'${DEV:-260}'}}","ui-theme":"\"default\"","uiTheme":"\"default\"","consoleShowSettingsToolbar":"false","network-log.preserve-log":"true","network_log.preserve-log":"true","disable-self-xss-warning":"true","releaseNoteVersionSeen":"999","release-note-version-seen":"999","language":"\"en-US\"","cache-disabled":"false","network-hide-image-overview":"true","networkLogShowOverview":"false","network-log-show-overview":"false"}}}' > $K/chrome/Default/Preferences
  google-chrome --user-data-dir=$K/chrome --no-first-run --no-default-browser-check --test-type --password-store=basic --disable-features=Translate,ChromeWhatsNewUI --disable-search-engine-choice-screen --allow-browser-signin=false --force-device-scale-factor=$S --window-position=0,0 --window-size=$w,$h --remote-debugging-port=9333 $a ${CHROME:-} "${FIRST:-$u}" > $K/chrome.log 2>&1 &
  W=; for i in $(seq 30); do sleep 0.7; W=$(xdotool search --onlyvisible --class google-chrome 2>/dev/null | tail -1); [ -n "$W" ] && break; done; sleep 3; size $w $h
  [ "$p" = none ] || { sleep 2; node $K/cdp.js reload; }; sleep ${WEBWAIT:-2}; [ -n "$js" ] && { node $K/cdp.js js "$js"; sleep ${WEBWAIT:-2}; }; [ -n "$TOOLJS" ] && { node $K/cdp.js tool "$TOOLJS"; sleep 1.5; }
  [ -n "$FULLURL" ] && { key ctrl+l 0.8; key End 0.8; }; snap $n; [ -n "$STAY" ] || web_close; }
web_close(){ pkill -f "user-data-dir=$K/chrome" 2>/dev/null; sleep 1; W=; }
# --- any other window: win <picture> '<part of the window title>' <width> <height>  (the program was started by you, in the background)
win(){ W=; for i in $(seq 60); do W=$(xdotool search --onlyvisible --name "$2" 2>/dev/null | tail -1); [ -n "$W" ] && break; sleep 0.5; done; [ -n "$W" ] || { say "no window $2"; return 1; }; sleep 2; [ -n "$3" ] && size $3 $4; snap $1; }
# --- small helpers
crop(){ mogrify -crop $2 +repage $O/$1.png; }        # crop <picture> <WxH+X+Y>, only cutting, nothing else
waitfor(){ for i in $(seq ${2:-60}); do curl -sk -o /dev/null $1 && return 0; sleep 1; done; say "no answer: $1"; return 1; }
# pom <folder> <name> <starter>...
pom(){ mkdir -p $1/src/main/java/com/example/$2 $1/src/main/resources; { echo '<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>4.2.1</version>
    <relativePath/>
  </parent>
  <groupId>com.example</groupId>
  <artifactId>'$2'</artifactId>
  <version>1.0</version>
  <properties>
    <java.version>25</java.version>
  </properties>
  <dependencies>'; for s in "${@:3}"; do case $s in *:*) g=${s%%:*}; a=${s#*:};; *) g=org.springframework.boot; a=spring-boot-starter-$s;; esac; echo "    <dependency>
      <groupId>$g</groupId>
      <artifactId>$a</artifactId>
    </dependency>"; done; echo '  </dependencies>
  <build>
    <plugins>
      <plugin>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-maven-plugin</artifactId>
      </plugin>
    </plugins>
  </build>
</project>'; } > $1/pom.xml; C=${2^}; [ "$NOAPP" ] || printf 'package com.example.%s;\n\nimport org.springframework.boot.SpringApplication;\nimport org.springframework.boot.autoconfigure.SpringBootApplication;\n\n@SpringBootApplication\npublic class %sApplication {\n    public static void main(String[] args) {\n        SpringApplication.run(%sApplication.class, args);\n    }\n}\n' $2 $C $C > $1/src/main/java/com/example/$2/${C}Application.java; }
