package com.facebook.login;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {
    public static boolean b(String str) {
        return str != null && (kotlin.text.d.y(str, "publish", false) || kotlin.text.d.y(str, "manage", false) || i0.j.contains(str));
    }

    public final i0 a() {
        if (i0.k == null) {
            synchronized (this) {
                i0.k = new i0();
                Unit unit = Unit.a;
            }
        }
        i0 i0Var = i0.k;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.h("instance");
        throw null;
    }
}
