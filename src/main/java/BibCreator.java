import java.awt.print.PrinterGraphics;
import java.io.*;
import java.util.Locale;
import java.util.Scanner;
/**
 *
 * The fileWriter class is used to create print writer objects that will be later used to write in the files after they are opened
 *
 */
class fileWriter1{

    String fileName;
    PrintWriter pw1;
    PrintWriter pw2;
    PrintWriter pw3;
    /**
     * Constructor method which receives the print writer objects of each of the output files(ACM,NJ,IEEE)
     * @param fileName Name Name of the file
     * @param pw1 PrintWriter obj of IEE
     * @param pw2 PrintWriter obj of ACM
     * @param pw3 PrintWriter obj of NJ
     */
    fileWriter1(String fileName, PrintWriter pw1, PrintWriter pw2, PrintWriter pw3)
    {
        this.fileName = fileName;
        this.pw1 = pw1;
        this.pw2 = pw2;
        this.pw3 = pw3;
    }

}

/**
 * This class is the processing class where all the output files are created for the valid input files
 * If any file is invalid the user is prompted with proper exception message
 */
public class BibCreator {
    /**
     * Static file array to store all the files of the folder
     */
    static File files[];
    /**
     * The array for storing file writer objects for the corresponding files
     */
    static fileWriter1 fwriterArr[]=new fileWriter1[50];
    public static void processFilesForValidation(String fileName) throws FileInvalidException
    {
        PrintWriter pw=null;
        PrintWriter pw1=null;
        PrintWriter pw2=null;
        for(int i=0;i<fwriterArr.length;i++)
        {
            if(fwriterArr[i].fileName.equalsIgnoreCase(fileName))
            {
                pw=fwriterArr[i].pw1;
                pw1 = fwriterArr[i].pw2;
                pw2 = fwriterArr[i].pw3;
                break;
            }
        }
        String counter = fileName.split("Latex")[1];
        counter = counter.split(".bib")[0];
        String[] titles = new String[30];
        String[] author = new String[30];
        String[] year = new String[30];
        String[] journal = new String[30];
        String[] months = new String[30];
        String[] volume = new String[30];
        String[] number = new String[30];
        String[] issn = new String[30];
        String[] pageNumber = new String[30];
        String[] doi = new String[30];
        String[] keywords = new String[30];
        String folderName = "output/";
        try
        {
            Scanner sc = new Scanner(new FileInputStream(fileName));
            int index=0;
            int count=0;
            while(sc.hasNextLine())
            {
                String str = sc.nextLine();
                if(str.isEmpty()||str.equalsIgnoreCase(" "))
                {
                    continue;
                }
                if(str.toLowerCase(Locale.ROOT).startsWith("author"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================\n");
                        System.out.println("Problem detected with input file: "+counter+".bib");
                        sc.close();
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("author");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    author[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("journal"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("journal");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    journal[index]=arr1;
                }

                else if(str.toLowerCase(Locale.ROOT).startsWith("title"))
                {
                    String title[] = str.split("\\{");
                    String arr1="";
                    if(title[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("title");
                    }
                    if(title.length>1)
                    {
                        arr1 = title[1].split("}")[0];
                    }
                    titles[index]=arr1;
                }

                else if(str.toLowerCase(Locale.ROOT).startsWith("year"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("year");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    year[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("volume"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("volume");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    volume[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("number"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("number");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    number[index]=arr1;
                    continue;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("pages"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("page number");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    pageNumber[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("keywords"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("keywords");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    keywords[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("doi"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("doi");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    doi[index]=arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("issn"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");
                        try{
                            File ieeeFile = new File("output/IEEE" + counter + ".json");
                            ieeeFile.delete();
                            File njFile = new File("output/NJ" + counter + ".json");
                            njFile.delete();
                            File acmFile = new File("output/ACM" + counter + ".json");
                            acmFile.delete();
                        }catch (Exception e)
                        {
                            e.printStackTrace();
                        }
                        throw new FileInvalidException("issn");
                    }
                    if(arr.length>1)
                    {
                        arr1 = arr[1].split("}")[0];
                    }
                    issn[index] = arr1;
                }
                else if(str.toLowerCase(Locale.ROOT).startsWith("month"))
                {
                    String arr[] = str.split("=\\{");
                    String arr1="";
                    if(arr[1].split("}")[0].equalsIgnoreCase(""))
                    {
                        System.out.println("Error: Detected Empty Field!");
                        System.out.println("=============================");
                        System.out.println("Problem detected with input file: Latex"+counter+".bib");

                        File ieeeFile = new File(folderName+"IEEE"+counter+".json");
                        ieeeFile.delete();
                        File njFile = new File(folderName+"NJ"+counter+".json");
                        njFile.delete();
                        File acmFile = new File(folderName+"ACM"+counter+".json");
                        acmFile.delete();
                        throw new FileInvalidException("months");
                    }
                    if(arr.length>1)
                    {

                        arr1 = arr[1].split("}")[0];
                    }
                    months[index]=arr1;
                }
                else if(str.equals("}"))
                {
                    index+=1;
                }
                else
                {
                    continue;
                }

            }
        }
        catch(FileNotFoundException e)
        {
            String message = "Could not open input file "+fileName+" for reading. Please check if the file exists! Program will terminate after closing any opened files";
            System.out.println(message);
            System.exit(0);
        } catch (IOException e) {
            e.printStackTrace();
        }

//      createEmptyFiles();

        try {
            folderName = "output/";
            pw = new PrintWriter(new FileOutputStream(folderName+"IEEE"+counter+".json"));
            //Loop for IEEE Format
            for(int i=0;i<months.length;i++)
            {
                if(months[i]==null)
                {
                    break;
                }
                String[] splittedArr = author[i].split("and");

                for(int j=0;j<splittedArr.length;j++)
                {
                    if(j!=splittedArr.length-1)
                        pw.print(splittedArr[j]+",");
                    else
                        pw.print(splittedArr[j]+". ");
                }

                pw.println("\""+titles[i]+"\", "+journal[i]+", vol. "+volume[i]+", no. "+number[i]+", p."+pageNumber[i]+", "+months[i]+" "+year[i]+".");
                pw.println("");
            }
            pw.flush();
            //Loop for ACM Format
            pw1 = new PrintWriter(new FileOutputStream(folderName+"ACM"+counter+".json"));
            int tempCounter = 1;
            for(int i=0;i<months.length;i++)
            {
                if(months[i]==null)
                {
                    break;
                }
                pw1.println("["+tempCounter+"] "+author[i].split("and")[0]+"et al. "+year[i]+". "+titles[i]+". "+journal[i]+". "+volume[i]+", "+number[i]+" ("+year[i]+"), "+pageNumber[i]+". DOI:https://doi.org/"+doi[i]);
                pw1.println("");
                tempCounter+=1;
            }
            pw.flush();

            pw2 = new PrintWriter(new FileOutputStream(folderName+"NJ"+counter+".json"));
            for(int i=0;i<months.length;i++)
            {
                if(months[i]==null)
                {
                    break;
                }
                String[] splittedArr = author[i].split("and");
                for(int j=0;j<splittedArr.length;j++)
                {
                    if(j!=splittedArr.length-1)
                        pw2.print(splittedArr[j]+"& ");
                    else
                        pw2.print(splittedArr[j]+". ");
                }
                pw2.println(titles[i]+". "+journal[i]+". "+volume[i]+", "+pageNumber[i]+"("+year[i]+").");
                pw2.println("");
            }
            pw.flush();
            pw.close();
            pw1.close();
            pw2.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * This method creates output files for all the relevant input files .
     * Initially all the files are empty
     * If there is a problem in opening/ creating any file then all other creating files are deleted
     */
    public static void createEmptyFiles()
    {
        try{
            PrintWriter pw;
            PrintWriter pw1;
            PrintWriter pw2;
            String folderName = "output/";
            String counter = "";
            int index = 0;
            fileWriter1 fwriter1 ;
            for (int i=0;i<files.length;i++)
            {
                if(files[i].toString().endsWith(".bib"))
                {
                    counter = files[i].toString().split("Latex")[1];
                    counter = counter.split(".bib")[0];
                    pw = new PrintWriter(new FileOutputStream((folderName+"IEEE"+counter+".json")));
                    pw1= new PrintWriter(new FileOutputStream((folderName+"ACM"+counter+".json")));
                    pw2 =  new PrintWriter(new FileOutputStream((folderName+"NJ"+counter+".json")));
                    fwriter1 = new fileWriter1(files[i].toString(),pw,pw1,pw2);
                    fwriterArr[index]=fwriter1;
                    index+=1;
                    pw.close();
                    pw1.close();
                    pw2.close();
                }
            }
        }catch(Exception e)
        {
            File dir = new File("output/");
            for(File file: dir.listFiles())
            {
                if(!file.isDirectory())
                {
                    file.delete();
                }
            }
//            e.printStackTrace();
            System.out.println("Error found while creating files. All files Deleted");
        }
    }
    /**
     * The main method where all the execution of the program runs
     * @param args unused
     */
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        File folder = new File("./");
        files= folder.listFiles();
        createEmptyFiles();

        for(int i =0;i<files.length;i++)
        {
            String fileName = files[i].toString();
            if(fileName.endsWith(".bib"))
            {
                try {
                    processFilesForValidation(fileName);
                } catch (FileInvalidException e) {
                    String msg = e.getMessage();
                    System.out.println(msg);
                }
            }
            else
            {
                continue;
            }
        }
        /**
         * Once the processing of the file is done the user is prompted to enter any output file name to review
         * If he gets it wrong in the first try, he gets another chance
         * If he fails in second attempt the program exits
         */
        try
        {
            System.out.println("Please enter the name of file you need to review: ");
            String nameOfFile = sc.nextLine();
            BufferedReader reader1 = new BufferedReader(new FileReader("output/"+nameOfFile+".json"));
            String str = reader1.readLine();
            while(str!=null)
            {
                System.out.println(str);
                str = reader1.readLine();
            }
        }catch(FileNotFoundException e)
        {
            System.out.println("Could not open input file. File doesn't exists; possibly it could not be created!");
            System.out.println("However, you will be allowed another chance to enter another file name");
            System.out.println("Please enter the name of file you need to review: ");
            String nameOfFile= sc.nextLine();
            try
            {
                BufferedReader reader = new BufferedReader(new FileReader("output/"+nameOfFile+".json"));
                String str = reader.readLine();
                while(str!=null)
                {
                    System.out.println(str);
                    str = reader.readLine();
                }
            }
            catch (FileNotFoundException ep)
            {
                System.out.println("Could not open inputfile again! Either file does not exist or could not be created.");
                System.out.println("Sorry! I am unable to display your desired files! Program will exit!");
                System.exit(0);
            } catch (IOException ioException) {
                System.out.println("IO Exception");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

/**
 * This is the custom exception class that extends the Exception class
 * If the file is invalid then File invalid exception is called
 *
 */
class FileInvalidException extends Exception {
    /**
     * Constructor method that takes custom exception message
     * @param s String message
     */
    FileInvalidException(String s)
    {

        super("File is Invalid: Field \""+s+"\" is Empty. Processing stopped at this point. Other empty fields may be present as well!\n");
    }
    /**
     * Default Constructor that displays the default exception message
     */
    FileInvalidException()
    {
        super("Error: Input file cannot be parsed due to missing information");
    }

    @Override
    /**
     * This method returns the exception message
     */
    public String getMessage() {
        return super.getMessage();
    }
}