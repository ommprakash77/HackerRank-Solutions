public class Check_Consonants_and_Vowels {
        public static void main(String[] args) {

            String s = "education";

            int result = Solution.checkString(s);

            System.out.println(result);
        }
    }

    class Solution {
        static int checkString(String s) {
            int vowel = 0;
            int consonant = 0;

            for(int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowel++;
                } else {
                    consonant++;
                }
            }

            if(vowel > consonant) {
                return 1;
            } else if(vowel < consonant) {
                return -1;
            } else {
                return 0;
            }
        }
    }

