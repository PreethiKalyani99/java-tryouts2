class Home {
    int array[] = {1,2,3};
    public String openDoor() {
        return "Welcome";
    }

    public String closeDoor() {
        return "Bye!";
    }

    public void getValueFromArray () {
        System.out.println("get value from array");
    }
}

class House {
    public static void main(String a[]) {
        Home home = new Home();
        String bellSound = "";
        if(bellSound != "") {
            System.out.println(home.openDoor());
            return;
        }
        System.out.println(home.closeDoor());

    }
}