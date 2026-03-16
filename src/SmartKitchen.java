public class SmartKitchen {
    private CoffeeMaker brewMaster1;
    private Refrigerator iceBox;
    private DishWasher dishWasher;
    private Toaster toastBread;

    public SmartKitchen() {
        brewMaster1 = new CoffeeMaker();
        iceBox = new Refrigerator();
        dishWasher = new DishWasher();
        toastBread = new Toaster();
    }



    public void setKitchenState(boolean coffeeFlag, boolean fridgeFlag,
                                boolean dishWasherFlag, boolean toasterFlag) {
        brewMaster1.setHasWorkToDo(coffeeFlag);
        iceBox.setHasWorkToDo(fridgeFlag);
        dishWasher.setHasWorkToDo(dishWasherFlag);
        toastBread.setHasWorkToDo(toasterFlag);
    }

    public void doKitchenWork() {
        brewMaster1.brewCoffee2();
        iceBox.orderFood();
        dishWasher.doDishes();
        toastBread.toastingBread();
    }
}





