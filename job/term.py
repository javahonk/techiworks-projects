# python3 term.py <seconds> "answer|answer|-" command...: runs the command in a real terminal; each answer is typed when the output has ended with ": " or ">>> "
import os, pty, select, sys, time
answers = ["" if a == "-" else a for a in sys.argv[2].split("|")] if sys.argv[2] else []
pid, fd = pty.fork()
if pid == 0:
    os.execvp(sys.argv[3], sys.argv[3:])
text, seen, end = b"", 0, time.time() + int(sys.argv[1])
while time.time() < end:
    if select.select([fd], [], [], 0.5)[0]:
        try:
            part = os.read(fd, 65536)
        except OSError:
            break
        if not part:
            break
        text += part
    elif answers and len(text) > seen and (text.endswith(b": ") or text.endswith(b">>> ")):
        seen = len(text)
        a = answers.pop(0)
        os.write(fd, b"\x03" if a == "^C" else a.encode() + b"\n")
else:
    print("TIME OVER")
    os.kill(pid, 9)
_, s = os.waitpid(pid, 0)
print(text.decode().replace("\r", ""), end="")
print(f"[exit {os.waitstatus_to_exitcode(s)}]")
