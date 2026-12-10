class Solution {
    public String reverseWords(String s) {
        String arr[]=s.split(" ");
        List<String>ans=new ArrayList<>();
        for(String str:arr){
            StringBuilder s1=new StringBuilder(str);
            ans.add(s1.reverse().toString());
        }
        return String.join(" ",ans);
    }
}