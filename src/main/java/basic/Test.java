package basic;

import lombok.extern.slf4j.Slf4j;

/**
 * Author: Shankar Chakraborty
 * Date: 2026-01-13
 * Time: 8:48 p.m.
 */


public class Test {
}

@Slf4j
 interface Hello{
    abstract void hello();
    default void hello2();

}