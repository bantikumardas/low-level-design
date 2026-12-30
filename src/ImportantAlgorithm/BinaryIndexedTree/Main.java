package ImportantAlgorithm.BinaryIndexedTree;

public class Main {

    public static void main(String[] args) {
        System.out.println("Binary Indexed Tree");
            int[] ar=new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,17,18,19,20};
            int sum=getRageSum(4,10, ar);
            System.out.println("sum="+sum +" from : "+ar[4]+" to : "+ar[10]);
    }
    public  static int getRageSum(int l, int r, int[] nums){
        int n=nums.length;
        BIT bit=new BIT(n);
        for(int i=0;i<nums.length;i++){
            bit.add(i+1, nums[i]);
        }
        return bit.getSum(r+1)-bit.getSum(l);
    }
}


