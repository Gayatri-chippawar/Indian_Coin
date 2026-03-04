package Greedy_Algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class IndianCoin {
    public static void main(String[] args) {
        Integer[] coins = {1,2,5,10,20,50,100,500,2000};
        Arrays.sort(coins, Comparator.reverseOrder());
        int amt = 1590;
        int cnt = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i=0; i<coins.length; i++){
            if(coins[i] <= amt){
                while (coins[i] <= amt){
                    amt-=coins[i];
                    cnt++;
                    ans.add(coins[i]);
                }
            }
        }

        System.out.println("Number of notes required : "+cnt+" ans Coins used are "+ans);
    }
}
