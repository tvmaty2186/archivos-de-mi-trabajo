package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfqg {
    public static final zzfqm zza(zu5 zu5Var, Object obj, zzfqn zzfqnVar) {
        return new zzfqm(zzfqnVar, obj, null, zzfqn.zza, Collections.EMPTY_LIST, zu5Var, null);
    }

    public static final zzfqm zzb(Callable callable, Object obj, zzfqn zzfqnVar) {
        return zzc(callable, zzfqnVar.zze(), obj, zzfqnVar);
    }

    public static final zzfqm zzc(Callable callable, zzher zzherVar, Object obj, zzfqn zzfqnVar) {
        return new zzfqm(zzfqnVar, obj, null, zzfqn.zza, Collections.EMPTY_LIST, zzherVar.submit(callable), null);
    }

    public static final zzfqm zzd(final zzfqb zzfqbVar, zzher zzherVar, Object obj, zzfqn zzfqnVar) {
        return zzc(new Callable() { // from class: com.google.android.gms.internal.ads.zzfqf
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() throws Exception {
                zzfqbVar.zza();
                return null;
            }
        }, zzherVar, obj, zzfqnVar);
    }
}
