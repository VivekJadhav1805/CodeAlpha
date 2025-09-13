import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Transaction {
    String type; // BUY or SELL
    String stockSymbol;
    int quantity;
    double price;

    Transaction(String type, String stockSymbol, int quantity, double price) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return type + " " + quantity + " of " + stockSymbol + " at " + price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    List<Transaction> history = new ArrayList<>();
    double balance = 10000.0; // initial money

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cost <= balance) {
            balance -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + qty);
            history.add(new Transaction("BUY", stock.symbol, qty, stock.price));
            System.out.println("Bought " + qty + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void sellStock(Stock stock, int qty) {
        if (holdings.getOrDefault(stock.symbol, 0) >= qty) {
            balance += stock.price * qty;
            holdings.put(stock.symbol, holdings.get(stock.symbol) - qty);
            history.add(new Transaction("SELL", stock.symbol, qty, stock.price));
            System.out.println("Sold " + qty + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void viewPortfolio() {
        System.out.println("\n===== Portfolio =====");
        System.out.println("Balance: $" + balance);
        for (String stock : holdings.keySet()) {
            System.out.println(stock + ": " + holdings.get(stock) + " shares");
        }
    }

    void viewHistory() {
        System.out.println("\n===== Transaction History =====");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}

public class StockTradingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Market stocks
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", 150.0));
        market.put("GOOG", new Stock("GOOG", 2800.0));
        market.put("TSLA", new Stock("TSLA", 750.0));

        Portfolio portfolio = new Portfolio();

        while (true) {
            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n Market Data:");
                    for (Stock s : market.values()) {
                        System.out.println(s.symbol + " - $" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol to buy: ");
                    String buySymbol = sc.next().toUpperCase();
                    if (market.containsKey(buySymbol)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        portfolio.buyStock(market.get(buySymbol), qty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = sc.next().toUpperCase();
                    if (market.containsKey(sellSymbol)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        portfolio.sellStock(market.get(sellSymbol), qty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    portfolio.viewPortfolio();
                    break;

                case 5:
                    portfolio.viewHistory();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}




/*

