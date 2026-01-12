package com.tjetc;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyTest1 {
    @Test
    public void testLog(){
        Logger log =LoggerFactory.getLogger(MyTest1.class);
        //代码上只能使用5个级别日志
        log.trace("trace......");
        log.debug("debug......");
        log.info("info......");
        log.warn("warn......");
        log.error("error......");

    }
}
