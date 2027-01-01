package com.crazymaple.apm.transport;

import com.newleaf.app.android.victor.VictorApplication;
import defpackage.cp;
import defpackage.sc;
import defpackage.u44;
import defpackage.uq;
import defpackage.vp;
import defpackage.we;
import defpackage.xj6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static uq a(VictorApplication victorApplication, String str, String str2, sc scVar, we weVar, boolean z, u44 u44Var) {
        cp cpVar = xj6.d;
        str.getClass();
        str2.getClass();
        u44Var.getClass();
        vp vpVar = new vp(victorApplication, str, weVar);
        return new uq(str, str2, scVar, new ApmConnectionConfig$Companion$forAndroid$2(vpVar), new ApmConnectionConfig$Companion$forAndroid$3(vpVar), z, cpVar, u44Var, new ApmConnectionConfig$Companion$forAndroid$4(vpVar), new ApmConnectionConfig$Companion$forAndroid$5(vpVar));
    }
}
