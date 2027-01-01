package com.tapjoy.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f2 {
    public final int a;
    public String b;
    public final String c;
    public final long d;
    public final long e;
    public final Map f;

    public f2(int i2, String str, String str2, long j, long j2, Map map) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        List list;
        String str2;
        str.getClass();
        Map map = this.f;
        return (map == null || (list = (List) map.get(str)) == null || list.isEmpty() || (str2 = (String) list.get(0)) == null) ? "" : str2;
    }
}
