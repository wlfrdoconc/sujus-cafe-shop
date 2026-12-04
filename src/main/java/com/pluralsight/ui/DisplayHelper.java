package com.pluralsight.ui;

import java.util.Scanner;

public class DisplayHelper {

    private static final int MENU_WIDTH = 48;
    private static final int WIDE_MENU_WIDTH = 80;

    private DisplayHelper() {
    }

    // ==================== FORMATTING ====================

    public static void displayHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(MENU_WIDTH));
        displayCentered(title.toUpperCase(), MENU_WIDTH);
        System.out.println("=".repeat(MENU_WIDTH));
    }

    public static void displayWideHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(WIDE_MENU_WIDTH));
        displayCentered(title.toUpperCase(), WIDE_MENU_WIDTH);
        System.out.println("=".repeat(WIDE_MENU_WIDTH));
    }

    public static void displayCentered(String text, int width) {
        int padding = Math.max(0, (width - text.length()) / 2);
        System.out.println(" ".repeat(padding) + text);
    }

    public static void displayDivider() {
        System.out.println("-".repeat(MENU_WIDTH));
    }

    public static void displayWideDivider() {
        System.out.println("-".repeat(WIDE_MENU_WIDTH));
    }

    public static void displayDecorativeDivider() {
        System.out.println("•" + "·".repeat(MENU_WIDTH - 2) + "•");
    }

    // ==================== LOADING BAR ====================

    public static void displayLoading(String message) {
        System.out.println("\n" + message);

        for (int i = 0; i < 10; i++) {
            System.out.print("▓▓▓");
            System.out.flush();

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println();
    }

    // ==================== ASCII ART ====================

    public static void displayCoffeeArt() {
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⠤⠤⣤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣚⣛⣛⣛⣛⣛⣛⣒⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⣲⡖⠁⠀⠈⢲⣴⢞⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢩⣯⣭⣥⡀⠀⠨⠍⠍⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠑⠒⢒⣾⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠊⡿⢶⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⠼⠼⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⡴⠮⠑⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⢓⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⡀⣀⠤⡀⠄⠬⠀⠤⠠⢄⢀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⡠⢆⠲⠍⠓⠒⠈⠉⠉⠉⠁⠀⠈⠀⠉⠁⠀⠐⠀⠈⠑⢒⢤⡀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⡊⡏⠁⣀⣤⣤⣷⣶⣶⣶⣿⣾⣿⣶⣶⣶⣶⣶⣶⣦⣤⣀⡀⠁⠈⡆⠀⡀⢀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⣍⠳⢿⣿⠿⠟⢋⣩⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠷⠞⡇⠉⠀⠈⡈⠣⡀⠀
            ⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠉⠒⠻⠿⠟⡭⠩⡽⠿⠿⡿⠵⠯⢯⣿⠛⢋⠡⣶⣆⠀⡷⠋⠉⠙⡆⢊⠃⠀
            ⠀⠀⠀⠀⠀⠀⠀⡱⠀⠀⠀⠀⠀⢈⡀⣀⠈⢹⣧⠀⢸⣿⠈⠁⠈⣷⢷⠁⡒⢌⢸⠨⡁⠀⠀⠀⡧⢐⡄⠀
            ⠀⠀⠀⠀⠀⠀⣀⣹⡠⠀⠀⠀⠀⣸⡿⠻⢀⣶⣟⣿⣟⣷⣶⠀⠈⣿⣻⢀⡑⢨⡘⣰⣀⠀⠀⣰⡟⡼⠁⠀
            ⠀⠀⣀⡤⠒⠉⠀⠀⢱⠀⠀⠀⠀⣾⣆⠁⣿⡿⡏⠉⠉⡻⣿⡇⢈⣟⣛⢟⢛⡛⡛⠷⣦⠿⢊⣬⢞⠀⠀⠀
            ⢠⠞⠁⠀⢀⠤⠒⣀⡴⠿⢄⠀⠀⠀⠈⢸⣿⠉⠈⠁⠀⠀⢻⣿⢪⡟⡅⣖⢿⠂⣼⣱⣮⠲⣟⠉⢦⡹⣆⠀
            ⡎⠀⡌⠐⠁⢠⠊⠁⠀⠀⠀⠓⣤⡄⠀⠀⢻⣧⠀⠀⢠⢢⣿⠋⢩⡇⠈⢣⣼⡔⣴⢹⢠⡄⡌⢳⠀⢱⠈⡆
            ⢱⡀⢁⠰⡀⣇⠀⠁⠀⠀⠀⠀⠸⣟⡓⠲⢦⡬⢿⠿⠽⠭⠦⣶⠺⣳⣄⠘⠂⣯⡽⣸⠘⠐⣣⣞⣬⡜⡴⠃
            ⠀⠙⠤⡀⠘⠨⢷⠼⣀⠀⠀⠀⠈⠀⠈⠑⠒⠪⠍⠲⠶⡮⠟⡒⢩⠑⠌⣳⣄⠃⠃⠛⣢⡞⣣⡿⡯⠞⠁⠀
            ⠀⠀⠀⠈⠀⠢⢄⣱⡙⠛⠶⣒⣲⠤⠤⢤⡄⣤⣠⢄⡤⢾⢶⡾⠷⠿⠟⠛⠋⠓⣤⣾⣿⠾⠛⠉⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠈⠙⠫⢝⣒⡾⣖⣶⣦⣤⣤⣤⣤⣤⣤⣤⣤⣶⣶⣶⡿⣾⠿⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠉⠓⠚⠒⠓⠛⠋⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            """);
    }

    public static void displayIcedBeverageArt() {
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⠁⠀⠀⠀⠀⠀⠀⠀⢀⠏⠀⠀⡠⠉⠑⠢
            ⠀⠀⠀⠀⠀⠀⣀⣠⣤⣶⣶⠶⠿⢿⣟⣛⠿⢟⣲⡶⠶⢤⡌⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⢀⠠⣢⣵⡞⢝⡀⠀⢈⠛⡁⠀⠀⠀⠀⠀⠉⠉⠉⠒⠠⠍⠙⢲⠀⠀⠀⠸
            ⠀⡴⡵⠋⢑⣯⠞⠀⢈⣒⠌⣠⢌⡁⠀⠀⠀⠀⠀⣀⣤⣔⣢⣄⠉⠂⠀⠀⠀⡆
            ⣼⢙⠔⠀⠀⣷⣞⡉⠑⢔⠉⠀⣠⡮⠑⣦⠀⢀⣠⠶⡼⣿⢓⠦⢕⡀⠀⠀⠀⣷
            ⡼⡜⠀⠀⠌⠈⡄⠓⢒⡢⢇⣴⡟⡀⡐⠂⠘⠁⡜⢽⢶⡜⢨⡗⠨⡅⣙⡖⢂⡟
            ⡇⠙⠦⡈⠀⢸⡇⠀⡀⠀⠉⠂⢡⢡⠨⡱⠔⡘⢁⣛⣋⡀⠈⠓⠊⠀⢉⠴⠋⠰
            ⢀⠀⠀⠌⠁⠂⠬⢂⡬⠢⠄⡀⠀⠙⠃⠐⠊⢀⠀⠀⠀⢀⡑⠤⠐⠈⠑⠁⠀⣀
            ⢸⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠉⠀⠐⠂⠒⠒⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠁
            ⠹⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⠀
            ⠀⢠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⠀⠀⠀⢀⣀⠂⠈⠀
            ⣾⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⡰⠃⠀⠀⡆⠀
            ⣿⣿⡆⠂⢄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡐⠁⠀⠀⢀⠅⠀
            ⣿⣿⡇⠀⠈⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⠁⠀⠀⠀⠀⠀⠀
            ⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠂⠀⠀⠀⠀⠀⠀⠠⣄⠀⠠⠀⠇⠀⠀
            ⣿⢿⠻⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠠⠀⠀⠀⠀⠀⠀⠀⠀⠉⢀⠅⢠⠀⠀⠀
            ⠁⠨⡑⡇⠀⠀⠀⠀⠀⠀⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠊⠀⡸⠀⠀⠀
            ⠀⠈⠀⢃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠂⠀⡇⠀⠀⠀
            ⠀⠀⢀⣸⣄⠀⠀⠀⠀⠀⠀⠀⠀⢠⣤⣄⡀⠀⡤⠀⠀⣀⣴⡾⠀⢠⠀⠀⠀⠀
            ⠔⠚⠉⠀⢉⠳⢠⣀⠀⠀⠀⠀⠀⠈⠛⠉⣴⣶⣆⣠⣤⡟⢁⠗⠀⡆⠀⠀⠀⠀
            ⠀⠀⠀⠀⠘⠦⣌⡛⠛⠂⢤⣀⡀⠀⠀⠀⠈⢉⡘⠛⠛⠀⠈⠀⠈⡇⠀⠀⠀⠀
            ⠀⠀⠀⠀⢰⠧⣍⠑⢶⣦⠘⢿⣿⠶⠄⠀⠾⠿⠗⠀⣴⣾⡇⠠⢀⠇⠀⠀⠀⠀
            ⠀⠀⠀⡠⣲⣤⡙⠇⢠⣭⣄⠀⠀⠐⠿⣿⣧⣴⣦⣄⣭⣭⡄⠀⣨⠂⠀⠀⠀⠀
            ⠀⠀⠀⠈⠊⢁⡳⠶⣄⠙⢛⣀⠀⠶⠦⠄⠙⠛⠋⠁⢙⠋⣿⣰⢯⠐⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠘⣿⣆⢴⣄⠻⠿⠇⠀⣴⣾⣶⡂⣰⣿⠿⢡⣾⠣⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⢛⠻⢤⣉⠁⢶⣶⣦⡤⣿⣿⡄⣴⣶⣶⠨⠓⣁⡀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠘⠳⣦⣀⠈⠉⠉⠓⠒⠛⠛⠃⣉⣁⣤⣴⡾⢿⣇⠁⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠓⠦⠭⢽⣪⣚⣻⡯⠥⠿⠟⠇⠴⡫⡫⡂⠀⠀⠀⠀
            """);
    }

    public static void displaySandwichArt() {
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⣠⠤⠤⠀⠒⠒⠋⠉⠉⠉⢉⠉⠉⠙⠻⠟⠛⠒⠖⠤⠤⢄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⢀⣠⠤⠚⠉⠤⠀⠀⠀⠀⠒⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⠒⠀⠀⠀⠀⠤⠉⠑⠲⠤⣀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⢀⠤⠶⠊⠉⠀⡀⠀⠀⠀⠀⠀⠀⠒⠀⠀⠠⢤⠄⠀⠀⠀⠂⢀⠀⠀⠀⠀⠀⠀⠶⠶⠀⠀⢀⣠⣤⣤⠌⠉⠲⢤⡀⠀⠀⠀⠀
            ⠀⠀⢰⡥⠎⠀⠀⠀⢨⣤⣤⡄⠴⠛⠂⣀⡀⠀⣖⡀⢀⣀⠶⠄⠀⡤⠀⣀⣀⣿⣏⡼⢷⡶⢄⣀⠤⠄⠩⠷⡦⠄⠀⠓⠀⠝⡄⠀⠀⠀
            ⠀⠀⢸⣟⣷⠒⠬⠥⢤⣀⣀⠠⠴⠆⢀⢀⣀⠄⢻⣷⣍⣻⣏⡺⢿⠿⣂⣹⢏⠻⢿⣚⣛⣿⣿⣈⠲⠷⠆⠰⠿⠆⠀⠴⢀⣶⢷⠀⠀⠀
            ⠀⠀⢸⣿⣿⡄⠀⠀⠀⠀⠉⠙⠢⣐⠲⠮⣯⣯⡀⡀⠰⠿⠿⠇⣽⡶⣿⣹⣿⣛⠋⠉⣽⣶⣭⢹⡇⠜⠛⣻⠀⠋⡠⠖⠉⣠⡎⠀⠀⠀
            ⠀⠀⠈⣿⣿⣷⢦⡀⠀⠀⠈⠄⠀⠈⠉⠓⠢⣄⡻⠶⠞⢃⣴⣟⣓⣛⢛⣛⣛⣩⣭⡹⠄⣘⣿⠿⢇⡾⠟⣀⡤⠊⠀⠀⢰⣩⡇⠀⠀⠀
            ⠀⠠⣤⣻⣿⣿⣟⣻⣷⣤⣄⡀⠀⠀⠀⠀⠀⠀⢉⠑⠢⢌⣛⠋⠱⠷⡬⠉⣩⡏⣡⡆⣺⣿⢻⠊⣠⠴⠟⠁⠀⡀⠀⣠⣾⣿⣇⡀⠀⠀
            ⠀⣴⠟⠑⡖⠳⢬⣃⡀⠀⠙⠻⢶⣤⣀⠀⠀⠀⠈⠑⠀⠀⠈⠙⠢⣔⡛⠴⠟⢋⡛⣵⢏⣁⡤⠋⠁⠀⠀⠀⠀⣠⣾⣿⣿⣥⣀⡈⠑⢄
            ⢼⡁⠈⠀⣷⣦⢠⢯⠛⢿⣶⣦⣶⣾⣿⡿⢷⣦⣦⣄⠀⠀⠀⠀⠀⠀⠍⠓⢶⣾⣶⠟⠋⠁⠀⠀⠀⠀⣀⣴⣿⡻⠋⠙⠛⢍⡉⠳⢶⡾
            ⠁⠈⠓⡦⠟⣻⠈⣿⠀⠘⣷⣄⠀⠟⠡⠖⠙⢿⡿⠟⠳⢶⣄⡀⠀⠀⠀⠂⢸⣿⣿⠀⠀⠀⠀⢀⣴⣾⠟⠛⠉⣀⢰⢙⣲⣶⣿⣯⣁⠀
            ⠀⠀⢸⣰⠚⢹⠦⢿⡄⠀⡿⠛⠢⣴⣄⣤⣤⣏⡀⠀⠀⠀⢛⣻⣷⣦⣤⣄⣀⣿⣯⢀⣀⣴⣾⠿⣯⢤⠴⠖⠋⠉⠉⠙⠻⢍⡙⠓⠪⠷
            ⠀⣠⣺⣷⣡⠬⠤⢀⣺⣟⣱⣿⣭⣭⣽⣶⣶⣶⠾⠓⣾⡟⠉⠉⠉⠉⠙⠻⢿⣿⣿⣿⣿⣿⣧⣞⣤⣶⣦⣄⠀⠀⢀⣤⣶⣾⣿⠀⠀⠀
            ⢾⡿⢿⣷⣿⡋⠉⣿⡿⣿⡿⠛⠛⠛⢿⣿⠋⠀⠶⢟⣤⣤⡄⣀⢀⠀⣀⢀⡀⠀⠀⠉⠙⣏⣻⣭⣧⣄⣬⣽⣿⣿⡿⠋⠁⣰⡇⠀⠀⠀
            ⠀⠀⠈⠿⣿⣷⣆⣸⠀⠀⢀⣠⣴⠾⠛⢻⢷⣤⡄⣀⣀⣈⣀⣁⣈⣀⣉⣈⠤⠤⠐⠒⢭⡁⠀⠀⣀⣸⣿⣿⡿⠋⠀⠀⢸⣼⡇⠀⠀⠀
            ⠀⠀⠀⠀⠀⠈⠙⠻⠶⣾⣟⡉⠀⠀⠀⠘⢿⣿⣇⠀⣤⠠⠀⠀⠀⠀⠀⠀⠀⠀⣀⣵⣤⡤⡾⢋⡡⠞⠏⠁⠀⠀⢀⣠⣾⡿⠁⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠻⢷⣤⣀⠀⠀⠈⠛⠲⠤⢥⣤⣤⣤⣤⣤⠶⠶⣟⣏⡿⣋⣠⠔⠋⠀⠀⠀⠀⢀⣰⡿⠟⠋⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠷⢶⣴⡀⠀⠀⠀⠀⠀⠙⣍⠙⢷⣶⣾⠛⠉⠀⠀⠀⠀⢀⡤⣾⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠛⢶⣤⡀⠀⠀⠀⠀⢹⣿⣟⠀⠀⠀⠀⣠⣶⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⢷⣶⡶⢤⣀⣿⣇⣀⣠⣴⡿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠻⢿⣿⣿⣿⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            """);
    }

    public static void displayCookieArt() {
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⡴⠾⠛⠛⠳⢶⣤⣤⣀⣀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣤⣤⣶⠟⠁⢀⣴⡶⢶⣦⠀⠈⠉⠀⠀⠉⠙⠻⢷⣦⣄⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣾⡟⠉⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠈⠙⠛⠻⢭⣝⣛⠿⣶⣦⡀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠾⢛⡽⠁⠀⠀⠀⠀⠀⠀⠹⢿⣿⣿⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠳⢦⣹⣷⣄⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⣠⡾⢋⣴⠾⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⢀⣤⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠛⢿⣦⡀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⢰⠟⣱⡟⠁⠀⠀⠀⢀⣤⣤⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡟⢷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢿⣿⣦⡀⠀⠀
            ⠀⠀⠀⠀⣠⠋⣴⠟⠀⠀⠀⠀⠀⢸⣿⣿⣧⡉⠳⣄⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣦⣿⡄⠀⠀⠀⠀⢀⣀⠀⠀⠀⠀⠀⢠⡙⣷⡄⠀
            ⠀⠀⢀⣼⣣⠞⠁⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣷⣿⠇⠀⠀⠀⠀⠀⠀⠀⠸⠟⠛⠻⠿⠃⠀⠀⢠⣾⣿⣿⣿⣶⡄⠀⠀⠀⢳⢸⣿⠀
            ⠀⢠⣾⢡⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⠟⠟⠛⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣧⣼⡟⠀⠀⠀⣸⢻⣿⠀
            ⠀⣾⠇⠀⢀⢀⣠⡶⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⢿⣿⡿⠟⠁⠀⠀⠀⣿⡸⣿⡀
            ⠀⣿⠀⠀⠸⣿⣿⣇⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣶⣶⣦⡄⠀⠀⠀⠀⠀⠀⠀⠈⠳⢿⣧
            ⠀⡏⠀⠀⠀⠘⣿⣿⠏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣾⣿⣿⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⣾⣿⣿⣿⣿⣿⢳⠀⠀⠀⠀⢀⣶⡄⢦⠈⣿
            ⣸⣱⠁⠀⠀⠀⠈⠁⠀⠀⠀⣀⠀⠀⠀⠀⠀⠀⢰⣿⣿⣿⣿⣌⣷⠀⠀⠀⠀⠀⠀⠀⠀⢿⣘⣿⣿⣿⣟⠞⠀⠀⢀⣴⣿⣿⡇⢸⠀⣾
            ⣿⣿⡀⠀⠀⠀⠀⠀⢀⣼⣿⣿⠻⣷⡀⠀⠀⠀⠘⣿⣿⣿⣿⣿⠟⡆⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠉⠁⠀⠀⠀⠀⠚⢷⣾⣿⡇⣸⣴⡟
            ⢹⣿⣧⡀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠈⠙⠛⢿⠽⠞⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠛⣡⣿⡟⠀
            ⠀⢻⣝⣻⣶⣖⣶⣶⣤⣙⣿⣿⠿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡼⢡⣿⠃⠀
            ⠀⠀⠻⡿⢟⠛⢿⡿⠛⢻⣿⠿⣷⣶⣄⠀⠀⠀⢀⣤⣤⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣤⣀⠀⠀⠀⠀⠀⠀⣴⣿⢃⣿⡿⠀⠀
            ⠀⠀⠀⠀⣹⠷⠈⠀⠸⠟⠀⠀⠙⠛⢻⣿⠂⢰⣿⣿⣿⣿⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⡝⣷⠀⠀⠀⣠⣞⣽⡟⣸⡿⠀⠀⠀
            ⠀⠀⠀⠀⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠘⠻⣷⢸⣿⣿⣿⣟⡼⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⣿⣿⣿⠀⠀⣠⣿⡿⢋⣴⡿⠁⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣯⡀⠻⢿⡿⠏⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠿⠯⠟⠋⠀⣰⡿⣫⣾⡿⠋⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣇⢻⣿⠀⠀⠀⠀⠀⢀⣤⡤⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣾⣿⢣⡿⠛⠁⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⢿⣧⢄⣀⡀⢀⣀⣿⣿⣷⣾⣿⡄⢀⣤⣤⣾⣿⠿⠛⠛⣛⣉⣵⡿⠁⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⢻⣿⣿⡶⠶⠭⣿⣿⣿⣿⠟⡠⢛⣽⣟⣤⣶⣿⣿⣿⠿⠟⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢿⣿⠻⢷⣾⣿⣿⣿⣶⣶⣶⣾⣿⠟⠛⠛⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            """);
    }

    // ==================== MENU FORMATTING ====================

    public static void displayMenuOption(int number, String name) {
        System.out.printf("    (%d) %s%n", number, name);
    }

    public static void displayMenuOption(int number, String name, double price) {
        System.out.printf(
                "    (%2d) %-28s %8s%n",
                number, name, String.format("$%.2f", price)
        );
    }

    public static void displayTwoColumns(String left, String right) {
        System.out.printf("| %-36s | %-37s |%n", left, right);
    }

    // ==================== BOXED MENUS ====================

    public static void displayBoxedHeader(String title) {

        String header = title.toUpperCase();
        int innerWidth = MENU_WIDTH - 2;

        int leftPadding = Math.max(
                0, (innerWidth - header.length()) / 2
        );

        int rightPadding = Math.max(
                0, innerWidth - header.length() - leftPadding
        );

        System.out.println();

        displayBoxedDivider();

        System.out.println(
                "|" + " ".repeat(leftPadding)
                        + header
                        + " ".repeat(rightPadding) + "|"
        );

        displayBoxedDivider();
    }

    public static void displayBoxedOption(int number, String name) {

        String option = String.format("    (%d) %s", number, name);

        System.out.printf(
                "|%-" + (MENU_WIDTH - 2) + "s|%n", option
        );
    }

    public static void displayBoxedDivider() {
        System.out.println(
                "+" + "=".repeat(MENU_WIDTH - 2) + "+"
        );
    }

    // ==================== ORDER SUMMARY ====================

    public static void displayOrderTotal(int itemCount, double subtotal) {
        displayDivider();

        System.out.printf(
                "Items in order: %d  |  Subtotal: $%.2f%n",
                itemCount, subtotal
        );

        displayDivider();
    }

    // ==================== MESSAGES ====================

    public static void displaySuccess(String message) {
        System.out.println("\n✅ " + message);
    }

    public static void displayError(String message) {
        System.out.println("\n❌ " + message);
    }

    public static void displayPrompt() {
        System.out.print("\n> Enter your choice: ");
    }

    public static void waitForKey(Scanner scanner) {
        System.out.print("\n> Press ENTER to continue...");
        scanner.nextLine();
    }
}