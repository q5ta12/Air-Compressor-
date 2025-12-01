abstract class Compressor {

    private String name;
    private String model;
    private String location;
    private int runningHours;

    public Compressor(String name, String model, String location, int runningHours) {
        this.name = name;
        this.model = model;
        this.location = location;
        this.runningHours = runningHours;
    }

    public String getName() { return name; }
    public String getModel() { return model; }
    public String getLocation() { return location; }
    public int getRunningHours() { return runningHours; }

    public void setRunningHours(int runningHours) {
        if (runningHours >= 0)
            this.runningHours = runningHours;
    }

    public abstract void performMaintenance(int currentHours, int currentMonths);
}