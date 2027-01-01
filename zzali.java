package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.zg0;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzali implements zzago {
    public static final /* synthetic */ int zza = 0;
    private final zzey zzb;
    private final zzahl zzc;
    private final zzahh zzd;
    private final zzahj zze;
    private final zzaia zzf;
    private zzagr zzg;
    private zzaia zzh;
    private zzaia zzi;
    private int zzj;

    @Nullable
    private zzap zzk;

    @Nullable
    private zzap zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private zzaln zzr;
    private boolean zzs;

    public zzali(int i2, long j) {
        this.zzb = new zzey(10);
        this.zzc = new zzahl();
        this.zzd = new zzahh();
        this.zzm = C.TIME_UNSET;
        this.zze = new zzahj();
        zzagl zzaglVar = new zzagl();
        this.zzf = zzaglVar;
        this.zzi = zzaglVar;
        this.zzp = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    private final int zzi(zzagp zzagpVar) throws Throwable {
        int i2;
        long j;
        Throwable th;
        int iZzB;
        zzalp zzalpVarZza;
        zzahh zzahhVar;
        zzalk zzalkVar;
        zzap zzapVar;
        long jZzn;
        long jZzo;
        long jZzb;
        long j2;
        long j3;
        long j4;
        long j5;
        int iZza;
        zzaln zzaldVar;
        int i3;
        int i4;
        zzakj zzakjVar;
        zzalf zzalfVarZze;
        zzaln zzalmVar;
        if (this.zzj == 0) {
            try {
                zzk(zzagpVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzr == null) {
            zzahl zzahlVar = this.zzc;
            zzey zzeyVar = new zzey(zzahlVar.zzc);
            zzagpVar.zzi(zzeyVar.zzi(), 0, zzahlVar.zzc);
            int i5 = zzahlVar.zza & 1;
            int i6 = zzahlVar.zze;
            int i7 = 21;
            if (i5 != 0) {
                if (i6 != 1) {
                    i7 = 36;
                }
            } else if (i6 == 1) {
                i7 = 13;
            }
            th = null;
            if (zzeyVar.zze() >= i7 + 4) {
                zzeyVar.zzh(i7);
                iZzB = zzeyVar.zzB();
                if (iZzB != 1483304551) {
                    if (iZzB == 1231971951) {
                        iZzB = 1231971951;
                    } else if (zzeyVar.zze() >= 40) {
                        zzeyVar.zzh(36);
                        if (zzeyVar.zzB() == 1447187017) {
                            iZzB = 1447187017;
                        } else {
                            iZzB = 0;
                        }
                    } else {
                        iZzB = 0;
                    }
                }
            } else if (zzeyVar.zze() >= 40) {
                zzeyVar.zzh(36);
                if (zzeyVar.zzB() == 1447187017) {
                    iZzB = 1447187017;
                } else {
                    iZzB = 0;
                }
            } else {
                iZzB = 0;
            }
            if (iZzB == 1231971951) {
                zzalpVarZza = zzalp.zza(zzahlVar, zzeyVar);
                zzahhVar = this.zzd;
                if (!zzahhVar.zzb() && (i3 = zzalpVarZza.zze) != -1 && (i4 = zzalpVarZza.zzf) != -1) {
                    zzahhVar.zza = i3;
                    zzahhVar.zzb = i4;
                }
                zzalkVar = zzalpVarZza.zzd;
                if (zzalkVar != null) {
                    zzapVar = new zzap(C.TIME_UNSET, zzalkVar);
                } else {
                    zzapVar = null;
                }
                this.zzl = zzapVar;
                jZzn = zzagpVar.zzn();
                zzagpVar.zzf(zzahlVar.zzc);
                if (iZzB == 1483304551) {
                    zzaldVar = zzalq.zze(zzalpVarZza, jZzn, zzagpVar.zzo());
                    i2 = -1;
                    j = -9223372036854775807L;
                } else {
                    jZzo = zzagpVar.zzo();
                    j = -9223372036854775807L;
                    jZzb = zzalpVarZza.zzb();
                    if (jZzb == C.TIME_UNSET) {
                        i2 = -1;
                    } else {
                        j2 = jZzo;
                        j3 = zzalpVarZza.zzc;
                        if (j3 != -1) {
                            j2 = jZzn + j3;
                            i2 = -1;
                            j4 = j3 - ((long) zzalpVarZza.zza.zzc);
                        } else {
                            i2 = -1;
                            if (j2 != -1) {
                                j4 = (j2 - jZzn) - ((long) zzalpVarZza.zza.zzc);
                            }
                        }
                        j5 = j2;
                        iZza = zzall.zza(j4, jZzb);
                        if (iZza == -2147483647) {
                            zzaldVar = new zzald(j5, jZzn + ((long) zzalpVarZza.zza.zzc), iZza, zzhcr.zza(zzhcl.zza(j4, zzalpVarZza.zzb, RoundingMode.HALF_UP)), false, jZzb);
                        }
                    }
                    zzaldVar = null;
                }
            } else {
                if (iZzB != 1447187017) {
                    if (iZzB != 1483304551) {
                        zzagpVar.zzl();
                        i2 = -1;
                        j = -9223372036854775807L;
                    } else {
                        zzalpVarZza = zzalp.zza(zzahlVar, zzeyVar);
                        zzahhVar = this.zzd;
                        if (!zzahhVar.zzb()) {
                            zzahhVar.zza = i3;
                            zzahhVar.zzb = i4;
                        }
                        zzalkVar = zzalpVarZza.zzd;
                        if (zzalkVar != null) {
                            zzapVar = new zzap(C.TIME_UNSET, zzalkVar);
                        } else {
                            zzapVar = null;
                        }
                        this.zzl = zzapVar;
                        jZzn = zzagpVar.zzn();
                        zzagpVar.zzf(zzahlVar.zzc);
                        if (iZzB == 1483304551) {
                            zzaldVar = zzalq.zze(zzalpVarZza, jZzn, zzagpVar.zzo());
                        } else {
                            jZzo = zzagpVar.zzo();
                            j = -9223372036854775807L;
                            jZzb = zzalpVarZza.zzb();
                            if (jZzb == C.TIME_UNSET) {
                                i2 = -1;
                            } else {
                                j2 = jZzo;
                                j3 = zzalpVarZza.zzc;
                                if (j3 != -1) {
                                    j2 = jZzn + j3;
                                    i2 = -1;
                                    j4 = j3 - ((long) zzalpVarZza.zza.zzc);
                                } else {
                                    i2 = -1;
                                    if (j2 != -1) {
                                        j4 = (j2 - jZzn) - ((long) zzalpVarZza.zza.zzc);
                                    }
                                }
                                j5 = j2;
                                iZza = zzall.zza(j4, jZzb);
                                if (iZza == -2147483647) {
                                    zzaldVar = new zzald(j5, jZzn + ((long) zzalpVarZza.zza.zzc), iZza, zzhcr.zza(zzhcl.zza(j4, zzalpVarZza.zzb, RoundingMode.HALF_UP)), false, jZzb);
                                }
                            }
                        }
                    }
                    zzaldVar = null;
                } else {
                    zzaldVar = zzalo.zze(zzagpVar.zzo(), zzagpVar.zzn(), zzahlVar, zzeyVar);
                    zzahlVar = zzahlVar;
                    zzagpVar.zzf(zzahlVar.zzc);
                }
                i2 = -1;
                j = -9223372036854775807L;
            }
            zzap zzapVar2 = this.zzk;
            long jZzn2 = zzagpVar.zzn();
            if (zzapVar2 == null || (zzakjVar = (zzakj) zzapVar2.zzc(zzakj.class, zzgwd.zza())) == null) {
                zzalfVarZze = null;
            } else {
                zzakl zzaklVar = (zzakl) zzapVar2.zzc(zzakl.class, zzalh.zza);
                zzalfVarZze = zzalf.zze(jZzn2, zzakjVar, zzaklVar == null ? j : zzfq.zzt(Long.parseLong((String) zzaklVar.zzb.get(0))));
            }
            if (this.zzs) {
                zzalmVar = new zzalm();
            } else {
                if (zzalfVarZze != null) {
                    zzaldVar = zzalfVarZze;
                } else if (zzaldVar == null) {
                    zzey zzeyVar2 = this.zzb;
                    zzagpVar.zzi(zzeyVar2.zzi(), 0, 4);
                    zzeyVar2.zzh(0);
                    zzahlVar.zza(zzeyVar2.zzB());
                    zzaldVar = new zzald(zzagpVar.zzo(), zzagpVar.zzn(), zzahlVar, false);
                }
                if (!(zzaldVar instanceof zzald)) {
                    zzaldVar.zzb();
                }
                zzalmVar = zzaldVar;
            }
            this.zzr = zzalmVar;
            this.zzh.zzU(zzalmVar.zza());
            this.zzg.zzx(this.zzr);
            zzap zzapVarZzf = this.zzk;
            zzap zzapVar3 = this.zzl;
            if (zzapVarZzf == null) {
                zzapVarZzf = zzapVar3;
            } else if (zzapVar3 != null) {
                zzapVarZzf = zzapVarZzf.zzf(zzapVar3);
            }
            zzt zztVar = new zzt();
            zztVar.zzn(MimeTypes.AUDIO_MPEG);
            zztVar.zzo(zzahlVar.zzb);
            zztVar.zzp(4096);
            zztVar.zzH(zzahlVar.zze);
            zztVar.zzJ(zzahlVar.zzd);
            zzahh zzahhVar2 = this.zzd;
            zztVar.zzL(zzahhVar2.zza);
            zztVar.zzM(zzahhVar2.zzb);
            zztVar.zzl(zzapVarZzf);
            if (this.zzr.zzk() != -2147483647) {
                zztVar.zzi(this.zzr.zzk());
            }
            this.zzi.zzD(zztVar.zzQ());
            this.zzo = zzagpVar.zzn();
        } else {
            i2 = -1;
            j = -9223372036854775807L;
            th = null;
            long j6 = this.zzo;
            if (j6 != 0) {
                long jZzn3 = zzagpVar.zzn();
                if (jZzn3 < j6) {
                    zzagpVar.zzf((int) (j6 - jZzn3));
                }
            }
        }
        int i8 = this.zzq;
        if (i8 == 0) {
            zzagpVar.zzl();
            if (zzl(zzagpVar)) {
                return i2;
            }
            zzey zzeyVar3 = this.zzb;
            zzeyVar3.zzh(0);
            int iZzB2 = zzeyVar3.zzB();
            if (!zzn(iZzB2, this.zzj) || zzahm.zza(iZzB2) == i2) {
                zzagpVar.zzf(1);
                this.zzj = 0;
                return 0;
            }
            zzahl zzahlVar2 = this.zzc;
            zzahlVar2.zza(iZzB2);
            if (this.zzm == j) {
                this.zzm = this.zzr.zzi(zzagpVar.zzn());
            }
            i8 = zzahlVar2.zzc;
            this.zzq = i8;
            this.zzp = zzagpVar.zzn() + ((long) i8);
            if (this.zzr instanceof zzale) {
                zzj(this.zzn + ((long) zzahlVar2.zzg));
                throw th;
            }
        }
        int iZza2 = this.zzi.zza(zzagpVar, i8, true);
        if (iZza2 == -1) {
            return -1;
        }
        int i9 = this.zzq - iZza2;
        this.zzq = i9;
        if (i9 > 0) {
            return 0;
        }
        zzaia zzaiaVar = this.zzi;
        long jZzj = zzj(this.zzn);
        zzahl zzahlVar3 = this.zzc;
        zzaiaVar.zze(jZzj, 1, zzahlVar3.zzc, 0, null);
        this.zzn += (long) zzahlVar3.zzg;
        this.zzq = 0;
        return 0;
    }

    private final long zzj(long j) {
        zzahl zzahlVar = this.zzc;
        return ((j * 1000000) / ((long) zzahlVar.zzd)) + this.zzm;
    }

    private final boolean zzk(zzagp zzagpVar, boolean z) throws IOException {
        int iZzm;
        int i2;
        int iZza;
        zzagpVar.zzl();
        if (zzagpVar.zzn() == 0) {
            zzap zzapVarZza = this.zze.zza(zzagpVar, null, 131072);
            this.zzk = zzapVarZza;
            if (zzapVarZza != null) {
                this.zzd.zza(zzapVarZza);
            }
            iZzm = (int) zzagpVar.zzm();
            if (!z) {
                zzagpVar.zzf(iZzm);
            }
            i2 = 0;
        } else {
            iZzm = 0;
            i2 = 0;
        }
        int i3 = i2;
        int i4 = i3;
        while (true) {
            if (zzl(zzagpVar)) {
                if (i3 > 0) {
                    break;
                }
                zzm();
                zg0.g();
                return false;
            }
            zzey zzeyVar = this.zzb;
            zzeyVar.zzh(0);
            int iZzB = zzeyVar.zzB();
            if ((i2 == 0 || zzn(iZzB, i2)) && (iZza = zzahm.zza(iZzB)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    this.zzc.zza(iZzB);
                    i2 = iZzB;
                }
                zzagpVar.zzk(iZza - 4);
            } else {
                int i5 = i4 + 1;
                if (i4 == 131072) {
                    if (z) {
                        return false;
                    }
                    zzm();
                    zg0.g();
                    return false;
                }
                if (z) {
                    zzagpVar.zzl();
                    zzagpVar.zzk(iZzm + i5);
                } else {
                    zzagpVar.zzf(1);
                }
                i3 = 0;
                i4 = i5;
                i2 = 0;
            }
        }
        if (z) {
            zzagpVar.zzf(iZzm + i4);
        } else {
            zzagpVar.zzl();
        }
        this.zzj = i2;
        return true;
    }

    private final boolean zzl(zzagp zzagpVar) throws IOException {
        zzaln zzalnVar = this.zzr;
        if (zzalnVar != null) {
            long jZzj = zzalnVar.zzj();
            if (jZzj != -1 && zzagpVar.zzm() > jZzj - 4) {
                return true;
            }
        }
        try {
            return !zzagpVar.zzh(this.zzb.zzi(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final void zzm() {
        zzaln zzalnVar = this.zzr;
        if ((zzalnVar instanceof zzald) && zzalnVar.zzb()) {
            long j = this.zzp;
            if (j == -1 || j == this.zzr.zzj()) {
                return;
            }
            this.zzr = ((zzald) this.zzr).zzl(this.zzp);
            zzagr zzagrVar = this.zzg;
            zzagrVar.getClass();
            zzagrVar.zzx(this.zzr);
            this.zzh.getClass();
            this.zzr.zza();
        }
    }

    private static boolean zzn(int i2, long j) {
        return ((long) (i2 & (-128000))) == (j & (-128000));
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return zzk(zzagpVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzg = zzagrVar;
        zzaia zzaiaVarZzt = zzagrVar.zzt(0, 1);
        this.zzh = zzaiaVarZzt;
        this.zzi = zzaiaVarZzt;
        this.zzg.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws Throwable {
        this.zzh.getClass();
        String str = zzfq.zza;
        int iZzi = zzi(zzagpVar);
        if (iZzi == -1 && (this.zzr instanceof zzale)) {
            long j = this.zzn - 1;
            long jZzj = C.TIME_UNSET;
            if (j >= 0) {
                zzahh zzahhVar = this.zzd;
                if (zzahhVar.zzb()) {
                    j = (j - ((long) zzahhVar.zza)) - ((long) zzahhVar.zzb);
                }
                if (j >= 0) {
                    jZzj = zzj(j);
                }
            }
            if (this.zzr.zza() != jZzj) {
                throw null;
            }
        }
        return iZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzj = 0;
        this.zzm = C.TIME_UNSET;
        this.zzn = 0L;
        this.zzq = 0;
        this.zzp = -1L;
        if (this.zzr instanceof zzale) {
            throw null;
        }
    }

    public final void zzh() {
        this.zzs = true;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzali() {
        throw null;
    }
}
