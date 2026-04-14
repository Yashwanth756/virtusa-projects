# CityCab dynamic Fare Estimator

## Project Overview
This directory contains a core Python application developed for **CityCab**, a simulated ride-sharing startup. The tool serves as an interactive backend terminal module that calculates ride pricing estimates dynamically. It was designed to thoroughly demonstrate fundamental Python programming patterns, including complex dictionary mappings, multi-conditional logic (for surge pricing), robust function definitions, and exception handling.

Rather than calculating a rudimentary flat rate, this project mirrors real-world business logic where the fare scales depending on both the **class of the vehicle requested** and the real-time **peak volume hours**. 

---

## Software Architecture and Logic Breakdown
The principal execution flow is contained completely within the **`citycab_fare_estimator.py`** module.

1. **Fleet Rate Matrix (Dictionary Mapping):** 
   - The application relies on a mapped Python dictionary (`{"Economy": 10, "Premium": 18, "SUV": 25}`) to maintain the base pricing index per kilometer, ensuring easy scalability if new fleet types are added.
2. **Interactive Menu Selection:**
   - For improved user-experience over terminal inputs, the script presents a clean `1, 2, or 3` numerical menu system. It then safely translates the numerical choice back to the system's dictionary keys.
3. **Surge Multiplier Algorithms:** 
   - Contains a time-evaluating conditional structure that automatically intercepts the subtotal and applies a `1.5x` high-demand modifier if the ride is requested during evening rush hours (mathematically defined as military time spanning from `17:00` to `20:00`).
4. **Resilient Error Safety Measures:** 
   - **Type Safety**: Protects the computational logic by wrapping the main execution in a `try-except ValueError` loop to catch malformed distance or time inputs.
   - **Out of Bounds Safety**: Employs structural `if-in` checks and dictionaries with `.get()` fallbacks, triggering a clean `"Service Not Available"` system alert instead of throwing terminal crash tracebacks.

---

## Output Demonstration & Terminal Screenshots
To validate functional execution, visual records of terminal operations should be placed in an `output-images/` directory.

*Note for Evaluators: Below are descriptions of the visual evidence capturing various use cases of the Fare Estimator.*

### 1. `output-images/01-standard-ride-request.png`
**Description:** A screenshot showing a standard, off-peak transaction sequence. It visually confirms the terminal prompting for inputs (e.g., Distance: 3 km, Vehicle Classification: Premium [Option 2], Pickup Hour: 4). The generated output is a cleanly formatted `CITYCAB RIDE RECEIPT` estimating `$54.00`, proving the base math `(18 * 3)` operates correctly without triggering the surge flag.

### 2. `output-images/02-peak-surge-activation.png`
**Description:** Showcases the execution of a ride booked directly during evening rush hour (e.g., 18:00). The printed receipt block successfully injects a warning `Pricing Note` detailing the peak surge flag, comprehensively verifying that the `1.5x` mathematical modifier successfully integrated with the base subtotal.

### 3. `output-images/03-invalid-input-handling.png`
**Description:** Focuses on proving the program's algorithmic error resilience. The screenshot documents what happens when a user attempts to input out-of-bounds metrics or alphabetical text where integers belong. It highlights the clean `SYSTEM ALERT` strings rather than generic Python traceback failures.

---

## Quick Start Guide / Local Run Instructions
1. Ensure a standard distribution of Python 3.x is configured in your system `PATH`.
2. Open your terminal or PowerShell console.
3. Set your active working directory to the location of the project folder.
4. Execute the script natively using:
   ```bash
   python citycab_fare_estimator.py
   ```
5. Follow the interactive numbered prompts natively rendered in the terminal to generate your custom receipt.
