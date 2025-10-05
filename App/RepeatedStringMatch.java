class Solution {
    public int repeatedStringMatch(String a, String b) {
                int minRep =  (a.length()+b.length()-1)/a.length();

        StringBuilder  newstring = new StringBuilder(a.repeat(minRep));
        if(newstring.toString().contains(b)){
            return minRep;
        }
        newstring.append(a);


        if (newstring.toString().contains(b)) {
            return minRep + 1;
        }

        return -1;
    }
}
