import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args){
        System.out.println();
        PartA();
        PartB();
    }

    /**
     * This method reads items from a text file and executes the Fractional knapsack solution for part A.
     */
    public static void PartA(){
        System.out.println("---------- Cargo Logistics: Fractional Knapsack ----------");
        ArrayList<Item> items = new ArrayList<Item>();
        try {
            BufferedReader br  = new BufferedReader(new FileReader("items.txt"));
            String line = br.readLine();
            while (line != null) {
                String[] values = line.split(",");
                items.add(new Item(values[0], Double.parseDouble(values[1]), Double.parseDouble(values[2])));
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        final double maxWeight = 35;
        ArrayList<Item> itemsInShuttle = FractionalKnapsack(items, maxWeight);
        double totalWeight = 0, totalBenefit = 0;
        for (Item item : itemsInShuttle) {
            totalWeight += item.getWeight();
            totalBenefit += item.getBenefit();
        }
        System.out.println("Total weight: " + totalWeight);
        System.out.println("Total benefit: " + totalBenefit);
        System.out.println();
        System.out.println("The shuttle loaded the following items in these quantities:");
        for (Item item : itemsInShuttle) {
            System.out.println(item.getName() + " \t" + item.getWeightTaken());
        }
        System.out.println();
    }

    /**
     * This method reads tasks from a text file into an arraylist and executes the Task Scheduling solution for Part B.
     */
    public static void PartB(){
        System.out.println("---------- Astronaut Task Coordination: Task Scheduling ----------");
        System.out.println();
        ArrayList<Task> tasks = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("tasks.txt"));
            String line = br.readLine();
            while (line != null) {
                String[] values = line.split(",");
                tasks.add(new Task(values[0], Integer.parseInt(values[1]), Integer.parseInt(values[2])));
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ArrayList<ArrayList<Task>> teams = TaskSchedule(tasks);
        System.out.println("Minimum number of astronaut teams required: " + teams.size());
        System.out.println();
        for(ArrayList<Task> team : teams){
            System.out.print("Team " + (teams.indexOf(team) + 1) + ": " );
            for(Task task : team){
                if(team.indexOf(task) != team.size() - 1){
                    System.out.print(task.getName() + " (" + task.getStartTime() + " - " + task.getEndTime() + "), ");
                } else {
                    System.out.print(task.getName() + " (" + task.getStartTime() + " - " + task.getEndTime() + ") ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Algorithm 10.3
     * @param items - List of items that can be loaded in the shuttle.
     * @param weight - maximum weight the shuttle can load.
     * @return List of loaded items with their loaded weights.
     */
    public static ArrayList<Item> FractionalKnapsack(ArrayList<Item> items, double weight){
        ArrayList<Item> itemsLoaded = new ArrayList<>();
        double totalWeight = 0;
        items.sort((a, b) -> Double.compare(b.getValueIndex(), a.getValueIndex()));
        int i = 0;
        while (totalWeight < weight && !items.isEmpty()) {
            Item cur = items.remove(0);
            double weightTaken = Math.min(cur.getWeight(), weight - totalWeight);
            totalWeight += weightTaken;
            cur.setWeightTaken(weightTaken);
            itemsLoaded.add(cur);
        }
        return itemsLoaded;
    }

    /**
     * Algorithm 10.6
     * @param tasks - List of tasks that need to be completed.
     * @return List of teams with the list of tasks they will each complete.
     */
    public static ArrayList<ArrayList<Task>> TaskSchedule(ArrayList<Task> tasks){
        ArrayList<ArrayList<Task>> teams = new ArrayList<>();
        tasks.sort((a, b) -> Integer.compare(a.startTime, b.startTime));
        while(!tasks.isEmpty()){
            Task cur = tasks.get(0);
            if(teams.isEmpty()){
                ArrayList<Task> newTeam = new ArrayList<>();
                newTeam.add(cur);
                teams.add(newTeam);
                cur.setAssigned(true);
            } else{
                for(ArrayList<Task> team : teams){
                    Task lastAssigned = team.get(team.size() - 1);
                    if(cur.getStartTime() >= lastAssigned.getEndTime()){
                        team.add(cur);
                        cur.setAssigned(true);
                        break;
                    }
                }
            }
            if(!cur.Assigned){
                ArrayList<Task> newTeam = new ArrayList<>();
                newTeam.add(cur);
                teams.add(newTeam);
                cur.setAssigned(true);
            }
            tasks.remove(0);
        }

        return teams;
    }

}