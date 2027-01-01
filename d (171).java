package com.newleaf.app.android.victor.util;

import android.os.Build;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import defpackage.abc;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.mu3;
import defpackage.nt2;
import defpackage.rv;
import defpackage.uq1;
import defpackage.yg4;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final f0 a;
    public static final gn8 b;
    public static uq1 c;
    public static CommonActivity d;
    public static final Lazy e;

    static {
        f0 f0VarD = abc.d(new mu3());
        a = f0VarD;
        b = new gn8(f0VarD);
        e = kotlin.a.b(new nt2(27));
    }

    public static mu3 a() {
        return (mu3) a.getValue();
    }

    public static void b(CommonActivity commonActivity) {
        try {
            if (Intrinsics.b(d, commonActivity)) {
                return;
            }
            if (Build.VERSION.SDK_INT < 30 ? false : commonActivity.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")) {
                uq1 uq1Var = c;
                if (uq1Var != null) {
                    abc.m(uq1Var, null);
                }
                c = null;
                d = commonActivity;
                uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(rv.b(), (yg4) e.getValue()));
                c = uq1VarB;
                ki1.C(uq1VarB, null, null, new FoldableDeviceHelper$register$1(commonActivity, null), 3);
            }
        } catch (Throwable unused) {
            uq1 uq1Var2 = c;
            if (uq1Var2 != null) {
                abc.m(uq1Var2, null);
            }
            c = null;
            d = null;
        }
    }
}
