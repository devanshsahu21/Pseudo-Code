import java.util.Scanner;

// 1. SUM OF TWO NUMBERS
// DECLARE x : INTEGER
// DECLARE y : INTEGER
// DECLARE z : INTEGER
// READ x 
// READ y 
// z=x+y 
// PRINT z
public class SumOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y, z;
        x = sc.nextInt();
        y = sc.nextInt();
        z = x + y;
        System.out.println("The sum is: " + z);
    }
}

// 2. SQUARE AND CUBE
// DECLARE x : INTEGER
// DECLARE square : INTEGER
// DECLARE cube : INTEGER
// READ x
// square = x*x
// cube = x*x*x    
// PRINT square, cube
public class SquareAndCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println("Square of x is: " + (x * x));
        System.out.println("Cube of x is: " + (x * x * x));
    }
}

// 3. VOLUME OF SPHERE
// DECLARE r : INTEGER
// DECLARE v : REAL 
// CONSTANT pi = 3.14
// READ r
// v = (4.0/3.0)*pi*r*r*r
// PRINT v
public class VolumeOfSphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        long v;
        float pi = 3.14f;
        v = (long) ((4.0 / 3.0) * pi * r * r * r);
        System.out.println("Volume of sphere is: " + v);
    }
}

// 4. DIVISION AND MODULUS
// DECLARE a : INTEGER
// DECLARE b : INTEGER     
// DECLARE x : INTEGER
// DECLARE y : INTEGER
// READ a
// READ b
// x = a / b
// y = a % b
// PRINT x, y
public class DivAndMod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int x = a / b;
        int y = a % b;
        System.out.print(x + " " + y);
    }
}

// 5. IF CONDITION
// DECLARE x= : INTEGER
// READ x
// IF x>= 5
// PRINT "x is greater than or equal to 5"
// END IF
public class IfCondition {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x >= 5) {
            System.out.println("x is greater than or equal to 5");
        }
    }
}

// 6. IF-ELSE CONDITION
// DECLARE x= : INTEGER
// READ x
// IF x>= 5
// PRINT "x is greater than or equal to 5"
// ELSE
// PRINT "x is less than 5"
// END IF
public class IfElseCondition {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x >= 5) {
            System.out.println("x is greater than or equal to 5");
        } else {
            System.out.println("x is less than 5");
        }
    }
}

// 7. EVEN OR ODD
// DECLARE n= : INTEGER
// READ n
// IF n MOD 2==0 THEN
// PRINT "n is even"
// ELSE
// PRINT "n is odd"
// END IF
public class EvenOrOdd {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x % 2 == 0) {
            System.out.println("n is even");
        } else {
            System.out.println("n is odd");
        }
    }
}

// 8. POSITIVE OR NEGATIVE
// DECLARE n= : INTEGER
// READ n
// IF n >=0 THEN
// PRINT "n is positive"
// ELSE
// PRINT "n is neagative"
// END IF
public class PositiveOrNegative {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x >= 0) {
            System.out.println("n is positive");
        } else {
            System.out.println("n is negative");
        }
    }
}

// 9. GREATER OF TWO
// DECLARE x= : INTEGER
// DECLARE y= : INTEGER
// READ x
// READ y
// IF x >y THEN
// PRINT "x is greater than y"
// ELSE
// PRINT "y is greater than x"
// END IF
public class GreaterOfTwo {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x > y) {
            System.out.println("x is greater than y");
        } else {
            System.out.println("y is greater than x");
        }
    }
}

// 10. COMPARE TWO NUMBERS
// DECLARE x= : INTEGER
// DECLARE y= : INTEGER
// READ x
// READ y
// IF x >y THEN
// PRINT "x is greater than y"
// ELSE IF x<y THEN
// PRINT "y is greater than x"
// ELSE 
// PRINT "same value"
// END IF
public class CompareTwo {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x > y) {
            System.out.println("x is greater than y");
        } else if (x < y) {
            System.out.println("y is greater than x");
        } else {
            System.out.println("same value");
        }
    }
}

