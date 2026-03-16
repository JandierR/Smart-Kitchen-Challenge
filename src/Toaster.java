public class Toaster {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void toastingBread() {
        if(hasWorkToDo){
            System.out.println("The bread is being toasted");
        }else{
            System.out.println("The toaster is off");
        }
    }

}
