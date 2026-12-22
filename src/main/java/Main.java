import model.Cinema;

public class Main {
    //da cancellare e sostituire con i service
    static void exec()
    {
        Cinema c1= new Cinema("CineMax", 100);
        System.out.println(c1.toString());
    }

    public static void main(String[] args) {
        System.out.println("Progetto Cinema avviato!");
        exec();




    }
}
