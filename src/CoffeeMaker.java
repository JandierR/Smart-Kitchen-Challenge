public class CoffeeMaker {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void brewCoffee2() {
        if (hasWorkToDo) {
            System.out.println("Coffee is being made");
        }else {
            System.out.println("The coffee machine is off");
        }
    }

}
