package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchm implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzchv zzb;

    public zzchm(zzchv zzchvVar, MediaPlayer mediaPlayer) {
        this.zza = mediaPlayer;
        Objects.requireNonNull(zzchvVar);
        this.zzb = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zzb;
        zzchvVar.zzs(this.zza);
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzb();
        }
    }
}
