public class CallReference {
    
    public static void main(String[] args) {
       Random r=new Random(5,4);
         Random r1=new Random(r);
         Random r3=r;
    }

    public static void modifyArray(int[] array) {
        array[0] = 10; // This will affect the original array 'arr' in the main method
    }
}
class Random{
    int x,y;
    Random(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
    Random(Random r)
    {
        this.x=r.x;
        this.y=r.y;
    }

}