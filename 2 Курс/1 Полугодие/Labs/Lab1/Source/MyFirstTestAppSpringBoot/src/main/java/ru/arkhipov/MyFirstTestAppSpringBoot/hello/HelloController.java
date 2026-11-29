package ru.arkhipov.MyFirstTestAppSpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


// Импорты для выполнения дополнительного функционала
import java.util.ArrayList;
import java.util.HashMap;



@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name",
            defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }


    // 1. Записываем значение аргумента в список
    private ArrayList<String> arrayList;

    @GetMapping("/update-array")
    public void updateArrayList(@RequestParam(value = "s") String s) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }

        arrayList.add(s);
    }

    // 2. Возвращаем все элементы хранящиеся в списке
    @GetMapping("/show-array")
    public String showArrayList() {
        if (arrayList == null || arrayList.isEmpty()) {
            return "Список пуст";
        } else {
            return arrayList.toString();
        }
    }


    // 3. Записываем значение аргумента в хэшмап (Так как тут не указан принцип назначения ключа, то буду выдавать их по порядковому номеру)
    private HashMap<Integer, String> hashMap;

    @GetMapping("/update-map")
    public void updateHashMap(@RequestParam(value = "s") String s) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }

        hashMap.put(hashMap.size(), s);
    }

    // 4. Возвращаем все элементы хранящиеся в хэшмапе
    @GetMapping("/show-map")
    public String showHashMap() {
        if (hashMap == null || hashMap.isEmpty()) {
            return "HashMap пуст";
        } else {
            return hashMap.toString();
        }
    }


    //5. Возвращает текст в котором указано количество элементов в списке и хэшмапе
    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        int arrayLength = 0;
        int mapLength = 0;

        if (arrayList != null) {
            arrayLength = arrayList.size();
        }

        if (hashMap != null) {
            mapLength = hashMap.size();
        }

        return String.format("ArrayList: %d, HashMap: %d",
                arrayLength, mapLength);
    }

}   


