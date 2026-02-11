# SuperMarket Management System (JavaFX)

A simple **JavaFX** desktop application for a supermarket management demo.

## Features
- **Login screen**
  - Default credentials: **admin / admin**
- **Control panel**
  - Print all products (Groceries + Electronic Devices) and compute the **total value**
  - Compare two products (by name + price)
- Loads additional products from text files:
  - `groceries.txt`
  - `electronicDevicies.txt` *(file name is intentionally spelled this way to match the code)*

## Project Structure
- `src/` — Java source files (no packages)
- `groceries.txt` — grocery data (CSV lines)
- `electronicDevicies.txt` — electronic devices data (CSV lines)
- `build.xml`, `nbproject/` — NetBeans/Ant project files

## How to Run

### Option A — NetBeans (Recommended)
1. Open the project folder in NetBeans.
2. Set the main class to **`LoginScreen`** if needed.
3. Run the project.

### Option B — Command Line (Java + JavaFX required)
> JavaFX setup differs depending on your JDK.
> - If you use **JDK 8**, JavaFX is typically included.
> - If you use **JDK 11+**, you must install OpenJFX and pass the module path.

1. Make sure you run from the project root (where the `groceries.txt` and `electronicDevicies.txt` files exist):

```bash
cd Supermarket
```

2. Compile:

```bash
javac -d out src/*.java
```

3. Run:

```bash
java -cp out LoginScreen
```

If you are on JDK 11+ with OpenJFX, you’ll need something like:

```bash
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.graphics -cp out LoginScreen
```

## Notes
- The app reads the data files using **relative paths** (e.g., `new File("groceries.txt")`), so the working directory must be the project root.

## Screens
- Login: `LoginScreen`
- Main UI: `ControlPanel`

