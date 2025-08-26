package hr.tvz.javaIgra;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionDocGenerator {

    private static final String OUTPUT_FILE = "documentation.txt";

    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter(OUTPUT_FILE)) {
            System.out.println("🔍 Generating documentation...");

            Class<?>[] classes = {
                    GameController.class,
                    GameState.class,
                    Player.class,
                    Board.class,
                    MainMenuController.class,
                    GameApplication.class
            };

            for (Class<?> clas : classes) {
                writer.write("=======================================\n");
                writer.write("📌 Class: " + clas.getName() + "\n");
                writer.write("=======================================\n");

                Field[] fields = clas.getDeclaredFields();
                writer.write("\n🔹 Fields:\n");
                for (Field field : fields) {
                    writer.write("   - " + field.getType().getSimpleName() + " " + field.getName() + "\n");
                }

                Constructor<?>[] constructors = clas.getDeclaredConstructors();
                writer.write("\n🔹 Constructors:\n");
                for (Constructor<?> constructor : constructors) {
                    writer.write("   - " + constructor.toString() + "\n");
                }

                Method[] methods = clas.getDeclaredMethods();
                writer.write("\n🔹 Methods:\n");
                for (Method method : methods) {
                    writer.write("   - " + method.getReturnType().getSimpleName() + " " + method.getName() + "()\n");
                }

                writer.write("\n\n");
            }

            System.out.println("Documentation generated successfully in " + OUTPUT_FILE);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to generate documentation.");
        }
    }
}
