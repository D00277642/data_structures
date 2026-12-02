package CaProject.apps;
import CaProject.utils.MaxHeap;

public class TaskPrioritySystem {
    public static void main(String[] args){
        MaxHeap tasks = new MaxHeap();

        //Add task priorities
        tasks.insert(3);
        tasks.insert(8);
        tasks.insert(1);
        tasks.insert(10);
        tasks.insert(5);

        System.out.println("Processing tasks by priority:");

        //process the highest priority first
        while(!tasks.isEmpty()){
            System.out.println("Processing task with priority: "
                    + tasks.removeMax());
        }
    }
}