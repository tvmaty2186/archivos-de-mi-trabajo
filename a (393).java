package com.newleaf.app.android.victor.hall.series;

import android.content.Context;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import defpackage.ds5;
import defpackage.pc9;
import defpackage.qc9;
import defpackage.qv7;
import defpackage.sc9;
import defpackage.u58;
import defpackage.xi0;
import defpackage.xw5;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    /* JADX WARN: Type inference failed for: r0v2, types: [T, yt9] */
    public static void a(Context context, w wVar, ds5 ds5Var, int i2, int i3, int i4, String str, String str2) {
        context.getClass();
        if (wVar.J || wVar.N() || str2.length() == 0) {
            return;
        }
        qc9 qc9Var = qc9.a;
        pc9 pc9VarE = qc9Var.e(str2, null);
        String str3 = "discover";
        if (pc9VarE != null) {
            if (pc9VarE.c.isEmpty()) {
                pc9VarE = null;
            }
            if (pc9VarE != null) {
                boolean zIsAtLeast = false;
                if ((wVar.J || wVar.N()) ? false : ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                    if (!wVar.J && !wVar.N()) {
                        zIsAtLeast = ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED);
                    }
                    if (zIsAtLeast) {
                        new sc9(wVar, str3, i2, i3, i4, str, str2).invoke();
                        return;
                    } else {
                        qc9Var.a(str2);
                        return;
                    }
                }
                return;
            }
        }
        xw5 xw5Var = new xw5(context);
        xw5Var.show();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        qv7 qv7Var = new qv7(26, ref$BooleanRef, ref$ObjectRef);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        ref$ObjectRef.element = com.newleaf.app.android.victor.util.c.c(null, null, new SeriesBookDialogHelper$show$3(xw5Var, ref$BooleanRef, context, null), new SeriesBookDialogHelper$show$4(str2, ref$BooleanRef, xw5Var, wVar, ds5Var, "discover", i2, i3, i4, str, null));
        xw5Var.setOnCancelListener(new xi0(qv7Var, 2));
        xw5Var.f4597i = new u58(qv7Var, 22);
    }
}
