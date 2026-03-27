import java.util.Scanner;

public class ReyesPayrollCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ----- PAYROLL INPUT -----
        System.out.println("----- PAYROLL INPUT -----");

        System.out.print("Enter Number of Days Worked: ");
        double daysWorked = input.nextDouble();

        // Condition 1 - Validate Input
        if (daysWorked < 0) {
            System.out.println("Invalid input! Days worked cannot be negative.");
            return;
        }

        System.out.print("Enter Rate per Day: ");
        double ratePerDay = input.nextDouble();

        System.out.print("Enter Overtime Hours: ");
        double overtimeHours = input.nextDouble();

        System.out.print("Enter Rate per Overtime Hour: ");
        double overtimeRate = input.nextDouble();

        System.out.print("Enter Additional Allowance: ");
        double allowance = input.nextDouble();

        // ----- DEDUCTIONS -----
        System.out.println("\n----- DEDUCTIONS -----");

        System.out.print("Enter SSS/GSIS Contribution: ");
        double sss = input.nextDouble();

        System.out.print("Enter Pagibig Contribution: ");
        double pagibig = input.nextDouble();

        System.out.print("Enter PhilHealth Contribution: ");
        double philhealth = input.nextDouble();

        System.out.print("Enter Cash Advance: ");
        double cashAdvance = input.nextDouble();

        System.out.print("Enter Cash Bond: ");
        double cashBond = input.nextDouble();

        System.out.print("Enter Other Deductions: ");
        double others = input.nextDouble();

        // ----- COMPUTATIONS -----

        // Regular Income
        double regularIncome = daysWorked * ratePerDay;

        // Overtime Income
        double overtimeIncome = overtimeHours * overtimeRate;

        // Gross Income
        double grossIncome = regularIncome + overtimeIncome + allowance;

        // Withholding Tax based on gross income
        double withholdingTax;

        // Condition 2 - Tax Computation
        if (grossIncome <= 10000) {
            // 5% tax
            withholdingTax = grossIncome * 0.05;
        } else if (grossIncome <= 20000) {
            // 10% tax
            withholdingTax = grossIncome * 0.10;
        } else {
            // 15% tax
            withholdingTax = grossIncome * 0.15;
        }

        // Total Deductions
        double totalDeductions = sss + pagibig + philhealth + cashAdvance + cashBond + others + withholdingTax;

        // Net Pay
        double netPay = grossIncome - totalDeductions;

        // ----- DISPLAY PAYROLL SUMMARY -----
        System.out.println("\n----- PAYROLL SUMMARY -----");
        System.out.printf("Regular Income: %.2f\n", regularIncome);
        System.out.printf("Overtime Income: %.2f\n", overtimeIncome);
        System.out.printf("Gross Income: %.2f\n", grossIncome);
        System.out.printf("Withholding Tax: %.2f\n", withholdingTax);
        System.out.printf("Total Deductions: %.2f\n", totalDeductions);
        System.out.printf("Net Pay: %.2f\n", netPay);

        // Condition 3 - Net Pay Message
        if (netPay < 0) {
            System.out.println("Warning: Deductions are greater than income.");
        } else if (netPay < 5000) {
            System.out.println("Note: Net pay is relatively low.");
        } else {
            System.out.println("Good! Net pay is within normal range.");
        }

        input.close();
    }
}