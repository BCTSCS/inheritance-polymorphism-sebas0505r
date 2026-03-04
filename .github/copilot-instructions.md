# Copilot Instructions for inheritance-polymorphism-sebas0505r

This repository is a minimal Java classroom assignment.  It currently contains a single source file and no build tooling.  The purpose is to explore basic collections performance and ultimately illustrate inheritance/polymorphism.

## Big picture

- **Single class:** `maps` lives in the default package at the project root.
- **Demo code only:** it attempts to compare `HashMap` vs `TreeMap` timing but the code as‑checked in is syntactically invalid (statements outside a method).
- **No packages, no tests, no build system.** Everything is done with the JDK command‑line.

## Common workflows

1. **Compile the program:**
   ```sh
   javac maps.java
   ```
2. **Run it:**
   ```sh
   java maps
   ```
3. **Edit & refactor:**
   - Move map initialisation and timing code into a `public static void main(String[] args)`.
   - Consider renaming the class to `Maps` to follow Java naming conventions.
   - Add helper methods if you expand beyond a one‑off demo.

> ⚠️ The existing file uses lowercase class name and has stray statements; fix these before compiling.

## Project‑specific conventions

- Default package only.  Don’t introduce a `package` declaration unless you also move files accordingly.
- No external libraries – use only the Java standard library (`java.util.*` etc.).
- Use simple hard‑coded examples; the current map keys/values are strings and integers.

## Patterns & guidance for agents

- When asked to modify or extend the code, focus on correctness first: proper class structure, method signatures, and variable names.
- If adding additional classes, place them in the root and keep names capitalised.
- There are no tests or CI scripts; manual inspection and `println` statements are acceptable for verification.

## Integration points

- There are none.  This is a standalone demo.

## Additional notes

- The assignment context (look at the README) suggests this repository will later include inheritance/polymorphism examples.  Agents should be prepared to create new classes illustrating those concepts when prompted.

---

If anything in these instructions is unclear or incomplete, please let me know so I can iterate and improve the guidance.