# BibCreator — Citation Format Converter

A Java console application that parses BibTeX (`.bib`) citation files and converts each entry into three industry-standard reference formats: **IEEE**, **ACM**, and **Nature Journal (NJ)**. Built solo as a fourth-semester Advanced OOP academic project, focused on exception handling and robust file I/O.

## What It Does

1. Reads up to 10 `.bib` input files in a single execution (`Latex1.bib` → `Latex10.bib`)
2. Validates each file — if **any** field in an article entry is empty (e.g. `title={}`, `month={}`), the file is flagged as invalid and skipped
3. For every **valid** file, generates 3 output files containing the same citations reformatted for IEEE, ACM, and NJ standards (e.g. `Latex3.bib` → `IEEE3.json`, `ACM3.json`, `NJ3.json`)
4. If output files can't be created partway through, the program cleans up any partially-created files before exiting — no orphaned/incomplete output is ever left behind
5. After processing, prompts the user to review the contents of any generated output file directly in the console

## Key Concepts Demonstrated

- **Custom exception handling** — `FileInvalidException` (extends `Exception`) with multiple constructors: a default validation message, and a parameterized version for field-specific errors
- **File I/O** — `Scanner` for reading input, `PrintWriter` for writing output, `BufferedReader`/`FileReader` for the interactive review feature
- **Defensive cleanup** — partially-created output files are deleted if processing fails partway through, leaving the output directory in a consistent state
- **Text parsing** — custom parsing logic to extract structured fields (author, title, year, journal, volume, pages, DOI, etc.) from semi-structured BibTeX text using string splitting, without a third-party BibTeX library
- **Batch processing** — handles multiple input files and multiple output formats per file in a single run

## Tech Stack

- Java 11
- Maven (build/dependency management)

## Project Structure

```
src/main/java/BibCreator.java   → Main application logic + FileInvalidException class
sample-input/                    → Example .bib files used to test the program
sample-output/                   → Example generated output (IEEE/ACM/NJ format) for two of the sample inputs
pom.xml                          → Maven build configuration
```

## How to Run

1. Place your `.bib` input files in the project's working directory (see `sample-input/` for examples)
2. Build with Maven: `mvn compile`
3. Run `BibCreator.main()` — output files will be created in an `output/` folder
4. When prompted, enter a filename (without extension) to preview its contents in the console

## Author

Built solo by [Riyaz Badhan](https://github.com/RiyazB-1) as a fourth-semester Advanced OOP academic project.
