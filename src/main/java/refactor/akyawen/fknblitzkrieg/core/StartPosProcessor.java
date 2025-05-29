package refactor.akyawen.fknblitzkrieg.core;

import java.util.ArrayList;
import java.util.List;

public class StartPosProcessor {
    public static String process(List<String> lines) {
        List<Integer> nums = new ArrayList<Integer>();
        for (String line : lines) {
            try {
                String clean = line.replaceAll("[^0-9]", "");
                if (!clean.isEmpty()) nums.add(Integer.parseInt(clean));
            } catch (NumberFormatException e) {
            }
        }
        int n = nums.size() + 2;
        int[] arr = new int[n];
        arr[0] = 0;
        arr[n-1] = 100;
        for (int i = 0; i < nums.size(); i++) arr[i+1] = nums.get(i);

        StringBuilder sb = new StringBuilder();
        int stage = 1;
        int j = n - 1;
        int k = j - 1;
        while (k >= 0) {
            sb.append("Stage ").append(stage++).append("\n");
            int tempJ = j;
            int tempK = k;
            while (tempK >= 0) {
                sb.append(arr[tempK--]).append(" - ").append(arr[tempJ--]).append("\n");
            }
            k--;
        }
        sb.append("Stage ").append(stage).append("\n0 - 100");
        return sb.toString();
    }

    public static String process(String text) {
        String[] split = text.split("\\r?\\n");
        List<String> lines = new ArrayList<String>();
        for (String s : split) lines.add(s);
        return process(lines);
    }
}