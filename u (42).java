package com.vungle.ads.internal.network;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import defpackage.bt0;
import defpackage.fx8;
import defpackage.hn8;
import defpackage.mu8;
import defpackage.n35;
import defpackage.ou8;
import defpackage.r35;
import defpackage.tu8;
import defpackage.vc4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u implements r35 {
    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) throws Throwable {
        n35Var.getClass();
        ou8 ou8VarRequest = n35Var.request();
        tu8 tu8Var = ou8VarRequest.d;
        if (tu8Var == null || ou8VarRequest.c.c(HttpHeaders.CONTENT_ENCODING) != null) {
            return n35Var.proceed(ou8VarRequest);
        }
        mu8 mu8VarB = ou8VarRequest.b();
        mu8VarB.e(HttpHeaders.CONTENT_ENCODING, "gzip");
        String str = ou8VarRequest.b;
        bt0 bt0Var = new bt0();
        hn8 hn8Var = new hn8(new vc4(bt0Var));
        tu8Var.writeTo(hn8Var);
        hn8Var.close();
        mu8VarB.f(new t(tu8Var, bt0Var), str);
        return n35Var.proceed(mu8VarB.b());
    }
}
