package sum;

public class SumNumbersInParallel extends Thread{

    int [] arr;
    Long sum = 0L;

    public SumNumbersInParallel(int [] arr) {
        this.arr = arr;
    }

    public SumNumbersInParallel(){}

    @Override
    public void run() {
        sumElements(arr);
    }

    public Long sumElements(int [] arr) {
        for(int i : arr) {
            sum +=i;
        }

        return sum;
    }

    public Long getSum() {
        return sum;
    }
}
