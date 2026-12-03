class Solution {
    public List<String> letterCombinations(String digits) {
        
        String[] keyPad =
            {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };
        List<String> result = new ArrayList<>();
        generate(keyPad, digits, 0, "", result);
        return result;
    }
    public void generate(String[] keyPad, String digits, int index, String current, List<String> result)
    {
        if(index==digits.length())
        {
            result.add(current);
            return;
        }

        int digit = digits.charAt(index)-'0';
        String word = keyPad[digit];

        for(char ch: word.toCharArray())
        {
            generate(keyPad, digits, index+1, current+ch, result);
        }
    }
}