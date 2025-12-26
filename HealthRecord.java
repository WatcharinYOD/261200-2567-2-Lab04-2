public class HealthRecord {
    private int height;
    private static int countor = 0;
    private static int averageHeight;
    private static final int MIN_PERMITTED_HEIGHT = 50;
    private static final int MAX_PERMITTED_HEIGHT = 175;
    private static final int DEFAULT_HEIGHT = 100;

    // TODO: 1 Think about the initial value for maximum and minimum height
    private static int tallestHeight = MIN_PERMITTED_HEIGHT ;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT ;

    public HealthRecord(int height) {
        setHeight(height);
        getCountor();
        getAverageHeight();
    }

    public static int getCountor(){
        return countor++;
    }
    public void setHeight(int height) {

        // TODO: 2 Check if the input height falls within the permitted range
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
            if (this.height > tallestHeight && this.height < MAX_PERMITTED_HEIGHT) {
                tallestHeight = this.height;
            }
            if (this.height < shortestHeight && this.height > MIN_PERMITTED_HEIGHT){
                shortestHeight = this.height;
            }

        } else {
            this.height = DEFAULT_HEIGHT;
        }
        // TODO: 3 Update the tallest and shortest height

        averageHeight = averageHeight + this.height;
    }

    public int getHeight() {
        return height;
    }

    public static int getTallestHeight() {
        return HealthRecord.tallestHeight;
    }

    public static int getShortestHeight() {
        return HealthRecord.shortestHeight;
    }


    public static int getAverageHeight(){
        return HealthRecord.averageHeight;
    }

    public void displayDetails() {
        System.out.println("Height (cm): " + getHeight());
    }
    public static void displayClassDetails() {
        System.out.println("The tallest height (cm): " + getTallestHeight());
        System.out.println("The shortest height (cm): " + getShortestHeight());
        System.out.println("The average height (cm): "+ getAverageHeight()/getCountor());
    }
}
