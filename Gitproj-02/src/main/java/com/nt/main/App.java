package com.nt.main;

/**
 * Hello world!
 *
 */
public class App 
{
	
	public int multiplication(int x,int y)
	{
		return (x*y);
	}
    public static void main( String[] args )
    {
    	App a=new App();
        System.out.println( "Multiplication of 2 numbers " +a.multiplication(2, 3));
    }
}
