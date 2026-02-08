class roomPractise{
    public static void main(String[] args){
        //printStars(6);
        // squares(5);
        //rectangle(10,5);
        fullTriangle(4);
    }
    static int printStars(int n){
        for(int i=1;i<=n;i++){
            System.out.print("*");
        }
        return 0;
    }
    static int squares(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println("");
        }return 0;
    }
    static int rectangle(int width,int length){
        for(int i=1;i<=length;i++){
            for(int j=1;j<=width;j++){
                System.out.print("* ");
            }
            System.out.println("");
        }return 0;
    }
    static int triangle(int rows){
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }System.out.println("");
        }return 0;
    }
    static int reverseTriangle(int num){
        for(int i=1;i<=num;i++){
            for(int j=num-i;j>=0;j--){
                System.out.print(" ");
            }
            for(int k =1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println("");
        }return 0;
    }
    static int revRevTriangle(int num){
        for(int i=0;i<num;i++){
            for(int j=num-i;j>0;j--){
                System.out.print("*");
            }
            System.out.println("");
            

        }return 0;
    }
     static int revRevRevTriangle(int num){
        for(int i=0;i<num;i++){
            for(int j=0;j<=i;j++){
                if(j==0){
                    continue;
                }
                System.out.print(" ");
            }
            for(int k =0;k<num-i;k++){
                System.out.print("*");
            }
            System.out.println("");

        }return 0;
    }
    static int fullTriangle(int num){
        for(int i=0;i<num;i++){
            for(int j=1;j<num-i;j++){
                System.out.print(" ");
            }

            for(int k=0;k<=i;k++){
                System.out.print(" *");
            }
            System.out.println("");
        }return 0;
    }  

}
    *
   * *
  * * *
 * * * *
