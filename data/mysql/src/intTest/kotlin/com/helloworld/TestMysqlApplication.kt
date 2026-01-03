package com.helloworld

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<MysqlApplication>().with(TestcontainersConfiguration::class).run(*args)
}
