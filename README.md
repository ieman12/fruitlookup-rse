# FruitLookup RSE
This is a simple Java command line program that retrieves fruit information from the **FruityVice API**.
The program allows the user to enter the name of a fruit and it will display key information such as:

- Name
- ID
- Family
- Sugar content
- Carbohydrates

The program can also return the **raw JSON response** from the API.
---

# Requirements
Before running the program you need:
- Java installed (JDK 8 or later)
- Internet connection (to access the FruityVice API)

---

# Step 1 – Compile the program
Open a terminal in the project folder and run:
javac FruitLookup.java
This will create the compiled file:
FruitLookup.class

---

# Step 2 – Run the program (Human-readable output)
Run the program and enter a fruit name:
java FruitLookup banana
Example output:

Name: Banana
ID: 1
Family: Musaceae
Sugar (g): 17.2
Carbohydrates (g): 22.0

---

# Step 3 – Run the program with JSON output
If you want the **machine-readable JSON output**, use the `--json` option:
java FruitLookup banana --json

Example output:
{"name":"Banana","id":1,"family":"Musaceae", ... }

---

# Error Handling
If the fruit name is incorrect or not recognised (for example `wineberry` or `bannanna`), the program will display an error message.

Example:
Error fetching fruit data. Check fruit name or service.
---

# API Used
This project uses the public **FruityVice API**:
https://www.fruityvice.com/api/fruit/{fruitName}

Example:
https://www.fruityvice.com/api/fruit/banana
---

# Example Fruits
You can try many fruits such as:

banana
apple
kiwi
mango
orange
strawberry

---

# Author
Ieman Sajid  
University of Salford – Software Engineering
