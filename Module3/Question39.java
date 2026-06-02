import java.lang.reflect.*;

class Sample {
    public void greet(String name) {
        System.out.println("Hello, " + name);
    }
}

public class Question39 {
    public static void main(String[] args) throws Exception {
        Class<?> cls = Class.forName("Sample");
        Object obj = cls.getDeclaredConstructor().newInstance();

        Method[] methods = cls.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println("Method: " + m.getName());
        }

        Method greetMethod = cls.getDeclaredMethod("greet", String.class);
        greetMethod.invoke(obj, "Hrishika");
    }
}
