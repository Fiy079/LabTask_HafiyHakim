//For .txt and .csv file

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Q6 {
    public static void main(String[] args) {
        try{
            Scanner inP = new Scanner(new FileInputStream("product.txt"));
            Scanner inO = new Scanner(new FileInputStream("order.txt"));
            String[][] productP = new String[101][3];
            String[][] productQ = new String[101][3];
            
            
            int totalP = 0;
            int totalQ = 0;
            while(inP.hasNextLine()){
                productP[totalP] = inP.nextLine().split(",");
                totalP++;
            }
            while(inO.hasNextLine()){
                productQ[totalQ] = inO.nextLine().split(",");
                totalQ++;
            }
            
            inP.close();
            inO.close();
            String[][] merged = new String[totalQ][5];
            
            int k = 0;
            for(int i = 0; i<totalQ; i++){
                for(int j = 0; j <totalP; j++){
                    if(productQ[i][1].equals(productP[j][0])){
                        merged[k][0] = productP[j][0];
                        merged[k][1] = productP[j][1];
                        merged[k][2] = productQ[i][2];
                        merged[k][3] = productP[j][2];
                        double p = Double.parseDouble(productP[j][2]);
                        double q = Integer.parseInt(productQ[i][2]);
                        double total = p*q;
                        merged[k][4] = Double.toString(total);
                        k++;
                    }
                }
            }
            
            PrintWriter out = new PrintWriter(new FileOutputStream("merged.txt"));
            
            System.out.println("ProductID\tProductName\t\tQuantity\tPricePerUnit\tTotal");
            out.println("ProductID,ProductName,Quantity,PricePerUnit,Total");
            
            for(int i = 0; i<k; i++){
                for(int j = 0; j<merged[0].length;j++){
                    System.out.printf(merged[i][j]+"\t\t");
                }
                System.out.println("");
                
                out.println(merged[i][0]+","+merged[i][1]+","+merged[i][2]+","+merged[i][3]+","+merged[i][4]);
            }
            
            out.close();
            
        }catch(FileNotFoundException e){
            System.out.println("File was not found");
        }catch(IOException e){
            System.out.println("Problem with output file");
        }
    }
}
