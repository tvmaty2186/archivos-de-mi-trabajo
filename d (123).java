package com.moloco.sdk.internal.services;

import android.content.SharedPreferences;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final SharedPreferences a;

    public d(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final Object a(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new D$h(str2, this, str, null), continuationImpl);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public final Object b(String str, ContinuationImpl continuationImpl) throws Throwable {
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new D$g(this, str, null), continuationImpl);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
