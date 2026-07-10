
package OOP.example.Generics;

public class InventoryItem <T> {

  private T id;
  private String name;
  private Double price;

  public InventoryItem(T id, String name) {
    this.id = id;
    this.name = name;
  }

  public T getId() {
    return id;
  }

  public void setId(T id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Override
  public String toString() {
    return "InventoryItem{" +
        "id=" + id +
        ", name='" + name + '\'' +
        '}';
  }
}
