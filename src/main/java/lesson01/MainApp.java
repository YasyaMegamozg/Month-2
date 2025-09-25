package lesson01;

public class MainApp {
    public static void main(String[] args) {
        User[] user = new User [10];

        user[0] = new User ("Ваня ", "Иванов ", "Иванович ", 1950 ,"Ivan2000@gmail.com");
        user[1] = new User ("Саша ", "Александров ", "Александрович ", 1960 ,"Sasha2000@gmail.com");
        user[2] = new User ("Петя ", "Петров ", "Петрович ", 1980 ,"Petya1996@gmail.com");
        user[3] = new User ("Джун ", "Ким ", "Нам ", 1994 ,"rkive@gmail.com");
        user[4] = new User ("Джин ", "Ким ", "Сок ", 1992 ,"jin@gmail.com");
        user[5] = new User ("Юн ", "Мин ", "Ги ", 1993 ,"agustd@gmail.com");
        user[6] = new User ("Сок ", "Чон ", "Хо ", 1994 ,"uarmyhope@gmail.com");
        user[7] = new User ("Мин ", "Пак ", "Чи ", 1995 ,"jm@gmail.com");
        user[8] = new User ("Хен ", "Ким ", "Тэ ", 1995 ,"thv@gmail.com");
        user[9] = new User ("Гук ", "Чон ", "Чон ", 1997 ,"mnijungkook@gmail.com");

        int currentYear = 2025;

        System.out.println("Пользователи старше 40 лет: ");
        for (int i = 0; i < user.length; i++) {
            int age = currentYear - user[i].getDateOfBirth();
            if (age > 40) {
                user[i].informationOfUser();
            }
        }
    }
}
