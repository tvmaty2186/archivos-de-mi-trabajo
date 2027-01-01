package com.newleaf.app.android.victor.util;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        Lazy lazy = c.a;
        c.c(null, "api/video/user/updateDevFp", null, new CommonNetWorkUtils$updateDevFingerprint$1$1(str, null));
        return Unit.a;
    }
}
