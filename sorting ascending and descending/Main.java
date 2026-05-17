import java.util.*;
class Main
{
    public static void main(String[] args)
    {
        LinkedList<Integer> obj=new LinkedList();
        Scanner sc=new Scanner(System.in);
         int n,i;
         n=sc.nextInt();
         for(i=0;i<n;i++)
         {
          obj.add(sc.nextInt());   
         }
         obj.addFirst(100);
         obj.addLast(1000);
         obj.add(4,5);
         System.out.print("ascendingorder");
         Collections.sort(obj);
         System.out.println(obj);
          System.out.print("descendingorder");
         Collections.sort(obj, Collections.reverseOrder());
        System.out.println(obj);
        
    }
}
