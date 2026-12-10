package com.wegelius.pipetest.service

import org.springframework.boot.test.context.SpringBootTest
import spock.lang.Specification

@SpringBootTest
class PipeTestApplicationSpec extends Specification {

    def "context loads"() {
        expect:
        true
    }
}
