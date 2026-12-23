import static ByteManipulation.StringToByte.unsignedBinaryToByte;

public class Main {
    public static void main(String[] args) {
        byte a = -128;
        System.out.println(Util.byteToBinaryString(a));
        System.out.println(unsignedBinaryToByte("00000100"));

        CPUCore cpuCore = new CPUCore();
        //cpuCore.runCore();

        System.out.println((byte)(225));
        TestManager testManager = new TestManager(cpuCore);
    }
}
