public class Main {
    public static void main(String[] args) {
        Post post = new Post();
        post.birthdate = new FormDate();
        post.name = "Иван";
        post.surname = "Иванов";
        post.patronymic = "Иванович";
        post.passport = "4444 № 44444444";
        post.phone = "+7 (999)-999-99-99";
        post.birthdate.day = 13;
        post.birthdate.month = 6;
        post.birthdate.year = 1999;
        post.subscription = true;
    }
}