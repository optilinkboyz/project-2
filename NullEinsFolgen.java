
public class NullEinsFolgen
{
    //n = 3... 2^3 - 1
    public static void getAllFolgen(int n){
        int total = (int) Math.pow(2,n); //Total combination
        
        for(int i = 0; i < total; i++){
            String binary = Integer.toBinaryString(i); //Convert to binary
            //Pad with zeros
            while(binary.length() < n){
                binary = "0" + binary;
            }
            System.out.println(binary);
        }
    }
}