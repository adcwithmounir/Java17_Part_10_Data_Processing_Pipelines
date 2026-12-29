<div align="center">

# ☕ Java SE 17 — Part 10: Data Processing Pipelines

### Master Optional, streams, primitive streams & collectors and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 10 — Data Processing Pipelines** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the previous parts (`Content`, `Movie`, `Series`, `Episode`, `User`, `Subscription`, `ContentType`…), so every pipeline has a real, meaningful job: average ratings that may be missing, titles looked up safely, catalogs filtered, mapped and sorted in one stream, viewing statistics computed with primitive streams, and reports grouped and partitioned with collectors.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Part 9** — comfortable with lambdas and collections | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — Java's `Optional` and streams have their own rules and quirks |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — `Optional`, stream operations, primitive streams and collectors are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_10_1_Data_Processing_Pipelines` | **Saying no result safely with Optional** | Why not `null`, `Optional.empty`, `of`, `ofNullable`, `get`, `isPresent`, `ifPresent`, `orElse`, `orElseGet`, `orElseThrow` | ✅ |
| 2 | `Part_10_2_Data_Processing_Pipelines` | **Building your first stream pipelines** | Sources (`of`, `stream`, `generate`, `iterate`), lazy pipelines, `count`, `min`, `findFirst`, `anyMatch`, `forEach`, `reduce`, `collect`, `filter`, `distinct`, `limit`, `map`, `flatMap`, `sorted`, `peek` | ✅ |
| 3 | `Part_10_3_Data_Processing_Pipelines` | **Number crunching with primitive streams** | `IntStream`, `LongStream`, `DoubleStream`, `range`, `rangeClosed`, `mapToInt`, `mapToObj`, `boxed`, `OptionalDouble`, `sum`, `average`, `summaryStatistics` | ✅ |
| 4 | `Part_10_4_Data_Processing_Pipelines` | **Shaping stream results with collectors** | `joining`, `toMap`, `groupingBy`, `partitioningBy`, `counting`, `mapping`, `teeing`, `TreeMap`, records | ✅ |
| 5 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Working with Streams and Lambda expressions**
  - Use Java object and primitive Streams, including lambda expressions implementing functional interfaces, to supply, filter, map, consume, and sort data
  - Perform decomposition, concatenation and reduction, and grouping and partitioning on sequential and parallel streams

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- Comfort with **lambdas and collections** (covered in [Part 8](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) and [Part 9](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines.git
cd Java17_Part_10_Data_Processing_Pipelines

# 2. Open the folder of the video you are watching
cd Part_10_1_Data_Processing_Pipelines
```

Each folder is independent. You can open it directly in VS Code, or compile and run from the terminal:

```bash
# Compile all the classes of the folder
javac *.java

# Run the class that has the main method (no .class extension!)
java RatingsDesk
```

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) |

---

## 🧭 Course roadmap

This repository is **Part 10** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | 🚧 |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
