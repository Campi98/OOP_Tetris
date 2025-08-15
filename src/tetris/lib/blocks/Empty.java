package tetris.lib.blocks;

import java.awt.Color;

public class Empty extends Block {
    
    public Empty() {
        super('.',Color.WHITE);
    }

    @Override
    public Block getClone() {
        return new Empty();
    }
}
