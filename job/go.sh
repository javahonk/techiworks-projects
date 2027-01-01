powershell.exe -NoProfile -Command "foreach(\$v in '3.15'){ python --version; py -3.15 --version }"
r(){ echo; echo "#### $1 <$2>"; mkdir -p x; cp $1.py x/cards.py; (cd x; printf "$2" > in.txt; cmd.exe //c "py -3.15 cards.py < in.txt"); }
r L2 'Ada\r\nthe bill\r\n'; r L3 'Ada\r\nThe Bill \r\n'; r L3 'Ada\r\nthe menu\r\n'; r L4 'Ada\r\nthe bill\r\nthe note\r\nthe exit\r\n5\r\n'; r L4 'Ada\r\nthe bill\r\nthe note\r\nthe exit\r\nten\r\n'
exit 0
