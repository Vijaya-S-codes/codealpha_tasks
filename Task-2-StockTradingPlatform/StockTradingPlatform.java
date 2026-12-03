import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class StockTradingPlatform {
    public static void main(String[] args) {
        TradingPlatform platform = new TradingPlatform();
        platform.start();
    }
}

class User {
    String username;
    double balance;

    User(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }
}
class Stock {
    String symbol;
    String name;
    double price;

    Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}
class Holding {
    int quantity;
    double averageBuyPrice;

    Holding(int quantity, double averageBuyPrice) {
        this.quantity = quantity;
        this.averageBuyPrice = averageBuyPrice;
    }
}
class Transaction {
    String type;
    String symbol;
    int quantity;
    double price;
    double profitLoss;
    String date;

    Transaction(String type, String symbol, int quantity,
                double price, double profitLoss) {

        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.profitLoss = profitLoss;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.date = LocalDateTime.now().format(formatter);
    }
}
class PortfolioSnapshot {
    String date;
    double accountValue;

    PortfolioSnapshot(double accountValue) {
        this.accountValue = accountValue;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.date = LocalDateTime.now().format(formatter);
    }
}
class TradingPlatform {

    Scanner sc = new Scanner(System.in);

    User user;

    HashMap<String, Stock> stocks = new HashMap<>();
    HashMap<String, Holding> portfolio = new HashMap<>();

    ArrayList<Transaction> transactions = new ArrayList<>();
    ArrayList<PortfolioSnapshot> history = new ArrayList<>();

    double initialCapital = 100000;

