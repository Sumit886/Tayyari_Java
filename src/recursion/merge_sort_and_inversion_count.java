package recursion;

public class merge_sort_and_inversion_count {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,-1};
        mergesort(arr);
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
    public static void mergesort(int[] arr) {
        int n =arr.length;
        if(n==1)return;
        int[] a=new int[n/2];
        int[] b=new int[n-n/2];
        int idx=0;
        for(int i=0;i<a.length;i++)a[i]=arr[idx++];
        for(int i=0;i<b.length;i++)b[i]=arr[idx++];
        mergesort(a);//yahi pr woh magic ho rha h tut tut k ek dam chota ho gya base case jake hit krega
        mergesort(b);
        merge(a,b,arr);
    }
    public static void merge(int[] a, int[] b, int[] c) {
        int i=0;
        int j=0;
        int k=0;
        while(i<a.length&&j<b.length) {
            if (a[i] <= b[j]) c[k++] = a[i++];//c[k]=a[i] ;i++;k++
            else c[k++] = b[j++];
        }
        while(i<a.length)c[k++]=a[i++];
        while(j<b.length)c[k++]=b[j++];
    }
}
