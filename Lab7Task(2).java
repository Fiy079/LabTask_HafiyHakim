//For .dat and .bin file

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Q6LabTask {
    public static void main(String[] args) {
        try {
            ObjectInputStream inP = new ObjectInputStream(new FileInputStream("product.dat"));
            ObjectInputStream inO = new ObjectInputStream(new FileInputStream("order.dat"));

            String[][] productP = new String[101][3];
            String[][] productQ = new String[101][3];

            int totalP = 0;
            int totalQ = 0;

            
            try {
                while (true) {
                    
                    productP[totalP] = inP.readUTF().split(",");
                    totalP++;
                }
            } catch (EOFException e) {
                
            }

            
            try {
                while (true) {
                    
                    productQ[totalQ] = inO.readUTF().split(",");
                    totalQ++;
                }
            } catch (EOFException e) {
                
            }

            inP.close();
            inO.close();

            String[][] merged = new String[totalQ][5];

            int k = 0;
            for (int i = 0; i < totalQ; i++) {
                for (int j = 0; j < totalP; j++) {
                    if (productQ[i][1].equals(productP[j][0])) {
                        merged[k][0] = productP[j][0];
                        merged[k][1] = productP[j][1];
                        merged[k][2] = productQ[i][2];
                        merged[k][3] = productP[j][2];
                        double p = Double.parseDouble(productP[j][2]);
                        double q = Integer.parseInt(productQ[i][2]);
                        double total = p * q;
                        merged[k][4] = Double.toString(total);
                        k++;
                    }
                }
            }

            System.out.println("ProductID\tProductName\t\tQuantity\tPricePerUnit\tTotal");

            for (int i = 0; i < k; i++) {
                for (int j = 0; j < merged[0].length; j++) {
                    System.out.printf(merged[i][j] + "\t\t");
                }
                System.out.println("");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File was not found");
        } catch (IOException e) {
            System.out.println("Problem with input file");
        }
    }
}
