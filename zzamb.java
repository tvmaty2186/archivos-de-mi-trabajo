package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamb implements zzalx {
    private final zzey zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzamb(zzge zzgeVar) {
        zzey zzeyVar = zzgeVar.zza;
        this.zza = zzeyVar;
        zzeyVar.zzh(12);
        this.zzc = zzeyVar.zzH() & 255;
        this.zzb = zzeyVar.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzb() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzc() {
        int i2 = this.zzc;
        if (i2 == 8) {
            return this.zza.zzs();
        }
        if (i2 == 16) {
            return this.zza.zzt();
        }
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        if (i3 % 2 != 0) {
            return this.zze & 15;
        }
        int iZzs = this.zza.zzs();
        this.zze = iZzs;
        return (iZzs & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