    Random random = new Random();

    
    TradingPlatform() {

        user = new User("Trader", initialCapital);

        stocks.put("TCS",
                new Stock("TCS", "Tata Consultancy Services", 3500));

        stocks.put("INFY",
                new Stock("INFY", "Infosys", 1800));

        stocks.put("RELIANCE",
                new Stock("RELIANCE", "Reliance Industries", 2900));

        stocks.put("HDFCBANK",
                new Stock("HDFCBANK", "HDFC Bank", 1650));

        stocks.put("WIPRO",
                new Stock("WIPRO", "Wipro", 500));

        recordSnapshot();
    }

   
    void start() {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("       STOCK TRADING PLATFORM");
            System.out.println("==================================");
            System.out.println("Welcome, " + user.username + "!");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Portfolio Performance");
            System.out.println("6. Transaction History");
            System.out.println("7. Update Market Prices");
            System.out.println("8. Check Account Balance");
            System.out.println("9. Exit");

            choice = readInt("\nEnter your choice: ");

            switch (choice) {

                case 1:
                    viewMarket();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    showPerformance();
                    break;

                case 6:
                    showTransactions();
                    break;

                case 7:
                    updateMarketPrices();
                    break;

                case 8:
                    System.out.printf("Available Balance: Rs. %.2f%n",
                            user.balance);
                    break;

                case 9:
                    System.out.println(
                            "Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }

    
    void viewMarket() {

        System.out.println("\n========== MARKET DATA ==========");

        System.out.printf("%-12s %-32s %s%n",
                "Symbol", "Company", "Price");
        for (Stock stock : stocks.values()) {
            System.out.printf("%-12s %-32s Rs. %.2f%n",
                    stock.symbol, stock.name, stock.price);
        }
    }

    
    void buyStock() {

        viewMarket();

        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.nextLine().trim().toUpperCase();

        if (!stocks.containsKey(symbol)) {
            System.out.println("Stock not found!");
            return;
        }

        int quantity = readInt("Enter quantity to buy: ");

        if (quantity <= 0) {
            System.out.println(
                    "Quantity must be greater than zero!");
            return;
        }

        Stock stock = stocks.get(symbol);

        double totalCost = stock.price * quantity;

        if (totalCost > user.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        user.balance -= totalCost;

        if (portfolio.containsKey(symbol)) {

            Holding holding = portfolio.get(symbol);

            double newAverage =
                    ((holding.quantity * holding.averageBuyPrice)
                    + totalCost)
                    / (holding.quantity + quantity);

            holding.quantity += quantity;
            holding.averageBuyPrice = newAverage;

        } else {

            portfolio.put(symbol,
                    new Holding(quantity, stock.price));
        }

        transactions.add(
                new Transaction("BUY", symbol, quantity,
                        stock.price, 0));
        recordSnapshot();
        System.out.println("Stocks purchased successfully!");

        System.out.printf("Total Cost: Rs. %.2f%n", totalCost);

        System.out.printf("Remaining Balance: Rs. %.2f%n",
                user.balance);
    }

    
    void sellStock() {

        if (portfolio.isEmpty()) {
            System.out.println("Your portfolio is empty!");
            return;
        }

        viewPortfolio();
        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.nextLine().trim().toUpperCase();

        if (!portfolio.containsKey(symbol)) {
            System.out.println("You do not own this stock!");
            return;
        }

        int quantity = readInt("Enter quantity to sell: ");

        if (quantity <= 0) {
            System.out.println(
                    "Quantity must be greater than zero!");
            return;
        }

        Holding holding = portfolio.get(symbol);

        if (quantity > holding.quantity) {
            System.out.println("Not enough shares to sell!");
            return;
        }

        Stock stock = stocks.get(symbol);
        double sellingAmount = stock.price * quantity;
        double profitLoss =
                (stock.price - holding.averageBuyPrice) * quantity;
        user.balance += sellingAmount;
        holding.quantity -= quantity;

        if (holding.quantity == 0) {
            portfolio.remove(symbol);
        }
        transactions.add(
                new Transaction("SELL", symbol, quantity,
                        stock.price, profitLoss));

        recordSnapshot();
        System.out.println("Stocks sold successfully!");
        System.out.printf("Selling Amount: Rs. %.2f%n",
                sellingAmount);
        System.out.printf("Profit/Loss: Rs. %.2f%n",
                profitLoss);
        System.out.printf("Available Balance: Rs. %.2f%n",
                user.balance);
    }

    
    void viewPortfolio() {
        System.out.println("\n========== MY PORTFOLIO ==========");
        System.out.println("Account Holder: " + user.username);
        if (portfolio.isEmpty()) {
            System.out.println("No stocks in your portfolio.");
            return;
        }
        System.out.printf("%-12s %-10s %-15s %-15s%n",
                "Symbol", "Quantity", "Average Price", "Market Value");

        double totalValue = 0;

        for (String symbol : portfolio.keySet()) {

            Holding holding = portfolio.get(symbol);
            Stock stock = stocks.get(symbol);

            double marketValue = holding.quantity * stock.price;

            totalValue += marketValue;

            System.out.printf("%-12s %-10d Rs. %-11.2f Rs. %.2f%n",
                    symbol, holding.quantity,
                    holding.averageBuyPrice, marketValue);
        }

        System.out.printf("\nTotal Stock Value: Rs. %.2f%n",
                totalValue);

        System.out.printf("Available Balance: Rs. %.2f%n",
                user.balance);
    }

    
    void showPerformance() {

        double stockValue = 0;
        double costValue = 0;
        double realizedProfit = 0;

        for (String symbol : portfolio.keySet()) {

            Holding holding = portfolio.get(symbol);
            Stock stock = stocks.get(symbol);

            stockValue += holding.quantity * stock.price;

            costValue += holding.quantity * holding.averageBuyPrice;
        }

        for (Transaction transaction : transactions) {

            if (transaction.type.equals("SELL")) {
                realizedProfit += transaction.profitLoss;
            }
        }

        double unrealizedProfit = stockValue - costValue;

        double accountValue = user.balance + stockValue;

        double totalProfit = accountValue - initialCapital;

        System.out.println("\n======= PORTFOLIO PERFORMANCE =======");

        System.out.printf("Stock Market Value: Rs. %.2f%n",
                stockValue);

        System.out.printf("Available Balance: Rs. %.2f%n",
                user.balance);

        System.out.printf("Unrealized Profit/Loss: Rs. %.2f%n",
                unrealizedProfit);

        System.out.printf("Realized Profit/Loss: Rs. %.2f%n",
                realizedProfit);

        System.out.printf("Total Account Value: Rs. %.2f%n",
                accountValue);

        System.out.printf("Overall Profit/Loss: Rs. %.2f%n",
                totalProfit);

        System.out.println("\n--- Performance History ---");

        for (PortfolioSnapshot snapshot : history) {

            System.out.printf("%s | Account Value: Rs. %.2f%n",
                    snapshot.date, snapshot.accountValue);
        }
    }

    
    void showTransactions() {

        System.out.println("\n======= TRANSACTION HISTORY =======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {

            System.out.println("\nType: " + transaction.type);
            System.out.println("Stock: " + transaction.symbol);
            System.out.println("Quantity: " + transaction.quantity);

            System.out.printf("Price: Rs. %.2f%n",
                    transaction.price);

            System.out.printf("Profit/Loss: Rs. %.2f%n",
                    transaction.profitLoss);

            System.out.println("Date: " + transaction.date);
        }
    }

    
    void updateMarketPrices() {

        System.out.println("\nUpdating simulated market prices...");

        for (Stock stock : stocks.values()) {

            double change = (random.nextDouble() * 0.10) - 0.05;

            stock.price = stock.price + (stock.price * change);

            System.out.printf("%s: Rs. %.2f%n",
                    stock.symbol, stock.price);
        }
        recordSnapshot();
        System.out.println("Market prices updated successfully!");
    }
    void recordSnapshot() {
        double stockValue = 0;
        for (String symbol : portfolio.keySet()) {
            Holding holding = portfolio.get(symbol);
            Stock stock = stocks.get(symbol);
            stockValue += holding.quantity * stock.price;
        }
        double accountValue = user.balance + stockValue;
        history.add(new PortfolioSnapshot(accountValue));
    }
    int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
