//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        PomodoroTimer.start();
    }
}

class PomodoroTimer {

    public static void start() throws InterruptedException {
        int workTime = 25 * 60;      // 25 минут
        int shortBreak = 5 * 60;     // 5 минут
        int longBreak = 15 * 60;     // 15 минут
        int cycles = 4;              // количество рабочих интервалов перед длинным перерывом

        for (int i = 1; i <= cycles; i++) {
            System.out.println("=== Цикл " + i + " — Работа начинается! ===");
            countdown(workTime);

            System.out.println("=== Работа закончена! ===");

            if (i == cycles) {
                System.out.println("=== Длинный перерыв! (" + (longBreak / 60) + " минут) ===");
                countdown(longBreak);
            } else {
                System.out.println("=== Короткий перерыв! (" + (shortBreak / 60) + " минут) ===");
                countdown(shortBreak);
            }
        }

        System.out.println("=== Pomodoro завершён! Отличная работа! ===");
    }

    // Метод обратного отсчёта
    public static void countdown(int seconds) throws InterruptedException {
        while (seconds > 0) {
            int min = seconds / 60;
            int sec = seconds % 60;

            System.out.printf("%02d:%02d%n", min, sec);

            Thread.sleep(1000);
            seconds--;
        }

        System.out.println("Время вышло!\n");
    }
}
