package com.mycompany.exact1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * Exact dynamic programming solution for 0/1 Knapsack.
 * Input format:
 * First line: n W
 * Next n lines: value weight
 */
public class Exact1 {

    int n, w;
    int profit[];
    int weight[];

    void readKp(String f) throws IOException {
        File file1 = new File(f);
        BufferedReader br1 = new BufferedReader(new FileReader(file1));
        String str;
        str = br1.readLine();
        String[] Line1 = str.trim().split("\s+");
        n = Integer.parseInt(Line1[0]);
        w = Integer.parseInt(Line1[1]);
        profit = new int[n];
        weight = new int[n];
        for (int i = 0; i < n; i++) {
            str = br1.readLine();
            Line1 = str.trim().split("\s+");
            profit[i] = Integer.parseInt(Line1[0]);
            weight[i] = Integer.parseInt(Line1[1]);
        }
        br1.close();
    }

    public static void main(String[] args) throws IOException {
        String path = "input.txt";
        if (args.length > 0) path = args[0];

        Exact1 exact1 = new Exact1();
        exact1.readKp(path);

        int R1[][] = new int[exact1.n + 1][exact1.w + 1];

        for (int i = 0; i <= exact1.n; i++)
            for (int j = 0; j <= exact1.w; j++)
                R1[i][j] = 0;

        for (int i = 1; i <= exact1.n; i++) {
            for (int j = 0; j <= exact1.w; j++) {
                R1[i][j] = R1[i - 1][j];
                if ((j >= exact1.weight[i - 1]) && (R1[i][j] < R1[i - 1][j - exact1.weight[i - 1]] + exact1.profit[i - 1])) {
                    R1[i][j] = R1[i - 1][j - exact1.weight[i - 1]] + exact1.profit[i - 1];
                }
            }
        }

        // Print DP table (optional)
        System.out.println("DP Table (rows=items, cols=capacity):");
        for (int i = 0; i <= exact1.n; i++) {
            for (int j = 0; j <= exact1.w; j++) {
                System.out.print(R1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("The max Value:	" + R1[exact1.n][exact1.w]);
        System.out.println("The selected packs:	 ");

        int originalN = exact1.n;
        int finall[] = new int[originalN];
        int totalWeight = 0;
        int totalValues = 0;
        while (exact1.n != 0) {
            if (R1[exact1.n][exact1.w] != R1[exact1.n - 1][exact1.w]) {
                finall[exact1.n - 1] = 1;
                totalWeight = totalWeight + exact1.weight[exact1.n - 1];
                totalValues = totalValues + exact1.profit[exact1.n - 1];
                exact1.w = exact1.w - exact1.weight[exact1.n - 1];
            }
            exact1.n--;
        }
        for (int i = 0; i < originalN; i++) {
            System.out.println("Item " + (i+1) + " selected: " + finall[i]);
        }
        System.out.println("Total selected weight: " + totalWeight);
        System.out.println("Total selected value: " + totalValues);
    }
}