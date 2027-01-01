package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zztv {
    private final zzv zza;
    private final zzv zzb;
    private final int zzc;
    private final int zzd;
    private final zzrm zze;
    private final zzck zzf;
    private final zzbf zzg;

    @Nullable
    private final Object zzh;

    private zztv(zzv zzvVar, zzv zzvVar2, int i2, int i3, zzrm zzrmVar, zzck zzckVar, zzbf zzbfVar, @Nullable Object obj) {
        this.zza = zzvVar;
        this.zzb = zzvVar2;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = zzrmVar;
        this.zzf = zzckVar;
        this.zzg = zzbfVar;
        this.zzh = obj;
    }

    public final /* synthetic */ zztv zza(zzrm zzrmVar) {
        return new zztv(this.zza, this.zzb, this.zzc, this.zzd, zzrmVar, this.zzf, this.zzg, this.zzh);
    }

    public final /* synthetic */ long zzb(long j) {
        return zzfq.zzu(j, this.zza.zzK);
    }

    public final /* synthetic */ long zzc(long j) {
        return zzfq.zzu(j, this.zze.zzb);
    }

    public final /* synthetic */ zzsg zzd() {
        zzrm zzrmVar = this.zze;
        return new zzsg(zzrmVar.zza, zzrmVar.zzb, zzrmVar.zzc, false, false, zzrmVar.zze);
    }

    public final /* synthetic */ boolean zze() {
        return Objects.equals(this.zza.zzp, MimeTypes.AUDIO_RAW);
    }

    public final /* synthetic */ zzv zzf() {
        return this.zza;
    }

    public final /* synthetic */ zzv zzg() {
        return this.zzb;
    }

    public final /* synthetic */ int zzh() {
        return this.zzc;
    }

    public final /* synthetic */ int zzi() {
        return this.zzd;
    }

    public final /* synthetic */ zzrm zzj() {
        return this.zze;
    }

    public final /* synthetic */ zzck zzk() {
        return this.zzf;
    }

    public final /* synthetic */ zzbf zzl() {
        return this.zzg;
    }

    public final /* synthetic */ Object zzm() {
        return this.zzh;
    }

    public /* synthetic */ zztv(zzv zzvVar, zzv zzvVar2, int i2, int i3, zzrm zzrmVar, zzck zzckVar, zzbf zzbfVar, Object obj, byte[] bArr) {
        this(zzvVar, zzvVar2, i2, i3, zzrmVar, zzckVar, zzbfVar, obj);
    }
}
