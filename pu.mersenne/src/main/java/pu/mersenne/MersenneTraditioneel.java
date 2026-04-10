package pu.mersenne;

import java.util.stream.IntStream;

import pu.services.StopWatch;

public class MersenneTraditioneel
{
public static void main( String [] args )
{
	new MersenneTraditioneel().run();
}
private void run()
{
	StopWatch timer = new StopWatch();
	printMersennePrimes();
	System.out.println( "Traditioneel duurde " + timer.getLapTimeNs() );
	printMersennesWithStreams();
	System.out.println( "Met streams duurde " + timer.getLapTimeNs() );
}
private boolean isPrime( int n )
{
	if ( n == 1 || n == 2 )
	{
		return true;
	}
	else if ( n % 2 == 0 )
	{
		return false;
	}
	int sqrt = (int) Math.sqrt( n );
	for ( int i = 3; i <= sqrt; i += 2 )
	{
		if ( n % i == 0 )
		{
			return false;
		}
	}
	return true;
}
public void printMersennePrimes()
{
	int counter = 0;

	for ( int i = 2; counter < 7; i++ )
	{
		int val = (int) Math.pow( 2, i ) - 1;
		if ( isPrime( val ) )
		{
			System.out.printf( "2^%d - 1 (%d)%n", i, val );
			counter++;
		}
	}
}
public void printMersennesWithStreams()
{
	//@@NOG probleem: hij vindt 16 priem! 
	IntStream.iterate( 2, i -> i + 1 ) // For all integers
	    .map( i -> (int) Math.pow( 2, i ) - 1 ) // get the Mersenne style ones
	    .filter( i -> IntStream.range( 2, (int) Math.sqrt( i ) ).noneMatch( n -> i % n == 0 ) ) // filter the primes
	    .limit( 8 ) // limit to the first 7
	    .forEach( System.out::println ); // print them
}
// 25.029.514ns
// 29.182.392ns
// Met sqrt:
// 24.066.827ns
// 12.699.201ns
}
