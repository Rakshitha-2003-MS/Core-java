class FoodPanda {
    public static double search(String foodName) {

        double price = 0.0;

        if(foodName == "Chicken Dum Biryani"){
            price = 269.00;
            return price;
        }
        else if(foodName == "Mutton Biryani"){
            price = 329.00;
            return price;
        }
        else if(foodName == "Veg Biryani"){
            price = 199.00;
            return price;
        }
        else if(foodName == "Paneer Biryani"){
            price = 219.00;
            return price;
        }
        else if(foodName == "Egg Biryani"){
            price = 209.00;
            return price;
        }
        else if(foodName == "Butter Chicken"){
            price = 289.00;
            return price;
        }
        else if(foodName == "Paneer Butter Masala"){
            price = 239.00;
            return price;
        }
        else if(foodName == "Kadai Chicken"){
            price = 279.00;
            return price;
        }
        else if(foodName == "Kadai Paneer"){
            price = 229.00;
            return price;
        }
        else if(foodName == "Dal Tadka"){
            price = 159.00;
            return price;
        }
        else if(foodName == "Dal Makhani"){
            price = 189.00;
            return price;
        }
        else if(foodName == "Jeera Rice"){
            price = 149.00;
            return price;
        }
        else if(foodName == "Steamed Rice"){
            price = 129.00;
            return price;
        }
        else if(foodName == "Butter Naan"){
            price = 45.00;
            return price;
        }
        else if(foodName == "Garlic Naan"){
            price = 55.00;
            return price;
        }
        else if(foodName == "Tandoori Roti"){
            price = 35.00;
            return price;
        }
        else if(foodName == "Chicken Tikka"){
            price = 299.00;
            return price;
        }
        else if(foodName == "Paneer Tikka"){
            price = 259.00;
            return price;
        }
        else if(foodName == "Chicken Seekh Kebab"){
            price = 279.00;
            return price;
        }
        else if(foodName == "Veg Seekh Kebab"){
            price = 199.00;
            return price;
        }
        else if(foodName == "Hyderabadi Chicken Biryani"){
            price = 309.00;
            return price;
        }
        else if(foodName == "Fried Chicken Bucket"){
            price = 499.00;
            return price;
        }
        else if(foodName == "Grilled Chicken"){
            price = 349.00;
            return price;
        }
        else if(foodName == "Chicken Shawarma"){
            price = 149.00;
            return price;
        }
        else if(foodName == "Veg Shawarma"){
            price = 119.00;
            return price;
        }
        else if(foodName == "Veg Burger"){
            price = 129.00;
            return price;
        }
        else if(foodName == "Chicken Burger"){
            price = 159.00;
            return price;
        }
        else if(foodName == "Cheese Burger"){
            price = 169.00;
            return price;
        }
        else if(foodName == "French Fries"){
            price = 99.00;
            return price;
        }
        else if(foodName == "Peri Peri Fries"){
            price = 119.00;
            return price;
        }
        else if(foodName == "Veg Pizza Medium"){
            price = 249.00;
            return price;
        }
        else if(foodName == "Chicken Pizza Medium"){
            price = 299.00;
            return price;
        }
        else if(foodName == "Paneer Pizza Medium"){
            price = 279.00;
            return price;
        }
        else if(foodName == "White Sauce Pasta"){
            price = 229.00;
            return price;
        }
        else if(foodName == "Red Sauce Pasta"){
            price = 219.00;
            return price;
        }
        else if(foodName == "Chicken Alfredo Pasta"){
            price = 269.00;
            return price;
        }
        else if(foodName == "Veg Fried Rice"){
            price = 179.00;
            return price;
        }
        else if(foodName == "Chicken Fried Rice"){
            price = 219.00;
            return price;
        }
        else if(foodName == "Egg Fried Rice"){
            price = 199.00;
            return price;
        }
        else if(foodName == "Veg Hakka Noodles"){
            price = 169.00;
            return price;
        }
        else if(foodName == "Chicken Hakka Noodles"){
            price = 209.00;
            return price;
        }
        else if(foodName == "Chilli Chicken"){
            price = 259.00;
            return price;
        }
        else if(foodName == "Gobi Manchurian"){
            price = 199.00;
            return price;
        }
        else if(foodName == "Veg Manchurian"){
            price = 189.00;
            return price;
        }
        else if(foodName == "Chicken Manchurian"){
            price = 249.00;
            return price;
        }
        else if(foodName == "Tomato Soup"){
            price = 99.00;
            return price;
        }
        else if(foodName == "Sweet Corn Soup"){
            price = 109.00;
            return price;
        }
        else if(foodName == "Hot and Sour Soup"){
            price = 119.00;
            return price;
        }
        else if(foodName == "Chocolate Brownie"){
            price = 129.00;
            return price;
        }
        else if(foodName == "Vanilla Ice Cream"){
            price = 89.00;
            return price;
        }
        else if(foodName == "Chocolate Milkshake"){
            price = 149.00;
            return price;
        }
        else if(foodName == "Strawberry Milkshake"){
            price = 139.00;
            return price;
        }
        else if(foodName == "Cold Coffee"){
            price = 129.00;
            return price;
        }
        else if(foodName == "Fresh Lime Soda"){
            price = 79.00;
            return price;
        }
        else if(foodName == "Masala Papad"){
            price = 69.00;
            return price;
        }
        else{
            System.out.println("No food found!");
        }
        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if(foodName == "Chicken Dum Biryani"){
            price = 269.00 * quantity;
            return price;
        }
        else if(foodName == "Mutton Biryani"){
            price = 329.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Biryani"){
            price = 199.00 * quantity;
            return price;
        }
        else if(foodName == "Paneer Biryani"){
            price = 219.00 * quantity;
            return price;
        }
        else if(foodName == "Egg Biryani"){
            price = 209.00 * quantity;
            return price;
        }
        else if(foodName == "Butter Chicken"){
            price = 289.00 * quantity;
            return price;
        }
        else if(foodName == "Paneer Butter Masala"){
            price = 239.00 * quantity;
            return price;
        }
        else if(foodName == "Kadai Chicken"){
            price = 279.00 * quantity;
            return price;
        }
        else if(foodName == "Kadai Paneer"){
            price = 229.00 * quantity;
            return price;
        }
        else if(foodName == "Dal Tadka"){
            price = 159.00 * quantity;
            return price;
        }
        else if(foodName == "Dal Makhani"){
            price = 189.00 * quantity;
            return price;
        }
        else if(foodName == "Jeera Rice"){
            price = 149.00 * quantity;
            return price;
        }
        else if(foodName == "Steamed Rice"){
            price = 129.00 * quantity;
            return price;
        }
        else if(foodName == "Butter Naan"){
            price = 45.00 * quantity;
            return price;
        }
        else if(foodName == "Garlic Naan"){
            price = 55.00 * quantity;
            return price;
        }
        else if(foodName == "Tandoori Roti"){
            price = 35.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Tikka"){
            price = 299.00 * quantity;
            return price;
        }
        else if(foodName == "Paneer Tikka"){
            price = 259.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Seekh Kebab"){
            price = 279.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Seekh Kebab"){
            price = 199.00 * quantity;
            return price;
        }
        else if(foodName == "Hyderabadi Chicken Biryani"){
            price = 309.00 * quantity;
            return price;
        }
        else if(foodName == "Fried Chicken Bucket"){
            price = 499.00 * quantity;
            return price;
        }
        else if(foodName == "Grilled Chicken"){
            price = 349.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Shawarma"){
            price = 149.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Shawarma"){
            price = 119.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Burger"){
            price = 129.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Burger"){
            price = 159.00 * quantity;
            return price;
        }
        else if(foodName == "Cheese Burger"){
            price = 169.00 * quantity;
            return price;
        }
        else if(foodName == "French Fries"){
            price = 99.00 * quantity;
            return price;
        }
        else if(foodName == "Peri Peri Fries"){
            price = 119.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Pizza Medium"){
            price = 249.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Pizza Medium"){
            price = 299.00 * quantity;
            return price;
        }
        else if(foodName == "Paneer Pizza Medium"){
            price = 279.00 * quantity;
            return price;
        }
        else if(foodName == "White Sauce Pasta"){
            price = 229.00 * quantity;
            return price;
        }
        else if(foodName == "Red Sauce Pasta"){
            price = 219.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Alfredo Pasta"){
            price = 269.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Fried Rice"){
            price = 179.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Fried Rice"){
            price = 219.00 * quantity;
            return price;
        }
        else if(foodName == "Egg Fried Rice"){
            price = 199.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Hakka Noodles"){
            price = 169.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Hakka Noodles"){
            price = 209.00 * quantity;
            return price;
        }
        else if(foodName == "Chilli Chicken"){
            price = 259.00 * quantity;
            return price;
        }
        else if(foodName == "Gobi Manchurian"){
            price = 199.00 * quantity;
            return price;
        }
        else if(foodName == "Veg Manchurian"){
            price = 189.00 * quantity;
            return price;
        }
        else if(foodName == "Chicken Manchurian"){
            price = 249.00 * quantity;
            return price;
        }
        else if(foodName == "Tomato Soup"){
            price = 99.00 * quantity;
            return price;
        }
        else if(foodName == "Sweet Corn Soup"){
            price = 109.00 * quantity;
            return price;
        }
        else if(foodName == "Hot and Sour Soup"){
            price = 119.00 * quantity;
            return price;
        }
        else if(foodName == "Chocolate Brownie"){
            price = 129.00 * quantity;
            return price;
        }
        else if(foodName == "Vanilla Ice Cream"){
            price = 89.00 * quantity;
            return price;
        }
        else if(foodName == "Chocolate Milkshake"){
            price = 149.00 * quantity;
            return price;
        }
        else if(foodName == "Strawberry Milkshake"){
            price = 139.00 * quantity;
            return price;
        }
        else if(foodName == "Cold Coffee"){
            price = 129.00 * quantity;
            return price;
        }
        else if(foodName == "Fresh Lime Soda"){
            price = 79.00 * quantity;
            return price;
        }
        else if(foodName == "Masala Papad"){
            price = 69.00 * quantity;
            return price;
        }
        else{
            System.out.println("No food found!");
        }

        return price;
    }
}
