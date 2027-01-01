# python3 term.py <seconds> "answer|answer|-" command...: runs the command in a real terminal. After "Your answer: " the right front is typed by itself, a wrong one as often as WRONG says (Vermont=3,Iowa=1);
# all other questions take the next answer. "-" = only Enter, "^C" = Ctrl+C, "!text" = this text, also for a card. What was typed goes into the file typed.
import csv, os, pty, select, sys, time
CARDS = [("Texas", "Austin"), ("Ohio", "Columbus"), ("Alaska", "Juneau"), ("212 °F", "water boils"), ("Vermont", "Montpelier"), ("Maine", "Augusta"), ("Iowa", "Des Moines"), ("Kansas", "Topeka"), ("Nevada", "Carson City"), ("Hawaii", "Honolulu"), ("East, West", "Atlantic, Pacific"), ("Arkansas", "Little Rock"), ("Colorado", "Denver"), ("Utah", "Salt Lake City")]
sides = {}
for a, b in CARDS:
    sides[a] = (a, b); sides[b] = (a, a)
wrong = {p.split("=")[0]: int(p.split("=")[1]) for p in os.environ.get("WRONG", "").split(",") if "=" in p}
answers = sys.argv[2].split("|") if sys.argv[2] else []
pid, fd = pty.fork()
if pid == 0:
    os.execvp(sys.argv[3], sys.argv[3:])
text, seen, end, typed = b"", 0, time.time() + int(sys.argv[1]), []
while time.time() < end:
    if select.select([fd], [], [], 0.25)[0]:
        try:
            part = os.read(fd, 65536)
        except OSError:
            break
        if not part:
            break
        text += part
    elif len(text) > seen and (text.endswith(b": ") or text.endswith(b">>> ") or text.endswith(b"(Pdb) ")):
        seen = len(text)
        lines = text.decode().replace("\r", "").split("\n")
        if lines[-1] == "Your answer: " and not (answers and answers[0][:1] in "!^"):
            front, a = sides[lines[-2].split(": ", 1)[1]]
            if wrong.get(front, 0) > 0:
                wrong[front] -= 1
                a = "x"
        elif answers:
            a = answers.pop(0).removeprefix("!")
        else:
            continue
        typed.append(a)
        os.write(fd, b"\x03" if a == "^C" else (b"" if a == "-" else a.encode()) + b"\n")
else:
    print("TIME OVER")
    os.kill(pid, 9)
_, s = os.waitpid(pid, 0)
open("typed", "w", encoding="utf-8").write("|".join(typed))
print(text.decode().replace("\r", ""), end="")
print(f"[exit {os.waitstatus_to_exitcode(s)}]")
