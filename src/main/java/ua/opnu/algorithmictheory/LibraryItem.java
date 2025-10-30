package ua.opnu.algorithmictheory;

import java.time.LocalDate;

public abstract class LibraryItem implements Searchable, Rentable, Displayable {
    protected String id;           // Унікальний ідентифікатор
    protected String title;        // Назва елемента
    protected int year;            // Рік видання
    protected boolean available;   // Чи доступний для оренди
    protected String rentedBy;     // Ким орендовано (null якщо вільний)
    protected LocalDate rentDate;  // Дата оренди

    public LibraryItem(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = true;
    }

    @Override
    public boolean rent(String userName) {
       if (!this.available) {
           return false;
       }

       this.available = false;
       this.rentedBy = userName;
       this.rentDate = LocalDate.now();

       return true;
    }

    @Override
    public boolean returnItem() {
        if (this.available) {
            return false;
        }

        this.available = true;
        this.rentedBy = null;
        this.rentDate = null;

        return true;
    }

    @Override
    public boolean isAvailable() {
        return this.available;
    }

    @Override
    public boolean matches(String query) {
        String lowerQuery = query.toLowerCase();
        return id.toLowerCase().contains(lowerQuery) ||
                title.toLowerCase().contains(lowerQuery);
    }

    abstract public String getType();

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getRentedBy() { return rentedBy; }
}
