package com.example.mycalc;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CalcusController {

    @FXML
    private Label resultLabel;

    @FXML
    private Label expressionLabel;

    private void addText(String text) {
        String current = resultLabel.getText();

        if (current == null || current.equals("Wrong expression") || current.equals("Error")) {
            current = "";
        }

        resultLabel.setText(current + text);
    }

    @FXML protected void onZeroButtonClick() { addText("0"); }
    @FXML protected void onOneButtonClick() { addText("1"); }
    @FXML protected void onTwoButtonClick() { addText("2"); }
    @FXML protected void onThreeButtonClick() { addText("3"); }
    @FXML protected void onFourButtonClick() { addText("4"); }
    @FXML protected void onFiveButtonClick() { addText("5"); }
    @FXML protected void onSixButtonClick() { addText("6"); }
    @FXML protected void onSevenButtonClick() { addText("7"); }
    @FXML protected void onEightButtonClick() { addText("8"); }
    @FXML protected void onNineButtonClick() { addText("9"); }

    @FXML protected void onDotButtonClick() { addText("."); }
    @FXML protected void onAddButtonClick() { addText("+"); }
    @FXML protected void onSubtractButtonClick() { addText("-"); }
    @FXML protected void onMultiplyButtonClick() { addText("x"); }
    @FXML protected void onDivideButtonClick() { addText("÷"); }

    @FXML
    protected void onBackspaceButtonClick() {
        String current = resultLabel.getText();

        if (current != null && current.length() > 0) {
            resultLabel.setText(current.substring(0, current.length() - 1));
        }
    }

    @FXML
    protected void onClearButtonClick() {
        resultLabel.setText("");
    }

    @FXML
    protected void onClrButtonClick() {
        resultLabel.setText("");
        expressionLabel.setText("");
    }

    @FXML
    protected void onSquareRootButtonClick() {
        try {
            double number = Double.parseDouble(resultLabel.getText());
            expressionLabel.setText("√" + number);
            resultLabel.setText(formatResult(Math.sqrt(number)));
        } catch (Exception e) {
            resultLabel.setText("Error");
        }
    }

    @FXML
    protected void onReciprocalButtonClick() {
        try {
            double number = Double.parseDouble(resultLabel.getText());

            if (number == 0) {
                resultLabel.setText("Error");
                return;
            }

            expressionLabel.setText("1/" + number);
            resultLabel.setText(formatResult(1 / number));
        } catch (Exception e) {
            resultLabel.setText("Error");
        }
    }

    @FXML
    protected void onPercentButtonClick() {
        try {
            double number = Double.parseDouble(resultLabel.getText());
            expressionLabel.setText(number + "%");
            resultLabel.setText(formatResult(number / 100));
        } catch (Exception e) {
            resultLabel.setText("Error");
        }
    }

    @FXML
    protected void onFactorialButtonClick() {
        try {
            int number = Integer.parseInt(resultLabel.getText());

            if (number < 0) {
                resultLabel.setText("Error");
                return;
            }

            long answer = 1;

            for (int i = 1; i <= number; i++) {
                answer *= i;
            }

            expressionLabel.setText(number + "!");
            resultLabel.setText(String.valueOf(answer));
        } catch (Exception e) {
            resultLabel.setText("Error");
        }
    }

    @FXML
    protected void onEqualButtonClick() {
        try {
            String expression = resultLabel.getText();

            if (expression == null || expression.isEmpty()) {
                resultLabel.setText("Wrong expression");
                return;
            }

            double result;

            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                result = Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
            } else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                result = Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
            } else if (expression.contains("x")) {
                String[] parts = expression.split("x");
                result = Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
            } else if (expression.contains("÷")) {
                String[] parts = expression.split("÷");
                double secondNumber = Double.parseDouble(parts[1]);

                if (secondNumber == 0) {
                    resultLabel.setText("Error");
                    return;
                }

                result = Double.parseDouble(parts[0]) / secondNumber;
            } else {
                resultLabel.setText("Wrong expression");
                return;
            }

            expressionLabel.setText(expression);
            resultLabel.setText(formatResult(result));

        } catch (Exception e) {
            resultLabel.setText("Wrong expression");
        }
    }

    private String formatResult(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        }

        return String.valueOf(number);
    }
}