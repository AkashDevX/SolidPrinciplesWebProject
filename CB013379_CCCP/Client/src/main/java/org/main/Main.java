package org.main;

import org.main.facade.StoreFacade;
import org.main.billing.Item;
import org.main.reporting.SaleReport;
import org.main.reporting.StockReport;
import org.main.reporting.BillReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StoreFacade storeFacade = new StoreFacade();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=====================================");
            System.out.println("    Welcome to Synex Outlet Store    ");
            System.out.println("=====================================");
            System.out.println("                                     ");
            System.out.println("Select an option:");
            System.out.println("1. Checkout");
            System.out.println("2. Add New Stock");
            System.out.println("3. Reports");
            System.out.println("4. Exit");
            System.out.println("                                     ");
            System.out.print("Your choice : ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    handleCheckout(storeFacade, scanner);
                    break;
                case 2:
                    handleAddNewStock(storeFacade, scanner);
                    break;
                case 3:
                    handleReports(storeFacade, scanner);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleCheckout(StoreFacade storeFacade, Scanner scanner) {
        List<Item> items = new ArrayList<>();
        while (true) {
            System.out.print("Enter item code (or type 'ok' to finish): ");
            String code = scanner.nextLine();
            if (code.equals("ok")) break;

            Item item = storeFacade.getItemByCode(code);
            if (item != null) {
                System.out.print("Enter quantity level: ");
                int quantity = Integer.parseInt(scanner.nextLine());
                item.setQuantity(quantity);
                items.add(item);
            } else {
                System.out.println("Sorry ,Item not found in the database.");
            }
        }

        double totalDue = storeFacade.calculateTotalDue(items);
        System.out.println("Total due: " + totalDue);

        System.out.print("Enter cash payment amount: ");
        double cashTendered = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter discount rate (as a digit, e.g., 10 for 10%): ");
        int discountRate = Integer.parseInt(scanner.nextLine()); // Changed input to an integer

        double change = storeFacade.processPayment(items, cashTendered);
        System.out.println("Change: " + change);

        storeFacade.generateBill(items, cashTendered, change, discountRate);
    }

    private static void handleAddNewStock(StoreFacade storeFacade, Scanner scanner) {
        System.out.print("Enter item code: ");
        String itemCode = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter purchase date (yyyy-mm-dd): ");
        String purchaseDate = scanner.nextLine();
        System.out.print("Enter expiry date (yyyy-mm-dd): ");
        String expiryDate = scanner.nextLine();
        String itemName = "";
        double itemPrice = 0;
        storeFacade.addNewStock(itemCode,itemName,itemPrice ,quantity, purchaseDate, expiryDate);
        System.out.println("Stock added successfully.");
    }

    private static void handleReports(StoreFacade storeFacade, Scanner scanner) {
        while (true) {
            System.out.println("=====================================");
            System.out.println("            Reports Menu             ");
            System.out.println("=====================================");
            System.out.println("Select a report to view:");
            System.out.println("1. Total Sales Report");
            System.out.println("2. Reshelve Items Report");
            System.out.println("3. Reorder Items Report");
            System.out.println("4. Stock Report");
            System.out.println("5. Bill Report");
            System.out.println("6. Back to Main Menu");
            System.out.print("Your choice: ");
            int reportChoice = Integer.parseInt(scanner.nextLine());

            switch (reportChoice) {
                case 1:
                    viewTotalSalesReport(storeFacade, scanner);
                    break;
                case 2:
                    viewReshelveItemsReport(storeFacade);
                    break;
                case 3:
                    viewReorderItemsReport(storeFacade);
                    break;
                case 4:
                    viewStockReport(storeFacade);
                    break;
                case 5:
                    viewBillReport(storeFacade);
                    break;
                case 6:
                    return; // Back to main menu
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void viewTotalSalesReport(StoreFacade storeFacade, Scanner scanner) {
        System.out.print("Enter date (yyyy-mm-dd): ");
        String date = scanner.nextLine();
        List<SaleReport> sales = storeFacade.getTotalSales(date);

        System.out.println("=====================================");
        System.out.println("         Total Sales Report          ");
        System.out.println("=====================================");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Item Name", "Item Code", "Quantity", "Revenue");
        for (SaleReport sale : sales) {
            System.out.printf("%-20s %-10s %-10d %-10.2f\n", sale.getItemName(), sale.getItemCode(), sale.getTotalQuantity(), sale.getTotalRevenue());
        }
    }

    private static void viewReshelveItemsReport(StoreFacade storeFacade) {
        List<Item> itemsToReshelve = storeFacade.getItemsToReshelve();

        System.out.println("=====================================");
        System.out.println("       Reshelve Items Report         ");
        System.out.println("=====================================");
        System.out.printf("%-10s %-20s %-10s\n", "Item Code", "Item Name", "Quantity");
        for (Item item : itemsToReshelve) {
            System.out.printf("%-10s %-20s %-10d\n", item.getCode(), item.getName(), item.getQuantity());
        }
    }

    private static void viewReorderItemsReport(StoreFacade storeFacade) {
        List<Item> reorderItems = storeFacade.getReorderItems();

        System.out.println("=====================================");
        System.out.println("        Reorder Items Report         ");
        System.out.println("=====================================");
        System.out.printf("%-10s %-20s %-10s\n", "Item Code", "Item Name", "Quantity");
        for (Item item : reorderItems) {
            System.out.printf("%-10s %-20s %-10d\n", item.getCode(), item.getName(), item.getQuantity());
        }
    }

    private static void viewStockReport(StoreFacade storeFacade) {
        List<StockReport> stockReports = storeFacade.getStockReport();

        System.out.println("=====================================");
        System.out.println("           Stock Report              ");
        System.out.println("=====================================");
        System.out.printf("%-10s %-20s %-15s %-15s %-10s\n", "Item Code", "Item Name", "Purchase Date", "Expiry Date", "Quantity");
        for (StockReport report : stockReports) {
            System.out.printf("%-10s %-20s %-15s %-15s %-10d\n", report.getItemCode(), report.getItemName(), report.getPurchaseDate(), report.getExpiryDate(), report.getQuantity());
        }
    }

    private static void viewBillReport(StoreFacade storeFacade) {
        List<BillReport> billReports = storeFacade.getBillReport();

        System.out.println("=====================================");
        System.out.println("           Bill Report               ");
        System.out.println("=====================================");
        System.out.printf("%-10s %-15s %-10s %-15s %-10s %-10s %-15s\n", "Bill ID", "Total Amount", "Discount", "Cash Tendered", "Change", "Serial No", "Bill Date");
        for (BillReport report : billReports) {
            System.out.printf("%-10d %-15.2f %-10.2f %-15.2f %-10.2f %-10d %-15s\n", report.getBillId(), report.getTotalAmount(), report.getDiscount(), report.getCashTendered(), report.getChangeAmount(), report.getSerialNumber(), report.getBillDate());
        }
    }
}
