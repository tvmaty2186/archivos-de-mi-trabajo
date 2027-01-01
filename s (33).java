package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.pm.PackageInfo;
import defpackage.px8;
import defpackage.y02;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public final Context a;
    public r b;

    public s(Context context) {
        this.a = context;
    }

    public final r a() {
        Object objH;
        Context context = this.a;
        r rVar = this.b;
        if (rVar != null) {
            return rVar;
        }
        try {
            px8 px8Var = Result.Companion;
            String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
            PackageInfo packageInfoA = t.a(context);
            String str = packageInfoA.packageName;
            str.getClass();
            String str2 = packageInfoA.versionName;
            str2.getClass();
            r rVar2 = new r(string, str, str2);
            this.b = rVar2;
            objH = Result.m806constructorimpl(rVar2);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        r rVar3 = (r) objH;
        return rVar3 == null ? new r("", "", "") : rVar3;
    }
}
