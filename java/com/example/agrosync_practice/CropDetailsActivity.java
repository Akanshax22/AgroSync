//package com.example.agrosync_practice;
//
//import android.os.Bundle;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//import java.util.ArrayList;
//import java.util.List;
//
//public class CropDetailsActivity extends AppCompatActivity {
//
//    private RecyclerView cropRecyclerView;
//    private CropAdapter cropAdapter;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_crop_details);
//
//        cropRecyclerView = findViewById(R.id.cropRecyclerView);
//        cropRecyclerView.setLayoutManager(new LinearLayoutManager(this));
//
//        List<Crop> cropList = createDummyCrops(); // Generates a list of 50 crops
//        cropAdapter = new CropAdapter(cropList);
//        cropRecyclerView.setAdapter(cropAdapter);
//    }
//
//    private List<Crop> createDummyCrops() {
//        List<Crop> crops = new ArrayList<>();
//        String[] names = {
//                "Wheat", "Corn", "Rice", "Tomato", "Potato", "Lettuce", "Strawberry", "Apple", "Orange",
//                "Banana", "Grape", "Cucumber", "Garlic", "Onion", "Carrot", "Almond", "Broccoli", "Pea",
//                "Spinach", "Mango", "Barley", "Soybean", "Sunflower", "Papaya", "Peach", "Chili Pepper",
//                "Sweet Potato", "Avocado", "Olive", "Coffee", "Cocoa", "Tea", "Pumpkin", "Lemon",
//                "Lime", "Pear", "Fig", "Pineapple", "Walnut", "Pistachio", "Blueberry", "Raspberry",
//                "Blackberry", "Watermelon", "Melon", "Kiwi", "Plum", "Cherry", "Apricot", "Date"
//        };
//
//        String[] introTexts = {
//                "Wheat is an essential grain cultivated globally, serving as a primary ingredient in bread, pasta, and cereals. Its versatility and adaptability to diverse climates make it fundamental to food security worldwide.",
//                "Corn, or maize, is a staple crop in the Americas, used in products ranging from sweet corn to biofuel and animal feed. It is integral to both human consumption and industrial uses due to its high yield and conversion into numerous derivatives.",
//                "Rice is the staple food for over half the world's population, particularly in Asia. It is cultivated under wet conditions, with varieties such as white, brown, and basmati being central to various cultural diets.",
//                "Tomatoes are versatile garden vegetables rich in vitamin C and lycopene, thriving in warm climates. They hold a pivotal place in global cuisines, utilized in everything from fresh salads to cooked dishes like pasta sauces.",
//                "Potatoes are globally consumed root vegetables known for their carbohydrate content and versatility in cooking. Rich in vitamin C and potassium, they are cultivated in various climates and used in numerous culinary traditions.",
//                "Lettuce, a staple in salads, is favored for its crisp texture and mild flavor. It is a cool-weather crop that grows quickly and provides essential vitamins A and K, making it a popular choice for healthy diets.",
//                "Strawberries are celebrated for their bright red color and sweet taste, making them a favorite in desserts and as fresh snacks. They are rich in vitamin C and antioxidants, thriving in cooler climates.",
//                "Apple trees are widely cultivated fruit trees that produce sweet fruits known for their health benefits, including fiber, vitamins, and minerals. Apples are versatile, used in everything from cooking and baking to fresh eating.",
//                "Oranges are popular citrus fruits packed with Vitamin C, known for their juicy texture and tangy flavor. They are a staple in fruit salads and juices, and also provide essential antioxidants that promote health.",
//                "Bananas are tropical fruits with a distinct long, curving shape and a sweet taste. They are high in potassium and pectin, making them a healthy, energy-boosting snack.",
//                "Grapes are cultivated for their use in the wine industry and for fresh consumption. Their sweet sphericity makes them perfect for snacks, jellies, and juices.",
//                "Cucumbers are widely used in salads and pickling. They are mostly water, which makes them refreshing, especially in the summer.",
//                "Garlic, with its strong aroma and flavor, is an essential cooking ingredient used worldwide. It has notable health benefits, including enhancing immune function and reducing blood pressure.",
//                "Onions are a basic ingredient in many dishes globally. They vary in size, color, and taste, providing dietary fiber and vitamins while also contributing rich flavor to recipes.",
//                "Carrots are root vegetables high in beta-carotene, fiber, vitamins, and minerals. They are consumed both raw and cooked, and are famous for benefiting eye health.",
//                "Almond trees produce nuts that are widely consumed raw or used in cooking and baking. Almonds are high in monounsaturated fats and vitamin E, making them beneficial for heart health.",
//                "Broccoli is a cruciferous vegetable known for its green heads and nutritional benefits, including high levels of vitamin C and K. It is eaten both raw and cooked, popular in health-conscious diets.",
//                "Peas are legumes often used in cooking for their sweet taste and nutritional content, including fiber and protein. They also contribute to soil health by fixing nitrogen.",
//                "Spinach is a leafy green vegetable packed with nutrients such as iron, calcium, and vitamins. It can be eaten raw in salads or cooked, and is beneficial for maintaining healthy skin and hair.",
//                "Mangoes are tropical stone fruits known for their fibrous texture and sweet taste. They are rich in vitamins A and C and antioxidants, making them excellent for promoting skin health and boosting the immune system.",
//                "Barley is a grain crop used primarily in beer brewing and as animal feed. It is also consumed in soups and stews and is valued for its high fiber content.",
//                "Soybeans are a critical legume crop for proteins and oils. They are used in a variety of products, including tofu, soy milk, and as an alternative to meat.",
//                "Sunflowers are cultivated for their seeds, which are used for their oil and as a healthy snack. Sunflower oil is valued for its light taste and health benefits.",
//                "Papayas are tropical fruits with a sweet, musky taste and soft texture. They are excellent sources of vitamin C, antioxidants, and digestive enzymes.",
//                "Peaches are stone fruits with juicy flesh, consumed fresh or used in desserts. They are high in vitamins A and C and dietary fiber, promoting skin health and digestive wellness.",
//                "Chili Peppers are spicy vegetables used to add heat to dishes. They contain capsaicin, which is known to boost metabolism and reduce pain.",
//                "Sweet Potatoes are nutritious root crops rich in vitamins, minerals, and antioxidants. They are versatile in cooking, known for their sweet taste and health benefits.",
//                "Avocados are tropical fruits high in healthy fats, fiber, and vitamins. They are popular in diets for their benefits to heart and skin health.",
//                "Olives are Mediterranean fruits widely used for their oil, which is a staple in healthy diets due to its benefits for heart health.",
//                "Coffee beans are widely cultivated for brewing coffee, a global beverage prized for its stimulating properties.",
//                "Cocoa is the source of chocolate, made from the beans of the cocoa tree. It contains mood-enhancing compounds and antioxidants.",
//                "Tea leaves, harvested from Camellia sinensis, are used to brew tea, a beverage consumed worldwide for its refreshing taste and health benefits.",
//                "Pumpkins are large fruits often used in fall celebrations for carving and cooking. They are high in vitamins and fiber, making them beneficial for digestion and skin health.",
//                "Lemons are citrus fruits known for their sour juice, used in cooking and cleaning for its fresh flavor and antibacterial properties.",
//                "Limes are similar to lemons but smaller and green, used for their tangy juice in cooking and beverages, providing vitamin C and antioxidants.",
//                "Pears are commonly grown fruit trees that produce sweet fruits used fresh or in cooking, known for their soft, buttery texture.",
//                "Figs are sweet fruits often used in desserts, known for their unique texture and health benefits, including high fiber and mineral content.",
//                "Pineapples are tropical fruits with a sweet-sour taste, known for their bromelain content, which aids in digestion and inflammation reduction.",
//                "Walnuts are nut crops known for their hard shell and edible seed, high in omega-3 fatty acids, promoting brain health.",
//                "Pistachios are nut trees valued for their flavor and use in cooking and as snacks. They are high in antioxidants and heart-healthy fats.",
//                "Blueberries are berries known for their distinctive blue color and high antioxidant levels, which contribute to heart and brain health.",
//                "Raspberries are intense red-colored berries, valued for their vitamin C and manganese content, beneficial for skin health and metabolism.",
//                "Blackberries are dark-colored berries known for their high antioxidants and vitamin K content, aiding in bone health and brain function.",
//                "Watermelons are popular summer fruits known for their size and sweetness, hydrating and rich in vitamins A and C.",
//                "Melons are similar to watermelons but smaller, often used in summer desserts and salads for their refreshing taste.",
//                "Kiwis are exotic fruits known for their fibrous brown skin and bright green flesh, high in vitamin C and digestive enzymes.",
//                "Plums are stone fruits with a variety of culinary uses, known for their sweet and tart flavor and vitamin content.",
//                "Cherries are stone fruits known for their sweet and tart flavor, used in desserts and as fresh snacks, beneficial for sleep and inflammation reduction.",
//                "Apricots are stone fruits known for their velvety skin and sweet flavor, used in cooking and baking, high in vitamins A and C.",
//                "Dates are fruits known for their longevity and sweetness, often used in desserts and as natural sweeteners, packed with fiber and essential minerals."
//        };
//
//
//        String[] plantingSeasons = {
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "February-April",   // Early Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "October-December", // Winter
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "February-April",   // Early Spring
//                "April-May",        // Spring
//                "February-April",   // Early Spring
//                "October-December", // Winter
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "February-April",   // Early Spring
//                "June-August",      // Summer
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "June-August",      // Summer
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "February-April",   // Early Spring
//                "June-August",      // Summer
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "October-December", // Winter
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "October-December", // Winter
//                "October-December", // Winter
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May",        // Spring
//                "April-May"         // Spring
//        };
//
//
//        String[] harvestingTimes = {
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "June-July",          // Early Summer
//                "June-July",          // Early Summer
//                "September-November", // Fall
//                "September-November", // Fall
//                "July-August",        // Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "September-November", // Fall
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "June-July",          // Early Summer
//                "June-July",          // Early Summer
//                "September-November", // Fall
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "September-November", // Fall
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November", // Fall
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "August-September",   // Late Summer
//                "September-November"  // Fall
//        };
//
//
//        String[] irrigationNeeds = {
//                "Moderate", "High", "High", "Moderate", "Low", "Moderate", "High", "Low", "Moderate",
//                "Moderate", "Moderate", "High", "Low", "Moderate", "Moderate", "Moderate", "High", "Low",
//                "Low", "High", "Low", "Moderate", "Moderate", "High", "Moderate", "High",
//                "Low", "Low", "Low", "High", "Moderate", "Low", "Moderate", "High",
//                "High", "Low", "Low", "High", "Moderate", "Low", "Moderate", "High",
//                "High", "High", "Moderate", "High", "Moderate", "Moderate", "Moderate", "Low"
//        };
//
//        String[] fertilizerRecommendations = {
//                "10-10-10", "10-10-10", "20-10-10", "15-10-10", "10-20-10", "20-20-20", "10-20-10", "20-10-10", "15-10-15",
//                "15-15-15", "10-20-10", "20-20-20", "15-10-10", "20-10-10", "10-20-10", "10-10-10", "20-20-20", "10-10-10",
//                "20-20-20", "10-20-10", "20-10-10", "10-10-10", "15-10-15", "20-20-20", "15-10-10", "20-20-20",
//                "10-10-10", "10-10-10", "20-10-10", "20-20-20", "20-10-10", "15-10-10", "20-20-20", "20-10-10",
//                "15-10-10", "10-10-10", "20-10-10", "20-20-20", "15-10-10", "10-10-10", "15-10-10", "20-20-20",
//                "20-10-10", "10-20-10", "15-10-15", "20-10-10", "20-20-20", "20-10-10", "15-10-15", "10-10-10"
//        };
//
//        for (int i = 0; i < 50; i++) {
//            crops.add(new Crop(
//                    names[i],
//                    introTexts[i],
//                    "Planting Season: " + plantingSeasons[i],
//                    "Harvesting Time: " + harvestingTimes[i],
//                    "Irrigation: " + irrigationNeeds[i],
//                    "Fertilizer Recommendation: " + fertilizerRecommendations[i]
//            ));
//        }
//
//        return crops;
//    }
//}
//

