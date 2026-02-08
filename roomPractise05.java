import java.util.Scanner;

class roomPractise05{
    public static void main(String[] args) {
        
        selectionSort();
        
    }
    static void findMax(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int i=sc.nextInt();
        int max=0;
        int min=0;
        int[] arr = new int[i];
        
        for(int j=0;j<i;j++){
            arr[j]=sc.nextInt();
        }

        for( i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
    static void reverseArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int i=sc.nextInt();
        int j=i;
        int k=i;
        int[] arr=new int[i];
        int[] arr2=new int[i];
        System.out.println("enter the array elements:");
        for( i=0;i<j;i++){
            arr[i]=sc.nextInt();
            
        }
        for(i=i-1;i>=0;i--){
        System.out.print(arr[i]+" ");
        }
    }
    static void increasing(){

         Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int i=sc.nextInt();
        int j=i;
        int o=i;
        int[] arr=new int[i];
        
        System.out.println("enter the array elements:");
        for( i=0;i<j;i++){
            arr[i]=sc.nextInt();
        }
        //bubble sort
        for(j=0;j<arr.length-1;j++){
            for( i=0;i<arr.length-j-1;i++){
                if(arr[i]>arr[i+1]){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        printArray(arr);
    }
    static void selectionSort(){
        int arr[]={19,4,88,5,4};
        
        for(int i=0;i<arr.length-1;i++){
            int smallest = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }
        printArray(arr);
        

    }
    static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}