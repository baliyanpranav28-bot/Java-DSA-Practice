class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] check = new boolean[101];
        for(int i =0; i<bulbs.size(); i++){
            int bulb = bulbs.get(i);
            if(check[bulb]){
                check[bulb] = false;
            }else{
                check[bulb] = true;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int j = 1; j <= 100; j++) {
            if (check[j]) {
                result.add(j);
            }
        }
        return result;
    }
}