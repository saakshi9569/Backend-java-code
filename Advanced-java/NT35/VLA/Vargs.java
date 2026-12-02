//Variable length Argument
class Vargs{
    void show(int z, int... x){
        System.out.println(z);
        for(int i=0;i<x.length;i++){
           System.out.println(x[i]);
        }
        for(int i:x){
           System.out.println(i);
        }
    }
    public static void main(String args[]){
        int z1[]={20,20,20,20};
        new Vargs().show(100,10,10,10,10);
        new Vargs().show(100,z1);
    }
}

/*
100
10
10
10
10
10
10
10
10
100
20
20
20
20
20
20
20
20
*/

