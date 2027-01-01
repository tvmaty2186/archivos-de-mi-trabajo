package com.google.android.gms.internal.ads;

import defpackage.abc;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zzgvd extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgvb zzc;
    final /* synthetic */ Function2 zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvd(zzgvb zzgvbVar, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgvbVar;
        this.zzd = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgvd zzgvdVar = new zzgvd(this.zzc, this.zzd, continuation);
        zzgvdVar.zze = obj;
        return zzgvdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgvd) create((ws1) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Function2 function2;
        Mutex mutexZza;
        Throwable th;
        Mutex mutex;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.zzb;
        try {
            if (i2 == 0) {
                b.b(obj);
                abc.x((ws1) this.zze);
                zzgvb zzgvbVar = this.zzc;
                function2 = this.zzd;
                mutexZza = zzgvbVar.zza();
                this.zze = mutexZza;
                this.zza = function2;
                this.zzb = 1;
                if (zzgve.zzc(mutexZza, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                mutex = (Mutex) this.zze;
                try {
                    b.b(obj);
                    Mutex.unlock$default(mutex, null, 1, null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    Mutex.unlock$default(mutex, null, 1, null);
                    throw th;
                }
            }
            function2 = (Function2) this.zza;
            Mutex mutex2 = (Mutex) this.zze;
            b.b(obj);
            mutexZza = mutex2;
            this.zze = mutexZza;
            this.zza = null;
            this.zzb = 2;
            Object objV = abc.v(function2, this);
            if (objV != coroutine_suspended) {
                Mutex mutex3 = mutexZza;
                obj = objV;
                mutex = mutex3;
                Mutex.unlock$default(mutex, null, 1, null);
                return obj;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutexZza;
            th = th3;
            mutex = mutex4;
            Mutex.unlock$default(mutex, null, 1, null);
            throw th;
        }
    }
}
