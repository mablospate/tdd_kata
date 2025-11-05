package mtcm;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import lombok.Getter;

public class TennisTest {
    private static class TestCase{
        @Getter
        private int player1, player2;
        @Getter
        private String expectedResult;

        public TestCase(int player1, int player2, String expectedResult){
            this.player1 = player1;
            this.player2 = player2;
            this.expectedResult = expectedResult;
        }

        public String toString(){
            return "On " + player1 + " vs " + player2 + " return "+ expectedResult;
        }
    }

    private static Stream<TestCase> getTestCases(){
        return Stream.of(
            new TestCase(0, 0, "Love-Love"),
            new TestCase(1, 0, "Fifteen-Love"),
            new TestCase(2, 0, "Thirty-Love"),
            new TestCase(3, 0, "Forty-Love"),
            new TestCase(4, 0, "Love-Love"),
            new TestCase(3, 4, "Advantage Player 2"),
            new TestCase(3,3, "Deuce"),
            new TestCase(12, 0, "Player 1 wins!")
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("getTestCases")
    void scoringTest(TestCase test){
        TennisMatch tennisMatch = new TennisMatch();

        for(int i = 0; i < test.player1; i++){
            tennisMatch.scorePlayer1();
        }
        for(int i = 0; i < test.player2; i++){
            tennisMatch.scorePlayer2();
        }

        assertEquals(test.expectedResult, tennisMatch.getScore());
    }
    @Test
    void specialTestTieBreaker(){
        TennisMatch tennisMatch = new TennisMatch();

        for(int i = 0; i < 6; i++){
            tennisMatch.scorePlayer1();
            tennisMatch.scorePlayer2();
        }

        assertEquals("Love-Fifteen", tennisMatch.getScore());
    }
}
