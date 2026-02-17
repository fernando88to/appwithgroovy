package com.fernando

import groovy.transform.CompileStatic
import jakarta.enterprise.context.ApplicationScoped

/**
 *
 */
@CompileStatic
@ApplicationScoped
class MyService {

    String myName() {
        return 'fernando'
    }

}
