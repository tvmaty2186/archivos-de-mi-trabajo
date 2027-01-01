package com.facebook.ads.redexgen.X;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1830fe extends LinkedHashMap<String, C1829fd> {
    public C1830fe(int i2, float f, boolean z) {
        super(i2, f, z);
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<String, C1829fd> entry) {
        return size() > 10;
    }
}
