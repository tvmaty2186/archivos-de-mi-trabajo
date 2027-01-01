package com.explorestack.protobuf;

import defpackage.fh3;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class a2 {
    public static volatile a2 b;
    public static final a2 c = new a2();
    public final Map a;

    public a2(a2 a2Var) {
        if (a2Var == c) {
            this.a = Collections.EMPTY_MAP;
        } else {
            this.a = Collections.unmodifiableMap(a2Var.a);
        }
    }

    public static a2 a() {
        a2 a2Var;
        a2 a2Var2 = b;
        if (a2Var2 != null) {
            return a2Var2;
        }
        synchronized (a2.class) {
            try {
                a2Var = b;
                if (a2Var == null) {
                    Class cls = fh3.a;
                    a2 a2Var3 = null;
                    if (cls != null) {
                        try {
                            a2Var3 = (a2) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    a2Var = a2Var3 != null ? a2Var3 : c;
                    b = a2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a2Var;
    }

    public a2() {
        this.a = Collections.EMPTY_MAP;
    }
}
