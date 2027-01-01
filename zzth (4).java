package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzth extends zzsz {
    private zztg zza;

    public zzth(zzqp zzqpVar, boolean z, Executor executor, Callable callable) {
        super(zzqpVar, false, false);
        this.zza = new zztf(this, callable, executor);
        zze();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsz
    public final void zzf() {
        zztg zztgVar = this.zza;
        if (zztgVar != null) {
            zztgVar.zze();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final void zzi() {
        zztg zztgVar = this.zza;
        if (zztgVar != null) {
            zztgVar.zzh();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsz
    public final void zzx(int i2) {
        super.zzx(i2);
        if (i2 == 1) {
            this.zza = null;
        }
    }

    public final /* synthetic */ void zzz(zztg zztgVar) {
        this.zza = null;
    }
}
