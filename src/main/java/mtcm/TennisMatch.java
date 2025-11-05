package mtcm;

import lombok.Getter;

public class TennisMatch {
    @Getter
    private Player player1, player2;

    public TennisMatch(){
        this.player1 = new Player();
        this.player2 = new Player();
    }

    private boolean score(Player scoringPlayer, Player receivingPlayer){
        if(scoringPlayer.getSets() == 3 || receivingPlayer.getSets() == 3){
            return false;
        }else{
            int s1 = scoringPlayer.getScore(), s2 = receivingPlayer.getScore();
            if((s1 >= 3 && s1 <= 6) && s1 >= s2 + 1){
                s1 = 0;
                s2 = 0;
                scoringPlayer.setSets(scoringPlayer.getSets() + 1);
            }else if(s1 >= 6){
                return false;
            }else if(s1 == 5){
                s1 = 0;
                s2 = 0;
                scoringPlayer.setSets(scoringPlayer.getSets() + 1);
            }else{
                s1 ++;
            }
            scoringPlayer.setScore(s1);
            receivingPlayer.setScore(s2);
        }

        return true;
    }

    public boolean scorePlayer1(){
        return score(player1, player2);
    }

    public boolean scorePlayer2(){
        return score(player2, player1);
    }

    public String getScore(){
        if(player1.getSets() == 3){
            return "Player 1 wins!";
        }else if(player2.getSets() == 3){
            return "Player 2 wins!";
        }else{
            String aux = "", result;
            int score1 = player1.getScore(), score2 = player2.getScore();
            if(score1 > 2 && score2 > 2){
                if(score1 > score2){
                    return "Advantage Player 1";
                }else if(score2 > score1){
                    return "Advantage Player 2";
                }else{
                return "Deuce";
                }
            }else{
                if(score1 == 0){
                    aux = "Love";
                }else if(score1 == 1){
                    aux = "Fifteen";
                }else if(score1 == 2){
                    aux = "Thirty";
                }else if(score1 == 3){
                    aux = "Forty";
                }
                result = aux + "-";
                aux = "";
                if(score2 == 0){
                    aux = "Love";
                }else if(score2 == 1){
                    aux = "Fifteen";
                }else if(score2 == 2){
                    aux = "Thirty";
                }else if(score2 == 2){
                    aux = "Forty";
                }
                result += aux;
                return result;
            }   
        }
    }

    private String getScoreString(int playerScore){
        switch(playerScore){
            case 0:
                return "Love";
            case 1:
                return "Fifteen";
            case 2:
                return "Thirty";
            case 3:
                return "Fourty";
            default:
                return "ERROR";
        }
    }


}
