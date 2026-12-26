// class Solution {
//     public int bulbSwitch(int n) {
//         if(n==1)return 1;
//         boolean[] on  = new boolean[n+1];
//         for(int i=1;i<n+1;i+=2){
//             on[i] = true;       //direct secound round achived
//         }
//         for(int i=3;i<n+1;i+=3){         //3 round
//             if(on[i]==false){
//                 on[i] = true;
//             }
//             else{
//                 on[i] = false;
//             }
//         }
//         int k=4;
//         while(k<=n){
//             for(int  i=k;i<n+1;i+=k){
//                 if(on[i]==false){
//                     on[i]=true;
//                 }
//                 else{
//                     on[i]=false;
//                 }
//             }
//             k++;
//         }
//         int count=0;
//         for(int i=1;i<n+1;i++){
//             if(on[i]==true){
//                 count++;
//             }
//         }
//         return count;
//     }
// }



class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}