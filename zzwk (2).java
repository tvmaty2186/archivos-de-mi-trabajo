package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzwk {
    private final int zza;

    @Nullable
    private MediaCodecInfo[] zzb;

    public zzwk(boolean z, boolean z2, boolean z3) {
        int i2 = 1;
        if (!z && !z2 && !z3) {
            i2 = 0;
        }
        this.zza = i2;
    }

    private final void zzc() {
        if (this.zzb == null) {
            this.zzb = new MediaCodecList(this.zza).getCodecInfos();
        }
    }

    public final int zza() {
        zzc();
        return this.zzb.length;
    }

    public final MediaCodecInfo zzb(int i2) {
        zzc();
        return this.zzb[i2];
    }
}
