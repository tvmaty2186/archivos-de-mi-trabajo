package com.facebook.ads.redexgen.X;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2081jm {
    public static final ConcurrentHashMap<String, C1117Kz> A00 = new ConcurrentHashMap<>();

    public static C1117Kz A00(String str) {
        return A00.remove(str);
    }

    public static void A01(String str) {
        A00.remove(str);
    }

    public static void A02(String str, C1117Kz c1117Kz) {
        A00.put(str, c1117Kz);
    }
}
