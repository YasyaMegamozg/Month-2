package lesson01;

public class User {
    private String name;
    private String surname;
    private String familyName;
    private int dateOfBirth;
    private String email;

    public int getDateOfBirth(){
        return dateOfBirth;
    }

    public User(String name, String surname, String familyName, int dateOfBirth, String email) {
        this.name = name;
        this.surname = surname;
        this.familyName = familyName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
    }

    public void informationOfUser(){
        System.out.println("Фамилия: " + surname + "Имя: " + name + "Отчество: " + familyName);
        System.out.println("Год рождения: " + dateOfBirth);
        System.out.println("email: " + email);
    }

}




