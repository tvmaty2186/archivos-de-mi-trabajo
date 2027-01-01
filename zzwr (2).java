package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzwr implements zzvv {
    private final MediaCodec zza;

    public zzwr(MediaCodec mediaCodec) {
        this.zza = mediaCodec;
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zzb(int i2, int i3, int i4, long j, int i5) {
        this.zza.queueInputBuffer(i2, 0, i4, j, i5);
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zzc(int i2, int i3, zziz zzizVar, long j, int i4) {
        this.zza.queueSecureInputBuffer(i2, 0, zzizVar.zzb(), j, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zzd(Bundle bundle) {
        this.zza.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzvv
    public final void zzg() {
    }
}