package com.example.agrosync_practice;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CropDetailsActivity extends AppCompatActivity {

    private RecyclerView cropRecyclerView;
    private CropAdapter cropAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_details);

        cropRecyclerView = findViewById(R.id.cropRecyclerView);
        cropRecyclerView.setLayoutManager(new LinearLayoutManager(this)); // Ensure LayoutManager is set

        List<Crop> cropList = createDummyCrops(); // This method generates a list of 50 crops
        cropAdapter = new CropAdapter(cropList);
        cropRecyclerView.setAdapter(cropAdapter);
    }

    private List<Crop> createDummyCrops() {
        List<Crop> crops = new ArrayList<>();
        String[] names = {
                "Wheat", "Corn", "Rice", "Tomato", "Potato", "Lettuce", "Strawberry", "Apple", "Orange",
                "Banana", "Grape", "Cucumber", "Garlic", "Onion", "Carrot", "Almond", "Broccoli", "Pea",
                "Spinach", "Mango", "Barley", "Soybean", "Sunflower", "Papaya", "Peach", "Chili Pepper",
                "Sweet Potato", "Avocado", "Olive", "Coffee", "Cocoa", "Tea", "Pumpkin", "Lemon",
                "Lime", "Pear", "Fig", "Pineapple", "Walnut", "Pistachio", "Blueberry", "Raspberry",
                "Blackberry", "Watermelon", "Melon", "Kiwi", "Plum", "Cherry", "Apricot", "Date"
        };

        String[] images = {"wheat", "corn", "rice", "tomato", "potato", "lettuce", "strawberry", "apple", "orange",
                "banana", "grape", "cucumber", "garlic", "onion", "carrot", "almond", "broccoli", "pea",
                "spinach", "mango", "barley", "soybean", "sunflower", "papaya", "peach", "chili_pepper",
                "sweet_potato", "avocado", "olive", "coffee", "cocoa", "tea", "pumpkin", "lemon",
                "lime", "pear", "fig", "pineapple", "walnut", "pistachio", "blueberry", "raspberry",
                "blackberry", "watermelon", "melon", "kiwi", "plum", "cherry", "apricot", "date"};

        String[] introTexts = {
                "Wheat is an essential grain cultivated globally, serving as a primary ingredient in bread, pasta, and cereals. Its versatility and adaptability to diverse climates make it fundamental to food security worldwide.",
                "Corn, or maize, is a staple crop in the Americas, used in products ranging from sweet corn to biofuel and animal feed. It is integral to both human consumption and industrial uses due to its high yield and conversion into numerous derivatives.",
                "Rice is the staple food for over half the world's population, particularly in Asia. It is cultivated under wet conditions, with varieties such as white, brown, and basmati being central to various cultural diets.",
                "Tomatoes are versatile garden vegetables rich in vitamin C and lycopene, thriving in warm climates. They hold a pivotal place in global cuisines, utilized in everything from fresh salads to cooked dishes like pasta sauces.",
                "Potatoes are globally consumed root vegetables known for their carbohydrate content and versatility in cooking. Rich in vitamin C and potassium, they are cultivated in various climates and used in numerous culinary traditions.",
                "Lettuce, a staple in salads, is favored for its crisp texture and mild flavor. It is a cool-weather crop that grows quickly and provides essential vitamins A and K, making it a popular choice for healthy diets.",
                "Strawberries are celebrated for their bright red color and sweet taste, making them a favorite in desserts and as fresh snacks. They are rich in vitamin C and antioxidants, thriving in cooler climates.",
                "Apple trees are widely cultivated fruit trees that produce sweet fruits known for their health benefits, including fiber, vitamins, and minerals. Apples are versatile, used in everything from cooking and baking to fresh eating.",
                "Oranges are popular citrus fruits packed with Vitamin C, known for their juicy texture and tangy flavor. They are a staple in fruit salads and juices, and also provide essential antioxidants that promote health.",
                "Bananas are tropical fruits with a distinct long, curving shape and a sweet taste. They are high in potassium and pectin, making them a healthy, energy-boosting snack.",
                "Grapes are cultivated for their use in the wine industry and for fresh consumption. Their sweet sphericity makes them perfect for snacks, jellies, and juices.",
                "Cucumbers are widely used in salads and pickling. They are mostly water, which makes them refreshing, especially in the summer.",
                "Garlic, with its strong aroma and flavor, is an essential cooking ingredient used worldwide. It has notable health benefits, including enhancing immune function and reducing blood pressure.",
                "Onions are a basic ingredient in many dishes globally. They vary in size, color, and taste, providing dietary fiber and vitamins while also contributing rich flavor to recipes.",
                "Carrots are root vegetables high in beta-carotene, fiber, vitamins, and minerals. They are consumed both raw and cooked, and are famous for benefiting eye health.",
                "Almond trees produce nuts that are widely consumed raw or used in cooking and baking. Almonds are high in monounsaturated fats and vitamin E, making them beneficial for heart health.",
                "Broccoli is a cruciferous vegetable known for its green heads and nutritional benefits, including high levels of vitamin C and K. It is eaten both raw and cooked, popular in health-conscious diets.",
                "Peas are legumes often used in cooking for their sweet taste and nutritional content, including fiber and protein. They also contribute to soil health by fixing nitrogen.",
                "Spinach is a leafy green vegetable packed with nutrients such as iron, calcium, and vitamins. It can be eaten raw in salads or cooked, and is beneficial for maintaining healthy skin and hair.",
                "Mangoes are tropical stone fruits known for their fibrous texture and sweet taste. They are rich in vitamins A and C and antioxidants, making them excellent for promoting skin health and boosting the immune system.",
                "Barley is a grain crop used primarily in beer brewing and as animal feed. It is also consumed in soups and stews and is valued for its high fiber content.",
                "Soybeans are a critical legume crop for proteins and oils. They are used in a variety of products, including tofu, soy milk, and as an alternative to meat.",
                "Sunflowers are cultivated for their seeds, which are used for their oil and as a healthy snack. Sunflower oil is valued for its light taste and health benefits.",
                "Papayas are tropical fruits with a sweet, musky taste and soft texture. They are excellent sources of vitamin C, antioxidants, and digestive enzymes.",
                "Peaches are stone fruits with juicy flesh, consumed fresh or used in desserts. They are high in vitamins A and C and dietary fiber, promoting skin health and digestive wellness.",
                "Chili Peppers are spicy vegetables used to add heat to dishes. They contain capsaicin, which is known to boost metabolism and reduce pain.",
                "Sweet Potatoes are nutritious root crops rich in vitamins, minerals, and antioxidants. They are versatile in cooking, known for their sweet taste and health benefits.",
                "Avocados are tropical fruits high in healthy fats, fiber, and vitamins. They are popular in diets for their benefits to heart and skin health.",
                "Olives are Mediterranean fruits widely used for their oil, which is a staple in healthy diets due to its benefits for heart health.",
                "Coffee beans are widely cultivated for brewing coffee, a global beverage prized for its stimulating properties.",
                "Cocoa is the source of chocolate, made from the beans of the cocoa tree. It contains mood-enhancing compounds and antioxidants.",
                "Tea leaves, harvested from Camellia sinensis, are used to brew tea, a beverage consumed worldwide for its refreshing taste and health benefits.",
                "Pumpkins are large fruits often used in fall celebrations for carving and cooking. They are high in vitamins and fiber, making them beneficial for digestion and skin health.",
                "Lemons are citrus fruits known for their sour juice, used in cooking and cleaning for its fresh flavor and antibacterial properties.",
                "Limes are similar to lemons but smaller and green, used for their tangy juice in cooking and beverages, providing vitamin C and antioxidants.",
                "Pears are commonly grown fruit trees that produce sweet fruits used fresh or in cooking, known for their soft, buttery texture.",
                "Figs are sweet fruits often used in desserts, known for their unique texture and health benefits, including high fiber and mineral content.",
                "Pineapples are tropical fruits with a sweet-sour taste, known for their bromelain content, which aids in digestion and inflammation reduction.",
                "Walnuts are nut crops known for their hard shell and edible seed, high in omega-3 fatty acids, promoting brain health.",
                "Pistachios are nut trees valued for their flavor and use in cooking and as snacks. They are high in antioxidants and heart-healthy fats.",
                "Blueberries are berries known for their distinctive blue color and high antioxidant levels, which contribute to heart and brain health.",
                "Raspberries are intense red-colored berries, valued for their vitamin C and manganese content, beneficial for skin health and metabolism.",
                "Blackberries are dark-colored berries known for their high antioxidants and vitamin K content, aiding in bone health and brain function.",
                "Watermelons are popular summer fruits known for their size and sweetness, hydrating and rich in vitamins A and C.",
                "Melons are similar to watermelons but smaller, often used in summer desserts and salads for their refreshing taste.",
                "Kiwis are exotic fruits known for their fibrous brown skin and bright green flesh, high in vitamin C and digestive enzymes.",
                "Plums are stone fruits with a variety of culinary uses, known for their sweet and tart flavor and vitamin content.",
                "Cherries are stone fruits known for their sweet and tart flavor, used in desserts and as fresh snacks, beneficial for sleep and inflammation reduction.",
                "Apricots are stone fruits known for their velvety skin and sweet flavor, used in cooking and baking, high in vitamins A and C.",
                "Dates are fruits known for their longevity and sweetness, often used in desserts and as natural sweeteners, packed with fiber and essential minerals."
        };



        String[] plantingSeasons = {
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "February-April",   // Early Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "October-December", // Winter
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "February-April",   // Early Spring
                "April-May",        // Spring
                "February-April",   // Early Spring
                "October-December", // Winter
                "April-May",        // Spring
                "April-May",        // Spring
                "February-April",   // Early Spring
                "June-August",      // Summer
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "June-August",      // Summer
                "April-May",        // Spring
                "April-May",        // Spring
                "February-April",   // Early Spring
                "June-August",      // Summer
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "October-December", // Winter
                "April-May",        // Spring
                "April-May",        // Spring
                "October-December", // Winter
                "October-December", // Winter
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May",        // Spring
                "April-May"         // Spring
        };


        String[] harvestingTimes = {
                "September-November", // Fall
                "August-September",   // Late Summer
                "September-November", // Fall
                "August-September",   // Late Summer
                "September-November", // Fall
                "June-July",          // Early Summer
                "June-July",          // Early Summer
                "September-November", // Fall
                "September-November", // Fall
                "July-August",        // Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "September-November", // Fall
                "September-November", // Fall
                "August-September",   // Late Summer
                "June-July",          // Early Summer
                "June-July",          // Early Summer
                "September-November", // Fall
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "September-November", // Fall
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November", // Fall
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "August-September",   // Late Summer
                "September-November",  // Fall
                "August-September",   // Late Summer
        };


        String[] irrigationNeeds = {
                "Moderate", "High", "High", "Moderate", "Low", "Moderate", "High", "Low", "Moderate",
                "Moderate", "Moderate", "High", "Low", "Moderate", "Moderate", "Moderate", "High", "Low",
                "Low", "High", "Low", "Moderate", "Moderate", "High", "Moderate", "High",
                "Low", "Low", "Low", "High", "Moderate", "Low", "Moderate", "High",
                "High", "Low", "Low", "High", "Moderate", "Low", "Moderate", "High",
                "High", "High", "Moderate", "High", "Moderate", "Moderate", "Moderate", "Low"
        };

        String[] fertilizerRecommendations = {
                "10-10-10", "10-10-10", "20-10-10", "15-10-10", "10-20-10", "20-20-20", "10-20-10", "20-10-10", "15-10-15",
                "15-15-15", "10-20-10", "20-20-20", "15-10-10", "20-10-10", "10-20-10", "10-10-10", "20-20-20", "10-10-10",
                "20-20-20", "10-20-10", "20-10-10", "10-10-10", "15-10-15", "20-20-20", "15-10-10", "20-20-20",
                "10-10-10", "10-10-10", "20-10-10", "20-20-20", "20-10-10", "15-10-10", "20-20-20", "20-10-10",
                "15-10-10", "10-10-10", "20-10-10", "20-20-20", "15-10-10", "10-10-10", "15-10-10", "20-20-20",
                "20-10-10", "10-20-10", "15-10-15", "20-10-10", "20-20-20", "20-10-10", "15-10-15", "10-10-10"
        };

        for (int i = 0; i < 50; i++) {
            crops.add(new Crop(
                    names[i],
                    introTexts[i],
                    "Planting Season: " + plantingSeasons[i],
                    "Harvesting Time: " + harvestingTimes[i],
                    "Irrigation: " + irrigationNeeds[i],
                    "Fertilizer Recommendation: " + fertilizerRecommendations[i]
            ));
        }

        return crops;
    }
}

