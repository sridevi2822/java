package project1;

import java.util.Scanner;

public class TicTacToe {
	static char[][] arr= {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
	static char currentplayer='X';
	
	static void display() {
		System.out.println("------------");
		
		for(char c[]:arr) {
			System.out.print("|");
			for(char c1:c) {
				System.out.print(c1+ " |");
			}
			System.out.println();
			System.out.println("------------");
		}
	}
	
	static boolean Winning() {
		//rows
		for(int i=0;i<3;i++) {
			if(arr[i][0]==currentplayer && arr[i][1]==currentplayer && arr[i][2]==currentplayer) {
				return true;
			}
		}
		//coloumns
		for(int i=0;i<3;i++) {
			if(arr[0][i]==currentplayer && arr[1][i]==currentplayer && arr[2][i]==currentplayer) {
				return true;
			}
		}
		
		if(arr[0][0]==currentplayer && arr[1][1]==currentplayer && arr[2][2]==currentplayer) {
			return true;
		}
		
		if(arr[0][2]==currentplayer && arr[1][1]==currentplayer && arr[2][0]==currentplayer) {
			return true;
		}
		
		return false;
		
	}
	
	static boolean Withdraw() {
		for(char[] c:arr) {
			for(char ch:c) {
				if(ch==' ') {
					return false;
				}
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		display();
		while(true) {
			System.out.println("enter your row position :");
			int row=sc.nextInt();
			System.out.println("enter your coloumn position: ");
			int col=sc.nextInt();
			
			if(row>2 || row<0 || col>2 || col<0 || arr[row][col]!= ' ') {
				System.out.println("Invalid move!!");
				continue;
			}
			arr[row][col]=currentplayer;
			if(Winning()) {
				display();
				System.out.println(currentplayer + " winner");
				break;
			}
			if(Withdraw()) {
				display();
				System.out.println("match is draw");
				break;
			}
			currentplayer=currentplayer=='X'?'O':'X';
			display();
		}
		
	}

}
