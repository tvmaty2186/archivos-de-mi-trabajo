package com.google.android.gms.internal.ads;

import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zztg {
    final /* synthetic */ zzth zza;
    private final Handler zzb;
    private final AudioTrack$StreamEventCallback zzc;

    public /* synthetic */ zztg(zzth zzthVar, byte[] bArr) {
        Objects.requireNonNull(zzthVar);
        this.zza = zzthVar;
        final Handler handlerZzd = zzfq.zzd(null);
        this.zzb = handlerZzd;
        zzte zzteVar = new zzte(this);
        this.zzc = zzteVar;
        Objects.requireNonNull(handlerZzd);
        zzthVar.zzu().registerStreamEventCallback(new Executor() { // from class: com.google.android.gms.internal.ads.zztf
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handlerZzd.post(runnable);
            }
        }, zzteVar);
    }

    public final /* synthetic */ void zza() {
        this.zza.zzu().unregisterStreamEventCallback(this.zzc);
        this.zzb.removeCallbacksAndMessages(null);
    }
}
