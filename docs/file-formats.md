# File formats

One record per line, fields separated by `|`, first field is the id. Always build a line with
`FileHandler.join(...)` and read it with `FileHandler.split(...)`, so that a `|` typed inside a question is safe.

| File | One line looks like | Which window may write it |
| --- | --- | --- |
| `data/users.txt` | `U-1\|STUDENT\|Ayesha\|ayesha@example.com\|salt:hash` | any window, one record at a time |
| `data/courses.txt` | `C-1\|OOP\|U-9\|U-1,U-2` | admin's window, one record at a time |
| `data/questions.txt` | `Q-1\|MCQ\|C-1\|Inheritance\|EASY\|2\|Which keyword...\|extends;implements;super\|0` | teacher's window, one record at a time |
| `data/exams.txt` | `E-1\|C-1\|Midterm\|2027-01-10T10:00\|2027-01-10T12:00\|60\|U-1,U-2\|BALANCED\|EASY:2:3,HARD:5:1` | teacher's window, one record at a time |
| `data/results.txt` | `E-1-U-1\|E-1\|U-1\|false\|Good work\|Q-1:2.0,Q-7:3.5` | teacher's window only, one record at a time |
| `data/papers/<examId>/<studentId>.txt` | `Q-7\|2,0,1` (question id, option order) | teacher's window, once, whole file |
| `data/attempts/<examId>/<studentId>.txt` | `STATUS\|IN_PROGRESS\|1740`, then `ANSWER\|Q-7\|2` and `EVENT\|FOCUS_LOST\|2027-01-10T10:07:31` lines | that student's window only, whole file |

- In `exams.txt`, `EASY:2:3` means "3 easy questions worth 2 marks each". Because every student gets the same
  number of questions at each mark value, every paper has the same total.
- `Q-7|2` in an answer is the option's original number, not the position the student saw it in.
- Lists inside a field use `,` or `;`. Reject those two characters and `:` in ids. Reject `;` in option text.
- A line that cannot be read is skipped with a warning.
