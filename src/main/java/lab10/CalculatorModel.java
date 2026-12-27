package lab10;

import java.math.BigDecimal;
import java.math.MathContext;

/** Логика калькулятора: действия выполняются последовательно, без приоритетов. */
public class CalculatorModel {
    private static final int MAX_LENGTH = 16;
    private BigDecimal acc;          // накопленный результат
    private char op;                 // ожидающая операция, 0 - нет
    private String entry = "";       // набираемое число
    private boolean fresh;           // entry содержит результат после "="
    private String error = "";

    public void input(char c) {
        error = "";
        if (c >= '0' && c <= '9') digit(c);
        else if (c == '.' || c == ',') point();
        else if (c == '-' && entry.isEmpty()) entry = "-";   // знак числа
        else if ("+-*/".indexOf(c) >= 0) operator(c);
        else if (c == '=') equalsPressed();
    }

    private void startNew() {
        if (fresh) { entry = ""; fresh = false; }
    }

    private void digit(char c) {
        startNew();
        if (entry.length() >= MAX_LENGTH) return;
        if (entry.equals("0") || entry.equals("-0")) entry = entry.substring(0, entry.length() - 1);
        entry += c;
    }

    private void point() {
        startNew();
        if (entry.contains(".") || entry.length() >= MAX_LENGTH) return;
        if (entry.isEmpty() || entry.equals("-")) entry += "0";
        entry += ".";
    }

    private void operator(char c) {
        if (entry.equals("-")) return;
        if (entry.isEmpty()) {
            if (acc != null) op = c;             // замена операции
            return;
        }
        if (!apply()) return;
        op = c;
        entry = "";
        fresh = false;
    }

    private void equalsPressed() {
        if (op == 0 || entry.isEmpty() || entry.equals("-") || !apply()) return;
        entry = format(acc);
        acc = null;
        op = 0;
        fresh = true;
    }

    private boolean apply() {
        BigDecimal value = new BigDecimal(entry);
        if (op == 0) { acc = value; return true; }
        if (op == '/' && value.signum() == 0) {
            clear();
            error = "Ошибка: деление на ноль";
            return false;
        }
        MathContext mc = MathContext.DECIMAL64;
        acc = switch (op) {
            case '+' -> acc.add(value, mc);
            case '-' -> acc.subtract(value, mc);
            case '*' -> acc.multiply(value, mc);
            default -> acc.divide(value, mc);
        };
        return true;
    }

    public void toggleSign() {
        error = "";
        entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
    }

    public void backspace() {
        error = "";
        if (fresh) { entry = ""; fresh = false; }
        else if (!entry.isEmpty()) entry = entry.substring(0, entry.length() - 1);
        else { op = 0; if (acc != null) entry = format(acc); acc = null; }
    }

    public void clear() {
        acc = null; op = 0; entry = ""; fresh = false; error = "";
    }

    private static String format(BigDecimal v) {
        if (v.signum() == 0) return "0";
        BigDecimal s = v.stripTrailingZeros();
        return Math.abs(s.precision() - s.scale()) < 20 ? s.toPlainString() : s.toString();
    }

    public String display() { return entry.isEmpty() ? "0" : entry; }

    public String status() {
        if (!error.isEmpty()) return error;
        return acc == null ? "" : format(acc) + " " + op;
    }
}
