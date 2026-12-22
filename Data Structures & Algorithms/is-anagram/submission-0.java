class Solution {
    public boolean isAnagram(String s, String t) {
        char string1[]=s.toCharArray();
        Arrays.sort(string1);
        String output1=new String(string1);
        char string2[]=t.toCharArray();
        Arrays.sort(string2);
        String output2=new String(string2);

        return output1.equals(output2);

    }
}
