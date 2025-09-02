package com.gym.util;


import java.util.Random;


public class RfidSimulator {
public static String generateSample() {
int n = new Random().nextInt(9000) + 1000;
return "RFID-" + n;
}
}