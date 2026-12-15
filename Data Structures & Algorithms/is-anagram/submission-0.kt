class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if (s.length!=t.length)
            return false
        val freqS = prepareFreq(s);
        val freqT = prepareFreq(t);
        freqS.map { 
            if (freqT[it.key] != it.value){
                return false
            }     
        }
        return true;
    }
    fun prepareFreq(s: String): Map<Char, Int>{
        val freqS = mutableMapOf<Char, Int>()
        for (char in s){
            if (freqS.contains(char)){
                val freq = freqS[char];
                freqS[char] = freq!!+1;
            }else{
                freqS[char] = 1;
            }
        }
        return freqS;
    }
}

