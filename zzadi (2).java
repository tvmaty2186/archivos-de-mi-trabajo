package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzadi implements zzafk {
    private final zzaek zza;
    private final zzael zzb;
    private final zzaes zzc;
    private final Queue zzd;
    private final zzadl zze;

    @Nullable
    private Surface zzf;
    private zzv zzg;
    private long zzh;
    private zzafh zzi;
    private Executor zzj;
    private zzaeh zzk;

    public zzadi(final zzaek zzaekVar, zzael zzaelVar, zzdp zzdpVar) {
        this.zza = zzaekVar;
        this.zzb = zzaelVar;
        zzaekVar.zzh(zzdpVar);
        zzadl zzadlVar = new zzadl(new zzadj() { // from class: com.google.android.gms.internal.ads.zzadd
            @Override // com.google.android.gms.internal.ads.zzadj
            public final /* synthetic */ void zza(float f) {
                zzaekVar.zzf(f);
            }
        });
        this.zze = zzadlVar;
        this.zzc = new zzaes(new zzadh(this, null), zzaekVar, zzaelVar, zzadlVar);
        this.zzd = new ArrayDeque();
        this.zzg = new zzt().zzQ();
        this.zzh = C.TIME_UNSET;
        this.zzi = zzafh.zzb;
        this.zzj = zzada.zza;
        this.zzk = zzadb.zza;
    }

    public final /* synthetic */ Surface zzA() {
        return this.zzf;
    }

    public final /* synthetic */ zzafh zzB() {
        return this.zzi;
    }

    public final /* synthetic */ Executor zzC() {
        return this.zzj;
    }

    public final /* synthetic */ zzaeh zzD() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zza() {
        this.zzb.zzd();
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzb() {
        this.zzb.zzd();
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzc(zzafh zzafhVar, Executor executor) {
        this.zzi = zzafhVar;
        this.zzj = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzd(zzv zzvVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zze() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzf() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzg(boolean z) {
        if (z) {
            this.zza.zzn();
        }
        this.zzb.zzd();
        this.zzc.zza();
        this.zzd.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzh(boolean z) {
        return this.zza.zzj(z);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzi() {
        this.zzc.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzj() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final Surface zzk() {
        Surface surface = this.zzf;
        surface.getClass();
        return surface;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzl(zzaeh zzaehVar) {
        this.zzk = zzaehVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzm(float f) {
        this.zza.zzp(f);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzn(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzo(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzp(Surface surface, zzez zzezVar) {
        this.zzf = surface;
        this.zza.zze(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzq() {
        this.zzf = null;
        this.zza.zze(null);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzr(int i2) {
        this.zza.zzo(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzs(int i2, zzv zzvVar, long j, int i3, List list) {
        zzgvz.zzh(list.isEmpty());
        int i4 = zzvVar.zzw;
        zzv zzvVar2 = this.zzg;
        if (i4 != zzvVar2.zzw || zzvVar.zzx != zzvVar2.zzx) {
            this.zzc.zzc(i4, zzvVar.zzx);
        }
        float f = zzvVar.zzA;
        if (f != this.zzg.zzA) {
            this.zze.zza(f);
        }
        this.zzg = zzvVar;
        if (j != this.zzh) {
            this.zzc.zzd(i3, j);
            this.zzh = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzt() {
        this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzu(long j, zzafi zzafiVar) {
        this.zzd.add(zzafiVar);
        this.zzc.zze(j);
        this.zzj.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzadc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzy();
            }
        });
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzv(long j, long j2) throws zzafj {
        try {
            this.zzc.zzb(j, j2);
        } catch (zzjr e) {
            throw new zzafj(e, this.zzg);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzw(boolean z) {
        this.zza.zzk(z);
    }

    public final /* synthetic */ void zzy() {
        this.zzi.zza();
    }

    public final /* synthetic */ Queue zzz() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzx() {
    }
}
