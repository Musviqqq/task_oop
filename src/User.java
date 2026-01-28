import java.io.Serial;
import java.io.Serializable;
import java.util.function.Supplier;

public class User{
    private  String name;
    private String email;



    public User(String name, String email) {
        this.name = name;
        this.email = email;


    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +

                '}';
    }


}
