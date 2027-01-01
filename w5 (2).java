package io.adjoe.core.net;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w5 {
    public final String a;
    public String b;
    public String c;
    public final Map d;
    public final Map e;
    public final int f = 60000;
    public final int g = 60000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3066h = true;

    public w5(String str, String str2, HashMap map, HashMap map2) {
        this.a = str;
        this.b = str2;
        this.d = map == null ? new HashMap() : map;
        this.e = map2 == null ? new HashMap() : map2;
    }
}
