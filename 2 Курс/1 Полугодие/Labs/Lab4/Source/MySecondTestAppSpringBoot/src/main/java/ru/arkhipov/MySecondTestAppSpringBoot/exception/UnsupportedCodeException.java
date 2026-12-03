package ru.arkhipov.MySecondTestAppSpringBoot.exception;


// 3. Создать своё собственное исключение
public class UnsupportedCodeException extends Exception {

    public UnsupportedCodeException(String message) { super(message); }
}
