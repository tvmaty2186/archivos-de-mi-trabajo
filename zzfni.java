package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfni {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzher zzc;

    public zzfni(Callable callable, zzher zzherVar) {
        this.zzb = callable;
        this.zzc = zzherVar;
    }

    public final synchronized void zza(int i2) {
        Deque deque = this.zza;
        int size = i2 - deque.size();
        for (int i3 = 0; i3 < size; i3++) {
            deque.add(this.zzc.submit(this.zzb));
        }
    }

    @Nullable
    public final synchronized zu5 zzb() {
        zza(1);
        return (zu5) this.zza.poll();
    }

    public final synchronized void zzc(zu5 zu5Var) {
        this.zza.addFirst(zu5Var);
    }
}
