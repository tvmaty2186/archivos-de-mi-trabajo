package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ho3;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzank implements zzanr {
    private final zzanq zza;
    private final long zzb;
    private final long zzc;
    private final zzanv zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzank(zzanv zzanvVar, long j, long j2, long j3, long j4, boolean z) {
        zzgvz.zza(j >= 0 && j2 > j);
        this.zzd = zzanvVar;
        this.zzb = j;
        this.zzc = j2;
        if (j3 == j2 - j || z) {
            this.zzf = j4;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzanq();
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    public final long zza(zzagp zzagpVar) throws IOException {
        long j;
        long j2;
        long j3;
        int i2 = this.zze;
        long jMax = -1;
        if (i2 == 0) {
            j = 0;
            long jZzn = zzagpVar.zzn();
            this.zzg = jZzn;
            this.zze = 1;
            long j4 = this.zzc - 65307;
            if (j4 > jZzn) {
                return j4;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long j5 = this.zzi;
                long j6 = this.zzj;
                if (j5 == j6) {
                    j3 = -1;
                    j2 = 2;
                } else {
                    long jZzn2 = zzagpVar.zzn();
                    zzanq zzanqVar = this.zza;
                    if (zzanqVar.zzb(zzagpVar, j6)) {
                        zzanqVar.zzc(zzagpVar, false);
                        zzagpVar.zzl();
                        long j7 = this.zzh;
                        j2 = 2;
                        long j8 = zzanqVar.zzb;
                        long j9 = j7 - j8;
                        int i3 = zzanqVar.zzd + zzanqVar.zze;
                        if (j9 < 0 || j9 >= 72000) {
                            if (j9 < 0) {
                                this.zzj = jZzn2;
                                this.zzl = j8;
                            } else {
                                this.zzi = ((long) i3) + zzagpVar.zzn();
                                this.zzk = j8;
                            }
                            long j10 = this.zzj;
                            long j11 = this.zzi;
                            long j12 = j10 - j11;
                            if (j12 < 100000) {
                                this.zzj = j11;
                                j3 = -1;
                                jMax = j11;
                            } else {
                                long jZzn3 = zzagpVar.zzn() - (((long) i3) * (j9 <= 0 ? 2L : 1L));
                                j3 = -1;
                                String str = zzfq.zza;
                                jMax = Math.max(j11, Math.min(((j9 * j12) / (this.zzl - this.zzk)) + jZzn3, j10 - 1));
                            }
                        } else {
                            j3 = -1;
                        }
                    } else {
                        long j13 = this.zzi;
                        if (j13 == jZzn2) {
                            ho3.h("No ogg page can be found.");
                            return 0L;
                        }
                        j3 = -1;
                        j2 = 2;
                        jMax = j13;
                    }
                }
                if (jMax != j3) {
                    return jMax;
                }
                this.zze = 3;
            } else {
                if (i2 != 3) {
                    return -1L;
                }
                j3 = -1;
                j2 = 2;
            }
            while (true) {
                zzanq zzanqVar2 = this.zza;
                zzanqVar2.zzb(zzagpVar, j3);
                zzanqVar2.zzc(zzagpVar, false);
                if (zzanqVar2.zzb > this.zzh) {
                    zzagpVar.zzl();
                    this.zze = 4;
                    return -(this.zzk + j2);
                }
                zzagpVar.zzf(zzanqVar2.zzd + zzanqVar2.zze);
                this.zzi = zzagpVar.zzn();
                this.zzk = zzanqVar2.zzb;
                j3 = -1;
            }
        } else {
            j = 0;
        }
        zzanq zzanqVar3 = this.zza;
        zzanqVar3.zza();
        if (!zzanqVar3.zzb(zzagpVar, -1L)) {
            zg0.g();
            return j;
        }
        zzanqVar3.zzc(zzagpVar, false);
        zzagpVar.zzf(zzanqVar3.zzd + zzanqVar3.zze);
        long j14 = zzanqVar3.zzb;
        while ((zzanqVar3.zza & 4) != 4 && zzanqVar3.zzb(zzagpVar, -1L) && zzagpVar.zzn() < this.zzc && zzanqVar3.zzc(zzagpVar, true) && zzags.zzd(zzagpVar, zzanqVar3.zzd + zzanqVar3.zze)) {
            j14 = zzanqVar3.zzb;
        }
        this.zzf = j14;
        this.zze = 4;
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    public final void zzb(long j) {
        long j2 = this.zzf - 1;
        String str = zzfq.zza;
        this.zzh = Math.max(0L, Math.min(j, j2));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    @Nullable
    public final /* bridge */ /* synthetic */ zzahr zzc() {
        byte[] bArr = null;
        if (this.zzf != 0) {
            return new zzanj(this, bArr);
        }
        return null;
    }

    public final /* synthetic */ long zzd() {
        return this.zzb;
    }

    public final /* synthetic */ long zze() {
        return this.zzc;
    }

    public final /* synthetic */ zzanv zzf() {
        return this.zzd;
    }

    public final /* synthetic */ long zzg() {
        return this.zzf;
    }
}
