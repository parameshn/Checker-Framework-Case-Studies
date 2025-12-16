package com.example.checker;

import org.checkerframework.checker.mustcall.qual.InheritableMustCall;
import org.checkerframework.checker.mustcall.qual.Owning;

public class ResourceLeakDemo {
    

    @InheritableMustCall("close")
    static class DatabaseConnection implements AutoCloseable {
        private String connectionString;

        public DatabaseConnection(String connectionString) {
            this.connectionString = connectionString;
            System.out.println("Opening to connection String" + connectionString);
        }

        public void executeQuery(String query) {
            System.out.println(query);
        }

        @Override
        public void close() {
            System.out.println("Closing connection to :" + connectionString);
        }
    }
    
    public static void brokenExample() {
        DatabaseConnection conn = new DatabaseConnection("localhost:5432");
        conn.executeQuery("SELECT * FROM users");
    }

     public static void fixedWithTryWithResources() {
        try (DatabaseConnection conn = new DatabaseConnection("localhost:5432")) {
            conn.executeQuery("SELECT * FROM users");
        }
    }

    @Owning
    public static DatabaseConnection createConnection() {
        return new DatabaseConnection("localhost:5432");
    }

    public static void main(String[] args){
        System.out.println("===Resource Leak Demo ===\n");

        System.out.println("Fixed with try-with-resources:");
        fixedWithTryWithResources();

        System.out.println("\nTransferring ownership:");
        try (DatabaseConnection conn = createConnection()) {
            conn.executeQuery("SELECT * FROM products");
        }
    }
}