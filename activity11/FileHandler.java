package activity11;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.google.gson.typeadapters.RuntimeTypeAdapterFactory;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "employees.json";

    private static Gson getGson() {
        // This is the specific tool from gson-extras you needed
        RuntimeTypeAdapterFactory<Employee> adapter = RuntimeTypeAdapterFactory
            .of(Employee.class, "type", true)
            .registerSubtype(SalariedEmployee.class, EmployeeType.SALARIED.name())
            .registerSubtype(HourlyEmployee.class, EmployeeType.HOURLY.name());

        return new GsonBuilder().registerTypeAdapterFactory(adapter).setPrettyPrinting().create();
    }

    public static void saveEmployees(ArrayList<Employee> list) {
        try (Writer writer = new FileWriter(FILE_NAME)) {
            getGson().toJson(list, writer);
        } catch (IOException e) {
            System.out.println("Save Error: " + e.getMessage());
        }
    }

    public static ArrayList<Employee> loadEmployees() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try (Reader reader = new FileReader(FILE_NAME)) {
            return getGson().fromJson(reader, new TypeToken<List<Employee>>(){}.getType());
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}