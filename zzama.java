package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzama implements zzalx {
    private final int zza;
    private final int zzb;
    private final zzey zzc;

    public zzama(zzge zzgeVar, zzv zzvVar) {
        zzey zzeyVar = zzgeVar.zza;
        this.zzc = zzeyVar;
        zzeyVar.zzh(12);
        int iZzH = zzeyVar.zzH();
        if (MimeTypes.AUDIO_RAW.equals(zzvVar.zzp)) {
            int iZzI = zzfq.zzI(zzvVar.zzL) * zzvVar.zzI;
            if (iZzH % iZzI != 0) {
                zzeh.zzc("BoxParsers", k5c.g(iZzI, iZzH, "Audio sample size mismatch. stsd sample size: ", ", stsz sample size: ", new StringBuilder(String.valueOf(iZzI).length() + 66 + String.valueOf(iZzH).length())));
                iZzH = iZzI;
            }
        }
        this.zza = iZzH == 0 ? -1 : iZzH;
        this.zzb = zzeyVar.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzc() {
        int i2 = this.zza;
        return i2 == -1 ? this.zzc.zzH() : i2;
    }
}
