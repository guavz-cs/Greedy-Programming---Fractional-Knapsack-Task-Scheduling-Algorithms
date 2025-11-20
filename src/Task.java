public class Task {
    public String name;
    public int startTime;
    public int endTime;
    boolean Assigned;

    public Task(String name, int startTime, int endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        Assigned = false;
    }

    public void setAssigned(boolean assigned){
        Assigned = true;
    }

    public int getStartTime(){
        return this.startTime;
    }

    public int getEndTime(){
        return this.endTime;
    }

    public String getName(){
        return this.name;
    }

    public void setEndTime(int endTime) {
        this.endTime = endTime;
    }

    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void display(){
        System.out.println(this.name + ", " + this.startTime + ", " + this.endTime);
    }
}
