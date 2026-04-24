package com.learningjava;

import java.util.function.Consumer;

public class _DisplayAllStocks {
    public static void main(String[] args) {
        if (args.length > 0) {
            String mode = args[0];

           
            Consumer<String> consumer = QueryOptions.map.get(mode);

            if (consumer != null) {
                consumer.accept("");
            } else {
                System.out.println("Invalid parameter: " + mode);
            }
        } else {
            String message = "Please enter one of the valid parameters: [";
            StringBuilder sb = new StringBuilder();

            QueryOptions.map.forEach((k, v) -> {
                sb.append(k);
                sb.append(", ");
            });

            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2); 
            }
            sb.append("]");

            System.out.println(message + sb);
        }
    }
}
