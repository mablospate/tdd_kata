package mtcm;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


public class Player {
    @Getter
    @Setter
    private int score, sets;

    public Player(){
        score = 0;
        sets = 0;
    }
}
