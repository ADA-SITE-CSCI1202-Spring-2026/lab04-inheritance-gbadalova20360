public class MathDemo {

    public static int min(int a,int b){
        return (a<b?a:b);
    }
    public static int max(int a,int b){
        return (a>b?a:b);
    }
    public static int sum(int[] args){
        int s=0;
        for (int x:args){
            s=s+x;
        }
        return s;
    }


}
