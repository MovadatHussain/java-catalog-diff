# catalog-diff

Report added, removed and renamed catalogue entries.

Rows contain before or after, SKU and title. Duplicate SKUs within one snapshot are rejected. Use plain comma-separated fields without embedded commas or header rows.

## Run

Requires a JDK 17 or newer. From the project directory:

```sh
java Main.java example.txt
```

Expected console output:

```text
renamed A
removed B
added C
```

To regression-test on Linux or macOS, run `java Main.java example.txt > actual.txt && diff -u expected.txt actual.txt`. The example and expected output are included for Windows users as well.
