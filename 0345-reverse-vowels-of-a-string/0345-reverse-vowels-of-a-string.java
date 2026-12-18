/*
class Solution {
    public String reverseVowels(String s) {
        
        char[] arr = s.toCharArray();

        int left = 0, right = arr.length - 1;

        while(left < right){

            while(left < right && !isVowel(arr[left])) left++;
            while(left < right && !isVowel(arr[right])) right--;

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return new String(arr);
    }
    private boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
*/

class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0, right = arr.length - 1;

        while (left < right) {
            //Both are vowels - this condition execute
            if ((arr[left] == 'a' || arr[left] == 'e' || arr[left] == 'i' || arr[left] == 'o' || arr[left] == 'u'
                    || arr[left] == 'A' || arr[left] == 'E' || arr[left] == 'I' || arr[left] == 'O' || arr[left] == 'U')
                    && (arr[right] == 'a' || arr[right] == 'e' || arr[right] == 'i' || arr[right] == 'o'
                            || arr[right] == 'u' || arr[right] == 'A' || arr[right] == 'E' || arr[right] == 'I'
                            || arr[right] == 'O' || arr[right] == 'U')) {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            } else if (!(arr[left] == 'a' || arr[left] == 'e' || arr[left] == 'i' || arr[left] == 'o'
                    || arr[left] == 'u' || arr[left] == 'A' || arr[left] == 'E' || arr[left] == 'I' || arr[left] == 'O'
                    || arr[left] == 'U')) {
                left++;
            } else {
                right--;
            }
        }
        return new String(arr);
    }
}