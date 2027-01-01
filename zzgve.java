package com.google.android.gms.internal.ads;

import defpackage.ki1;
import defpackage.m55;
import defpackage.mc2;
import defpackage.ws1;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zzgve {
    @NotNull
    public static final mc2 zza(@NotNull ws1 ws1Var, @NotNull zzgvb zzgvbVar, @NotNull Function2 function2) {
        ws1Var.getClass();
        zzgvbVar.getClass();
        function2.getClass();
        return ki1.f(ws1Var, EmptyCoroutineContext.INSTANCE, CoroutineStart.UNDISPATCHED, new zzgvd(zzgvbVar, function2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zzc(Mutex mutex, Continuation continuation) {
        if (IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(zzgvc.zza, mutex, continuation) != m55.getCOROUTINE_SUSPENDED()) {
            IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation).resumeWith(Result.m806constructorimpl(Unit.a));
        }
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == m55.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.a;
    }
}
