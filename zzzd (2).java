package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzzd implements zzxs {
    private final zzhv zza;
    private final zzym zzb;
    private int zzc;
    private final zzacf zzd;

    public zzzd(zzhv zzhvVar, final zzagu zzaguVar) {
        zzym zzymVar = new zzym() { // from class: com.google.android.gms.internal.ads.zzzc
            @Override // com.google.android.gms.internal.ads.zzym
            public final /* synthetic */ zzyn zza(zzqn zzqnVar) {
                return new zzww(zzaguVar);
            }
        };
        zzacf zzacfVar = new zzacf(-1);
        this.zza = zzhvVar;
        this.zzb = zzymVar;
        this.zzd = zzacfVar;
        this.zzc = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
    }

    public final zzzd zza(int i2) {
        this.zzc = i2;
        return this;
    }

    public final zzze zzb(zzak zzakVar) {
        zzakVar.zzb.getClass();
        return new zzze(zzakVar, this.zza, this.zzb, zzux.zza, this.zzd, this.zzc, true, 0, null, null, null);
    }
}
