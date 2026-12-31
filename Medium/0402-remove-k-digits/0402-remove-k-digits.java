class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character>dq=new ArrayDeque<>();
        for(char ch:num.toCharArray()){
            while(k>0&&!dq.isEmpty()&&dq.peekLast()>ch){
                dq.pollLast();
                k--;
            }
            dq.addLast(ch);
        }
        while(k>0&&!dq.isEmpty()){
            dq.pollLast();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        boolean lz=true;
        for(char ch:dq){
          if(lz&&ch=='0'){
            continue;
          }
          lz=false;
          sb.append(ch);
        }
        return sb.length()==0?"0":sb.toString();
    }
}