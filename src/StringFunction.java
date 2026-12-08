public class StringFunction {
        public static void main(String[] args) {

            String s1 = " Hello World ";
            String s2 = "World";

            // 1. trim()
            System.out.println(s1.trim());

            // 2. exists()
            System.out.println(s1.indexOf(s2));

            // 3. titleIt()
            String[] words = s1.trim().split(" ");
            String result = "";

            for(int i = 0; i < words.length; i++) {
                result = result
                        + words[i].substring(0, 1).toUpperCase()
                        + words[i].substring(1) + " ";
            }

            System.out.println(result.trim());

            // 4. casesSwap()
            String swap = "";

            for(int i = 0; i < s1.length(); i++) {
                char ch = s1.charAt(i);

                if(Character.isUpperCase(ch)) {
                    ch = Character.toLowerCase(ch);
                } else if(Character.isLowerCase(ch)) {
                    ch = Character.toUpperCase(ch);
                }

                swap = swap + ch;
            }

            System.out.println(swap);
        }
    }

