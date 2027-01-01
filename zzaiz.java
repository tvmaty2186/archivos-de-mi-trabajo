package com.google.android.gms.internal.ads;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaiz implements zzago {
    private zzagr zzf;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private boolean zzn;
    private zzaix zzo;
    private zzajd zzp;
    private final zzey zza = new zzey(4);
    private final zzey zzb = new zzey(9);
    private final zzey zzc = new zzey(11);
    private final zzey zzd = new zzey();
    private final zzaja zze = new zzaja();
    private int zzg = 1;

    private final zzey zzh(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zzd;
        if (this.zzl > zzeyVar.zzj()) {
            int iZzj = zzeyVar.zzj();
            zzeyVar.zzb(new byte[Math.max(iZzj + iZzj, this.zzl)], 0);
        } else {
            zzeyVar.zzh(0);
        }
        zzeyVar.zzf(this.zzl);
        zzagpVar.zzc(zzeyVar.zzi(), 0, this.zzl);
        return zzeyVar;
    }

    private final void zzi() {
        if (this.zzn) {
            return;
        }
        this.zzf.zzx(new zzahq(C.TIME_UNSET, 0L));
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 3);
        zzeyVar.zzh(0);
        if (zzeyVar.zzx() != 4607062) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        zzeyVar.zzh(0);
        if ((zzeyVar.zzt() & 250) != 0) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        int iZzB = zzeyVar.zzB();
        zzagpVar.zzl();
        zzagpVar.zzk(iZzB);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        return zzeyVar.zzB() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzf = zzagrVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0007 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        long j;
        boolean zZzf;
        boolean z;
        long j2;
        this.zzf.getClass();
        while (true) {
            int i2 = this.zzg;
            int i3 = 8;
            if (i2 == 1) {
                zzey zzeyVar = this.zzb;
                if (!zzagpVar.zzb(zzeyVar.zzi(), 0, 9, true)) {
                    return -1;
                }
                zzeyVar.zzh(0);
                zzeyVar.zzk(4);
                int iZzs = zzeyVar.zzs();
                int i4 = iZzs & 4;
                int i5 = iZzs & 1;
                if (i4 != 0 && this.zzo == null) {
                    this.zzo = new zzaix(this.zzf.zzt(8, 1));
                }
                if (i5 != 0 && this.zzp == null) {
                    this.zzp = new zzajd(this.zzf.zzt(9, 2));
                }
                this.zzf.zzw();
                this.zzj = zzeyVar.zzB() - 5;
                this.zzg = 2;
            } else if (i2 == 2) {
                zzagpVar.zzf(this.zzj);
                this.zzj = 0;
                this.zzg = 3;
            } else if (i2 == 3) {
                zzey zzeyVar2 = this.zzc;
                if (!zzagpVar.zzb(zzeyVar2.zzi(), 0, 11, true)) {
                    return -1;
                }
                zzeyVar2.zzh(0);
                this.zzk = zzeyVar2.zzs();
                this.zzl = zzeyVar2.zzx();
                this.zzm = zzeyVar2.zzx();
                this.zzm = (((long) (zzeyVar2.zzs() << 24)) | this.zzm) * 1000;
                zzeyVar2.zzk(3);
                this.zzg = 4;
            } else {
                if (i2 != 4) {
                    g0.e();
                    return 0;
                }
                if (this.zzh) {
                    j = this.zzi + this.zzm;
                } else {
                    j = this.zze.zzc() == C.TIME_UNSET ? 0L : this.zzm;
                }
                int i6 = this.zzk;
                if (i6 == 8) {
                    if (this.zzo != null) {
                        zzi();
                        zZzf = this.zzo.zzf(zzh(zzagpVar), j);
                    }
                    z = true;
                    if (!this.zzh && zZzf) {
                        this.zzh = true;
                        if (this.zze.zzc() == C.TIME_UNSET) {
                            j2 = -this.zzm;
                        } else {
                            j2 = 0;
                        }
                        this.zzi = j2;
                    }
                    this.zzj = 4;
                    this.zzg = 2;
                    if (z) {
                        return 0;
                    }
                } else {
                    i3 = i6;
                }
                if (i3 == 9) {
                    if (this.zzp != null) {
                        zzi();
                        zZzf = this.zzp.zzf(zzh(zzagpVar), j);
                        z = true;
                    } else {
                        zzagpVar.zzf(this.zzl);
                        zZzf = false;
                        z = false;
                    }
                } else if (i3 != 18 || this.zzn) {
                    zzagpVar.zzf(this.zzl);
                    zZzf = false;
                    z = false;
                } else {
                    zzaja zzajaVar = this.zze;
                    boolean zZzf2 = zzajaVar.zzf(zzh(zzagpVar), j);
                    long jZzc = zzajaVar.zzc();
                    if (jZzc != C.TIME_UNSET) {
                        this.zzf.zzx(new zzahk(zzajaVar.zze(), zzajaVar.zzd(), jZzc));
                        this.zzn = true;
                    }
                    zZzf = zZzf2;
                    z = true;
                }
                if (!this.zzh) {
                    this.zzh = true;
                    if (this.zze.zzc() == C.TIME_UNSET) {
                        j2 = -this.zzm;
                    } else {
                        j2 = 0;
                    }
                    this.zzi = j2;
                }
                this.zzj = 4;
                this.zzg = 2;
                if (z) {
                    return 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzg = 1;
            this.zzh = false;
        } else {
            this.zzg = 3;
        }
        this.zzj = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
