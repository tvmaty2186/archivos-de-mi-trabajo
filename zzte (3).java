package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzte extends AudioTrack$StreamEventCallback {
    final /* synthetic */ zztg zza;

    public zzte(zztg zztgVar) {
        Objects.requireNonNull(zztgVar);
        this.zza = zztgVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i2) {
        zzeg zzegVarZzv = this.zza.zza.zzv();
        zzegVarZzv.zze(-1, zztd.zza);
        zzegVarZzv.zzf();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        zzeg zzegVarZzv = this.zza.zza.zzv();
        zzegVarZzv.zze(-1, zztb.zza);
        zzegVarZzv.zzf();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        zzeg zzegVarZzv = this.zza.zza.zzv();
        zzegVarZzv.zze(-1, zztc.zza);
        zzegVarZzv.zzf();
    }
}
