package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.os.StatFs;
import com.moloco.sdk.internal.utils.c;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$captureLoadMetrics$2", f = "VastAdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class M$a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ n b;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M$a(n nVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, Continuation<? super M$a> continuation) {
        super(2, continuation);
        this.b = nVar;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((M$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M$a(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        c cVar;
        String str;
        m55.getCOROUTINE_SUSPENDED();
        String str2 = null;
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        n nVar = this.b;
        File file = this.c.a.b;
        try {
            String parent = file.getParent();
            if (parent == null) {
                parent = file.getAbsolutePath();
            }
            StatFs statFs = new StatFs(parent);
            cVar = new c(statFs.getAvailableBytes(), statFs.getTotalBytes());
        } catch (Exception unused) {
            cVar = null;
        }
        if (cVar != null) {
            long j = cVar.b;
            Integer numValueOf = j > 0 ? Integer.valueOf((int) (((j - cVar.a) * 100) / j)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (iIntValue < 50) {
                    str = "low";
                } else {
                    str = iIntValue < 75 ? "medium" : "high";
                }
                str2 = str;
            }
        }
        nVar.l = str2;
        return Unit.a;
    }
}
