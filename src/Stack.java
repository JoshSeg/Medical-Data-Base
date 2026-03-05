public class Stack <T> {
    private int stackPointer = 0;
    private Object [] Stack = new Object[10000];

    public void push(T element){
        Stack[stackPointer] = element;
        stackPointer++;
    }

    @SuppressWarnings("unchecked")
    public T pop(){
        if (stackPointer == 0){
            return null;
        }

        else {
            return (T)Stack[--stackPointer];
        }
    }

    public void empty(){
        while(stackPointer != 0){
            Stack[stackPointer--]= null;
        }
    }
}
