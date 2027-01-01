package io.adjoe.protection.core;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k {
    String a;
    String b;

    @Nullable
    String c;
    Map<String, String> d;
    Map<String, String> e;
    int f;
    int g;

    public k(String str, String str2) {
        this.f = 60000;
        this.g = 60000;
        this.a = str;
        this.b = str2;
        this.d = new HashMap();
        this.e = new HashMap();
    }

    public final void a(String str, String str2) {
        this.d.put(str, str2);
    }

    public final void b() {
        this.f = 30000;
    }

    public final void a() {
        this.g = 30000;
    }

    public k(String str, String str2, @Nullable String str3) {
        this(str, str2);
        this.c = str3;
    }
}
