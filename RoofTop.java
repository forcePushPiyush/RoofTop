
class RoofTop {
    public int maxStep(int arr[]) {
        int n=arr.length;
        int res=0,count =0;
        for(int i=0;i<n-1;i++){
            if(arr[i]<arr[i+1]){
                count++;
                res=Math.max(res, count);
            }else{
                count =0;
            }
        }
        return res;
    }
}