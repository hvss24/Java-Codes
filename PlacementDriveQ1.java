public class PlacementDriveQ1{
    public static String ans(String s){
        String arr[] = s.split(" ");
        //{"I", "have", "a", "dog"}
        for(int i=0; i<arr.length; i++){
            String s2 = arr[i];
            //"I"
            if(s2.length() % 2 == 0){
                //two mids
                int mid1 = s2.length()/2;
                int mid2 = s2.length()/2-1;
                if(s2.charAt(mid1) == 'a' || s2.charAt(mid1) == 'e' || s2.charAt(mid1) == 'i' || s2.charAt(mid1) == 'o' || s2.charAt(mid1) == 'u' || s2.charAt(mid1) == 'A' || s2.charAt(mid1) == 'E' || s2.charAt(mid1) == 'I' || s2.charAt(mid1) == 'O' || s2.charAt(mid1) == 'U'){
                    arr[i] = reverse(s2);
                }
                else if(s2.charAt(mid2) == 'a' || s2.charAt(mid2) == 'e' || s2.charAt(mid2) == 'i' || s2.charAt(mid2) == 'o' || s2.charAt(mid2) == 'u' || s2.charAt(mid2) == 'A' || s2.charAt(mid2) == 'E' || s2.charAt(mid2) == 'I' || s2.charAt(mid2) == 'O' || s2.charAt(mid2) == 'U'){
                    arr[i] = reverse(s2);
                }
                else{
                    arr[i] = count(s2);
                }
            }
            else{
                int mid = s2.length()/2;
                if(s2.charAt(mid) == 'a' || s2.charAt(mid) == 'e' || s2.charAt(mid) == 'i' || s2.charAt(mid) == 'o' || s2.charAt(mid) == 'u' || s2.charAt(mid) == 'A' || s2.charAt(mid) == 'E' || s2.charAt(mid) == 'I' || s2.charAt(mid) == 'O' || s2.charAt(mid) == 'U'){
                    arr[i] = reverse(s2);
                }
                else{
                    arr[i] = count(s2);
                }
            }
        }
            //convert the array to string and print the string
            StringBuilder sb = new StringBuilder("");
            for(int a=0; a<arr.length; a++){
                sb.append(arr[a]+" ");
            }
            return sb.toString();    
        }
    public static String reverse(String s){
        char arr[] = s.toCharArray();
        int i = 0;
        int j = arr.length-1;
        while(i<j){
            char temp = arr[j];
            arr[j] = arr[i];
            arr[i] = temp;
            i++;
            j--;
        }
        StringBuilder sb = new StringBuilder("");
        for(int a=0; a<arr.length; a++){
            sb.append(arr[a]);
        }
        return sb.toString();
    }
    public static String count(String s){
        int count = 0;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' &&
           c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U'){
                count++;
            }
        }
        String s2 = Integer.toString(count);
        return s2;
    }
    public static void main(String args[]){
        String s = "Where is your Computer Graphics Paper";
        System.out.println(ans(s));
    }
}