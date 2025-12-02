import java.io.*;

public class Filing {
    private final File file;

    Filing(){
      //  String user=System.getProperty("user.home");

        file=new File( "HOSPITAL_MANAGEMENT_SYSTEM.txt");

        try{
            if(!file.exists()) {
                file.createNewFile();

            }

        } catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void WriteToFile(String data){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(file,true)))
        {
            writer.write(data);
            writer.newLine();
        }catch(IOException e){
            System.out.println("Error while writing: " + e.getMessage());
        }
    }



}
