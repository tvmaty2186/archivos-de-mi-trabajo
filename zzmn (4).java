package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmn {
    private final zznu zzc;
    private final zzea zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzkb zzh;

    @Nullable
    private zzmk zzi;

    @Nullable
    private zzmk zzl;

    @Nullable
    private zzmk zzm;
    private int zzn;

    @Nullable
    private Object zzo;
    private long zzp;
    private final zzlv zzr;
    private final zzbd zza = new zzbd();
    private final zzbe zzb = new zzbe();
    private List zzq = new ArrayList();
    private final zzmk[] zzj = new zzmk[2];
    private final zzmk[] zzk = new zzmk[2];

    public zzmn(zznu zznuVar, zzea zzeaVar, zzlv zzlvVar, zzkb zzkbVar, int i2) {
        this.zzc = zznuVar;
        this.zzd = zzeaVar;
        this.zzr = zzlvVar;
        this.zzh = zzkbVar;
    }

    private static zzxt zzD(zzbf zzbfVar, Object obj, long j, long j2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbfVar.zzo(obj, zzbdVar);
        zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L);
        zzbfVar.zze(obj);
        zzbdVar.zzb();
        zzbfVar.zzo(obj, zzbdVar);
        int iZze = zzbdVar.zze(j);
        return iZze == -1 ? new zzxt(obj, j2, zzbdVar.zzf(j)) : new zzxt(obj, iZze, zzbdVar.zzd(iZze), j2);
    }

    private final void zzE() {
        int i2 = zzgzb.zzd;
        final zzgyy zzgyyVar = new zzgyy();
        for (zzmk zzmkVarZzp = this.zzi; zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
            zzgyyVar.zzf(zzmkVarZzp.zzg.zza);
        }
        zzmk zzmkVar = this.zzj[0];
        final zzxt zzxtVar = zzmkVar == null ? null : zzmkVar.zzg.zza;
        this.zzd.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzC(zzgyyVar, zzxtVar);
            }
        });
    }

    private final long zzF(Object obj) {
        for (int i2 = 0; i2 < this.zzq.size(); i2++) {
            zzmk zzmkVar = (zzmk) this.zzq.get(i2);
            if (zzmkVar.zzb.equals(obj)) {
                return zzmkVar.zzg.zza.zzd;
            }
        }
        return -1L;
    }

    private final int zzG(zzbf zzbfVar) {
        zzbf zzbfVar2;
        zzmk zzmkVarZzp = this.zzi;
        if (zzmkVarZzp == null) {
            return 0;
        }
        int iZze = zzbfVar.zze(zzmkVarZzp.zzb);
        while (true) {
            zzbfVar2 = zzbfVar;
            iZze = zzbfVar2.zzl(iZze, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzmkVarZzp.getClass();
                if (zzmkVarZzp.zzp() == null || zzmkVarZzp.zzg.zzg) {
                    break;
                }
                zzmkVarZzp = zzmkVarZzp.zzp();
            }
            zzmk zzmkVarZzp2 = zzmkVarZzp.zzp();
            if (iZze == -1 || zzmkVarZzp2 == null || zzbfVar2.zze(zzmkVarZzp2.zzb) != iZze) {
                break;
            }
            zzmkVarZzp = zzmkVarZzp2;
            zzbfVar = zzbfVar2;
        }
        int iZzv = zzv(zzmkVarZzp);
        zzmkVarZzp.zzg = zzA(zzbfVar2, zzmkVarZzp.zzg);
        return iZzv;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    @Nullable
    private final zzml zzH(zzbf zzbfVar, zzmk zzmkVar, long j) {
        int i2;
        zzbf zzbfVar2;
        long jLongValue;
        long j2;
        long j3;
        zzbe zzbeVar;
        Object obj;
        long j4;
        long j5;
        long j6;
        long j7;
        zzml zzmlVar = zzmkVar.zzg;
        long jZza = zzmkVar.zza();
        long j8 = zzmlVar.zze;
        boolean z = zzmlVar.zzg;
        long j9 = (jZza + j8) - j;
        zzxt zzxtVar = zzmlVar.zza;
        long j10 = 0;
        if (!z) {
            Object obj2 = zzxtVar.zza;
            zzbd zzbdVar = this.zza;
            zzbfVar.zzo(obj2, zzbdVar);
            if (!zzxtVar.zzb()) {
                int i3 = zzxtVar.zze;
                if (i3 != -1) {
                    zzbdVar.zzb();
                    if (i3 == -1) {
                        zzbdVar.zzg.zza(-1);
                        i2 = -1;
                    } else {
                        i2 = i3;
                    }
                } else {
                    i2 = i3;
                }
                int iZzd = zzbdVar.zzd(i2);
                zzbdVar.zzj(i2);
                if (iZzd != zzbdVar.zzg(i2)) {
                    return zzJ(zzbfVar, obj2, i2, iZzd, j8, zzxtVar.zzd);
                }
                zzO(zzbfVar, obj2, i2);
                return zzK(zzbfVar, obj2, 0L, C.TIME_UNSET, j8, zzxtVar.zzd);
            }
            int i4 = zzxtVar.zzb;
            if (zzbdVar.zzg(i4) == -1) {
                return null;
            }
            int iZza = zzbdVar.zzg.zza(i4).zza(zzxtVar.zzc);
            long j11 = zzmlVar.zzd;
            if (iZza < 0) {
                return zzJ(zzbfVar, obj2, i4, iZza, j11, zzxtVar.zzd);
            }
            if (j11 == C.TIME_UNSET) {
                zzbe zzbeVar2 = this.zzb;
                long jMax = zzP(zzbfVar, zzbdVar.zzc, zzbdVar.zzd, zzbeVar2) ? Math.max(0L, j9) : -9223372036854775807L;
                zzbfVar2 = zzbfVar;
                Pair pairZzn = zzbfVar2.zzn(zzbeVar2, zzbdVar, zzbdVar.zzc, C.TIME_UNSET, jMax);
                if (pairZzn == null) {
                    return null;
                }
                jLongValue = ((Long) pairZzn.second).longValue();
                j3 = jMax;
                j2 = -9223372036854775807L;
            } else {
                zzbfVar2 = zzbfVar;
                jLongValue = j11;
                j2 = jLongValue;
                j3 = -9223372036854775807L;
            }
            zzO(zzbfVar2, obj2, i4);
            return zzK(zzbfVar2, obj2, Math.max(0L, jLongValue), j3, j2, zzxtVar.zzd);
        }
        Object obj3 = zzxtVar.zza;
        int iZze = zzbfVar.zze(obj3);
        zzbd zzbdVar2 = this.zza;
        zzbe zzbeVar3 = this.zzb;
        int iZzl = zzbfVar.zzl(iZze, zzbdVar2, zzbeVar3, this.zzf, this.zzg);
        if (iZzl == -1) {
            return null;
        }
        int i5 = zzbfVar.zzd(iZzl, zzbdVar2, true).zzc;
        Object obj4 = zzbdVar2.zzb;
        obj4.getClass();
        long j12 = zzxtVar.zzd;
        if (zzbfVar.zzb(i5, zzbeVar3, 0L).zzn == iZzl) {
            long jMax2 = zzP(zzbfVar, zzbdVar2.zzc, zzbdVar2.zzd, zzbeVar3) ? Math.max(0L, j9) : -9223372036854775807L;
            Pair pairZzn2 = zzbfVar.zzn(zzbeVar3, zzbdVar2, i5, C.TIME_UNSET, jMax2);
            if (pairZzn2 == null) {
                return null;
            }
            Object obj5 = pairZzn2.first;
            long jLongValue2 = ((Long) pairZzn2.second).longValue();
            zzmk zzmkVarZzp = zzmkVar.zzp();
            if (zzmkVarZzp == null || !zzmkVarZzp.zzb.equals(obj5)) {
                long jZzF = zzF(obj5);
                if (jZzF == -1) {
                    jZzF = this.zze;
                    this.zze = 1 + jZzF;
                }
                j7 = jZzF;
            } else {
                j7 = zzmkVarZzp.zzg.zza.zzd;
            }
            long j13 = jMax2;
            zzbeVar = zzbeVar3;
            obj = obj5;
            j4 = j7;
            j6 = j13;
            j5 = jLongValue2;
            j10 = -9223372036854775807L;
        } else {
            zzbeVar = zzbeVar3;
            obj = obj4;
            j4 = j12;
            j5 = 0;
            j6 = -9223372036854775807L;
        }
        zzxt zzxtVarZzD = zzD(zzbfVar, obj, j5, j4, zzbeVar, zzbdVar2);
        long j14 = j5;
        if (j10 != C.TIME_UNSET && zzmlVar.zzd != C.TIME_UNSET) {
            zzbfVar.zzo(obj3, zzbdVar2).zzb();
            int i6 = zzbdVar2.zzg.zzd;
        }
        return zzI(zzbfVar, zzxtVarZzD, j10, j14, j6);
    }

    private final zzml zzI(zzbf zzbfVar, zzxt zzxtVar, long j, long j2, long j3) {
        Object obj = zzxtVar.zza;
        zzbfVar.zzo(obj, this.zza);
        return zzxtVar.zzb() ? zzJ(zzbfVar, obj, zzxtVar.zzb, zzxtVar.zzc, j, zzxtVar.zzd) : zzK(zzbfVar, obj, j2, j3, j, zzxtVar.zzd);
    }

    private final zzml zzJ(zzbf zzbfVar, Object obj, int i2, int i3, long j, long j2) {
        zzxt zzxtVar = new zzxt(obj, i2, i3, j2);
        Object obj2 = zzxtVar.zza;
        int i4 = zzxtVar.zzb;
        int i5 = zzxtVar.zzc;
        zzbd zzbdVar = this.zza;
        long jZzh = zzbfVar.zzo(obj2, zzbdVar).zzh(i4, i5);
        if (i3 == zzbdVar.zzd(i2)) {
            zzbdVar.zzi();
        }
        zzbdVar.zzj(i4);
        long jMax = 0;
        if (jZzh != C.TIME_UNSET && jZzh <= 0) {
            jMax = Math.max(0L, (-1) + jZzh);
        }
        return new zzml(zzxtVar, jMax, C.TIME_UNSET, j, jZzh, false, false, false, false);
    }

    private final zzml zzK(zzbf zzbfVar, Object obj, long j, long j2, long j3, long j4) {
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        int iZzf = zzbdVar.zzf(j);
        if (iZzf != -1) {
            zzbdVar.zzj(iZzf);
        }
        if (iZzf != -1) {
            zzbdVar.zzj(iZzf);
        }
        zzxt zzxtVar = new zzxt(obj, j4, iZzf);
        boolean zZzR = zzR(zzxtVar);
        boolean zZzL = zzL(zzbfVar, zzxtVar);
        boolean zZzM = zzM(zzbfVar, zzxtVar, zZzR);
        long jZzN = zzN(zzbfVar, zzxtVar);
        return new zzml(zzxtVar, (jZzN == C.TIME_UNSET || j < jZzN) ? j : Math.max(0L, jZzN - 1), j2, j3, jZzN, false, zZzR, zZzL, zZzM);
    }

    private final boolean zzL(zzbf zzbfVar, zzxt zzxtVar) {
        if (!zzR(zzxtVar)) {
            return false;
        }
        Object obj = zzxtVar.zza;
        return zzbfVar.zzb(zzbfVar.zzo(obj, this.zza).zzc, this.zzb, 0L).zzo == zzbfVar.zze(obj);
    }

    private final boolean zzM(zzbf zzbfVar, zzxt zzxtVar, boolean z) {
        int iZze = zzbfVar.zze(zzxtVar.zza);
        zzbd zzbdVar = this.zza;
        int i2 = zzbfVar.zzd(iZze, zzbdVar, false).zzc;
        zzbe zzbeVar = this.zzb;
        return !zzbfVar.zzb(i2, zzbeVar, 0L).zzi && zzbfVar.zzl(iZze, zzbdVar, zzbeVar, this.zzf, this.zzg) == -1 && z;
    }

    private final long zzN(zzbf zzbfVar, zzxt zzxtVar) {
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        if (zzxtVar.zzb()) {
            return zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc);
        }
        int i2 = zzxtVar.zze;
        if (i2 == -1) {
            return zzbdVar.zzd;
        }
        zzbdVar.zzc(i2);
        return 0L;
    }

    private final long zzO(zzbf zzbfVar, Object obj, int i2) {
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        zzbdVar.zzc(i2);
        long j = zzbdVar.zzg.zza(i2).zzi;
        return 0L;
    }

    private static boolean zzP(zzbf zzbfVar, int i2, long j, zzbe zzbeVar) {
        if (j == C.TIME_UNSET) {
            zzbfVar.zzb(i2, zzbeVar, 0L);
            if (zzbeVar.zzi && !zzbeVar.zzk) {
                return true;
            }
        }
        return false;
    }

    private static final boolean zzQ(zzmk[] zzmkVarArr, long[] jArr, zzmk zzmkVar, long j) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzmk zzmkVar2 = zzmkVarArr[i2];
            if (zzmkVar2 != null) {
                for (zzmk zzmkVarZzp = zzmkVar.zzp(); zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
                    if (zzmkVarZzp == zzmkVar2) {
                        return true;
                    }
                }
                if (zzmkVar2 != zzmkVar) {
                    continue;
                } else {
                    long j2 = jArr[i2];
                    if (j2 == Long.MIN_VALUE || j2 >= j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static final boolean zzR(zzxt zzxtVar) {
        return !zzxtVar.zzb() && zzxtVar.zze == -1;
    }

    public final zzml zzA(zzbf zzbfVar, zzml zzmlVar) {
        zzxt zzxtVar = zzmlVar.zza;
        boolean zZzR = zzR(zzxtVar);
        boolean zZzL = zzL(zzbfVar, zzxtVar);
        boolean zZzM = zzM(zzbfVar, zzxtVar, zZzR);
        long jZzN = zzN(zzbfVar, zzxtVar);
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        if (zzxtVar.zzb()) {
            zzbdVar.zzj(zzxtVar.zzb);
        } else {
            int i2 = zzxtVar.zze;
            if (i2 != -1) {
                zzbdVar.zzj(i2);
            }
        }
        return new zzml(zzxtVar, zzmlVar.zzb, zzmlVar.zzc, zzmlVar.zzd, jZzN, false, zZzR, zZzL, zZzM);
    }

    public final zzxt zzB(zzna zznaVar, zzbf zzbfVar, Object obj, long j, boolean z, boolean z2) {
        long jZzF;
        int iZze;
        Object obj2 = obj;
        zzbd zzbdVar = this.zza;
        int i2 = zzbfVar.zzo(obj2, zzbdVar).zzc;
        Object obj3 = this.zzo;
        if (obj3 == null || (iZze = zzbfVar.zze(obj3)) == -1 || zzbfVar.zzd(iZze, zzbdVar, false).zzc != i2) {
            zzmk zzmkVarZzp = this.zzi;
            while (true) {
                if (zzmkVarZzp == null) {
                    zzmk zzmkVarZzp2 = this.zzi;
                    while (true) {
                        if (zzmkVarZzp2 == null) {
                            jZzF = zzF(obj2);
                            if (jZzF != -1) {
                                break;
                            }
                            jZzF = this.zze;
                            this.zze = 1 + jZzF;
                            if (this.zzi != null) {
                                break;
                            }
                            this.zzo = obj2;
                            this.zzp = jZzF;
                            break;
                        }
                        int iZze2 = zzbfVar.zze(zzmkVarZzp2.zzb);
                        if (iZze2 != -1 && zzbfVar.zzd(iZze2, zzbdVar, false).zzc == i2) {
                            jZzF = zzmkVarZzp2.zzg.zza.zzd;
                            break;
                        }
                        zzmkVarZzp2 = zzmkVarZzp2.zzp();
                    }
                } else {
                    if (zzmkVarZzp.zzb.equals(obj2)) {
                        jZzF = zzmkVarZzp.zzg.zza.zzd;
                        break;
                    }
                    zzmkVarZzp = zzmkVarZzp.zzp();
                }
            }
        } else {
            jZzF = this.zzp;
        }
        long j2 = jZzF;
        if (!z && !z2) {
            zzxt zzxtVar = zznaVar.zzb;
            zzxt zzxtVarZzD = zzD(zzbfVar, obj2, j, j2, this.zzb, zzbdVar);
            if (zzxtVar.zzb() && zzxtVar.equals(zzxtVarZzD)) {
                return zzxtVar;
            }
            zzbfVar.zzo(obj2, zzbdVar);
            return new zzxt(obj2, j2, zzbdVar.zzf(j));
        }
        zzbfVar.zzo(obj2, zzbdVar);
        int i3 = zzbdVar.zzc;
        zzbe zzbeVar = this.zzb;
        zzbfVar.zzb(i3, zzbeVar, 0L);
        for (int iZze3 = zzbfVar.zze(obj); iZze3 >= zzbeVar.zzn; iZze3--) {
            zzbfVar.zzd(iZze3, zzbdVar, true);
            zzbdVar.zzb();
            if (zzbdVar.zze(zzbdVar.zzd) != -1) {
                obj2 = zzbdVar.zzb;
                obj2.getClass();
            }
        }
        zzxt zzxtVarZzD2 = zzD(zzbfVar, obj2, j, j2, zzbeVar, zzbdVar);
        int i4 = zzxtVarZzD2.zzb;
        if (i4 == -1 || z) {
            return zzxtVarZzD2;
        }
        Object obj4 = zzxtVarZzD2.zza;
        zzbfVar.zzo(obj4, zzbdVar);
        long j3 = zzbdVar.zzg.zza(i4).zza;
        return j != 0 ? new zzxt(obj4, zzxtVarZzD2.zzd, zzbdVar.zzf(j)) : zzxtVarZzD2;
    }

    public final /* synthetic */ void zzC(zzgyy zzgyyVar, zzxt zzxtVar) {
        this.zzc.zzz(zzgyyVar.zzi(), zzxtVar);
    }

    public final int zza(zzbf zzbfVar, int i2) {
        this.zzf = i2;
        return zzG(zzbfVar);
    }

    public final int zzb(zzbf zzbfVar, boolean z) {
        this.zzg = z;
        return zzG(zzbfVar);
    }

    public final void zzc(zzbf zzbfVar, zzkb zzkbVar) {
        this.zzh = zzkbVar;
        long j = zzkbVar.zzb;
        zzj();
    }

    public final boolean zzd(zzxr zzxrVar) {
        zzmk zzmkVar = this.zzl;
        return zzmkVar != null && zzmkVar.zza == zzxrVar;
    }

    public final boolean zze(zzxr zzxrVar) {
        zzmk zzmkVar = this.zzm;
        return zzmkVar != null && zzmkVar.zza == zzxrVar;
    }

    public final void zzf(long j) {
        zzmk zzmkVar = this.zzl;
        if (zzmkVar != null) {
            zzmkVar.zzi(j);
        }
    }

    public final boolean zzg() {
        zzmk zzmkVar = this.zzl;
        if (zzmkVar != null) {
            return !zzmkVar.zzg.zzi && zzmkVar.zzd() && this.zzl.zzg.zze != C.TIME_UNSET && this.zzn < 100;
        }
        return true;
    }

    @Nullable
    public final zzml zzh(long j, zzna zznaVar) {
        zzmk zzmkVar = this.zzl;
        return zzmkVar == null ? zzI(zznaVar.zza, zznaVar.zzb, zznaVar.zzc, zznaVar.zzt, C.TIME_UNSET) : zzH(zznaVar.zza, zzmkVar, j);
    }

    public final zzmk zzi(zzml zzmlVar) {
        zzmk zzmkVarZza;
        zzmk zzmkVar = this.zzl;
        long jZza = zzmkVar == null ? 1000000000000L : (zzmkVar.zza() + zzmkVar.zzg.zze) - zzmlVar.zzb;
        int i2 = 0;
        while (true) {
            if (i2 >= this.zzq.size()) {
                zzmkVarZza = null;
                break;
            }
            zzml zzmlVar2 = ((zzmk) this.zzq.get(i2)).zzg;
            long j = zzmlVar2.zze;
            long j2 = zzmlVar.zze;
            if ((j == C.TIME_UNSET || j == j2) && zzmlVar2.zzb == zzmlVar.zzb && zzmlVar2.zza.equals(zzmlVar.zza)) {
                zzmkVarZza = (zzmk) this.zzq.remove(i2);
                break;
            }
            i2++;
        }
        if (zzmkVarZza == null) {
            zzmkVarZza = this.zzr.zza(zzmlVar, jZza);
        } else {
            zzmkVarZza.zzg = zzmlVar;
            zzmkVarZza.zzb(jZza);
        }
        zzmk zzmkVar2 = this.zzl;
        if (zzmkVar2 != null) {
            zzmkVar2.zzo(zzmkVarZza);
        } else {
            this.zzi = zzmkVarZza;
            Arrays.fill(this.zzj, zzmkVarZza);
            Arrays.fill(this.zzk, zzmkVarZza);
        }
        this.zzo = null;
        this.zzl = zzmkVarZza;
        this.zzn++;
        zzE();
        return zzmkVarZza;
    }

    public final void zzj() {
        if (this.zzq.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.zzq.size(); i2++) {
            ((zzmk) this.zzq.get(i2)).zzn();
        }
        this.zzq = arrayList;
        this.zzm = null;
        zzw();
    }

    @Nullable
    public final zzmk zzk() {
        return this.zzl;
    }

    @Nullable
    public final zzmk zzl() {
        return this.zzm;
    }

    @Nullable
    public final zzmk zzm() {
        return this.zzi;
    }

    @Nullable
    public final zzmk zzn(int i2) {
        return this.zzj[i2];
    }

    @Nullable
    public final zzmk zzo() {
        for (zzmk zzmkVarZzp = this.zzi; zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
            zzmk[] zzmkVarArr = this.zzj;
            for (int i2 = 0; i2 < 2; i2++) {
                if (zzmkVarZzp == zzmkVarArr[i2]) {
                    return zzmkVarZzp;
                }
            }
        }
        return null;
    }

    @Nullable
    public final zzmk zzp() {
        zzmk[] zzmkVarArr = this.zzj;
        zzmk zzmkVar = zzmkVarArr[0];
        for (zzmk zzmkVarZzp = this.zzi; zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
            for (int i2 = 0; i2 < 2; i2++) {
                if (zzmkVarZzp == zzmkVarArr[i2]) {
                    zzmkVar = zzmkVarZzp;
                    break;
                }
            }
        }
        return zzmkVar;
    }

    @Nullable
    public final zzmk zzq(int i2) {
        return this.zzk[i2];
    }

    @Nullable
    public final zzmk zzr() {
        for (zzmk zzmkVarZzp = this.zzi; zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
            zzmk[] zzmkVarArr = this.zzk;
            for (int i2 = 0; i2 < 2; i2++) {
                if (zzmkVarZzp == zzmkVarArr[i2]) {
                    return zzmkVarZzp;
                }
            }
        }
        return null;
    }

    public final zzmk zzs() {
        int i2 = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzj;
            if (i2 >= 2) {
                zzmk zzmkVar = zzmkVarArr[0];
                zzmkVar.getClass();
                return zzmkVar;
            }
            zzmk[] zzmkVarArr2 = this.zzk;
            zzmk zzmkVar2 = zzmkVarArr2[i2];
            zzmk zzmkVar3 = zzmkVarArr[i2];
            if (zzmkVar2 == zzmkVar3) {
                zzmkVar3.getClass();
                zzmkVarArr2[i2] = zzmkVar3.zzp();
            }
            zzmk zzmkVar4 = zzmkVarArr[i2];
            zzmkVar4.getClass();
            zzmkVarArr[i2] = zzmkVar4.zzp();
            zzE();
            zzmkVarArr[i2].getClass();
            i2++;
        }
    }

    public final void zzt() {
        int i2 = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzk;
            if (i2 >= 2) {
                return;
            }
            zzmk zzmkVar = zzmkVarArr[i2];
            zzmkVar.getClass();
            zzmkVarArr[i2] = zzmkVar.zzp();
            zzE();
            i2++;
        }
    }

    @Nullable
    public final zzmk zzu() {
        zzmk zzmkVar;
        zzmk zzmkVar2;
        if (this.zzi == null) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzj;
            zzmkVar = this.zzi;
            if (i3 >= 2) {
                break;
            }
            if (zzmkVar.equals(zzmkVarArr[i3])) {
                zzmkVarArr[i3] = this.zzi.zzp();
            }
            i3++;
        }
        zzmkVar.getClass();
        while (true) {
            zzmk[] zzmkVarArr2 = this.zzk;
            zzmkVar2 = this.zzi;
            if (i2 >= 2) {
                break;
            }
            if (zzmkVar2.equals(zzmkVarArr2[i2])) {
                zzmkVarArr2[i2] = this.zzi.zzp();
            }
            i2++;
        }
        zzmkVar2.getClass();
        zzmkVar2.zzn();
        int i4 = this.zzn - 1;
        this.zzn = i4;
        if (i4 == 0) {
            this.zzl = null;
            zzmk zzmkVar3 = this.zzi;
            this.zzo = zzmkVar3.zzb;
            this.zzp = zzmkVar3.zzg.zza.zzd;
        }
        this.zzi = this.zzi.zzp();
        zzE();
        return this.zzi;
    }

    public final int zzv(zzmk zzmkVar) {
        zzmk[] zzmkVarArr;
        zzmkVar.getClass();
        if (zzmkVar == this.zzl) {
            return 0;
        }
        this.zzl = zzmkVar;
        int i2 = 0;
        while (zzmkVar.zzp() != null) {
            zzmkVar = zzmkVar.zzp();
            zzmkVar.getClass();
            int i3 = 0;
            while (true) {
                zzmkVarArr = this.zzj;
                if (i3 >= 2) {
                    break;
                }
                if (zzmkVar == zzmkVarArr[i3]) {
                    zzmk zzmkVar2 = this.zzi;
                    zzmkVarArr[i3] = zzmkVar2;
                    this.zzk[i3] = zzmkVar2;
                    i2 = 3;
                }
                i3++;
            }
            int i4 = 0;
            while (true) {
                zzmk[] zzmkVarArr2 = this.zzk;
                if (i4 < 2) {
                    if (zzmkVar == zzmkVarArr2[i4]) {
                        zzmkVarArr2[i4] = zzmkVarArr[i4];
                        i2 |= 2;
                    }
                    i4++;
                }
            }
            zzmkVar.zzn();
            this.zzn--;
        }
        zzmk zzmkVar3 = this.zzl;
        zzmkVar3.getClass();
        zzmkVar3.zzo(null);
        zzE();
        return i2;
    }

    public final void zzw() {
        zzmk zzmkVar = this.zzm;
        if (zzmkVar == null || zzmkVar.zze()) {
            this.zzm = null;
            for (int i2 = 0; i2 < this.zzq.size(); i2++) {
                zzmk zzmkVar2 = (zzmk) this.zzq.get(i2);
                if (!zzmkVar2.zze()) {
                    this.zzm = zzmkVar2;
                    return;
                }
            }
        }
    }

    @Nullable
    public final zzmk zzx(zzxr zzxrVar) {
        for (int i2 = 0; i2 < this.zzq.size(); i2++) {
            zzmk zzmkVar = (zzmk) this.zzq.get(i2);
            if (zzmkVar.zza == zzxrVar) {
                return zzmkVar;
            }
        }
        return null;
    }

    public final void zzy() {
        if (this.zzn == 0) {
            return;
        }
        zzmk zzmkVarZzp = this.zzi;
        zzmkVarZzp.getClass();
        this.zzo = zzmkVarZzp.zzb;
        this.zzp = zzmkVarZzp.zzg.zza.zzd;
        while (zzmkVarZzp != null) {
            zzmkVarZzp.zzn();
            zzmkVarZzp = zzmkVarZzp.zzp();
        }
        this.zzi = null;
        this.zzl = null;
        Arrays.fill(this.zzj, (Object) null);
        Arrays.fill(this.zzk, (Object) null);
        this.zzn = 0;
        zzE();
    }

    public final int zzz(zzbf zzbfVar, long j, long[] jArr, long[] jArr2) {
        zzml zzmlVarZzH;
        long j2;
        int i2;
        zzml zzmlVar;
        zzmk zzmkVar = null;
        for (zzmk zzmkVarZzp = this.zzi; zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
            zzml zzmlVar2 = zzmkVarZzp.zzg;
            if (zzmkVar != null) {
                zzmlVarZzH = zzH(zzbfVar, zzmkVar, j);
                if (zzmlVarZzH != null && zzmlVar2.zza.equals(zzmlVarZzH.zza)) {
                    long j3 = zzmlVar2.zzb;
                    long j4 = zzmlVarZzH.zzb;
                    if (j3 == j4) {
                        j2 = C.TIME_UNSET;
                        i2 = 0;
                    } else {
                        j2 = C.TIME_UNSET;
                        long j5 = zzmlVar2.zzc;
                        if (j5 != C.TIME_UNSET) {
                            i2 = 0;
                            long j6 = zzmlVarZzH.zzc;
                            if (j6 != C.TIME_UNSET) {
                                if (Math.abs((j4 - j6) - (j3 - j5)) >= 5000000) {
                                }
                            }
                        }
                    }
                    if (j3 != j4) {
                        zzmlVar = zzmlVar2;
                        zzmlVarZzH = zzmlVarZzH.zza(j3, zzmlVar.zzc);
                    } else {
                        zzmlVar = zzmlVar2;
                    }
                }
                return zzv(zzmkVar);
            }
            zzmlVarZzH = zzA(zzbfVar, zzmlVar2);
            zzmlVar = zzmlVar2;
            j2 = C.TIME_UNSET;
            i2 = 0;
            zzmkVarZzp.zzg = zzmlVarZzH.zzb(zzmlVar.zzd);
            long j7 = zzmlVar.zze;
            long j8 = zzmlVarZzH.zze;
            if (j7 != j8) {
                long jZza = j8 == j2 ? Long.MAX_VALUE : j8 + zzmkVarZzp.zza();
                boolean z = zzmkVarZzp.zzg.zzf;
                boolean zZzQ = zzQ(this.zzj, jArr, zzmkVarZzp, jZza);
                boolean zZzQ2 = zzQ(this.zzk, jArr2, zzmkVarZzp, jZza);
                int iZzv = zzv(zzmkVarZzp);
                if (iZzv != 0) {
                    return iZzv;
                }
                int i3 = (!zZzQ || (j7 == j2 && zzmlVar.zza.zze == -1)) ? i2 : 1;
                return zZzQ2 ? i3 | 2 : i3;
            }
            zzmkVar = zzmkVarZzp;
        }
        return 0;
    }
}
