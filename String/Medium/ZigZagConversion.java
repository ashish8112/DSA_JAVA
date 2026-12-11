class Solution {
    public String convert(String s, int numRows) {
        if(numRows<=1)
        return s;
        List<List<Character>> list = new ArrayList<>();
        for(int i=0;i<numRows;i++)
        list.add(new ArrayList<>());
        int j=0;
        int direction = 1;
        for(int i=0;i<s.length();i++)
        {
            if(j==0)
            direction = 1;
            if(j==numRows-1)
            direction = -1;
            char ch = s.charAt(i);
            list.get(j).add(ch);
            j+=direction;
        }
        StringBuilder res = new StringBuilder();
        for(int i=0;i<list.size();i++)
        {
            for(j=0;j<list.get(i).size();j++)
            res.append(list.get(i).get(j));
        }
        return res.toString();
    }
}
// main approach increase while going bottom and decrease while going up for that we can use direction variable to flip this 
// Time complexity : O(M+2N) = O(M+N) 
// Space complexity : O(M+N) 
