# Security and validation report

**Review date:** 16 December 2026

## Recovery scope

Nine selected projects, 16 original Java source files, and eight original Maven POMs. Build outputs, unrelated coursework, assignment reports, IDE-private configuration, and original Git history were excluded. The original ID validator source was retained; its NetBeans/Ant metadata was omitted in favor of direct compilation instructions. No application logic was modified. Source/POM byte-for-byte equality and ZIP integrity were verified.

## Security review

Manual code inspection and pattern checks found no hardcoded email addresses, phone or identity number candidates, student numbers, private-key markers, common token patterns, credential assignments, database connection strings or absolute Windows user-directory paths in the published original source/POM files. The included programs do not connect to external services or databases. The eight POMs have no declared third-party application dependencies. This is a targeted review, not a guarantee of security or a dependency/build-tool vulnerability scan.

The ID validator and email parser accept potentially personal information. Use synthetic demonstration data only; do not publish real user inputs or terminal logs. Banking uses a fictional balance and is not a real banking application. All programs are academic prototypes with incomplete validation. The source archive includes other coursework with hardcoded database configuration and machine-specific paths; that material was excluded and should not be uploaded wholesale.

## Build and smoke tests

Compiler: OpenJDK 21.0.13.1. Each project was compiled separately using the compiler module with `-encoding UTF-8 -source 21 -target 21 -Xlint:all`. All nine compilations passed, with no reported lint warnings. Java 25/Maven were unavailable, so the preserved original Maven builds were not executed.

| Project | Results |
| --- | --- |
| Payroll and shift modelling | PASS — Main time calculation started; model test with 7.5 hours at 50 returned 375. |
| Gym membership models | PASS — Entry point ran; inherited gym getter and sports-court getter/setter passed in a temporary model harness. |
| Banking simulator | PASS — Balance, deposit, withdrawal, insufficient funds and exit passed. |
| ID format validator | PASS — Thirteen zero digits accepted; short and alphabetic input rejected. |
| Email parser | PASS — Example address parsed; missing @ rejected. |
| Shopping cart calculator | PASS — Three items at 25 produced R75.0. |
| Dice roller | PASS — Three rolls within 1–6, sum matched total; zero rolls rejected. |
| Simple calculator | PASS — All four operations passed for 8 and 4. |
| Number guessing game | PASS — Sequential guesses from 1 to 100 reached the correct answer and clean exit. |

Tests used synthetic inputs and temporary harnesses; they are targeted checks, not a comprehensive automated suite. No test outputs or compiled classes are included. See the individual project READMEs for limitations.

## Selection notes

The unselected database connectivity exercise contains hardcoded database configuration. File I/O examples contain machine-specific paths or unfinished code. The vehicle inheritance and basic OOP examples have unresolved source-level issues. Other omitted projects include unfinished templates, beginner repetitions, unrelated coursework and separately published waste/hardware work. No secrets from omitted files are reproduced here.
