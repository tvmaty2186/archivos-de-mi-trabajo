package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaes {
    private final zzaek zza;
    private final zzael zzf;
    private final zzadl zzg;
    private long zzl;
    private final zzadh zzm;
    private final zzaei zzb = new zzaei();
    private final zzfm zzc = new zzfm(10);
    private final zzfm zzd = new zzfm(10);
    private final zzej zze = new zzej(16);
    private long zzh = C.TIME_UNSET;
    private zzbv zzk = zzbv.zza;
    private long zzi = C.TIME_UNSET;
    private long zzj = C.TIME_UNSET;

    public zzaes(zzadh zzadhVar, zzaek zzaekVar, zzael zzaelVar, zzadl zzadlVar) {
        this.zzm = zzadhVar;
        this.zza = zzaekVar;
        this.zzf = zzaelVar;
        this.zzg = zzadlVar;
    }

    private static Object zzh(zzfm zzfmVar) {
        zzgvz.zza(zzfmVar.zzc() > 0);
        while (zzfmVar.zzc() > 1) {
            zzfmVar.zzd();
        }
        Object objZzd = zzfmVar.zzd();
        objZzd.getClass();
        return objZzd;
    }

    public final void zza() {
        this.zze.zze();
        this.zzh = C.TIME_UNSET;
        this.zzi = C.TIME_UNSET;
        this.zzj = C.TIME_UNSET;
        zzfm zzfmVar = this.zzd;
        if (zzfmVar.zzc() > 0) {
            this.zzl = ((Long) zzh(zzfmVar)).longValue();
        }
        zzfm zzfmVar2 = this.zzc;
        if (zzfmVar2.zzc() > 0) {
            zzfmVar2.zza(0L, (zzbv) zzh(zzfmVar2));
        }
    }

    public final void zzb(long j, long j2) throws zzjr {
        while (true) {
            zzej zzejVar = this.zze;
            if (zzejVar.zzd()) {
                return;
            }
            zzfm zzfmVar = this.zzd;
            long jZzc = zzejVar.zzc();
            Long l = (Long) zzfmVar.zze(jZzc);
            if (l != null && l.longValue() != this.zzl) {
                this.zzl = l.longValue();
                this.zza.zzb(2);
            }
            zzadl zzadlVar = this.zzg;
            zzadlVar.zzb(1000 * jZzc);
            zzaek zzaekVar = this.zza;
            long j3 = this.zzl;
            zzaei zzaeiVar = this.zzb;
            int iZzm = zzaekVar.zzm(jZzc, j, j2, j3, false, false, zzadlVar.zzc(), zzadlVar.zzd(), zzaeiVar);
            if (iZzm != 5 && iZzm != 4) {
                this.zzf.zza(jZzc, zzaeiVar.zza());
            }
            if (iZzm == 0 || iZzm == 1) {
                this.zzi = jZzc;
                long jZzb = zzejVar.zzb();
                zzbv zzbvVar = (zzbv) this.zzc.zze(jZzb);
                if (zzbvVar != null && !zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzk)) {
                    this.zzk = zzbvVar;
                    this.zzm.zza(zzbvVar);
                }
                this.zzm.zzb(iZzm == 0 ? System.nanoTime() : zzaeiVar.zzb(), jZzb, zzaekVar.zzg());
            } else if (iZzm == 2 || iZzm == 3) {
                this.zzi = jZzc;
                zzejVar.zzb();
                final zzadh zzadhVar = this.zzm;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzadf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzadhVar.zza.zzB().zzc();
                    }
                };
                zzadi zzadiVar = zzadhVar.zza;
                zzadiVar.zzC().execute(runnable);
                ((zzafi) zzadiVar.zzz().remove()).zzb();
            } else if (iZzm != 4) {
                return;
            } else {
                this.zzi = jZzc;
            }
        }
    }

    public final void zzc(int i2, int i3) {
        long j = this.zzh;
        this.zzc.zza(j == C.TIME_UNSET ? 0L : j + 1, new zzbv(i2, i3, 1.0f));
    }

    public final void zzd(int i2, long j) {
        if (this.zze.zzd()) {
            this.zza.zzb(i2);
            this.zzl = j;
        } else {
            zzfm zzfmVar = this.zzd;
            long j2 = this.zzh;
            zzfmVar.zza(j2 == C.TIME_UNSET ? -4611686018427387904L : j2 + 1, Long.valueOf(j));
        }
    }

    public final void zze(long j) {
        this.zze.zza(j);
        this.zzh = j;
        this.zzj = C.TIME_UNSET;
    }

    public final void zzf() {
        long j = this.zzh;
        if (j == C.TIME_UNSET) {
            j = Long.MIN_VALUE;
            this.zzh = Long.MIN_VALUE;
            this.zzi = Long.MIN_VALUE;
        }
        this.zzj = j;
    }

    public final boolean zzg() {
        long j = this.zzj;
        return j != C.TIME_UNSET && this.zzi == j;
    }
}
