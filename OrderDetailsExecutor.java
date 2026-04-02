class OrderDetailsExecutor {
    public static void main(String[] orders) {
        
        // Order 1
        OrderDetails order1 = new OrderDetails();
        order1.setOrderId(1001);
        order1.setProductName("iPhone 17 Pro");
        order1.setProductPrice(125000.00);
        order1.setQuantity(1);
        order1.setOrderDate("2026-03-25");
        order1.setDeliveryDate("2026-03-28");
        order1.setOrderStatus("Delivered");
        
        int orderId1 = order1.getOrderId();
        System.out.println("The order id is: " + orderId1);
        String productName1 = order1.getProductName();
        System.out.println("The product name is: " + productName1);
        String orderDate1 = order1.getOrderDate();
        System.out.println("The order date for " + productName1 + " is: " + orderDate1);
        String deliveryDate1 = order1.getDeliveryDate();
        System.out.println("The delivery date for " + productName1 + " is: " + deliveryDate1);
        String status1 = order1.getOrderStatus();
        System.out.println("The order status for " + productName1 + " is: " + status1);
        System.out.println("");
        
        // Order 2
        OrderDetails order2 = new OrderDetails();
        order2.setOrderId(1002);
        order2.setProductName("Samsung Galaxy S27");
        order2.setProductPrice(85000.00);
        order2.setQuantity(2);
        order2.setOrderDate("2026-03-26");
        order2.setDeliveryDate("2026-03-30");
        order2.setOrderStatus("Shipped");
        
        int orderId2 = order2.getOrderId();
        System.out.println("The order id is: " + orderId2);
        String productName2 = order2.getProductName();
        System.out.println("The product name is: " + productName2);
        String orderDate2 = order2.getOrderDate();
        System.out.println("The order date for " + productName2 + " is: " + orderDate2);
        String deliveryDate2 = order2.getDeliveryDate();
        System.out.println("The delivery date for " + productName2 + " is: " + deliveryDate2);
        String status2 = order2.getOrderStatus();
		        System.out.println("The order status for " + productName2 + " is: " + status2);
        System.out.println("");
        
        // Order 3
        OrderDetails order3 = new OrderDetails();
        order3.setOrderId(1003);
        order3.setProductName("MacBook Pro M4");
        order3.setProductPrice(185000.00);
        order3.setQuantity(1);
        order3.setOrderDate("2026-03-27");
        order3.setDeliveryDate("2026-04-02");
        order3.setOrderStatus("Processing");
        
        int orderId3 = order3.getOrderId();
        System.out.println("The order id is: " + orderId3);
        String productName3 = order3.getProductName();
        System.out.println("The product name is: " + productName3);
        String orderDate3 = order3.getOrderDate();
        System.out.println("The order date for " + productName3 + " is: " + orderDate3);
        String deliveryDate3 = order3.getDeliveryDate();
        System.out.println("The delivery date for " + productName3 + " is: " + deliveryDate3);
        String status3 = order3.getOrderStatus();
        System.out.println("The order status for " + productName3 + " is: " + status3);
        System.out.println("");
        
        // Order 4
        OrderDetails order4 = new OrderDetails();
        order4.setOrderId(1004);
        order4.setProductName("AirPods Pro 3");
        order4.setProductPrice(25000.00);
        order4.setQuantity(3);
        order4.setOrderDate("2026-03-28");
        order4.setDeliveryDate("2026-03-30");
        order4.setOrderStatus("Shipped");
        
        int orderId4 = order4.getOrderId();
        System.out.println("The order id is: " + orderId4);
        String productName4 = order4.getProductName();
        System.out.println("The product name is: " + productName4);
        String orderDate4 = order4.getOrderDate();
        System.out.println("The order date for " + productName4 + " is: " + orderDate4);
        String deliveryDate4 = order4.getDeliveryDate();
        System.out.println("The delivery date for " + productName4 + " is: " + deliveryDate4);
        String status4 = order4.getOrderStatus();
        System.out.println("The order status for " + productName4 + " is: " + status4);
        System.out.println("");
        
        // Order 5
        OrderDetails order5 = new OrderDetails();
        order5.setOrderId(1005);
        order5.setProductName("Samsung 8K TV");
        order5.setProductPrice(325000.00);
        order5.setQuantity(1);
        order5.setOrderDate("2026-03-29");
        order5.setDeliveryDate("2026-04-05");
        order5.setOrderStatus("Pending");
        
        int orderId5 = order5.getOrderId();
        System.out.println("The order id is: " + orderId5);
        String productName5 = order5.getProductName();
        System.out.println("The product name is: " + productName5);
        String orderDate5 = order5.getOrderDate();
        System.out.println("The order date for " + productName5 + " is: " + orderDate5);
        String deliveryDate5 = order5.getDeliveryDate();
        System.out.println("The delivery date for " + productName5 + " is: " + deliveryDate5);
        String status5 = order5.getOrderStatus();
        System.out.println("The order status for " + productName5 + " is: " + status5);
        System.out.println("");
        
        // Order 6
        OrderDetails order6 = new OrderDetails();
        order6.setOrderId(1006);
        order6.setProductName("Nike Air Max 2026");
        order6.setProductPrice(12500.00);
        order6.setQuantity(2);
        order6.setOrderDate("2026-03-30");
        order6.setDeliveryDate("2026-04-01");
        order6.setOrderStatus("Shipped");
        
        int orderId6 = order6.getOrderId();
        System.out.println("The order id is: " + orderId6);
        String productName6 = order6.getProductName();
        System.out.println("The product name is: " + productName6);
        String orderDate6 = order6.getOrderDate();
        System.out.println("The order date for " + productName6 + " is: " + orderDate6);
        String deliveryDate6 = order6.getDeliveryDate();
        System.out.println("The delivery date for " + productName6 + " is: " + deliveryDate6);
        String status6 = order6.getOrderStatus();
        System.out.println("The order status for " + productName6 + " is: " + status6);
        System.out.println("");
        
        // Order 7
        OrderDetails order7 = new OrderDetails();
        order7.setOrderId(1007);
        order7.setProductName("Sony WH-1000XM6");
        order7.setProductPrice(35000.00);
        order7.setQuantity(1);
        order7.setOrderDate("2026-03-15");
        order7.setDeliveryDate("2026-03-30");
        order7.setOrderStatus("Delivered");
        
        int orderId7 = order7.getOrderId();
        System.out.println("The order id is: " + orderId7);
        String productName7 = order7.getProductName();
        System.out.println("The product name is: " + productName7);
        String orderDate7 = order7.getOrderDate();
        System.out.println("The order date for " + productName7 + " is: " + orderDate7);
        String deliveryDate7 = order7.getDeliveryDate();
        System.out.println("The delivery date for " + productName7 + " is: " + deliveryDate7);
        String status7 = order7.getOrderStatus();
        System.out.println("The order status for " + productName7 + " is: " + status7);
        System.out.println("");
        
        // Order 8
        OrderDetails order8 = new OrderDetails();
        order8.setOrderId(1008);
        order8.setProductName("Dell XPS 16");
        order8.setProductPrice(210000.00);
        order8.setQuantity(1);
        order8.setOrderDate("2026-03-20");
        order8.setDeliveryDate("2026-04-03");
        order8.setOrderStatus("Processing");
        
        int orderId8 = order8.getOrderId();
        System.out.println("The order id is: " + orderId8);
        String productName8 = order8.getProductName();
        System.out.println("The product name is: " + productName8);
        String orderDate8 = order8.getOrderDate();
        System.out.println("The order date for " + productName8 + " is: " + orderDate8);
        String deliveryDate8 = order8.getDeliveryDate();
        System.out.println("The delivery date for " + productName8 + " is: " + deliveryDate8);
        String status8 = order8.getOrderStatus();
        System.out.println("The order status for " + productName8 + " is: " + status8);
        System.out.println("");
        
        // Order 9
        OrderDetails order9 = new OrderDetails();
        order9.setOrderId(1009);
        order9.setProductName("Apple Watch Ultra 3");
        order9.setProductPrice(85000.00);
        order9.setQuantity(1);
        order9.setOrderDate("2026-03-22");
        order9.setDeliveryDate("2026-03-29");
        order9.setOrderStatus("Delivered");
        
        int orderId9 = order9.getOrderId();
        System.out.println("The order id is: " + orderId9);
        String productName9 = order9.getProductName();
        System.out.println("The product name is: " + productName9);
        String orderDate9 = order9.getOrderDate();
        System.out.println("The order date for " + productName9 + " is: " + orderDate9);
        String deliveryDate9 = order9.getDeliveryDate();
        System.out.println("The delivery date for " + productName9 + " is: " + deliveryDate9);
        String status9 = order9.getOrderStatus();
        System.out.println("The order status for " + productName9 + " is: " + status9);
        System.out.println("");
        
        // Order 10
        OrderDetails order10 = new OrderDetails();
        order10.setOrderId(1010);
        order10.setProductName("PS6 Console");
        order10.setProductPrice(65000.00);
        order10.setQuantity(1);
        order10.setOrderDate("2026-03-30");
        order10.setDeliveryDate("2026-04-06");
        order10.setOrderStatus("Confirmed");
        
        int orderId10 = order10.getOrderId();
        System.out.println("The order id is: " + orderId10);
        String productName10 = order10.getProductName();
        System.out.println("The product name is: " + productName10);
        String orderDate10 = order10.getOrderDate();
        System.out.println("The order date for " + productName10 + " is: " + orderDate10);
        String deliveryDate10 = order10.getDeliveryDate();
        System.out.println("The delivery date for " + productName10 + " is: " + deliveryDate10);
        String status10 = order10.getOrderStatus();
        System.out.println("The order status for " + productName10 + " is: " + status10);
    }
}

