package com.appsflyer.internal;

import defpackage.ot0;
import defpackage.px8;
import defpackage.y02;
import java.lang.reflect.Field;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1gSDK implements AFj1hSDK {
    @Override // com.appsflyer.internal.AFj1hSDK
    @NotNull
    public final String getRevenue() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            Field declaredField = ot0.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            obj.getClass();
            objH = Result.m806constructorimpl((String) obj);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "";
        }
        return (String) objH;
    }
}
