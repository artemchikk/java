package builder.model;

public class Pizza {
    private String dough;
    private String sauce;
    private boolean hasCheese;

    public void setDough(String dough) { this.dough = dough; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void setHasCheese(boolean hasCheese) { this.hasCheese = hasCheese; }

    @Override
    public String toString() {
        return "Тесто: " + dough + ", Соус: " + sauce + ", Сыр: " + hasCheese + "";
    }
}
