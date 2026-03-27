/*
 * Activity 4.1.1
 */
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class PhraseData
{
  public static void main(String[] args) throws IOException
  {         
    Scanner sc = new Scanner(new File("phrases.txt"));
//     while (sc.hasNext())
// {
//  System.out.println(sc.nextLine());
// }

    ArrayList<String> uniqueWords = new ArrayList<String>();
    String word;

    //while loop
    while (sc.hasNext())
    {
      word = sc.next();
      boolean found = false;
      for (String w : uniqueWords)
      {
        if (w.equals(word))
        {
          found = true;
          break;
        }
      }
      if (!found)
      {
        uniqueWords.add(word);
      }
    }
    sc.close();

    for (String w : uniqueWords)
    {
      System.out.println(w);
    }
  }
}