// 11. GRADE CALCULATOR
// DECLARE dbms= : INTEGER
// DECLARE ds= : INTEGER
// DECLARE ml= : INTEGER
// DECLARE cn= : INTEGER
// DECLARE ada= : INTEGER
// DECLARE toatl : INTEGER
// READ dbms,ds,ada,ml,cn
// total=(dbms+ds+ada+ml+cn)/5
// IF total >= 90 THEN
// PRINT "Grade A"
// ELSE IF total >= 80 THEN    
// PRINT "Grade B"
// ELSE IF total >= 70 THEN
// PRINT "Grade C"
// ELSE IF total >= 60 THEN
// PRINT "Grade D"
// ELSE
// PRINT "Grade F"
// END IF
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dbms = sc.nextInt();
        int ds = sc.nextInt();
        int ada = sc.nextInt();
        int ml = sc.nextInt();
        int cn = sc.nextInt();
        float total = (dbms + ds + ada + ml + cn) / 5.0f;
        
        if (total >= 90)
            System.out.println("Grade A");
        else if (total >= 80)
            System.out.println("Grade B");
        else if (total >= 70)
            System.out.println("Grade C");
        else if (total >= 60)
            System.out.println("Grade D");
        else
            System.out.println("Grade F");
    }
}

// 12. QUADRANTS
// DECLARE X= INTEGER 
// DECLARE Y= INTEGER 
// READ X,Y
// IF X>0 && Y>0 
// PRINT "First Quadrant"
// ELSE IF X<0 && Y>0  
// PRINT "Second Quadrant"
// ELSE IF X<0 && Y<0
// PRINT "Third Quadrant"
// ELSE IF X>0 && Y<0
// PRINT "Fourth Quadrant"
// ELSE
// PRINT "Origin"
// END IF
public class Quadrants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x > 0 && y > 0)
            System.out.println("First Quadrant");
        else if (x < 0 && y > 0)
            System.out.println("Second Quadrant");
        else if (x < 0 && y < 0)
            System.out.println("Third Quadrant");
        else if (x > 0 && y < 0)
            System.out.println("Fourth Quadrant");
        else
            System.out.println("Origin");
    }
}

// 13. LOGIN SYSTEM
// DECLARE uid = STRING
// DECLARE pass = STRING
// READ uid, pass
// IF uid == "TIT"
//        IF pass == "1234" THEN
//          PRINT "Login successful"
//       ELSE
//           PRINT "WRONG PASSWORD"
// ELSE 
// PRINT "WRONG UID OR PASSORD"
// END IF 
public class LoginSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String uid = sc.next();
        String pass = sc.next();
        
        if (uid.equals("TIT")) {
            if (pass.equals("1234")) {
                System.out.println("Login successful");
            } else {
                System.out.println("WRONG PASSWORD");
            }
        } else {
            System.out.println("WRONG UID OR PASSWORD");
        }
    }
}

// 14. SWITCH CASE
// DECLARE VALUE = INTEGER
// READ value 
// CASE OF VALUE 
// 1: PRINT"ONE"
// 2: PRINT"TWO"
// 3: PRINT"THREE"
// 4: PRINT"FOUR"
// OTHERWISE
// PRINT"WRONG"
// END CASE
public class SwitchCaseExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        switch(value) {
            case 1:
                System.out.print("ONE");
                break;
            case 2:
                System.out.print("TWO");
                break;
            case 3:
                System.out.print("THREE");
                break;
            case 4:
                System.out.print("FOUR");
                break;
            default:
                System.out.print("WRONG");
        }
    }
}

// 15. DO-WHILE LOOP
//  WHILE LOOP CONTROL STATEMENTS
// DECLARE i= INTEGER
// SET i=1
// REPEAT // DO
// PRINT i
// INCREMENT i
// UNTIL I<=10  // WHILE
// END WHILE
public class DoWhileLoop {
    public static void main(String[] args) {
        int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 10); 
    }
}

// 16. WHILE LOOP (MULTIPLES)
// DECLARE i = INTEGER 
// DECLARE num = INTEGER
// READ num 
// SET i = 1
// WHILE i<=10
// PRINT i*num
// INCECREMENT i
// END WHILE
public class WhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1, num;
        num = sc.nextInt();
        while (i <= 10) {
            System.out.print((i * num) + " ");
            i++;
        }
    }
}

// 17. SUM OF THE SERIES
// SUM OF THE SERIES 
// DECLARE n= INTEGER
// DECLARE sum= INTEGER 
// READ N
// sum = 0
// FOR i = 1 TO N 
// sum =sum +i
// END FOR 
// PRINT sum
public class SumOfSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum = sum + i;
        }
        System.out.println(sum);
    }
}

