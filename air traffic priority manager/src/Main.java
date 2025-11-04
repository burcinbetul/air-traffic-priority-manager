//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TowerControl control = new TowerControl();
        control.addFlight("TK101","normal");
        control.addFlight("LH400","normal");
        control.addFlight("AF999","emergency");
        control.addFlight("AC123","emergency");
        control.addFlight("PE555","normal");
        control.showQueue();
        control.grantLandingPermission();
        control.grantLandingPermission();
        control.grantLandingPermission();
        control.showQueue();


    }
}