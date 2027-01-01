package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzand {
    private int zza;
    private int zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;

    @Nullable
    private zzv zzg;
    private int zzh;

    @Nullable
    private zzanf[] zzi;
    private int zzj;

    @Nullable
    private zzhcp zzk;

    @Nullable
    private zzhcp zzl;
    private boolean zzm;
    private int zzn;

    public /* synthetic */ zzand(zzane zzaneVar, byte[] bArr) {
        this.zza = zzaneVar.zza;
        this.zzb = zzaneVar.zzb;
        this.zzc = zzaneVar.zzc;
        this.zzd = zzaneVar.zzd;
        this.zze = zzaneVar.zze;
        this.zzf = zzaneVar.zzf;
        this.zzg = zzaneVar.zzg;
        this.zzh = zzaneVar.zzh;
        this.zzi = zzaneVar.zzb();
        this.zzj = zzaneVar.zzk;
        this.zzk = zzaneVar.zzi;
        this.zzl = zzaneVar.zzj;
        this.zzm = zzaneVar.zzm;
        this.zzn = zzaneVar.zzl;
    }

    public final /* synthetic */ zzhcp zzA() {
        return this.zzl;
    }

    public final /* synthetic */ boolean zzB() {
        return this.zzm;
    }

    public final /* synthetic */ int zzC() {
        return this.zzn;
    }

    public final zzand zza(int i2) {
        this.zza = i2;
        return this;
    }

    public final zzand zzb(int i2) {
        this.zzb = i2;
        return this;
    }

    public final zzand zzc(long j) {
        this.zzc = j;
        return this;
    }

    public final zzand zzd(long j) {
        this.zzd = j;
        return this;
    }

    public final zzand zze(long j) {
        this.zze = j;
        return this;
    }

    public final zzand zzf(long j) {
        this.zzf = j;
        return this;
    }

    public final zzand zzg(zzv zzvVar) {
        this.zzg = zzvVar;
        return this;
    }

    public final zzand zzh(int i2) {
        this.zzh = i2;
        return this;
    }

    public final zzand zzi(@Nullable zzanf[] zzanfVarArr) {
        this.zzi = (zzanf[]) zzanfVarArr.clone();
        return this;
    }

    public final zzand zzj(int i2) {
        this.zzj = i2;
        return this;
    }

    public final zzand zzk(@Nullable zzhcp zzhcpVar) {
        this.zzk = zzhcpVar;
        return this;
    }

    public final zzand zzl(@Nullable zzhcp zzhcpVar) {
        this.zzl = zzhcpVar;
        return this;
    }

    public final zzand zzm(boolean z) {
        this.zzm = z;
        return this;
    }

    public final zzand zzn(int i2) {
        this.zzn = i2;
        return this;
    }

    public final zzane zzo() {
        this.zzg.getClass();
        return new zzane(this, null);
    }

    public final /* synthetic */ int zzp() {
        return this.zza;
    }

    public final /* synthetic */ int zzq() {
        return this.zzb;
    }

    public final /* synthetic */ long zzr() {
        return this.zzc;
    }

    public final /* synthetic */ long zzs() {
        return this.zzd;
    }

    public final /* synthetic */ long zzt() {
        return this.zze;
    }

    public final /* synthetic */ long zzu() {
        return this.zzf;
    }

    public final /* synthetic */ zzv zzv() {
        return this.zzg;
    }

    public final /* synthetic */ int zzw() {
        return this.zzh;
    }

    public final /* synthetic */ zzanf[] zzx() {
        return this.zzi;
    }

    public final /* synthetic */ int zzy() {
        return this.zzj;
    }

    public final /* synthetic */ zzhcp zzz() {
        return this.zzk;
    }

    public zzand() {
        this.zzb = -1;
        this.zzc = -1L;
        this.zzd = -1L;
        this.zze = C.TIME_UNSET;
        this.zzf = C.TIME_UNSET;
        this.zzh = 0;
        this.zzm = true;
        this.zzn = -1;
    }
}
