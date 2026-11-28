package example;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;
public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        String title = StringUtils.capitalize("calculator");
        System.out.println(title);
        System.out.println(calculator.add(2, 3));
    }
}
