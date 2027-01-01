package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzacu extends Executor {
    static zzacu zzb(Executor executor, zzdu zzduVar) {
        return new zzact(executor, zzduVar);
    }

    void zza();
}
