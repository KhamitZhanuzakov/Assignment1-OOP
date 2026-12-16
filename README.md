# Petri Lab: Grow Your First Colony

## 1. What the Program Does
This Java program simulates a simple bacterial colony inside a Petri dish. Each `Microbe` stores its own name, species, energy, size, generation, and alive status while enforcing strict validation rules. During each simulation tick, microbes burn energy through metabolism, die if their energy reaches zero, and divide into a new generation when their energy is at least 80. The `PetriDish` class manages microbes using a fixed-size array and tracks colony statistics such as alive count, strongest microbe, and average energy.

## 2. How to Compile and Run
From the repository root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
### Main Output
![Main Output](docs/screenshots/main_output.jpeg)

### PetriTests Output
![PetriTests Output](docs/screenshots/tests_output.jpeg)

## 4. Reflection Questions
- **Why is there no setter for `species`, `energy`, and `generation`?**
  A microbe's species is fixed at birth, so it is `final`. Energy and generation represent internal biological state that must only change through controlled lifecycle actions (`eat()`, `live()`, and `divide()`), preventing external code from arbitrarily setting invalid states.
- **Why does `tick()` save `before` even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
  Saving `int before = count` ensures that newly created daughter microbes added at the end of the array during step 3 are not processed again in the same `tick()` loop. Even if a daughter cannot divide immediately, iterating only up to `before` guarantees consistent simulation semantics so newborn microbes only act starting from the next tick.
- **One bug I met and how I fixed it:**
  Initially, in `eat(int food)`, writing `energy + food > 100` caused an integer overflow when testing with `Integer.MAX_VALUE`, turning the sum negative. I fixed it by rewriting the condition as `food >= 100 - energy`, which safely caps energy at 100 without overflow.

## 5. AI Use
none