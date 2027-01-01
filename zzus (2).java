package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzus {
    public final int zza;

    @Nullable
    public final zzxt zzb;
    private final CopyOnWriteArrayList zzc;

    private zzus(CopyOnWriteArrayList copyOnWriteArrayList, int i2, @Nullable zzxt zzxtVar) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzxtVar;
    }

    @CheckResult
    public final zzus zza(int i2, @Nullable zzxt zzxtVar) {
        return new zzus(this.zzc, 0, zzxtVar);
    }

    public final void zzb(Handler handler, zzut zzutVar) {
        this.zzc.add(new zzur(handler, zzutVar));
    }

    public final void zzc(zzut zzutVar) {
        CopyOnWriteArrayList<zzur> copyOnWriteArrayList = this.zzc;
        for (zzur zzurVar : copyOnWriteArrayList) {
            if (zzurVar.zza == zzutVar) {
                copyOnWriteArrayList.remove(zzurVar);
            }
        }
    }

    public zzus() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
