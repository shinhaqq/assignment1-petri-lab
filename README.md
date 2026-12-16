# Petri Lab: Grow Your First Colony

## 1. What the Program Does
Petri Lab simulates a small microbial colony inside a Petri dish over discrete time ticks. Each `Microbe` tracks its own name, species, energy, size, generation, and alive status while enforcing strict validation rules. During a tick, living microbes burn energy through metabolism and can divide into a new generation when their energy reaches 80 or higher. `PetriDish` manages a fixed-size array of microbes, tracks colony statistics, removes dead microbes, and prints tick reports.


## 2. How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
