package com.unity3d.ads.core.domain.capability;

import defpackage.px8;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"isClassResolvable", "", "className", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapabilitiesCheckerKt {
    public static final boolean isClassResolvable(@NotNull String str) {
        Object objH;
        str.getClass();
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Class.forName(str, false, CapabilitiesChecker.class.getClassLoader()));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return Result.m813isSuccessimpl(objH);
    }
}