// 18. SUM OF SQUARED N SERIES
// SUM OF SQUARED N SERIES
// DECLARE n: INTEGER
// DECALARE sum = INTEGER
// READ n
// sum =0
// FOR i = 1 TO N
// sum =sum + i*i
// END FOR
// PRINT sum
public class SumOfSquares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum = sum + (i * i);
        }
        System.out.println(sum);
    }
}

// 19. SUM OF 1/i SERIES
// DECLARE n =INTEGER
// DECLARE sum=0
// READ n
// sum =0
// FOR i= 1 TO n
// sum =sum +(1/i)
// END FOR
// PRINT sum
public class SumOfFractions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i < n; i++) {
            sum = sum + (1 / i); // Note: Integer division will result in 0 for i > 1
        }
        System.out.println(sum);
    }
}

// 20. SUM OF 1/(i*i) SERIES
// DECLARE n =INTEGER
// DECLARE sum=0
// READ n
// sum =0
// FOR i= 1 TO n
// sum =sum +(1/(i*i))
// END FOR
// PRINT sum
public class SumOfSquaredFractions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i < n; i++) {
            sum = sum + (1 / (i * i)); // Note: Integer division will result in 0 for i > 1
        }
        System.out.println(sum);
    }
}

// 21. REVERSE A NUMBER
// REVERE A NUMBER
// DECLARE n= INTEGER
// DECLARE b= INTEGER
// DECLARE r= INTEGER
// SET b=0
// READ n 
// WHILE n>0
// r= n%10
// b= b*10 + r
// n= n/10
// END WHILE 
// PRINT b
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r, b = 0;
        while (n > 0) {
            r = n % 10;
            b = b * 10 + r;
            n = n / 10;
        }
        System.out.println(b);
    }
}

// 22. FIND PALINDROME NUMBER
// FIND PALINDROME NUMBER
// DECLARE n= INTEGER
// DECLARE b= INTEGER
// DECLARE r= INTEGER
// DECLARE x= INTEGER
// SET x=n
// SET b=0
// READ n 
// WHILE n>0
// r= n%10
// b= b*10 + r
// n= n/10
// END WHILE 
// PRINT b
public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r, b = 0, x;
        x = n;
        while (n > 0) {
            r = n % 10;
            b = b * 10 + r;
            n = n / 10;
        }
        if (x == b) {
            System.out.println("PALINDROME");
        } else {
            System.out.println("NOT PALINDROME");
        }
    }
}

// 23. FIND ARMSTRONG NUMBER
// FIND ARMSTRONG NUMBER   153 = 1^3 + 5^3 + 3^3
// DECLARE n= INTEGER
// DECLARE b= INTEGER
// DECLARE r= INTEGER
// DECLARE x= INTEGER
// SET x=n
// SET b=0
// READ n 
// WHILE n>0
// r= n%10
// b= b+ (r*r*r)
// n= n/10
// END WHILE 
// IF x==b
// PRINT "ARMSTRONG NUMBER"
//  ELSE 
//  PRINT "NOT ARMSTRONG NUMBER"
// END IF
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r, b = 0, x;
        x = n;
        while (n > 0) {
            r = n % 10;    
            b = b + (r * r * r);
            n = n / 10;
        }
        if (x == b) {
            System.out.println("ARMSTRONG NUMBER");
        } else {
            System.out.println("NOT ARMSTRONG NUMBER");
        }
    }
}

// 24. SUM OF DIGITS
// SUM OF DIGITS
// DECLARE n= INTEGER
// DECLARE b= INTEGER
// DECLARE r= INTEGER
// DECLARE sum= INTEGER
// SET sum=0
// READ n
// WHILE n>0
// r= n%10
// n= n/10
// SUM = sum + r
// END WHILE
// PRINT sum
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r, sum = 0;
        while (n > 0) {
            r = n % 10;    
            n = n / 10;
            sum = sum + r;
        }
        System.out.println(sum);
    }
}

// 25. COUNT ALL DIGITS OF NUMBER
// COUNT ALL DIGIT OF NUMBER 
// DECLARE n= INTEGER
// DECLARE count= INTEGER
// SET count=0
// READ n
// WHILE n>0
// n= n/10
// INCREMENT count
// END WHILE
// PRINT count
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r, count = 0; // r is declared to match original code structure
        while (n > 0) {
            r = n % 10;    
            n = n / 10;
            count = count + 1;
        }
        System.out.println(count);
    }
}

