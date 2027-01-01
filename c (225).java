package com.newleaf.app.android.victor.util;

import defpackage.ba1;
import defpackage.ki1;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Lazy a = kotlin.a.b(new ba1(20));
    public static final Lazy b = kotlin.a.b(new ba1(21));

    public static xh5 a(Function2 function2) {
        return ki1.C((ws1) b.getValue(), null, null, new CoroutinesUtils$ioLaunch$1(function2, null), 3);
    }

    public static xh5 b(ns1 ns1Var, Function2 function2, Function2 function3, int i2) {
        if ((i2 & 2) != 0) {
            ns1Var = null;
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        ws1 ws1Var = (ws1) a.getValue();
        if (ns1Var == null) {
            ns1Var = ow2.a;
        }
        return ki1.C(ws1Var, ns1Var, null, new CoroutinesUtils$launch$1(function3, function2, null), 2);
    }

    public static yt9 c(ws1 ws1Var, String str, Function2 function2, Function2 function3) {
        if (ws1Var == null) {
            ws1Var = (ws1) a.getValue();
        }
        pa2 pa2Var = ow2.a;
        return ki1.C(ws1Var, u82.b, null, new CoroutinesUtils$simpleLaunch$1(function3, function2, str, null), 2);
    }

    public static yt9 d(String str, Function2 function2, Function2 function3) {
        return c(null, str, function2, function3);
    }

    public static yt9 e(Function2 function2, Function2 function3) {
        return c(null, null, function2, function3);
    }

    public static void f(String str, Function2 function2) {
        c(null, str, null, function2);
    }
}
