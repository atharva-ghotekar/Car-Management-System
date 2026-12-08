
public class ApplicationStart {
    public static void main(String[] args) {
        //for without stream 
        Car.optionsWithoutStram();
        System.out.println();
        Car.sortAscending();
        Car.sortDesending();
        //for stream oprations
        Car.optionUsingStream();
    }
}
