package com.alibaba.sdk.android.oss.network;

import defpackage.ex8;
import defpackage.fx8;
import defpackage.id7;
import defpackage.jd7;
import defpackage.n35;
import defpackage.r35;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkProgressHelper {
    public static ProgressTouchableRequestBody addProgressRequestBody(InputStream inputStream, long j, String str, ExecutionContext executionContext) {
        return new ProgressTouchableRequestBody(inputStream, j, str, executionContext);
    }

    public static jd7 addProgressResponseListener(jd7 jd7Var, final ExecutionContext executionContext) {
        id7 id7VarB = jd7Var.b();
        id7VarB.d.add(new r35() { // from class: com.alibaba.sdk.android.oss.network.NetworkProgressHelper.1
            @Override // defpackage.r35
            public fx8 intercept(n35 n35Var) throws IOException {
                fx8 fx8VarProceed = n35Var.proceed(n35Var.request());
                ex8 ex8VarY = fx8VarProceed.Y();
                ex8VarY.g = new ProgressTouchableResponseBody(fx8VarProceed.g, executionContext);
                return ex8VarY.c();
            }
        });
        return new jd7(id7VarB);
    }
}
