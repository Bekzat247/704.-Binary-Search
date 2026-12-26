package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void binarySearchTest() {
        Main.Solution solution = new Main.Solution();

        int[] nums = {1, 3, 5, 7, 9};

        assertEquals(3, solution.search(nums, 7));
    }
}