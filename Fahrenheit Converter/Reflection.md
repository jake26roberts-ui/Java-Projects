# Reflection:
https://github.com/user-attachments/assets/2e6f6e17-45c9-41c3-af88-d414ed0dabbd

## What I Learned:
This was one of my first experiences with using Java, so I learned a lot. I later edited it for user input once I learned how a Scanner works. 
The rest of what I learned is as follows:
* How to use System.out.println.
* How to format a simple table
* How to do a simple for loop.

## Challenges:
* Using a for loop was difficult, as it is different from the coding language I studied before java (Python) and has much more that goes into it.
* Using the ```printf()``` statement for the first time was also a struggle, since I hadn't learned it fully yet.

## What I changed later:
* Added a User input
* Re-Formatted the table and condensed the number of decimal places the calculation printed.
* Used a Printf statement to format the values, using %10d to allow for integer multiplication.
* Made the code run up to 100 + the starting value to allow for any value.
* Added `input.close();` at the end of `main()` to properly close the `Scanner`.

## Code Demonstrations

### 1. Scalable Conversion Loop

**Method:** `main(String[] args)`

The `for` loop starts at the user's input value and steps by 10 degrees up to `start + 100`, computing Celsius and formatting each row with `printf`.

![Fahrenheit Conversion Loop](images/fc_conversion_loop.png)

### 2. Sample Output

**Method:** `main(String[] args)`

Sample run starting at `0` degrees Fahrenheit and printing the table through `100` degrees.

![Fahrenheit Converter Output](images/fc_output.png)

## What I would change in the future:
* Run the code both ways to display up to 100 degrees in both directions from the initial input, bolding the user's value.
* Include a section for incorrect inputs to allow the code to continue to function normally instead of without errors.
* Allow for multiple inputs to run continuously until an option to terminate is selected.
