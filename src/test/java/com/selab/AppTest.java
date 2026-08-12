package com.selab;

import com.selab.util.StringUtils;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void capitalizesFirstLetter() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }
}
