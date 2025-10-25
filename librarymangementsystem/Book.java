package librarymangementsystem;

public class Book {
    private Integer serialNumber;
    private String name;
    private String authorName;
    private Integer quantity;

    public Integer getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(Integer serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Book{" +
                "serialNumber=" + serialNumber +
                ", name='" + name + '\'' +
                ", authorName='" + authorName + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
