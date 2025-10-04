package com.promineotech;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;

import java.util.stream.*;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

class TestDemoJUntiTest {
	
	private TestDemo testDemo;
	

	@BeforeEach
	void setUp() throws Exception {
		testDemo = new TestDemo();
	}
	
	@Test
	void assertThatPairsOfPositiveNumbersAreAddedCorrectly() {
		assertThat(testDemo.addPositive(4,5)).isEqualTo(9);

		assertThat(testDemo.addPositive(40,50)).isEqualTo(90);
		
		assertThat(testDemo.addPositive(35,23)).isEqualTo(58);

		assertThat(testDemo.addPositive(3,7)).isEqualTo(10);
	}

	@ParameterizedTest
	@MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForAddPositive")
	
	void assertThatTwoPositiveNumbersAreAddedCorrectly(int a, int b, int expected, boolean expectException) {
		if(!expectException) {
			assertThat(testDemo.addPositive(a,b)).isEqualTo(expected);
		} else { 
			assertThatThrownBy(() ->

		    testDemo.addPositive(a, b))

		        .isInstanceOf(IllegalArgumentException.class);
		}
		
	}
	
	static Stream<Arguments> argumentsForAddPositive() {
        return Stream.of(
            arguments(2, 4, 6, false),
            arguments(5, 10, 15, false),
            arguments(1, 1, 2, false),
            arguments(0, 4, 0, true),
            arguments(-3, 4, 0, true),
            arguments(4, -2, 0, true),
            arguments(-1, -5, 0, true)
        );
    }


	@Test
	void assertThatProfitPercentageIsCalculatedCorrectly() {
	    assertThat(testDemo.calculateProfitPercentage(100, 150)).isEqualTo(50.0);
	    assertThat(testDemo.calculateProfitPercentage(200, 300)).isEqualTo(50.0);
	    assertThat(testDemo.calculateProfitPercentage(100, 50)).isEqualTo(-50.0);
	}

	
	@ParameterizedTest
	@MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForCalculateProfit")
	void assertThatProfitIsCalculatedOrExceptionIsThrown(int buy, int sell, int expected, boolean expectException) {
	    if (!expectException) {
	        assertThat(testDemo.calculateProfitPercentage(buy, sell)).isEqualTo(expected);
	    } else {
	        assertThatThrownBy(() -> testDemo.calculateProfitPercentage(buy, sell))
	            .isInstanceOf(IllegalArgumentException.class);
	    }
	}

	static Stream<Arguments> argumentsForCalculateProfitPercentage() {
	    return Stream.of(
	        arguments(100, 150, 50.0, false),
	        arguments(200, 100, -50.0, false),
	        arguments(50, 75, 50.0, false),
	        arguments(100, 100, 0.0, false),
	        arguments(0, 100, 0.0, true),
	        arguments(-10, 100, 0.0, true)
	    );
	}
	
	//Mocking
	
	@Test 
	void assertThatNumberSquaredIsCorrect() {
		TestDemo mockDemo = spy(testDemo); // creating a spy on the existing testDemo instance
		doReturn(5).when(mockDemo).getRandomInt(); //Mock getRandom to return 5
		
		int fiveSquared = mockDemo.randomNumberSquared(); //call using the mocked Object
		assertThat(fiveSquared).isEqualTo(25);

	}
	

	
	
	


} 
