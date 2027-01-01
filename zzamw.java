package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamw {
    public final zzane zza;
    public final zzanh zzb;
    public final zzaia zzc;

    @Nullable
    public final zzaib zzd;
    public int zze;
    private final boolean zzf;
    private final boolean zzg;

    @Nullable
    private zzv zzh;

    public zzamw(zzane zzaneVar, zzanh zzanhVar, zzaia zzaiaVar) {
        this.zza = zzaneVar;
        this.zzb = zzanhVar;
        this.zzc = zzaiaVar;
        this.zzf = zzaneVar.zzb == 2;
        this.zzg = Objects.equals(zzaneVar.zzg.zzp, "application/x-itut-t35");
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzaneVar.zzg.zzp) ? new zzaib() : null;
    }

    public final /* synthetic */ boolean zza() {
        return this.zzf;
    }

    public final /* synthetic */ boolean zzb() {
        return this.zzg;
    }

    public final /* synthetic */ zzv zzc() {
        return this.zzh;
    }

    public final /* synthetic */ void zzd(zzv zzvVar) {
        this.zzh = zzvVar;
    }
}
