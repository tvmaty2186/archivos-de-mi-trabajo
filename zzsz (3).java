package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzsz extends zztd {
    private zzqp zza;

    static {
        new zzua(zzsz.class);
    }

    public zzsz(zzqp zzqpVar, boolean z, boolean z2) {
        super(zzqpVar.size());
        this.zza = zzqpVar;
    }

    private final void zzz(zzqp zzqpVar) {
        int iZzy = zzy();
        zzpn.zze(iZzy >= 0, "Less than 0 remaining futures");
        if (iZzy == 0) {
            this.seenExceptionsField = null;
            zzf();
            zzx(2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final void zzc() {
        zzqp zzqpVar = this.zza;
        zzx(1);
        if ((zzqpVar != null) && isCancelled()) {
            boolean zZzj = zzj();
            zzsa it = zzqpVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zZzj);
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String zzd() {
        zzqp zzqpVar = this.zza;
        return zzqpVar != null ? "futures=".concat(zzqpVar.toString()) : super.zzd();
    }

    public final void zze() {
        Objects.requireNonNull(this.zza);
        if (this.zza.isEmpty()) {
            zzf();
            return;
        }
        zzqp zzqpVar = this.zza;
        final zzqp zzqpVar2 = null;
        Runnable runnable = new Runnable(zzqpVar2) { // from class: com.google.ads.interactivemedia.v3.internal.zzsy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzw(null);
            }
        };
        zzsa it = zzqpVar.iterator();
        while (it.hasNext()) {
            zu5 zu5Var = (zu5) it.next();
            if (zu5Var.isDone()) {
                zzz(null);
            } else {
                zu5Var.addListener(runnable, zzti.INSTANCE);
            }
        }
    }

    public abstract void zzf();

    public final /* synthetic */ void zzw(zzqp zzqpVar) {
        zzz(null);
    }

    public void zzx(int i2) {
        this.zza = null;
    }
}
