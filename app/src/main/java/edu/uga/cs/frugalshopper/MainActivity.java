package edu.uga.cs.frugalshopper;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    //Declaring EditTexts, TextView and Button variables
    private EditText ET_prodA_lb;
    private EditText ET_prodA_oz;
    private EditText ET_prodA_price;
    private EditText ET_prodB_lb;
    private EditText ET_prodB_oz;
    private EditText ET_prodB_price;
    private EditText ET_prodC_lb;
    private EditText ET_prodC_oz;
    private EditText ET_prodC_price;
    private TextView TV_result;
    private Button B_compare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Obtain references to UI objects and store them in variables declared above.
        B_compare = findViewById(R.id.compare_button);
        ET_prodA_lb = findViewById(R.id.prodA_lb);
        ET_prodA_oz = findViewById(R.id.prodA_oz);
        ET_prodA_price = findViewById(R.id.prodA_price);
        ET_prodB_lb = findViewById(R.id.prodB_lb);
        ET_prodB_oz = findViewById(R.id.prodB_oz);
        ET_prodB_price = findViewById(R.id.prodB_price);
        ET_prodC_lb = findViewById(R.id.prodC_lb);
        ET_prodC_oz = findViewById(R.id.prodC_oz);
        ET_prodC_price = findViewById(R.id.prodC_price);
        TV_result = findViewById(R.id.textView_Result);
        TV_result.setText("");

        B_compare.setOnClickListener((view) -> {
            //Create variables of type double, to store values retrieved from the UI objects.
            double prodA_lb;
            double prodA_oz;
            double prodA_price;
            double prodB_lb;
            double prodB_oz;
            double prodB_price;
            double prodC_lb;
            double prodC_oz;
            double prodC_price;
            double prodA_unitprice = 0.0;
            double prodB_unitprice = 0.0;
            double prodC_unitprice = 0.0;
            //double min_unitprice;

            //Convert data in the form of EditTexts to Strings and store them in variable declared above.
            String str_prodA_lb = ET_prodA_lb.getText().toString();
            String str_prodA_oz = ET_prodA_oz.getText().toString();
            String str_prodA_price = ET_prodA_price.getText().toString();

            String str_prodB_lb = ET_prodB_lb.getText().toString();
            String str_prodB_oz = ET_prodB_oz.getText().toString();
            String str_prodB_price = ET_prodB_price.getText().toString();

            String str_prodC_lb = ET_prodC_lb.getText().toString();
            String str_prodC_oz = ET_prodC_oz.getText().toString();
            String str_prodC_price = ET_prodC_price.getText().toString();

            //Below if condition checks validity of inputs given to Product A.
            //Either all three fields (Price, weight in lbs or weight in oz can be present
            //Or a combination of the price and either of weight in lb or weight in oz
            if( (!str_prodA_lb.equals("") && !str_prodA_oz.equals("") && !str_prodA_price.equals("")) ||
                    (str_prodA_lb.equals("") && !str_prodA_oz.equals("") && !str_prodA_price.equals("")) ||
                    (!str_prodA_lb.equals("") && str_prodA_oz.equals("") && !str_prodA_price.equals(""))
            ) {
                try {
                    //If weight in lb or oz is not entered it is treated as 0.
                    prodA_lb = (str_prodA_lb.equals("")) ? 0.0 : Double.parseDouble(ET_prodA_lb.getText().toString());
                    prodA_oz = (str_prodA_oz.equals("")) ? 0.0 : Double.parseDouble(ET_prodA_oz.getText().toString());
                    prodA_price = (str_prodA_price.equals("")) ? 0.0 : Double.parseDouble(ET_prodA_price.getText().toString());

                    //Calculate unit price in Ounces by first converting pounds to ounces and adding up
                    //weight in pounds and weight in Ounces. Then divide price entered by total weight.
                    try {
                        prodA_unitprice = prodA_price / ((prodA_lb * 16) + prodA_oz);
                        //Round up price to the nearest cent.
                        prodA_unitprice = Math.ceil(prodA_unitprice * 100) / 100;
                        //Handle division by zero error, in case it arrives.
                        if (Double.isInfinite(prodA_unitprice)) {
                            prodA_unitprice = 0.0;
                        }
                    } catch (ArithmeticException ae) {
                        prodA_unitprice = 0.0;
                    }
                } catch (NumberFormatException nfe) {
                    //Catch block for addressing issues that arrive when user enters characters
                    //or special symbols instead of valid numbers.
                    Toast toast = Toast.makeText(getApplicationContext(),
                            "Please enter valid numbers for product A",
                            Toast.LENGTH_SHORT);
                    toast.show();
                    TV_result.setText("Invalid input for product A");
                    return;
                }
                //Below else if handles case where use might enter just the price and doesn't enter any weight
            } else if ( str_prodA_lb.equals("") && str_prodA_oz.equals("") && !str_prodA_price.equals("") ) {
                Toast toast = Toast.makeText(getApplicationContext(),
                        "Please enter weight in lbs or oz or both for Product A",
                        Toast.LENGTH_LONG);
                toast.show();
                TV_result.setText("Weight in lb and oz missing for Product A");
                return;
            }

            //Below if block is exactly identical to the one above, except this one is for product A.
            if( (!str_prodB_lb.equals("") && !str_prodB_oz.equals("") && !str_prodB_price.equals("")) ||
                    (str_prodB_lb.equals("") && !str_prodB_oz.equals("") && !str_prodB_price.equals("")) ||
                    (!str_prodB_lb.equals("") && str_prodB_oz.equals("") && !str_prodB_price.equals(""))
            ) {
                try {

                    prodB_lb = (str_prodB_lb.equals("")) ? 0.0 : Double.parseDouble(ET_prodB_lb.getText().toString());
                    prodB_oz = (str_prodB_oz.equals("")) ? 0.0 : Double.parseDouble(ET_prodB_oz.getText().toString());
                    prodB_price = Double.parseDouble(ET_prodB_price.getText().toString());

                    try {
                        prodB_unitprice = prodB_price / ((prodB_lb * 16) + prodB_oz);
                        prodB_unitprice = Math.ceil(prodB_unitprice * 100) / 100;
                        if (Double.isInfinite(prodB_unitprice)) {
                            prodB_unitprice = 0.0;
                        }

                    } catch (ArithmeticException ae) {
                        prodB_unitprice = 0.0;
                    }

                } catch (NumberFormatException nfe) {
                    Toast toast = Toast.makeText(getApplicationContext(),
                            "Please enter valid numbers for product B",
                            Toast.LENGTH_SHORT);
                    //toast.show();
                    TV_result.setText("Invalid input for product B");
                    return;
                }
            } else if (str_prodB_lb.equals("") && str_prodB_oz.equals("") && !str_prodB_price.equals("")) {
                Toast toast = Toast.makeText(getApplicationContext(),
                        "Please enter weight in lbs or oz or both for Product B",
                        Toast.LENGTH_LONG);
                toast.show();
                TV_result.setText("Weight in lb and oz missing for Product B");
                return;
            }

            //Below if block is exactly identical to the one above, except this one is for product C.
            if((!str_prodC_lb.equals("") && !str_prodC_oz.equals("") && !str_prodC_price.equals("")) ||
                    (str_prodC_lb.equals("") && !str_prodC_oz.equals("") && !str_prodC_price.equals("")) ||
                    (!str_prodC_lb.equals("") && str_prodC_oz.equals("") && !str_prodC_price.equals(""))
            ) {
                try {
                    prodC_lb = (str_prodC_lb.equals("")) ? 0.0 : Double.parseDouble(ET_prodC_lb.getText().toString());
                    prodC_oz = (str_prodC_oz.equals("")) ? 0.0 : Double.parseDouble(ET_prodC_oz.getText().toString());
                    prodC_price = Double.parseDouble(ET_prodC_price.getText().toString());

                    try {
                        prodC_unitprice = prodC_price / ((prodC_lb * 16) + prodC_oz);
                        prodC_unitprice = Math.ceil(prodC_unitprice * 100) / 100;
                        if (Double.isInfinite(prodC_unitprice)) {
                            prodC_unitprice = 0.0;
                        }
                    } catch (ArithmeticException ae) {
                        prodC_unitprice = 0.0;
                    }

                } catch (NumberFormatException nfe) {
                    Toast toast = Toast.makeText(getApplicationContext(),
                            "Please enter valid numbers for product C",
                            Toast.LENGTH_LONG);
                    toast.show();
                    TV_result.setText("Invalid input for product C");
                    return;
                }
            } else if (str_prodC_lb.equals("") && str_prodC_oz.equals("") && !str_prodC_price.equals("")) {
                Toast toast = Toast.makeText(getApplicationContext(),
                        "Please enter weight in lbs or oz or both for Product C",
                        Toast.LENGTH_LONG);
                toast.show();
                TV_result.setText("Weight in lb and oz missing for Product C");
                return;
            }

            //Below if block handles the case where user leaves all fields empty and presses Compare button.
            if(
                    (str_prodA_lb.equals("") && str_prodA_oz.equals("") && str_prodA_price.equals("")) &&
                    (str_prodB_lb.equals("") && str_prodB_oz.equals("") && str_prodB_price.equals("")) &&
                    (str_prodC_lb.equals("") && str_prodC_oz.equals("") && str_prodC_price.equals(""))
            ){
                Toast toast = Toast.makeText(getApplicationContext(),
                        "Please enter data for at least one product",
                        Toast.LENGTH_LONG);
                toast.show();
                TV_result.setText("Data for all products is missing");
                return;
            }

            //Declare and Initialise and array with unitprices calculated for all products.
            Double[] unitPrices = {prodA_unitprice, prodB_unitprice, prodC_unitprice};

            //Below lines are responsible for determining the minimum of all three unit prices.
            Double min_unitPrice = null;
            for(Double value : unitPrices) {
                if(value != null && !value.equals(0.0)) {
                    if(min_unitPrice==null || value<min_unitPrice) {
                        min_unitPrice = value;
                    }
                }
            }

            //Declare and variable of type StringBuilder.
            //Keep appending product names which have unit prices equal to the calculate
            //minimum unit price among all three unit prices.
            StringBuilder resultMessage = new StringBuilder("Best Buy: ");

            if(min_unitPrice == prodA_unitprice){
                resultMessage.append("Product A, ");
                //TV_result.setText("Best Buy: A");
            }
            if (min_unitPrice == prodB_unitprice) {
                resultMessage.append("Product B, ");
                //TV_result.setText("Best Buy: B");
            }
            if (min_unitPrice == prodC_unitprice) {
                resultMessage.append("Product C, ");
                //TV_result.setText("Best Buy: C");
            }

            //The '-2' here gets rid of the comma and space present at the end of the final resultMessage.
            resultMessage.setLength(resultMessage.length()-2);
            //Pass the value of resultMessage to actual UI component TV_result, to display result to the user.
            TV_result.setText(resultMessage);

            //Toast message displays the unit prices calculated for all three products,
            //based on which the Best Buy has been determined.
            Toast toast = Toast.makeText(getApplicationContext(),
                    "Unit prices per oz are: \n Product A: $" + prodA_unitprice + "\n Product B: $"+prodB_unitprice + "\n Product C: $" + prodC_unitprice,
                    Toast.LENGTH_LONG);
            toast.show();
            return;
        });
    }
}