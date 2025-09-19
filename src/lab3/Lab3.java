package lab3;
import java.util.Stack;
public class Lab3 {
    private String[] arr;
    private int capacity;
    private int top;
    public Lab3(int size){
        this.arr = new String[size];
        this.capacity = size;
        this.top = -1;
    }
    
    public boolean isEmpty(){
        return top == -1;
    }
    public boolean isFull(){
        return top == capacity -1;
    }
    
    public void push(String x){
        if (isFull()){
            System.out.println("Stack Overflow");
            return;
        }
        System.out.println("Inserting " + x);
        arr[++top] = x;
    }
    
    public String pop(){
        if (isEmpty()){
            System.out.println("Stack Underflow");
            return "null";
        }
        return arr[top--];
    }
    
    public int size(){
        return top + 1;
    }
    
    public String printStack(){
        String display = "";
        for (int i = 0;i <= top;i++){
            display += arr[i] + " ";
        }
        return display;
    }  
}
