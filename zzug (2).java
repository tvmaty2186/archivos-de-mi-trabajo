package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzug implements zzsj {
    final /* synthetic */ zzuh zza;

    public /* synthetic */ zzug(zzuh zzuhVar, byte[] bArr) {
        Objects.requireNonNull(zzuhVar);
        this.zza = zzuhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsj
    public final void zza(Exception exc) {
        zzeh.zzf("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzaB().zzi(exc);
    }
}
