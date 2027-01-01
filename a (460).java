package com.newleaf.app.android.victor.base.mvvm;

import com.google.gson.JsonSyntaxException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.h63;
import defpackage.hya;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.xab;
import defpackage.ya1;
import defpackage.yc8;
import defpackage.yt9;
import java.io.FileNotFoundException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class a extends xab {
    public long d;
    public final mr6 b = new mr6();
    public final mr6 c = new mr6();
    public boolean e = true;
    public String f = "";

    public static void e(Throwable th, String str, Function1 function1) {
        th.getClass();
        if ((th instanceof FileNotFoundException) || (th instanceof JsonSyntaxException)) {
            if (function1 != null) {
                function1.invoke(new ErrException("-5", ji1.o(R.string.common_load_fail_data_error), null, 4, null));
                return;
            }
            return;
        }
        if (th instanceof TimeOutException) {
            if (function1 != null) {
                function1.invoke(new ErrException("-2", ji1.o(R.string.network_exception_des), null, 4, null));
                return;
            }
            return;
        }
        if (th instanceof ErrException) {
            if (function1 != null) {
                function1.invoke(th);
            }
            if (str != null) {
                String string = Intrinsics.b(((ErrException) th).getCode(), "-11") ? "User login failed" : th.toString();
                c cVar = lt8.a;
                cVar.getClass();
                c.s(cVar, "-1", string, str, "", "", 0, 0, "", "", null, 512);
                return;
            }
            return;
        }
        if (function1 != null) {
            function1.invoke(new ErrException("-6", th.getMessage(), null, 4, null));
        }
        if (str != null) {
            c cVar2 = lt8.a;
            String string2 = th.toString();
            cVar2.getClass();
            c.s(cVar2, "-1", string2, str, "", "", 0, 0, "", "", null, 512);
        }
    }

    public static void f(a aVar, String str, String str2, String str3, Integer num, boolean z, Integer num2, yc8 yc8Var, int i2) {
        String str4;
        Integer num3 = (i2 & 8) != 0 ? null : num;
        boolean z2 = (i2 & 16) != 0 ? false : z;
        Integer num4 = (i2 & 32) != 0 ? null : num2;
        yc8 yc8Var2 = (i2 & 64) == 0 ? yc8Var : null;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar.d = System.currentTimeMillis();
        lt8.a.a0(str, str2, yc8Var2 != null ? yc8Var2.b : 0, (aVar.e || z2) ? str3 : "", (yc8Var2 == null || (str4 = yc8Var2.c) == null) ? "" : str4, num3, num4);
        if (aVar.e || z2) {
            aVar.f = str3;
        }
        aVar.e = false;
    }

    public final void g(String str, String str2) {
        str.getClass();
        str2.getClass();
        lt8.a.b0((System.currentTimeMillis() - this.d) / 1000, str, str2);
    }

    public final yt9 h(String str, Function1 function1, Function2 function2) {
        ya1 ya1VarL = hya.L(this);
        pa2 pa2Var = ow2.a;
        return ki1.C(ya1VarL, u82.b, null, new BaseViewModel$simpleLaunch$1(function2, function1, str, null), 2);
    }

    public final void i(h63 h63Var, Function2 function2) {
        ya1 ya1VarL = hya.L(this);
        pa2 pa2Var = ow2.a;
        ki1.C(ya1VarL, u82.b, null, new BaseViewModel$simpleLaunch2$1(function2, h63Var, null), 2);
    }

    @Override // defpackage.xab
    public void d() {
    }
}
