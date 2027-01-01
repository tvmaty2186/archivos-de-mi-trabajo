package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaji implements zzago {
    private zzagr zzb;
    private int zzc;
    private int zzd;
    private int zze;

    @Nullable
    private zzajp zzg;
    private zzagp zzh;
    private zzahw zzi;

    @Nullable
    private zzamx zzj;
    private final zzey zza = new zzey(2);
    private long zzf = -1;

    private final int zzh(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(2);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        return zzeyVar.zzt();
    }

    private final int zzi(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(2);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        return zzeyVar.zzt() - 2;
    }

    private final void zzj() {
        zzagr zzagrVar = this.zzb;
        zzagrVar.getClass();
        zzagrVar.zzw();
        this.zzb.zzx(new zzahq(C.TIME_UNSET, 0L));
        this.zzc = 6;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        int iZzi;
        if (zzh(zzagpVar) == 65496) {
            while (true) {
                int iZzh = zzh(zzagpVar);
                this.zzd = iZzh;
                if (iZzh == 65498 || (iZzi = zzi(zzagpVar)) < 0) {
                    break;
                }
                if (this.zzd != 65505) {
                    zzagpVar.zzk(iZzi);
                } else {
                    zzey zzeyVar = this.zza;
                    zzeyVar.zza(iZzi);
                    zzagpVar.zzi(zzeyVar.zzi(), 0, iZzi);
                    if (!Objects.equals(zzeyVar.zzM((char) 0), "http://ns.adobe.com/xap/1.0/") ? false : zzajl.zzb(zzeyVar.zzM((char) 0))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzb = zzagrVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        String strZzM;
        zzajk zzajkVarZza;
        zzajp zzajpVar;
        long j;
        int i2 = this.zzc;
        long j2 = -1;
        if (i2 == 0) {
            zzey zzeyVar = this.zza;
            zzeyVar.zza(2);
            zzagpVar.zzc(zzeyVar.zzi(), 0, 2);
            int iZzt = zzeyVar.zzt();
            this.zzd = iZzt;
            if (iZzt == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                } else {
                    zzj();
                }
            } else if ((iZzt < 65488 || iZzt > 65497) && iZzt != 65281) {
                this.zzc = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            this.zze = zzi(zzagpVar);
            zzagpVar.zzf(2);
            this.zzc = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    g0.e();
                    return 0;
                }
                if (this.zzi == null || zzagpVar != this.zzh) {
                    this.zzh = zzagpVar;
                    this.zzi = new zzahw(zzagpVar, this.zzf);
                }
                zzamx zzamxVar = this.zzj;
                zzamxVar.getClass();
                int iZzd = zzamxVar.zzd(this.zzi, zzahoVar);
                if (iZzd == 1) {
                    zzahoVar.zza += this.zzf;
                }
                return iZzd;
            }
            long jZzn = zzagpVar.zzn();
            long j3 = this.zzf;
            if (jZzn != j3) {
                zzahoVar.zza = j3;
                return 1;
            }
            if (zzagpVar.zzh(this.zza.zzi(), 0, 1, true)) {
                zzagpVar.zzl();
                if (this.zzj == null) {
                    this.zzj = new zzamx(zzaof.zza, 8);
                }
                zzahw zzahwVar = new zzahw(zzagpVar, this.zzf);
                this.zzi = zzahwVar;
                if (this.zzj.zza(zzahwVar)) {
                    zzamx zzamxVar2 = this.zzj;
                    long j4 = this.zzf;
                    zzagr zzagrVar = this.zzb;
                    zzagrVar.getClass();
                    zzamxVar2.zzc(new zzahy(j4, zzagrVar));
                    zzajp zzajpVar2 = this.zzg;
                    zzajpVar2.getClass();
                    zzagr zzagrVar2 = this.zzb;
                    zzagrVar2.getClass();
                    zzaia zzaiaVarZzt = zzagrVar2.zzt(1024, 4);
                    zzt zztVar = new zzt();
                    zztVar.zzn("image/jpeg");
                    zztVar.zzl(new zzap(C.TIME_UNSET, zzajpVar2));
                    zzaiaVarZzt.zzD(zztVar.zzQ());
                    this.zzc = 5;
                } else {
                    zzj();
                }
            } else {
                zzj();
            }
            return 0;
        }
        if (this.zzd == 65505) {
            zzey zzeyVar2 = new zzey(this.zze);
            zzagpVar.zzc(zzeyVar2.zzi(), 0, this.zze);
            if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzeyVar2.zzM((char) 0)) && (strZzM = zzeyVar2.zzM((char) 0)) != null) {
                long jZzo = zzagpVar.zzo();
                if (jZzo == -1 || (zzajkVarZza = zzajl.zza(strZzM)) == null) {
                    zzajpVar = null;
                } else {
                    List list = zzajkVarZza.zzb;
                    if (list.size() < 2) {
                        zzajpVar = null;
                    } else {
                        int size = list.size() - 1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        while (size >= 0) {
                            zzajj zzajjVar = (zzajj) list.get(size);
                            String str = zzajjVar.zza;
                            long j9 = j2;
                            boolean z = str.equals(MimeTypes.VIDEO_MP4) || str.equals("video/quicktime");
                            if (size == 0) {
                                jZzo -= zzajjVar.zzc;
                                j = 0;
                            } else {
                                j = jZzo - zzajjVar.zzb;
                            }
                            long j10 = j;
                            long j11 = jZzo;
                            jZzo = j10;
                            if (z && jZzo != j11) {
                                j8 = j11 - jZzo;
                                j7 = jZzo;
                            }
                            if (size == 0) {
                                j6 = j11;
                            }
                            if (size == 0) {
                                j5 = jZzo;
                            }
                            size--;
                            j2 = j9;
                        }
                        long j12 = j2;
                        if (j7 == j12 || j8 == j12 || j5 == j12 || j6 == j12) {
                            zzajpVar = null;
                        } else {
                            zzajpVar = new zzajp(j5, j6, zzajkVarZza.zza, j7, j8);
                        }
                    }
                }
                this.zzg = zzajpVar;
                if (zzajpVar != null) {
                    this.zzf = zzajpVar.zzd;
                }
            }
        } else {
            zzagpVar.zzf(this.zze);
        }
        this.zzc = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzamx zzamxVar = this.zzj;
            zzamxVar.getClass();
            zzamxVar.zze(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
