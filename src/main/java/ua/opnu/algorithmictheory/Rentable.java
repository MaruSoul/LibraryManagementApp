package ua.opnu.algorithmictheory;

public interface Rentable {
    boolean rent(String userName); // - орендує елемент для користувача, повертає true якщо успішно
    boolean returnItem();          // - повертає елемент з оренди, повертає true якщо успішно
    boolean isAvailable();         // - повертає true, якщо елемент доступний для оренди
}
