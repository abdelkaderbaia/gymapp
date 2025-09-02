package com.gym.util;


import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;


public class DbUtil {
private static final String URL = "jdbc:sqlite:gymdb.sqlite";


public static Connection getConnection() throws Exception {
return DriverManager.getConnection(URL);
}


public static void initDatabase() {
try (Connection c = getConnection(); Statement st = c.createStatement()) {
// load schema.sql from resources
InputStream is = DbUtil.class.getResourceAsStream("/../db/schema.sql");
if (is == null) {
// alternative path if resources packaged differently
is = DbUtil.class.getResourceAsStream("/db/schema.sql");
}
if (is != null) {
String sql = new Scanner(is, "UTF-8").useDelimiter("\\A").next();
for (String stmt : sql.split(";\n")) {
if (!stmt.trim().isEmpty()) st.execute(stmt);
}
}
} catch (Exception e) {
System.err.println("DB init error: " + e.getMessage());
}
}
}