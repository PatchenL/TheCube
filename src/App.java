import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class App {
    // Array to create cube
    static String[][][] cube = {
        {
            
            {"r","r","r"},
            {"r","r","r"},
            {"r","r","r"},
        },
        {
            {"b","b","b"},
            {"b","b","b"},
            {"b","b","b"},
        },
        {
            {"o","o","o"},
            {"o","o","o"},
            {"o","o","o"},
        },
        {
            {"g","g","g"},
            {"g","g","g"},
            {"g","g","g"},
        },
        {
            {"y","y","y"},
            {"y","y","y"},
            {"y","y","y"},
        },
        {
            {"w","w","w"},
            {"w","w","w"},
            {"w","w","w"},
        }
        
    };

    // Print cube function to display the cube
    static void printcube(String [][][] cube){
     for (int i = 0; i < 6; ++i){
            for (int j = 0; j < 3; ++j){
                for (int k = 0; k < 3; ++k){
                    System.out.printf(cube[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }   
    };

// Function for all the clockwise tunrs
    static void u(String [][][] cube){
        String tempr1 = cube[0][0][0];
        String tempr2 = cube[0][0][1];
        String tempr3 = cube[0][0][2];

        String tempb1 = cube[1][0][0];
        String tempb2 = cube[1][0][1];
        String tempb3 = cube[1][0][2];

        String tempo1 = cube[2][0][0];
        String tempo2 = cube[2][0][1];
        String tempo3 = cube[2][0][2];

        String tempg1 = cube[3][0][0];
        String tempg2 = cube[3][0][1];
        String tempg3 = cube[3][0][2];

        cube[1][0][0] = tempr1;
        cube[1][0][1] = tempr2;
        cube[1][0][2] = tempr3;

        cube[2][0][0] = tempb1;
        cube[2][0][1] = tempb2;
        cube[2][0][2] = tempb3;

        cube[3][0][0] = tempo1;
        cube[3][0][1] = tempo2;
        cube[3][0][2] = tempo3;

        cube[0][0][0] = tempg1;
        cube[0][0][1] = tempg2;
        cube[0][0][2] = tempg3;

    }
    static void d(String [][][] cube){
        String tempr1 = cube[0][2][0];
        String tempr2 = cube[0][2][1];
        String tempr3 = cube[0][2][2];

        String tempb1 = cube[1][2][0];
        String tempb2 = cube[1][2][1];
        String tempb3 = cube[1][2][2];

        String tempo1 = cube[2][2][0];
        String tempo2 = cube[2][2][1];
        String tempo3 = cube[2][2][2];

        String tempg1 = cube[3][2][0];
        String tempg2 = cube[3][2][1];
        String tempg3 = cube[3][2][2];

        cube[1][2][0] = tempo1;
        cube[1][2][1] = tempo2;
        cube[1][2][2] = tempo3;

        cube[2][2][0] = tempg1;
        cube[2][2][1] = tempg2;
        cube[2][2][2] = tempg3;

        cube[3][2][0] = tempr1;
        cube[3][2][1] = tempr2;
        cube[3][2][2] = tempr3;

        cube[0][2][0] = tempb1;
        cube[0][2][1] = tempb2;
        cube[0][2][2] = tempb3;

    }
    static void b(String [][][] cube){
        String tempr1 = cube[0][0][2];
        String tempr2 = cube[0][1][2];
        String tempr3 = cube[0][2][2];

        String tempy1 = cube[4][0][2];
        String tempy2 = cube[4][1][2];
        String tempy3 = cube[4][2][2];

        String tempo1 = cube[2][0][2];
        String tempo2 = cube[2][1][2];
        String tempo3 = cube[2][2][2];

        String tempb1 = cube[5][0][2];
        String tempb2 = cube[5][1][2];
        String tempb3 = cube[5][2][2];

        cube[4][0][2] = tempr1;
        cube[4][1][2] = tempr2;
        cube[4][2][2] = tempr3;

        cube[2][0][2] = tempy1;
        cube[2][1][2] = tempy2;
        cube[2][2][2] = tempy3;

        cube[5][0][2] = tempo1;
        cube[5][1][2] = tempo2;
        cube[5][2][2] = tempo3;

        cube[0][0][2] = tempb1;
        cube[0][1][2] = tempb2;
        cube[0][2][2] = tempb3;

    }
    static void l(String [][][] cube){
        String tempg1 = cube[3][0][0];
        String tempg2 = cube[3][1][0];
        String tempg3 = cube[3][2][0];

        String tempy1 = cube[4][0][0];
        String tempy2 = cube[4][1][0];
        String tempy3 = cube[4][2][0];

        String tempb1 = cube[1][0][0];
        String tempb2 = cube[1][1][0];
        String tempb3 = cube[1][2][0];

        String tempw1 = cube[5][0][0];
        String tempw2 = cube[5][1][0];
        String tempbw3 = cube[5][2][0];

        cube[4][0][0] = tempg1;
        cube[4][1][0] = tempg2;
        cube[4][2][0] = tempg3;

        cube[1][0][0] = tempy1;
        cube[1][1][0] = tempy2;
        cube[1][2][0] = tempy3;

        cube[5][0][0] = tempb1;
        cube[5][1][0] = tempb2;
        cube[5][2][0] = tempb3;

        cube[3][0][0] = tempw1;
        cube[3][1][0] = tempw2;
        cube[3][2][0] = tempbw3;

    }
    static void f(String [][][] cube){
        String tempr1 = cube[0][0][0];
        String tempr2 = cube[0][1][0];
        String tempr3 = cube[0][2][0];

        String tempy1 = cube[4][0][0];
        String tempy2 = cube[4][1][0];
        String tempy3 = cube[4][2][0];

        String tempo1 = cube[2][0][0];
        String tempo2 = cube[2][1][0];
        String tempo3 = cube[2][2][0];

        String tempb1 = cube[5][0][0];
        String tempb2 = cube[5][1][0];
        String tempb3 = cube[5][2][0];

        cube[4][0][0] = tempo1;
        cube[4][1][0] = tempo2;
        cube[4][2][0] = tempo3;

        cube[0][0][0] = tempy1;
        cube[0][1][0] = tempy2;
        cube[0][2][0] = tempy3;

        cube[5][0][0] = tempr1;
        cube[5][1][0] = tempr2;
        cube[5][2][0] = tempr3;

        cube[2][0][0] = tempb1;
        cube[2][1][0] = tempb2;
        cube[2][2][0] = tempb3;

    }
    static void r(String [][][] cube){
        String tempb1 = cube[1][0][2];
        String tempb2 = cube[1][1][2];
        String tempb3 = cube[1][2][2];

        String tempy1 = cube[4][0][2];
        String tempy2 = cube[4][1][2];
        String tempy3 = cube[4][2][2];

        String tempg1 = cube[3][0][2];
        String tempg2 = cube[3][1][2];
        String tempg3 = cube[3][2][2];

        String tempw1 = cube[5][0][2];
        String tempw2 = cube[5][1][2];
        String tempw3 = cube[5][2][2];

        cube[4][0][2] = tempb1;
        cube[4][1][2] = tempb2;
        cube[4][2][2] = tempb3;

        cube[3][0][2] = tempy1;
        cube[3][1][2] = tempy2;
        cube[3][2][2] = tempy3;

        cube[5][0][2] = tempg1;
        cube[5][1][2] = tempg2;
        cube[5][2][2] = tempg3;

        cube[1][0][2] = tempw1;
        cube[1][1][2] = tempw2;
        cube[1][2][2] = tempw3;

    }

// Functions for all the counter clockwise turns
    static void u1(String [][][] cube){
        String tempr1 = cube[0][0][0];
        String tempr2 = cube[0][0][1];
        String tempr3 = cube[0][0][2];

        String tempb1 = cube[1][0][0];
        String tempb2 = cube[1][0][1];
        String tempb3 = cube[1][0][2];

        String tempo1 = cube[2][0][0];
        String tempo2 = cube[2][0][1];
        String tempo3 = cube[2][0][2];

        String tempg1 = cube[3][0][0];
        String tempg2 = cube[3][0][1];
        String tempg3 = cube[3][0][2];

        cube[1][0][0] = tempo1;
        cube[1][0][1] = tempo2;
        cube[1][0][2] = tempo3;

        cube[2][0][0] = tempg1;
        cube[2][0][1] = tempg2;
        cube[2][0][2] = tempg3;

        cube[3][0][0] = tempr1;
        cube[3][0][1] = tempr2;
        cube[3][0][2] = tempr3;

        cube[0][0][0] = tempb1;
        cube[0][0][1] = tempb2;
        cube[0][0][2] = tempb3;

    }
    static void d1(String [][][] cube){
        String tempr1 = cube[0][2][0];
        String tempr2 = cube[0][2][1];
        String tempr3 = cube[0][2][2];

        String tempb1 = cube[1][2][0];
        String tempb2 = cube[1][2][1];
        String tempb3 = cube[1][2][2];

        String tempo1 = cube[2][2][0];
        String tempo2 = cube[2][2][1];
        String tempo3 = cube[2][2][2];

        String tempg1 = cube[3][2][0];
        String tempg2 = cube[3][2][1];
        String tempg3 = cube[3][2][2];

        cube[1][2][0] = tempr1;
        cube[1][2][1] = tempr2;
        cube[1][2][2] = tempr3;

        cube[2][2][0] = tempb1;
        cube[2][2][1] = tempb2;
        cube[2][2][2] = tempb3;

        cube[3][2][0] = tempo1;
        cube[3][2][1] = tempo2;
        cube[3][2][2] = tempo3;

        cube[0][2][0] = tempg1;
        cube[0][2][1] = tempg2;
        cube[0][2][2] = tempg3;

    }
    static void b1(String [][][] cube){
        String tempr1 = cube[0][0][2];
        String tempr2 = cube[0][1][2];
        String tempr3 = cube[0][2][2];

        String tempy1 = cube[4][0][2];
        String tempy2 = cube[4][1][2];
        String tempy3 = cube[4][2][2];

        String tempo1 = cube[2][0][2];
        String tempo2 = cube[2][1][2];
        String tempo3 = cube[2][2][2];

        String tempb1 = cube[5][0][2];
        String tempb2 = cube[5][1][2];
        String tempb3 = cube[5][2][2];

        cube[4][0][2] = tempo1;
        cube[4][1][2] = tempo2;
        cube[4][2][2] = tempo3;

        cube[2][0][2] = tempb1;
        cube[2][1][2] = tempb2;
        cube[2][2][2] = tempb3;

        cube[5][0][2] = tempr1;
        cube[5][1][2] = tempr2;
        cube[5][2][2] = tempr3;

        cube[0][0][2] = tempy1;
        cube[0][1][2] = tempy2;
        cube[0][2][2] = tempy3;

    }
    static void f1(String [][][] cube){
        String tempr1 = cube[0][0][0];
        String tempr2 = cube[0][1][0];
        String tempr3 = cube[0][2][0];

        String tempy1 = cube[4][0][0];
        String tempy2 = cube[4][1][0];
        String tempy3 = cube[4][2][0];

        String tempo1 = cube[2][0][0];
        String tempo2 = cube[2][1][0];
        String tempo3 = cube[2][2][0];

        String tempb1 = cube[5][0][0];
        String tempb2 = cube[5][1][0];
        String tempb3 = cube[5][2][0];

        cube[4][0][0] = tempr1;
        cube[4][1][0] = tempr2;
        cube[4][2][0] = tempr3;

        cube[0][0][0] = tempb1;
        cube[0][1][0] = tempb2;
        cube[0][2][0] = tempb3;

        cube[5][0][0] = tempo1;
        cube[5][1][0] = tempo2;
        cube[5][2][0] = tempo3;

        cube[2][0][0] = tempy1;
        cube[2][1][0] = tempy2;
        cube[2][2][0] = tempy3;

    }
    static void r1(String [][][] cube){
        String tempb1 = cube[1][0][2];
        String tempb2 = cube[1][1][2];
        String tempb3 = cube[1][2][2];

        String tempy1 = cube[4][0][2];
        String tempy2 = cube[4][1][2];
        String tempy3 = cube[4][2][2];

        String tempg1 = cube[3][0][2];
        String tempg2 = cube[3][1][2];
        String tempg3 = cube[3][2][2];

        String tempw1 = cube[5][0][2];
        String tempw2 = cube[5][1][2];
        String tempw3 = cube[5][2][2];

        cube[4][0][2] = tempg1;
        cube[4][1][2] = tempg2;
        cube[4][2][2] = tempg3;

        cube[3][0][2] = tempw1;
        cube[3][1][2] = tempw2;
        cube[3][2][2] = tempw3;

        cube[5][0][2] = tempb1;
        cube[5][1][2] = tempb2;
        cube[5][2][2] = tempb3;

        cube[1][0][2] = tempy1;
        cube[1][1][2] = tempy2;
        cube[1][2][2] = tempy3;

    }
    static void l1(String [][][] cube){
        String tempg1 = cube[3][0][0];
        String tempg2 = cube[3][1][0];
        String tempg3 = cube[3][2][0];

        String tempy1 = cube[4][0][0];
        String tempy2 = cube[4][1][0];
        String tempy3 = cube[4][2][0];

        String tempb1 = cube[1][0][0];
        String tempb2 = cube[1][1][0];
        String tempb3 = cube[1][2][0];

        String tempw1 = cube[5][0][0];
        String tempw2 = cube[5][1][0];
        String tempw3 = cube[5][2][0];

        cube[4][0][0] = tempb1;
        cube[4][1][0] = tempb2;
        cube[4][2][0] = tempb3;

        cube[1][0][0] = tempw1;
        cube[1][1][0] = tempw2;
        cube[1][2][0] = tempw3;

        cube[5][0][0] = tempg1;
        cube[5][1][0] = tempg2;
        cube[5][2][0] = tempg3;

        cube[3][0][0] = tempy1;
        cube[3][1][0] = tempy2;
        cube[3][2][0] = tempy3;

    }
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        boolean playing = true;
        List<String> moves = new ArrayList<>();
        
        //While loop to run the cube
        while (playing == true){
            printcube(cube);
            System.out.print("Enter a move: ");
            String m = scn.nextLine();

            // Checks user's input and runs that move's function
            switch(m){
                case "u":
                    u(cube);
                    break;
                case "d":
                    d(cube);
                    break;
                case "b":
                    b(cube);
                    break;
                case "l":
                    l(cube);
                    break;
                case "f":
                    f(cube);
                    break;
                case "r":
                    r(cube);
                    break;
                case "u'":
                    u1(cube);
                    break;
                case "d'":
                    d1(cube);
                    break;
                case "b'":
                    b1(cube);
                    break;
                case "l'":
                    l1(cube);
                    break;
                case "f'":
                    f1(cube);
                    break;
                case "r'":
                    r1(cube);
                    break;
                case "q":
                    playing = false;
                    break;

            }
            // Appends move to the moves list
            moves.add(m);
            
        } 
        
        // Prints move list in reverse order to solve the cube
        System.out.println("Commands to solve the cube: ");
        for (int i = moves.size() - 2; i >= 0; i--) {
            System.out.print(moves.get(i));
            System.out.print(", ");
        }

        scn.close(); 
    }
}
