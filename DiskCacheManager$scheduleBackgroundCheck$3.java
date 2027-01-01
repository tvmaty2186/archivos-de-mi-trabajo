package com.newleaf.app.android.victor.manager;

import defpackage.j2b;
import defpackage.m55;
import defpackage.r32;
import defpackage.ws1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.DiskCacheManager$scheduleBackgroundCheck$3", f = "DiskCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiskCacheManager$scheduleBackgroundCheck$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public DiskCacheManager$scheduleBackgroundCheck$3(Continuation<? super DiskCacheManager$scheduleBackgroundCheck$3> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskCacheManager$scheduleBackgroundCheck$3(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiskCacheManager$scheduleBackgroundCheck$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        AtomicBoolean atomicBoolean = e.d;
        try {
            long jL = (r32.l() / 1024) / 1024;
            e.d(jL, 0L, "disk_bg_check");
            if (jL < 50) {
                e.d((r32.l() / 1024) / 1024, (e.a() / 1024) / 1024, "disk_bg_clean_done");
            }
            return Unit.a;
        } finally {
            atomicBoolean.set(false);
        }
    }
}
