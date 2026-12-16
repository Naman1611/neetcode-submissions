class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str).append('`');
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        StringBuilder sb = new StringBuilder();
        List<String> res = new ArrayList<>();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == '`'){
                res.add(sb.toString());
                sb = new StringBuilder();
                continue;
            }
            sb.append(str.charAt(i));
        }
        return res;
    }
}
