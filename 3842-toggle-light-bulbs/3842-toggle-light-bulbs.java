class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        boolean arr[]=new boolean[101];
        for(int bulb:bulbs)
            arr[bulb]=!arr[bulb];

        for(int i=1;i<=100;i++){
            if(arr[i])
                list.add(i);
        }
        return list;      
    }
}