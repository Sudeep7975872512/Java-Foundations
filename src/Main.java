import java.util.prefs.Preferences;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       int i;
       int j;
       int k;
       int n=5;
       for(i=1;i<=n;i++)
       {
           for(k=1;k<=n-i;k++)
           {
               System.out.print("  ");
           }
           for (j=1;j<=i;j++)
           {
               System.out.print("* ");
           }
            System.out.println();
       }
    }
}