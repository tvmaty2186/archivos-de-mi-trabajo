package com.moloco.sdk.internal.services;

import android.content.Context;
import defpackage.j2b;
import defpackage.m55;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y {
    public final Context a;

    public y(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, ContinuationImpl continuationImpl) {
        v.a aVar;
        if (continuationImpl instanceof v.a) {
            aVar = (v.a) continuationImpl;
            int i2 = aVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new v.a(this, continuationImpl);
            }
        } else {
            aVar = new v.a(this, continuationImpl);
        }
        Object objK = aVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.c;
        if (i3 == 0) {
            kotlin.b.b(objK);
            v.b bVar = new v.b(this, null);
            aVar.c = 1;
            objK = kotlinx.coroutines.c.k(j, bVar, aVar);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objK);
        }
        Boolean bool = (Boolean) objK;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }
}
