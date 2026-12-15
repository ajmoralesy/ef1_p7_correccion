package ec.edu.uce.pa.grupo.p2;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class Main implements io.quarkus.runtime.QuarkusApplication {


    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }
    @Override
    public int run(String... args) throws Exception {
        return 0;
    }

}
