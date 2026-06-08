package com.example.demo3;

import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo3.module.BatchClazz;
import com.example.demo3.utils.DBUtils;

@SpringBootApplication
public class Demo3Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Demo3Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // MySQL 連線參數
//        Map<String, String> dbParams = new HashMap<>();
//        dbParams.put("MYSQL_DRIVER", "com.mysql.cj.jdbc.Driver");
//        dbParams.put("MYSQL_URL",    "jdbc:mysql://localhost:3306/world");
//        dbParams.put("MYSQL_USER",   "root");
//        dbParams.put("MYSQL_PASS",   "1789");
    	BatchClazz batchClazz = new BatchClazz();
    	

        // 直接 new DBUtils 呼叫
        DBUtils dbUtils = new DBUtils();
        Connection conn = null;

        try {
        	conn = dbUtils.getConnectionDirect("mySQL", batchClazz.dbParams);
            if (conn != null) {
                System.out.println("=== 連線資訊 ===");
                System.out.println("連線類別：" + conn.getClass().getName());
                System.out.println("DB URL  ：" + conn.getMetaData().getURL());
                System.out.println("DB User ：" + conn.getMetaData().getUserName());
                System.out.println("DB 版本 ：" + conn.getMetaData().getDatabaseProductVersion());
                System.out.println("是否關閉：" + conn.isClosed());
            }

        } catch (Exception e) {
            System.out.println("連線失敗：" + e.getMessage());
        } finally {
            dbUtils.closeConnection(conn);
        }
    }
}