// 26. FIND DIGIT IN AN INTEGER NUMBER 
// FIND DIGIT IN AN INTEGER NUMBER
// DECLARE r= INTEGER
// DECLARE n= INTEGER
// DECLARE d= INTEGER
// DECLARE found = BOOLEAN
// SET found = FALSE
// SET d=n
// READ d
// WHILE n>0
// r= n%10
// n= n/10
// IF r==d THEN
// SET found = TRUE
// BREAK
// END IF
// END WHILE
// IF found == TRUE THEN
// PRINT "FOUND"
// ELSE
// PRINT "NOT FOUND"
// END IF
public class FindDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, r, d;
        boolean found = false;
        d = sc.nextInt(); // Original code reads 'd' first
        n = d;
        while (n > 0) {
            r = n % 10;
            n = n / 10;
            if (r == d) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("FOUND");
        } else {
            System.out.println("NOT FOUND");
        }
    }
}

// 27. HOW MANY TIMES A DIGIT OCCURS IN AN INTEGER NUMBER
// HOW MANY TIMES A DIGIT OCCURS IN AN INTEGER NUMBER
// DELCARE n= INTEGER
// DECLARE r= INTEGER
// DECLARE d= INTEGER
// DECLARE count= INTEGER
// DECLARE found = BOOLEAN 
// SET found = FALSE
// READ n
// SET count =0
// WHILE n>0
// r= n%10
// n= n/10
// IF r==d THEN
// INCREMENT count
// END IF
// END WHILE 
public class CountDigitOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, d, r, c = 0;
        boolean found = false; // Kept to match original variable declarations
        n = sc.nextInt();
        d = n; 
        while (n > 0) {
            r = n % 10;
            n = n / 10;
            if (r == d) {
                c++;
            }
        }
    }
}

// 28. FIBONACCI SERIES
// FIBONACCI SERIES
// DECLARE n= INTEGER
// DECLARE a= INTEGER
// DECLARE b= INTEGER
// DECLARE c= INTEGER
// SET a=0
// SET b=1
// READ n
// FOR i=1 TO n
// PRINT a
// c= a+b
// a=b
// b=c
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0, b = 1, c;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
    }
}

// 29. PRIME NUMBER
// PRIME NUMBER
// DECLARE n= INTEGER
// FOR i=2 TO n-1
// IF n MOD i == 0 THEN
// PRINT "NOT PRIME"   
// BREAK
// END IF
// END FOR
// IF i==n THEN
// PRINT "PRIME"
// END IF
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        for (i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.println("NOT PRIME");
                break;
            }
        }
        if (i == n) {
            System.out.println("PRIME");
        }
    }
}

// 30. MAX ELEMENT (1D ARRAY)
// 1D AND 2D ARRAYS
// MAX ELEMENT
// DECLARE a : ARRAY[5] OF INTEGER
// DECLARE max : INTEGER
// FOR i ← 0 TO 4
//      READ a[i]
// END FOR
// SET max ← a[0]
// FOR i ← 0 TO 4
//      IF a[i] > max THEN
//          SET max ← a[i]
//      END IF
// END FOR
// PRINT max
public class MaxElementArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int max;
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        max = a[0];
        for (int i = 0; i < 5; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.print(max);
    }
}

// 31. MIN ELEMENT (1D ARRAY)
// MIN ELEMENT
// DECLARE a : ARRAY[10] OF INTEGER
// DECLARE min : INTEGER
// FOR i ← 0 TO 9
//      READ a[i]
// END FOR
// SET min ← a[0]
// FOR i ← 0 TO 9
//      IF a[i] < min THEN
//          SET min ← a[i]
//      END IF
// END FOR
// PRINT min
public class MinElementArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        int min;
        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextInt();
        }
        min = a[0];
        for (int i = 0; i < 10; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.print(min);
    }
}

// 32. 2D ARRAY
// 2D ARRAY
// DECLARE x : ARRAY[2][2] OF INTEGER
// FOR r ← 0 TO 1
//      FOR c ← 0 TO 1
//          READ x[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 1
//      FOR c ← 0 TO 1
//          PRINT x[r][c]
//      END FOR
// END FOR
public class TwoDimensionalArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] x = new int[2][2];
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                x[r][c] = sc.nextInt();
            }
        }
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                System.out.print(x[r][c] + " ");
            }
            System.out.println();
        }
    }
}

