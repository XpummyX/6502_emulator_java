package ByteManipulation;

public class StringToByte {
//    public static int byteToUByte(byte arg)
//    {
//        if(arg<0){
//
//        }else{
//            int a = 128-arg;
//            a =
//        }
//    }
    public static byte unsignedBinaryToByte(String arg)
    {
        if(arg.length()!=8)
            throw new IllegalArgumentException("The length of argument is not 8 bits");

        int[] bits = new int[arg.length()];

        for(int i=0;i<arg.length();i++)
        {
            if(arg.charAt(i)=='1')
            {
                bits[i] = 1;
            }else{
                bits[i] = 0;
            }
        }

        for(int i=0;i<bits.length;i++)
        {
            bits[i] = (bits[i]<<i);
        }

        int final_output = 0;

        for(int i=0;i<bits.length;i++)
        {
            final_output = final_output | bits[i];
        }

        return (byte)(final_output&0xff);
    }


}
