package edu.course.lab07;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class UpperRegisterDelator {
    
    public ArrayList<String> convertToUpperCase(ArrayList<String> list) {
        return list.stream()
            .filter(element -> !element.isEmpty()) //Фильтрует строки по непустым
            .map(element -> element.toUpperCase()) //Изменяет содержание всех элементов на заглавное
            .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())) //Используем дефолт-методы интерфейса Компаратора comparingInt, naturalOrder, thenComparing
            .collect(Collectors.toCollection(ArrayList::new)); //Collectors собирает новый изменяемый список при помощи ссылки на метод new
    }

}