// 33. SUM OF 2x2 MATRIX ELEMENTS
// SUM OF 2x2 MATRIX ELEMENTS
// DECLARE a : ARRAY[2][2] OF INTEGER
// DECLARE sum : INTEGER
// SET sum ← 0
// FOR r ← 0 TO 1
//      FOR c ← 0 TO 1
//          READ a[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 1
//      FOR c ← 0 TO 1
//          SET sum ← sum + a[r][c]
//      END FOR
// END FOR
// PRINT sum
public class SumOfMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][2];
        int sum = 0;
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                a[r][c] = sc.nextInt();
            }
        }
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                sum += a[r][c];
            }
        }
        System.out.print(sum);
    }
}

// 34. COUNT EVEN & ODD IN 3x3 MATRIX
// COUNT EVEN & ODD IN 3x3 MATRIX
// DECLARE a : ARRAY[3][3] OF INTEGER
// DECLARE countEven : INTEGER
// DECLARE countOdd : INTEGER
// SET countEven ← 0
// SET countOdd ← 0
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          READ a[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          IF a[r][c] MOD 2 = 0 THEN
//              INCREMENT countEven
//          ELSE
//              INCREMENT countOdd
//          END IF
//      END FOR
// END FOR
// PRINT countEven
// PRINT countOdd
public class CountEvenOddMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];
        int count_even = 0, count_odd = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                a[r][c] = sc.nextInt();
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (a[r][c] % 2 == 0)
                    count_even++;
                else
                    count_odd++;
            }
        }
        System.out.println(count_even);
        System.out.print(count_odd);
    }
}

// 35. ADDITION OF TWO MATRICES (3×3)
// ADDITION OF TWO MATRICES (3×3)
// DECLARE x : ARRAY[3][3] OF INTEGER
// DECLARE y : ARRAY[3][3] OF INTEGER
// DECLARE z : ARRAY[3][3] OF INTEGER
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          READ x[r][c]
//          READ y[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          SET z[r][c] ← x[r][c] + y[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          PRINT z[r][c]
//      END FOR
// END FOR
public class AdditionOfMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] x = new int[3][3];
        int[][] y = new int[3][3];
        int[][] z = new int[3][3];
        
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                x[r][c] = sc.nextInt();
                y[r][c] = sc.nextInt();
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                z[r][c] = x[r][c] + y[r][c];
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(z[r][c] + " ");
            }
            System.out.println();
        }
    }
}

// 36. SUBTRACTION OF MATRICES (3×3)
// SUBTRACTION OF MATRICES (3×3)
// DECLARE x : ARRAY[3][3] OF INTEGER
// DECLARE y : ARRAY[3][3] OF INTEGER
// DECLARE z : ARRAY[3][3] OF INTEGER
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          READ x[r][c]
//          READ y[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          SET z[r][c] ← x[r][c] - y[r][c]
//      END FOR
// END FOR
// FOR r ← 0 TO 2
//      FOR c ← 0 TO 2
//          PRINT z[r][c]
//      END FOR
// END FOR
public class SubtractionOfMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] x = new int[3][3];
        int[][] y = new int[3][3];
        int[][] z = new int[3][3];
        
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                x[r][c] = sc.nextInt();
                y[r][c] = sc.nextInt();
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                z[r][c] = x[r][c] - y[r][c];
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(z[r][c] + " ");
            }
            System.out.println();
        }
    }
}

// 37. READ & PRINT ARRAY (SIZE 5)
// READ & PRINT ARRAY (SIZE 5)
// DECLARE a : ARRAY[5] OF INTEGER
// FOR i ← 0 TO 4
//      READ a[i]
// END FOR
// FOR i ← 0 TO 4
//      PRINT a[i]
// END FOR
public class ReadPrintArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

// 38. SUM OF ARRAY (SIZE 6)
// SUM OF ARRAY (SIZE 6)
// DECLARE arr : ARRAY[6] OF INTEGER
// DECLARE sum : INTEGER
// SET sum ← 0
// FOR i ← 0 TO 5
//      READ arr[i]
// END FOR
// FOR i ← 0 TO 5
//      SET sum ← sum + arr[i]
// END FOR
// PRINT sum
public class SumOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        int sum = 0;
        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < 6; i++) {
            sum += arr[i];
        }
        System.out.print(sum);
    }
}