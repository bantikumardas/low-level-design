package ImportantAlgorithm.BinaryIndexedTree;

public class BIT {
    int[] bit;
    int n;
    public BIT(int n){
        this.bit=new int[n+1];
        this.n=n+1;
    }

    public void add(int index,int val){
        if(index<=0){
            throw  new IllegalArgumentException("index out of range");
        }
        while(index<n){
            bit[index]+=val;
            index+=(index&(-index));
        }
    }
    public int getSum(int index){
        int sum=0;
        while(index>0){
            sum+=bit[index];
            index-=(index&(-index));
        }
        return sum;
    }

}
