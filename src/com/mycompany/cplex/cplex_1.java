package com.mycompany.cplex;

import ilog.concert.*;
import ilog.cplex.*;
import java.io.*;

/**
 * CPLEX implementation for 0/1 Knapsack (requires CPLEX Java libs).
 * Adjust input file path before running.
 */
public class cplex_1 {

    int n, w;
    double profit[];
    double weight[];

    void readKp(String f) throws IOException {
        File file = new File(f);
        BufferedReader br = new BufferedReader(new FileReader(file));
        String st;
        st = br.readLine();
        String[] Line = st.trim().split("\s+");
        n = Integer.parseInt(Line[0]);
        w = Integer.parseInt(Line[1]);
        profit = new double[n];
        weight = new double[n];
        for (int i = 0; i < n; i++) {
            st = br.readLine();
            Line = st.trim().split("\s+");
            profit[i] = Double.parseDouble(Line[0]);
            weight[i] = Double.parseDouble(Line[1]);
        }
        br.close();
    }

    public static void main(String[] args) throws IOException {
        cplex_1 model = new cplex_1();
        String path = "instances_sample.txt";
        if (args.length > 0) path = args[0];

        model.readKp(path);
        try {
            IloCplex cplex = new IloCplex();
            double[] lb = new double[model.n];
            double[] ub = new double[model.n];
            for (int i = 0; i < model.n; i++) {
                lb[i] = 0;
                ub[i] = 1;
            }
            IloNumVar[] x = cplex.numVarArray(model.n, lb, ub);
            for (int i = 0; i < model.n; i++) {
                x[i] = cplex.boolVar();
            }

            cplex.addMaximize(cplex.scalProd(x, model.profit));

            IloLinearNumExpr lin = cplex.linearNumExpr();
            for (int i = 0; i < model.n; i++) {
                lin.addTerm(x[i], model.weight[i]);
            }
            cplex.addLe(lin, model.w);

            cplex.exportModel("cplex_1.lp");

            if (cplex.solve()) {
                cplex.output().println("Solution Status is: " + cplex.getStatus());
                cplex.output().println("Solution Value is: " + cplex.getObjValue());
                double[] val = cplex.getValues(x);
                int ncols = cplex.getNcols();
                for (int j = 0; j < ncols; ++j)
                    cplex.output().println("X" + (j + 1) + " The Value is: " + val[j]);
            }
            cplex.end();
        } catch (IloException e) {
            System.err.println("Concert Exception " + e + " Caught");
        }
    }
}