#Grade Calculator Lab

Calculates the average of three marks and demonstrates debugging and Git workflows.

#Defect and fix
Dividing an integer sum by `3` used integer division, which dropped the decimals. Casting the sum to `double` before dividing fixed it.

## Test results
| Marks | Result 

| 70, 80, 91 | 80.33333333333333 |
| 0, 0, 0 | 0.0 |
| 100, 100, 100 | 100.0 |

## How to run
    javac GradeCalculator.java
    java GradeCalculator

## Screenshots

### Java version
![Java version](java-version.png)

### Debugger
![Debugger](debugger.png)

### Program output
![Program output](output.png)

### Git log
![Git log](git-log.png)
