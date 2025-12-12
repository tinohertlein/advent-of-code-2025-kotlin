# 🎄🎄🎄Advent of Code 2025 - Kotlin 🎄🎄🎄

![](https://github.com/tinohertlein/advent-of-code-2025/actions/workflows/tests.yml/badge.svg)
![](https://img.shields.io/badge/days%20completed-10-red)
![](https://img.shields.io/badge/stars%20⭐-22-blue)

Welcome to the Advent of Code[^aoc] Kotlin project created by [tinohertlein](https://github.com/tinohertlein).

In this repository, Tino is about to provide solutions for the puzzles using Kotlin language.

## What are Tino's rules for solving the puzzles - in order of importance?

1. Prefer readability to performance
2. Don't care about memory usage or execution duration, as long as it works within a 'reasonable time'

## What do I need to run this stuff?

- Gradle 9+ (but Gradle wrapper is included)
- Java 23+

## How to use this repo?

### Build

- `gradle build`

### Test

- `gradle test`

### Setup files for the next puzzle day

- `gradle setupNextDay`
- Template files starting with `Day00` are used as copy source for that.

### Download challenge input for the current puzzle day

- Create a file `.aocconfig` with
  your [advent-of-code session cookie](https://letmegooglethat.com/?q=advent+of+code+session+cookie).
- `gradle downloadChallengeInput`

## Anything else?

[^aoc]:
[Advent of Code][aoc] – An annual event of Christmas-oriented programming challenges started December 2015.
Every year since then, beginning on the first day of December, a programming puzzle is published every day for
twenty-five days.
You can solve the puzzle and provide an answer using the language of your choice.

[aoc]: https://adventofcode.com