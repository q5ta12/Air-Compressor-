class Maintenance extends Compressor {

    private int oilDuration;      // كل كم ساعة تغير الزيت
    private int filterDuration;   // كل كم ساعة تغير الفلتر
    private int annualMonths;     // كل كم شهر فحص سنوي

    public Maintenance(String name, String model, String location,
                       int runningHours, int oilDuration,
                       int filterDuration, int annualMonths) {

        super(name, model, location, runningHours);
        this.oilDuration = oilDuration;
        this.filterDuration = filterDuration;
        this.annualMonths = annualMonths;
    }

    @Override
    public void performMaintenance(int currentHours, int currentMonths) {

        System.out.println("=== Maintenance for " + getName() + " (" + getModel() + ") ===");

        int usedHours = currentHours - getRunningHours();

        // صيانة الزيت
        System.out.println("\n[Oil Check]");
        if (usedHours >= oilDuration)
            System.out.println("Time to change oil! Hours used: " + usedHours);
        else
            System.out.println("Oil is OK. Hours used: " + usedHours);


        // صيانة الفلتر
        System.out.println("\n[Filter Check]");
        if (usedHours >= filterDuration)
            System.out.println("Time to change filter! Hours used: " + usedHours);
        else
            System.out.println("Filter is OK. Hours used: " + usedHours);


        // صيانة سنوية
        System.out.println("\n[Annual Check]");
        if (currentMonths >= annualMonths)
            System.out.println("Annual maintenance required!");
        else
            System.out.println("Annual check is not required yet.");

        System.out.println();
    }
}