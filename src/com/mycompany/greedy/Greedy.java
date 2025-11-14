package com.mycompany.greedy;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 * Greedy heuristic for 0/1 Knapsack based on value/weight ratio.
 * Reads a simple instance file where:
 * First line: n W
 * Next n lines: value weight
 */
public class Greedy {

    int n, w;
    double profit[];
    double weight[];

    void readKp(String f) throws IOException {
        File file1 = new File(f);
        BufferedReader BR1 = new BufferedReader(new FileReader(file1));
        String str;
        str = BR1.readLine();
        String[] Line = str.trim().split("\s+");
        n = Integer.parseInt(Line[0]);
        w = Integer.parseInt(Line[1]);
        profit = new double[n];
        weight = new double[n];
        for (int i = 0; i < n; i++) {
            str = BR1.readLine();
            Line = str.trim().split("\s+");
            profit[i] = Double.parseDouble(Line[0]);
            weight[i] = Double.parseDouble(Line[1]);
        }
        BR1.close();
    }

    public static void main(String[] args) throws IOException {
        String path = "instances_sample.txt";
        if (args.length > 0) path = args[0];

        Greedy greedy1 = new Greedy();
        greedy1.readKp(path);

        List<Item> bestsList = new ArrayList<>();
        for (int i = 0; i < greedy1.n; i++) {
            Item item = new Item(greedy1.weight[i], greedy1.profit[i], i);
            bestsList.add(item);
        }

        // sort descending by value/weight ratio
        Collections.sort(bestsList, new Comparator<Item>() {
            @Override
            public int compare(Item o1, Item o2) {
                return o2.getValWghtRate().compareTo(o1.getValWghtRate());
            }
        });

        System.out.println("The results sorted by value to weight ratio:	" + bestsList);

        List<Item> selectedbest = new ArrayList<>();
        double SumWeight1 = 0;
        double maxValue1 = 0;
        for (int i = 0; i < bestsList.size(); i++) {
            Item tmp1 = bestsList.get(i);
            if (SumWeight1 + tmp1.getWeight() <= greedy1.w) {
                selectedbest.add(tmp1);
                SumWeight1 += tmp1.getWeight();
                tmp1.setSelect(1);
                maxValue1 += tmp1.getValue();
            }
        }

        int[] solve = new int[bestsList.size()];
        for (Item t : selectedbest) {
            solve[t.getOrder()] = t.getSelect();
        }
        System.out.println("The maximum (approx) value: " + maxValue1);
        System.out.println("The best solution (0/1 array by original order): " + Arrays.toString(solve));
    }

    public static class Item {
        private Double weight1;
        private Double value1;
        private Double valWghtRate1;
        private Integer order1;
        private Integer select1 = 0;

        public Item() {
        }

        public Item(Double weight, Double value, Integer order) {
            this.weight1 = weight;
            this.value1 = value;
            this.order1 = order;
            this.valWghtRate1 = value / weight;
        }

        public Double getWeight() {
            return weight1;
        }

        public void setWeight(Double weight) {
            this.weight1 = weight;
        }

        public Double getValue() {
            return value1;
        }

        public void setValue(Double value) {
            this.value1 = value;
        }

        public Double getValWghtRate() {
            return valWghtRate1;
        }

        public void setValWghtRate(Double valWghtRate) {
            this.valWghtRate1 = valWghtRate;
        }

        public Integer getOrder() {
            return order1;
        }

        public void setOrder(Integer order) {
            this.order1 = order;
        }

        public Integer getSelect() {
            return select1;
        }

        public void setSelect(Integer select) {
            this.select1 = select;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "weight=" + weight1 +
                    ", value=" + value1 +
                    ", order=" + order1 +
                    ", ratio=" + valWghtRate1 +
                    '}';
        }
    }
}