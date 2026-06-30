package TwoPoi;

public class Twop {
    public static void main(String[] args) {
        int a[]={1,2,2,3,3,3,4,5,7,8,9,62,67,477};
        int s=0,e=a.length-1;

        int pair=111;
        while (s<e){
            if(pair<a[s]+a[e]){
                e--;
            } else if (pair>a[s]+a[e]) {
                s++;
            } else if(pair==a[s]+a[e]){
                System.out.println("pairs are" + a[s]+" " + a[e]);
                s++;
                e--;
            } else {
                System.out.println("found no pairs");
                break;
            }
        }


    }
}
