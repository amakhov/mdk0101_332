package lambda_lesson.education;
/*
интерфейс без методов - интерфейс-маркер
интерфейс с одним абстрактным методом (кол-во default и
static методов значение не имееет) - функциональный интерфейс
 */


/*
интерфес Operation с абстрактным методом execute, который
принимает на вход два числа с плавающей точкой
 */
@FunctionalInterface
public interface Operation {
    double execute(double a, double b);
}
