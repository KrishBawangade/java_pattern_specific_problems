package binary_search;

public class SqrtX{

    public static int mySqrt(int x) {

        if(x<2){
            return x;
        }

        int l = 0;
        int h = x/2;

        int mid = l+(h-l)/2;

        while(l<=h){
            long sqr = (long) mid * mid;

            if(sqr == x){
                return mid;
            }else if(sqr>x){
                h = mid-1;
            }else{
                l = mid+1;
            }

            mid = l+(h-l)/2;
        }

        return h;
    }

    public static void main(String[] args){
        int x = 8;

        System.out.println(mySqrt(x));
    }
}