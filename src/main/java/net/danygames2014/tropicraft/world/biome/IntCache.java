package net.danygames2014.tropicraft.world.biome;

import java.util.ArrayList;
import java.util.List;

public class IntCache {
    private static int MAX_SIZE = 256;

    private static final List<int[]> tcache = new ArrayList<>();
    private static final List<int[]> tallocated = new ArrayList<>();
    private static final List<int[]> cache = new ArrayList<>();
    private static final List<int[]> allocated = new ArrayList<>();

    public static int[] get(int size) {
        if(size <= 256) {
            if(tcache.isEmpty()) {
                int[] is = new int[256];
                tallocated.add(is);
                return is;
            } else {
                int[] js = tcache.remove(tcache.size() - 1);
                tallocated.add(js);
                return js;
            }
        } else if(size > MAX_SIZE) {
            MAX_SIZE = size;
            cache.clear();
            allocated.clear();
            int[] ks = new int[MAX_SIZE];
            allocated.add(ks);
            return ks;
        } else if(cache.isEmpty()) {
            int[] ls = new int[MAX_SIZE];
            allocated.add(ls);
            return ls;
        } else {
            int[] ms = cache.remove(cache.size() - 1);
            allocated.add(ms);
            return ms;
        }
    }

    public static void next() {
        if (!cache.isEmpty()) {
            cache.remove(cache.size() - 1);
        }

        if (!tcache.isEmpty()) {
            tcache.remove(tcache.size() - 1);
        }

        cache.addAll(allocated);
        tcache.addAll(tallocated);
        allocated.clear();
        tallocated.clear();
    }
}
