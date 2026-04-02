/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fındfour;

import java.util.Scanner;

/**
 *
 * @author my-pc
 */
public class FINDFOUR {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	int row=6 , column=7;
	char[][] board = new char[row][column];
	char currentPlayer = 'R';//ilk kırmızı başlayacak
	System.out.println("----------------------------------\nWelcome to Find Four game!\n----------------------------------");
	cleanBoard(board);
	printBoard(board);
	while(true){
            System.out.print("Drop a " +currentPlayer+" disk at column (0-6): ");
            int selectingColumn=s.nextInt();
            if (dropDisk(currentPlayer,board,selectingColumn)==false){
            continue;
            }
            printBoard(board);
            if (isWon(currentPlayer,board)){
		gameResult(currentPlayer,true);
		break;
            }
            if (isDraw(board)){
		gameResult(currentPlayer,false);
		break;
            }
            currentPlayer=playerSwitch(currentPlayer);
	}
    }
    public static void printBoard(char[][] board) {
	for (int row1 = 0; row1 < board.length; row1++) {
            System.out.print("|");
            for (int column1 = 0; column1 < board[row1].length; column1++) {
		System.out.print(board[row1][column1]);
		System.out.print("|");
            }
            System.out.println();
	}
	System.out.println("---------------");
    }
    public static void cleanBoard(char[][] board) {
	for (int row2 = 0; row2 < board.length; row2++) {
            for (int column2 = 0; column2 < board[row2].length; column2++) {
		board[row2][column2] = ' ';
            }
	}
    }
    public static char playerSwitch(char currentPlayer) {
	if (currentPlayer == 'R') {
            return 'Y';
	} else {
            return 'R';
	}
    }
    public static boolean dropDisk(char player, char[][] board, int column3) {
	//girdinin oyundaki columndan az veya çok olma durumunda hata verecek
	if (column3 < 0 || column3 >= board[0].length) {
            System.out.println("Invalid column. Please enter a number between(0-6).");
            return false;
	}
	for (int row3 = board.length - 1; row3 >= 0; row3--) {
            if (board[row3][column3] == ' ') {
		board[row3][column3] = player;
		return true;
            }
	}
	System.out.println("This column is not empty,please select another.");
	return false;
    }
    public static boolean isWon(char player, char[][] board){
        //sağdan sola, soldan sağa kontrol
	for (int row4=0 ; row4<board.length ; row4++){
            for (int column4=0 ; column4<(board[0].length-3) ; column4++){
		if(board[row4][column4]==player && board[row4][column4+1]==player && board[row4][column4+2]==player && board[row4][column4+3]==player){
                    return true;
		}
            }
	}
	//yukarıdan aşağıya, aşağıdan yukarıya kontrol
	for (int row5=0; row5<(board.length-3) ; row5++){
            for (int column5=0; column5<board[0].length ;column5++){
		if (board[row5][column5]==player && board[row5+1][column5]==player && board[row5+2][column5]==player && board[row5+3][column5]==player ){
                    return true;
		}
            }
	}
	// (\) şeklinde çapraz kontrol
	for (int row6=3; row6<board.length ; row6++){ //row6=3 sıfır ve küçükse out of bounds hatası almayalım diye
            for (int column6=0; column6<(board[0].length-3) ; column6++){
		if (board[row6][column6]==player && board[row6-1][column6+1]==player && board[row6-2][column6+2]==player && board[row6-3][column6+3]==player){
                    return true;
		}
            }
	}
	// (/) şeklinde çapraz kontrol
	for (int row7=0; row7< (board.length-3) ; row7++){
            for (int column7=0 ; column7<(board[0].length-3) ; column7++){
		if (board[row7][column7]==player && board[row7+1][column7+1]==player && board[row7+2][column7+2]==player && board[row7+3][column7+3]==player){
                    return true;
		}
            }
	}
	return false;
    }
    public static void gameResult(char player, boolean winner){
	if(winner){
            if (player=='R'){
		System.out.println("Winner is: TEAM RED!");
            }else {
		System.out.println("Winner is: TEAM YELLOW!");
            }
	}else{
            System.out.println("It is a TIE!");
	}
    }
    public static boolean isDraw(char[][] board){
	for(int row8=0; row8< board.length ; row8++){
            for(int column8=0 ; column8<board[0].length ; column8++){
		if (board[row8][column8]==' '){//boş yer olunca devam edecek
                    return false;
		}
            }
	}
	return true;// boş yer olmayınca berabere
    }
}
    
    

