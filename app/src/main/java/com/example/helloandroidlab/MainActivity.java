package com.example.helloandroidlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Khai báo biến ở đầu class MainActivity
    private TextView textViewResult;
    private Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    private Button buttonPlus, buttonMinus, buttonMul, buttonDiv, buttonEqual, buttonDel;

    private String operand1 = "";
    private String operand2 = "";
    private String operator = "";
    private boolean isNewOp = true; // Để kiểm tra xem có nên bắt đầu một toán hạng mới không

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        textViewResult = findViewById(R.id.textViewResult);
        textViewResult.setText("0"); // Khởi tạo giá trị ban đầu

        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);

        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMul = findViewById(R.id.buttonMul);
        buttonDiv = findViewById(R.id.buttonDiv);
        buttonEqual = findViewById(R.id.buttonEqual);
        buttonDel = findViewById(R.id.buttonDel);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Thiết lập OnClickListener cho các nút số
        View.OnClickListener numberClickListener = view -> {
            Button b = (Button) view;
            if (textViewResult.getText().toString().equals("Error")) {
                textViewResult.setText("0");
            }
            if (isNewOp) {
                // Nếu là phép toán mới và textview đang là "0" hoặc rỗng thì gán thẳng, ngược lại thì append
                if (textViewResult.getText().toString().equals("0") || textViewResult.getText().toString().isEmpty()){
                    textViewResult.setText(b.getText().toString());
                } else {
                    // Trường hợp có kết quả trước đó, nhấn số mới sẽ ghi đè
                    if (!operator.isEmpty() && operand1.equals(textViewResult.getText().toString())){
                        textViewResult.setText(b.getText().toString());
                    } else {
                        textViewResult.append(b.getText().toString());
                    }
                }
                isNewOp = false;
            } else {
                String currentText = textViewResult.getText().toString();
                if (currentText.equals("0") && b.getText().toString().equals("0")) {
                    return;
                }
                if (currentText.equals("0") && !b.getText().toString().equals("0")) {
                    textViewResult.setText(b.getText().toString());
                } else {
                    textViewResult.append(b.getText().toString());
                }
            }
        };

        button0.setOnClickListener(numberClickListener);
        button1.setOnClickListener(numberClickListener);
        button2.setOnClickListener(numberClickListener);
        button3.setOnClickListener(numberClickListener);
        button4.setOnClickListener(numberClickListener);
        button5.setOnClickListener(numberClickListener);
        button6.setOnClickListener(numberClickListener);
        button7.setOnClickListener(numberClickListener);
        button8.setOnClickListener(numberClickListener);
        button9.setOnClickListener(numberClickListener);

        // Thiết lập OnClickListener cho các nút toán tử
        View.OnClickListener operatorClickListener = view -> {
            Button b = (Button) view;
            if (!textViewResult.getText().toString().isEmpty() && !textViewResult.getText().toString().equals("Error")) {
                // Nếu người dùng nhấn toán tử liên tiếp, cập nhật toán tử
                if (!operand1.isEmpty() && isNewOp && !operator.isEmpty()) {
                    operator = b.getText().toString();
                    return;
                }

                if (!operator.isEmpty() && !isNewOp) {
                    calculateResult();
                    if (textViewResult.getText().toString().equals("Error")) {
                        return;
                    }
                }
                operand1 = textViewResult.getText().toString();
                operator = b.getText().toString();
                isNewOp = true;
            }
        };

        buttonPlus.setOnClickListener(operatorClickListener);
        buttonMinus.setOnClickListener(operatorClickListener);
        buttonMul.setOnClickListener(operatorClickListener);
        buttonDiv.setOnClickListener(operatorClickListener);

        // Thiết lập OnClickListener cho nút "="
        buttonEqual.setOnClickListener(view -> {
            if (!textViewResult.getText().toString().isEmpty() &&
                    !textViewResult.getText().toString().equals("Error") &&
                    !operator.isEmpty() &&
                    !operand1.isEmpty() &&
                    !isNewOp) { // Phải đang nhập operand2 thì mới tính
                calculateResult();
                operator = ""; // Reset operator sau khi nhấn "="
            }
        });

        // Thiết lập OnClickListener cho nút "DEL"
        buttonDel.setOnClickListener(view -> {
            textViewResult.setText("0");
            operand1 = "";
            operand2 = "";
            operator = "";
            isNewOp = true;
        });
    }

    private void calculateResult() {
        if (operand1.isEmpty() || operator.isEmpty() || textViewResult.getText().toString().isEmpty() || textViewResult.getText().toString().equals("Error")) {
            return;
        }

        operand2 = textViewResult.getText().toString();
        //Kiểm tra nếu operand2 rỗng (ví dụ nhấn 5 * =) thì coi operand2 = operand1
        if (operand2.isEmpty()) {
            operand2 = operand1;
        }

        double num1, num2;
        try {
            num1 = Double.parseDouble(operand1);
            num2 = Double.parseDouble(operand2);
        } catch (NumberFormatException e) {
            textViewResult.setText("Error");
            resetCalculatorState();
            return;
        }

        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "x":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    textViewResult.setText("Error");
                    resetCalculatorState();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                textViewResult.setText("Error");
                resetCalculatorState();
                return;
        }

        if (result == (long) result) {
            textViewResult.setText(String.format("%d", (long) result));
        } else {
            textViewResult.setText(String.format("%s", result));
        }

        operand1 = textViewResult.getText().toString(); // Kết quả trở thành toán hạng 1 cho phép tính tiếp theo
        // operator không reset ở đây, nó sẽ được cập nhật bởi nút toán tử hoặc reset bởi nút "="
        operand2 = "";
        isNewOp = true;
    }

    private void resetCalculatorState(){
        operand1 = "";
        operand2 = "";
        operator = "";
        isNewOp = true;
    }
}