import entities.Department;
import entities.HourContract;
import entities.Worker;
import entitiesEnum.WorkerLevel;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    static DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static DateTimeFormatter FMT_2 = DateTimeFormatter.ofPattern("MM/yyyy");
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter department's name: ");
        Department department = new Department(sc.nextLine());

        System.out.println("Enter worker data:");
        System.out.print("Name:");
        String workerName = sc.nextLine();

        System.out.print("Level:");
        WorkerLevel  workerLevel = WorkerLevel.valueOf(sc.nextLine());

        System.out.print("Base salary:");
        Double workerSalary = sc.nextDouble();

        Worker worker = new Worker(workerName, workerLevel, workerSalary);

        System.out.print("How many contracts to this worker? ");
        int numberContracts = sc.nextInt();

        sc.nextLine();


        for(int i = 0; i < numberContracts; i++)
        {
            System.out.print("Date (DD/MM/YYYY):");
            String dateString = sc.nextLine();
            LocalDate dateContract = LocalDate.parse(dateString, FMT);

            System.out.print("Value per hour:");
            Double valueOfHour = sc.nextDouble();

            System.out.print("Duration (hours):");
            Integer duration = sc.nextInt();
            sc.nextLine();

            HourContract c1 = new HourContract(dateContract, valueOfHour, duration);
            worker.addContract(c1);
        }


        System.out.print("Enter a month and year to calculate income (MM/YYYY)");
        String dateIncomeString = sc.nextLine();
        YearMonth dateIncome = YearMonth.parse(dateIncomeString, FMT_2);
        int year = dateIncome.getYear();
        int month = dateIncome.getMonthValue();

        System.out.println("Name: " + worker.getName());
        System.out.println("Department: " + department.getName());
        System.out.println("Income for " + dateIncome.format(FMT_2) + ": " + worker.income(year, month));


    }
}
