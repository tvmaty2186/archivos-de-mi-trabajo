package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.k5c;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaml implements zzago {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzv zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzamk zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzagr zzI;
    private zzaia[] zzJ;
    private zzaia[] zzK;
    private boolean zzL;
    private boolean zzM;
    private long zzN;
    private long zzO;
    private final zzaof zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzey zzg;
    private final zzey zzh;
    private final zzey zzi;
    private final byte[] zzj;
    private final zzey zzk;
    private final zzajt zzl;
    private final zzey zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzhg zzp;
    private final zzagd zzq;
    private zzgzb zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzey zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.APPLICATION_EMSG);
        zzb = zztVar.zzQ();
    }

    public zzaml(zzaof zzaofVar, int i2, @Nullable zzfn zzfnVar, @Nullable zzane zzaneVar, List list, @Nullable zzaia zzaiaVar) {
        this.zzc = zzaofVar;
        this.zzd = i2;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzajt();
        this.zzm = new zzey(16);
        this.zzg = new zzey(zzgv.zza);
        this.zzh = new zzey(6);
        this.zzi = new zzey();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzey(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgzb.zzi();
        this.zzA = C.TIME_UNSET;
        this.zzz = C.TIME_UNSET;
        this.zzB = C.TIME_UNSET;
        this.zzI = zzagr.zza;
        this.zzJ = new zzaia[0];
        this.zzK = new zzaia[0];
        this.zzp = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzamh
            @Override // com.google.android.gms.internal.ads.zzhf
            public final /* synthetic */ void zza(long j, zzey zzeyVar) {
                this.zza.zzh(j, zzeyVar);
            }
        });
        this.zzq = new zzagd();
        this.zzN = -1L;
        this.zzO = -1L;
    }

    private final void zzi() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x040e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0423 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0425  */
    /* JADX WARN: Code duplicated, block: B:160:0x0430  */
    /* JADX WARN: Code duplicated, block: B:163:0x0439  */
    /* JADX WARN: Code duplicated, block: B:164:0x0440  */
    /* JADX WARN: Code duplicated, block: B:167:0x044b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0450  */
    /* JADX WARN: Code duplicated, block: B:169:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0454  */
    /* JADX WARN: Code duplicated, block: B:171:0x0458  */
    /* JADX WARN: Code duplicated, block: B:172:0x045a A[PHI: r31
      0x045a: PHI (r31v6 int) = (r5v54 int), (r31v7 int) binds: [B:168:0x0450, B:171:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:174:0x045d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0468  */
    /* JADX WARN: Code duplicated, block: B:179:0x0481  */
    /* JADX WARN: Code duplicated, block: B:180:0x0490  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ab  */
    private final void zzj(long j) throws zzat {
        zzap zzapVar;
        int i2;
        SparseArray sparseArray;
        int i3;
        int i4;
        int i5;
        byte[] bArr;
        int i6;
        boolean z;
        int i7;
        int i8;
        zzamk zzamkVar;
        int i9;
        zzamk zzamkVar2;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        boolean z2;
        int i10;
        long j2;
        long j3;
        int i11;
        int iZzB;
        int iZzB2;
        int iZzB3;
        int iZzB4;
        int i12;
        long jZzw;
        zzamk zzamkVar3;
        boolean z3;
        zzhcp zzhcpVar;
        int i13;
        while (true) {
            ArrayDeque arrayDeque = this.zzn;
            if (arrayDeque.isEmpty() || ((zzgd) arrayDeque.peek()).zza != j) {
                break;
            }
            zzgd zzgdVar = (zzgd) arrayDeque.pop();
            int i14 = zzgdVar.zzd;
            int i15 = 12;
            int i16 = 8;
            int i17 = 0;
            if (i14 == 1836019574) {
                zzq zzqVarZzn = zzn(zzgdVar.zzb);
                zzgd zzgdVarZzd = zzgdVar.zzd(1836475768);
                zzgdVarZzd.getClass();
                SparseArray sparseArray2 = new SparseArray();
                List list = zzgdVarZzd.zzb;
                int size = list.size();
                int i18 = 0;
                long jZzz = C.TIME_UNSET;
                while (i18 < size) {
                    zzge zzgeVar = (zzge) list.get(i18);
                    int i19 = zzgeVar.zzd;
                    if (i19 == 1953654136) {
                        zzey zzeyVar = zzgeVar.zza;
                        zzeyVar.zzh(i15);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzeyVar.zzB()), new zzame(zzeyVar.zzB() - 1, zzeyVar.zzB(), zzeyVar.zzB(), zzeyVar.zzB()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzame) pairCreate.second);
                    } else if (i19 == 1835362404) {
                        zzey zzeyVar2 = zzgeVar.zza;
                        zzeyVar2.zzh(8);
                        int iZzB5 = zzeyVar2.zzB();
                        int i20 = zzamd.zza;
                        jZzz = ((iZzB5 >> 24) & 255) == 0 ? zzeyVar2.zzz() : zzeyVar2.zzJ();
                    }
                    i18++;
                    i15 = 12;
                }
                zzgd zzgdVarZzd2 = zzgdVar.zzd(1835365473);
                zzap zzapVarZzd = zzgdVarZzd2 != null ? zzamd.zzd(zzgdVarZzd2) : null;
                zzahh zzahhVar = new zzahh();
                zzge zzgeVarZzc = zzgdVar.zzc(1969517665);
                if (zzgeVarZzc != null) {
                    zzap zzapVarZzb = zzamd.zzb(zzgeVarZzc, false);
                    zzahhVar.zza(zzapVarZzb);
                    zzapVar = zzapVarZzb;
                } else {
                    zzapVar = null;
                }
                zzge zzgeVarZzc2 = zzgdVar.zzc(1836476516);
                zzgeVarZzc2.getClass();
                zzap zzapVar2 = new zzap(C.TIME_UNSET, zzamd.zzc(zzgeVarZzc2.zza));
                List listZza = zzamd.zza(zzgdVar, zzahhVar, jZzz, zzqVarZzn, (this.zzd & 16) != 0, false, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzamf
                    @Override // com.google.android.gms.internal.ads.zzgvq
                    public final /* synthetic */ Object apply(Object obj) {
                        zzane zzaneVar = (zzane) obj;
                        if (zzaneVar == null) {
                            return null;
                        }
                        return zzaneVar;
                    }
                }, false);
                int size2 = listZza.size();
                SparseArray sparseArray3 = this.zzf;
                if (sparseArray3.size() == 0) {
                    String strZza = zzamo.zza(listZza);
                    while (i17 < size2) {
                        zzanh zzanhVar = (zzanh) listZza.get(i17);
                        zzane zzaneVar = zzanhVar.zza;
                        if (zzaneVar.zzm) {
                            zzagr zzagrVar = this.zzI;
                            int i21 = zzaneVar.zzb;
                            zzaia zzaiaVarZzt = zzagrVar.zzt(i17, i21);
                            int i22 = size2;
                            long j4 = zzaneVar.zze;
                            zzaiaVarZzt.zzU(j4);
                            zzv zzvVar = zzaneVar.zzg;
                            i2 = i22;
                            zzt zztVarZza = zzvVar.zza();
                            zztVarZza.zzn(strZza);
                            zzamn.zzb(i21, zzahhVar, zztVarZza);
                            zzamn.zza(i21, zzapVarZzd, zztVarZza, zzvVar.zzl, zzapVar, zzapVar2);
                            int i23 = zzaneVar.zza;
                            zzamk zzamkVar4 = new zzamk(zzaiaVarZzt, zzanhVar, zzp(sparseArray2, i23), zztVarZza.zzQ());
                            sparseArray = sparseArray3;
                            sparseArray.put(i23, zzamkVar4);
                            this.zzA = Math.max(this.zzA, j4);
                        } else {
                            i2 = size2;
                            sparseArray = sparseArray3;
                        }
                        i17++;
                        sparseArray3 = sparseArray;
                        size2 = i2;
                        zzahhVar = zzahhVar;
                    }
                    this.zzI.zzw();
                } else {
                    int i24 = 0;
                    for (int i25 = 0; i25 < size2; i25++) {
                        if (((zzanh) listZza.get(i25)).zza.zzm) {
                            i24++;
                        }
                    }
                    zzgvz.zzh(sparseArray3.size() == i24);
                    while (i17 < size2) {
                        zzanh zzanhVar2 = (zzanh) listZza.get(i17);
                        zzane zzaneVar2 = zzanhVar2.zza;
                        if (zzaneVar2.zzm) {
                            int i26 = zzaneVar2.zza;
                            ((zzamk) sparseArray3.get(i26)).zza(zzanhVar2, zzp(sparseArray2, i26));
                        }
                        i17++;
                    }
                }
            } else {
                int i27 = 16;
                if (i14 == 1836019558) {
                    SparseArray sparseArray4 = this.zzf;
                    int i28 = this.zzd;
                    byte[] bArr2 = this.zzj;
                    List list2 = zzgdVar.zzc;
                    int size3 = list2.size();
                    int i29 = 0;
                    while (i29 < size3) {
                        zzgd zzgdVar2 = (zzgd) list2.get(i29);
                        if (zzgdVar2.zzd == 1953653094) {
                            zzge zzgeVarZzc3 = zzgdVar2.zzc(1952868452);
                            zzgeVarZzc3.getClass();
                            zzey zzeyVar3 = zzgeVarZzc3.zza;
                            zzeyVar3.zzh(i16);
                            int iZzB6 = zzeyVar3.zzB();
                            int i30 = zzamd.zza;
                            zzamk zzamkVar5 = (zzamk) sparseArray4.get(zzeyVar3.zzB());
                            if (zzamkVar5 == null) {
                                zzamkVar5 = null;
                            } else {
                                if ((iZzB6 & 1) != 0) {
                                    long jZzJ = zzeyVar3.zzJ();
                                    zzang zzangVar = zzamkVar5.zzb;
                                    zzangVar.zzb = jZzJ;
                                    zzangVar.zzc = jZzJ;
                                }
                                zzame zzameVar = zzamkVar5.zze;
                                zzamkVar5.zzb.zza = new zzame((iZzB6 & 2) != 0 ? zzeyVar3.zzB() - 1 : zzameVar.zza, (iZzB6 & 8) != 0 ? zzeyVar3.zzB() : zzameVar.zzb, (iZzB6 & 16) != 0 ? zzeyVar3.zzB() : zzameVar.zzc, (iZzB6 & 32) != 0 ? zzeyVar3.zzB() : zzameVar.zzd);
                            }
                            if (zzamkVar5 == null) {
                                i3 = 8;
                                i4 = 0;
                            } else {
                                zzang zzangVar2 = zzamkVar5.zzb;
                                long j5 = zzangVar2.zzp;
                                boolean z4 = zzangVar2.zzq;
                                zzamkVar5.zzc();
                                zzamkVar5.zzp(true);
                                zzge zzgeVarZzc4 = zzgdVar2.zzc(1952867444);
                                if (zzgeVarZzc4 == null || (i28 & 2) != 0) {
                                    zzangVar2.zzp = j5;
                                    zzangVar2.zzq = z4;
                                } else {
                                    zzey zzeyVar4 = zzgeVarZzc4.zza;
                                    zzeyVar4.zzh(8);
                                    zzangVar2.zzp = ((zzeyVar4.zzB() >> 24) & 255) == 1 ? zzeyVar4.zzJ() : zzeyVar4.zzz();
                                    zzangVar2.zzq = true;
                                }
                                List list3 = zzgdVar2.zzb;
                                int size4 = list3.size();
                                i28 = i28;
                                int i31 = 0;
                                int i32 = 0;
                                int i33 = 0;
                                while (true) {
                                    i5 = 1953658222;
                                    if (i31 >= size4) {
                                        break;
                                    }
                                    List list4 = list2;
                                    zzge zzgeVar2 = (zzge) list3.get(i31);
                                    int i34 = size3;
                                    if (zzgeVar2.zzd == 1953658222) {
                                        zzey zzeyVar5 = zzgeVar2.zza;
                                        zzeyVar5.zzh(12);
                                        int iZzH = zzeyVar5.zzH();
                                        if (iZzH > 0) {
                                            i33 += iZzH;
                                            i32++;
                                        }
                                    }
                                    i31++;
                                    size3 = i34;
                                    list2 = list4;
                                }
                                list2 = list2;
                                size3 = size3;
                                zzamkVar5.zzh = 0;
                                zzamkVar5.zzg = 0;
                                zzamkVar5.zzf = 0;
                                zzangVar2.zzd = i32;
                                zzangVar2.zze = i33;
                                if (zzangVar2.zzg.length < i32) {
                                    zzangVar2.zzf = new long[i32];
                                    zzangVar2.zzg = new int[i32];
                                }
                                if (zzangVar2.zzh.length < i33) {
                                    int i35 = (i33 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
                                    zzangVar2.zzh = new int[i35];
                                    zzangVar2.zzi = new long[i35];
                                    zzangVar2.zzj = new boolean[i35];
                                    zzangVar2.zzl = new boolean[i35];
                                }
                                int i36 = 0;
                                int i37 = 0;
                                int i38 = 0;
                                while (true) {
                                    long jZzc = 0;
                                    if (i36 >= size4) {
                                        break;
                                    }
                                    zzge zzgeVar3 = (zzge) list3.get(i36);
                                    if (zzgeVar3.zzd == i5) {
                                        int i39 = i37 + 1;
                                        zzey zzeyVar6 = zzgeVar3.zza;
                                        zzeyVar6.zzh(8);
                                        int iZzB7 = zzeyVar6.zzB();
                                        zzane zzaneVar3 = zzamkVar5.zzd.zza;
                                        int i40 = i37;
                                        zzame zzameVar2 = zzangVar2.zza;
                                        String str = zzfq.zza;
                                        zzangVar2.zzg[i40] = zzeyVar6.zzH();
                                        long[] jArr2 = zzangVar2.zzf;
                                        int i41 = i38;
                                        long j6 = zzangVar2.zzb;
                                        jArr2[i40] = j6;
                                        if ((iZzB7 & 1) != 0) {
                                            jArr2[i40] = j6 + ((long) zzeyVar6.zzB());
                                        }
                                        boolean z5 = (iZzB7 & 4) != 0;
                                        int i42 = zzameVar2.zzd;
                                        int iZzB8 = z5 ? zzeyVar6.zzB() : i42;
                                        boolean z6 = z5;
                                        int i43 = iZzB7 & 256;
                                        int i44 = iZzB7 & 512;
                                        int i45 = iZzB7 & 1024;
                                        int i46 = iZzB7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                                        zzhcp zzhcpVar2 = zzaneVar3.zzi;
                                        if (zzhcpVar2 != null) {
                                            i9 = i45;
                                            i8 = size4;
                                            if (zzhcpVar2.zzb() == 1 && (zzhcpVar = zzaneVar3.zzj) != null) {
                                                if (zzhcpVar2.zzc(0) == 0) {
                                                    zzgdVar = zzgdVar;
                                                    zzamkVar2 = zzamkVar5;
                                                } else {
                                                    long jZzc2 = zzhcpVar2.zzc(0);
                                                    long j7 = zzaneVar3.zzd;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long jZzw2 = zzfq.zzw(jZzc2, 1000000L, j7, roundingMode);
                                                    zzamkVar2 = zzamkVar5;
                                                    zzgdVar = zzgdVar;
                                                    i13 = jZzw2 + zzfq.zzw(zzhcpVar.zzc(0), 1000000L, zzaneVar3.zzc, roundingMode) >= zzaneVar3.zze ? 0 : 0;
                                                }
                                                jZzc = zzhcpVar.zzc(i13);
                                            }
                                            iArr = zzangVar2.zzh;
                                            jArr = zzangVar2.zzi;
                                            zArr = zzangVar2.zzj;
                                            if (zzaneVar3.zzb == 2 || (i28 & 1) == 0) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            i10 = i41 + zzangVar2.zzg[i40];
                                            j2 = zzaneVar3.zzc;
                                            j3 = zzangVar2.zzp;
                                            i11 = i41;
                                            while (i11 < i10) {
                                                if (i43 != 0) {
                                                    iZzB = zzeyVar6.zzB();
                                                } else {
                                                    iZzB = zzameVar2.zzb;
                                                }
                                                zzk(iZzB);
                                                if (i44 != 0) {
                                                    iZzB2 = zzeyVar6.zzB();
                                                } else {
                                                    iZzB2 = zzameVar2.zzc;
                                                }
                                                zzk(iZzB2);
                                                if (i9 != 0) {
                                                    iZzB3 = zzeyVar6.zzB();
                                                } else if (i11 != 0) {
                                                    iZzB3 = i42;
                                                } else if (z6) {
                                                    iZzB3 = iZzB8;
                                                    i11 = 0;
                                                } else {
                                                    i11 = 0;
                                                    iZzB3 = i42;
                                                }
                                                if (i46 != 0) {
                                                    iZzB4 = zzeyVar6.zzB();
                                                } else {
                                                    iZzB4 = 0;
                                                }
                                                i12 = iZzB3;
                                                jZzw = zzfq.zzw((((long) iZzB4) + j3) - jZzc, 1000000L, j2, RoundingMode.DOWN);
                                                jArr[i11] = jZzw;
                                                if (zzangVar2.zzq) {
                                                    zzamkVar3 = zzamkVar2;
                                                } else {
                                                    zzamkVar3 = zzamkVar2;
                                                    jArr[i11] = jZzw + zzamkVar3.zzd.zzi;
                                                }
                                                iArr[i11] = iZzB2;
                                                if (((i12 >> 16) & 1) != 0) {
                                                    z3 = false;
                                                } else if (z2) {
                                                    z3 = true;
                                                } else if (i11 == 0) {
                                                    z3 = true;
                                                    i11 = 0;
                                                } else {
                                                    z3 = false;
                                                }
                                                zArr[i11] = z3;
                                                j3 += (long) iZzB;
                                                i11++;
                                                z2 = z2;
                                                i10 = i10;
                                                zArr = zArr;
                                                zzamkVar2 = zzamkVar3;
                                                zzameVar2 = zzameVar2;
                                            }
                                            zzamkVar = zzamkVar2;
                                            zzangVar2.zzp = j3;
                                            i7 = i39;
                                            i38 = i10;
                                        } else {
                                            i9 = i45;
                                            i8 = size4;
                                        }
                                        zzamkVar2 = zzamkVar5;
                                        iArr = zzangVar2.zzh;
                                        jArr = zzangVar2.zzi;
                                        zArr = zzangVar2.zzj;
                                        if (zzaneVar3.zzb == 2) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        i10 = i41 + zzangVar2.zzg[i40];
                                        j2 = zzaneVar3.zzc;
                                        j3 = zzangVar2.zzp;
                                        i11 = i41;
                                        while (i11 < i10) {
                                            if (i43 != 0) {
                                                iZzB = zzeyVar6.zzB();
                                            } else {
                                                iZzB = zzameVar2.zzb;
                                            }
                                            zzk(iZzB);
                                            if (i44 != 0) {
                                                iZzB2 = zzeyVar6.zzB();
                                            } else {
                                                iZzB2 = zzameVar2.zzc;
                                            }
                                            zzk(iZzB2);
                                            if (i9 != 0) {
                                                iZzB3 = zzeyVar6.zzB();
                                            } else if (i11 != 0) {
                                                iZzB3 = i42;
                                            } else if (z6) {
                                                iZzB3 = iZzB8;
                                                i11 = 0;
                                            } else {
                                                i11 = 0;
                                                iZzB3 = i42;
                                            }
                                            if (i46 != 0) {
                                                iZzB4 = zzeyVar6.zzB();
                                            } else {
                                                iZzB4 = 0;
                                            }
                                            i12 = iZzB3;
                                            jZzw = zzfq.zzw((((long) iZzB4) + j3) - jZzc, 1000000L, j2, RoundingMode.DOWN);
                                            jArr[i11] = jZzw;
                                            if (zzangVar2.zzq) {
                                                zzamkVar3 = zzamkVar2;
                                                jArr[i11] = jZzw + zzamkVar3.zzd.zzi;
                                            } else {
                                                zzamkVar3 = zzamkVar2;
                                            }
                                            iArr[i11] = iZzB2;
                                            if (((i12 >> 16) & 1) != 0) {
                                                z3 = false;
                                            } else if (z2) {
                                                z3 = true;
                                            } else if (i11 == 0) {
                                                z3 = true;
                                                i11 = 0;
                                            } else {
                                                z3 = false;
                                            }
                                            zArr[i11] = z3;
                                            j3 += (long) iZzB;
                                            i11++;
                                            z2 = z2;
                                            i10 = i10;
                                            zArr = zArr;
                                            zzamkVar2 = zzamkVar3;
                                            zzameVar2 = zzameVar2;
                                        }
                                        zzamkVar = zzamkVar2;
                                        zzangVar2.zzp = j3;
                                        i7 = i39;
                                        i38 = i10;
                                    } else {
                                        zzgdVar = zzgdVar;
                                        i7 = i37;
                                        i8 = size4;
                                        zzamkVar = zzamkVar5;
                                    }
                                    i36++;
                                    zzamkVar5 = zzamkVar;
                                    i37 = i7;
                                    i29 = i29;
                                    size4 = i8;
                                    zzgdVar = zzgdVar;
                                    i5 = 1953658222;
                                }
                                zzgdVar = zzgdVar;
                                i29 = i29;
                                zzane zzaneVar4 = zzamkVar5.zzd.zza;
                                zzame zzameVar3 = zzangVar2.zza;
                                zzameVar3.getClass();
                                zzanf zzanfVarZza = zzaneVar4.zza(zzameVar3.zza);
                                zzge zzgeVarZzc5 = zzgdVar2.zzc(1935763834);
                                if (zzgeVarZzc5 != null) {
                                    zzanfVarZza.getClass();
                                    int i47 = zzanfVarZza.zzd;
                                    zzey zzeyVar7 = zzgeVarZzc5.zza;
                                    zzeyVar7.zzh(8);
                                    if ((zzeyVar7.zzB() & 1) == 1) {
                                        zzeyVar7.zzk(8);
                                    }
                                    int iZzs = zzeyVar7.zzs();
                                    int iZzH2 = zzeyVar7.zzH();
                                    int i48 = zzangVar2.zze;
                                    if (iZzH2 > i48) {
                                        throw zzat.zzb(k5c.g(iZzH2, i48, "Saiz sample count ", " is greater than fragment sample count", new StringBuilder(String.valueOf(iZzH2).length() + 56 + String.valueOf(i48).length())), null);
                                    }
                                    if (iZzs == 0) {
                                        boolean[] zArr2 = zzangVar2.zzl;
                                        i6 = 0;
                                        for (int i49 = 0; i49 < iZzH2; i49++) {
                                            int iZzs2 = zzeyVar7.zzs();
                                            i6 += iZzs2;
                                            zArr2[i49] = iZzs2 > i47;
                                        }
                                        z = false;
                                    } else {
                                        i6 = iZzs * iZzH2;
                                        z = false;
                                        Arrays.fill(zzangVar2.zzl, 0, iZzH2, iZzs > i47);
                                    }
                                    Arrays.fill(zzangVar2.zzl, iZzH2, zzangVar2.zze, z);
                                    if (i6 > 0) {
                                        zzangVar2.zza(i6);
                                    }
                                }
                                zzge zzgeVarZzc6 = zzgdVar2.zzc(1935763823);
                                if (zzgeVarZzc6 != null) {
                                    zzey zzeyVar8 = zzgeVarZzc6.zza;
                                    zzeyVar8.zzh(8);
                                    int iZzB9 = zzeyVar8.zzB();
                                    if ((iZzB9 & 1) == 1) {
                                        zzeyVar8.zzk(8);
                                    }
                                    int iZzH3 = zzeyVar8.zzH();
                                    if (iZzH3 != 1) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(iZzH3).length() + 29);
                                        sb.append("Unexpected saio entry count: ");
                                        sb.append(iZzH3);
                                        throw zzat.zzb(sb.toString(), null);
                                    }
                                    zzangVar2.zzc += ((iZzB9 >> 24) & 255) == 0 ? zzeyVar8.zzz() : zzeyVar8.zzJ();
                                }
                                zzge zzgeVarZzc7 = zzgdVar2.zzc(1936027235);
                                if (zzgeVarZzc7 != null) {
                                    zzl(zzgeVarZzc7.zza, 0, zzangVar2);
                                }
                                String str2 = zzanfVarZza != null ? zzanfVarZza.zzb : null;
                                zzey zzeyVar9 = null;
                                zzey zzeyVar10 = null;
                                for (int i50 = 0; i50 < list3.size(); i50++) {
                                    zzge zzgeVar4 = (zzge) list3.get(i50);
                                    zzey zzeyVar11 = zzgeVar4.zza;
                                    int i51 = zzgeVar4.zzd;
                                    if (i51 == 1935828848) {
                                        zzeyVar11.zzh(12);
                                        if (zzeyVar11.zzB() == 1936025959) {
                                            zzeyVar9 = zzeyVar11;
                                        }
                                    } else if (i51 == 1936158820) {
                                        zzeyVar11.zzh(12);
                                        if (zzeyVar11.zzB() == 1936025959) {
                                            zzeyVar10 = zzeyVar11;
                                        }
                                    }
                                }
                                if (zzeyVar9 != null && zzeyVar10 != null) {
                                    zzeyVar9.zzh(8);
                                    int iZzB10 = zzeyVar9.zzB() >> 24;
                                    zzeyVar9.zzk(4);
                                    if ((iZzB10 & 255) == 1) {
                                        zzeyVar9.zzk(4);
                                    }
                                    if (zzeyVar9.zzB() != 1) {
                                        throw zzat.zzc("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    zzeyVar10.zzh(8);
                                    int iZzB11 = zzeyVar10.zzB() >> 24;
                                    zzeyVar10.zzk(4);
                                    int i52 = iZzB11 & 255;
                                    long jZzz2 = i52 > 0 ? zzeyVar10.zzz() : 0L;
                                    if (i52 >= 2) {
                                        zzeyVar10.zzk(4);
                                    }
                                    if (zzeyVar10.zzz() != 1) {
                                        throw zzat.zzc("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    if (i52 > 0 && jZzz2 == 0) {
                                        zzeyVar10.zzk(4);
                                    }
                                    zzeyVar10.zzk(1);
                                    int iZzs3 = zzeyVar10.zzs();
                                    int i53 = (iZzs3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                    int i54 = iZzs3 & 15;
                                    if (zzeyVar10.zzs() == 1) {
                                        int iZzs4 = zzeyVar10.zzs();
                                        int i55 = i27;
                                        byte[] bArr3 = new byte[i55];
                                        zzeyVar10.zzm(bArr3, 0, i55);
                                        if (iZzs4 == 0) {
                                            int iZzs5 = zzeyVar10.zzs();
                                            byte[] bArr4 = new byte[iZzs5];
                                            zzeyVar10.zzm(bArr4, 0, iZzs5);
                                            bArr = bArr4;
                                        } else {
                                            bArr = null;
                                        }
                                        zzangVar2.zzk = true;
                                        zzangVar2.zzm = new zzanf(true, str2, iZzs4, bArr3, i53, i54, bArr);
                                    }
                                }
                                int size5 = list3.size();
                                for (int i56 = 0; i56 < size5; i56++) {
                                    zzge zzgeVar5 = (zzge) list3.get(i56);
                                    if (zzgeVar5.zzd == 1970628964) {
                                        zzey zzeyVar12 = zzgeVar5.zza;
                                        zzeyVar12.zzh(8);
                                        zzeyVar12.zzm(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, zza)) {
                                            zzl(zzeyVar12, 16, zzangVar2);
                                        }
                                    }
                                }
                                i3 = 8;
                                i4 = 0;
                                i27 = 16;
                            }
                            i16 = i3;
                            i17 = i4;
                            i27 = i27;
                            size3 = size3;
                            list2 = list2;
                            zzgdVar = zzgdVar;
                            i29++;
                            i28 = i28;
                        } else {
                            i3 = i16;
                            i4 = i17;
                        }
                        i16 = i3;
                        i17 = i4;
                        i27 = i27;
                        size3 = size3;
                        list2 = list2;
                        zzgdVar = zzgdVar;
                        i29++;
                        i28 = i28;
                    }
                    int i57 = i17;
                    zzq zzqVarZzn2 = zzn(zzgdVar.zzb);
                    if (zzqVarZzn2 != null) {
                        int size6 = sparseArray4.size();
                        for (int i58 = i57; i58 < size6; i58++) {
                            ((zzamk) sparseArray4.valueAt(i58)).zzb(zzqVarZzn2);
                        }
                    }
                    if (this.zzz != C.TIME_UNSET) {
                        int size7 = sparseArray4.size();
                        for (int i59 = i57; i59 < size7; i59++) {
                            zzamk zzamkVar6 = (zzamk) sparseArray4.valueAt(i59);
                            long j8 = this.zzz;
                            int i60 = zzamkVar6.zzf;
                            while (true) {
                                zzang zzangVar3 = zzamkVar6.zzb;
                                if (i60 >= zzangVar3.zze || zzangVar3.zzi[i60] > j8) {
                                    break;
                                }
                                if (zzangVar3.zzj[i60]) {
                                    zzamkVar6.zzi = i60;
                                }
                                i60++;
                            }
                        }
                        this.zzz = C.TIME_UNSET;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((zzgd) arrayDeque.peek()).zzb(zzgdVar);
                }
            }
        }
        zzi();
    }

    private static int zzk(int i2) throws zzat {
        if (i2 >= 0) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i2);
        throw zzat.zzb(sb.toString(), null);
    }

    private static void zzl(zzey zzeyVar, int i2, zzang zzangVar) throws zzat {
        zzeyVar.zzh(i2 + 8);
        int iZzB = zzeyVar.zzB();
        int i3 = zzamd.zza;
        if ((iZzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzB & 2) != 0;
        int iZzH = zzeyVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzangVar.zzl, 0, zzangVar.zze, false);
            return;
        }
        int i4 = zzangVar.zze;
        if (iZzH != i4) {
            throw zzat.zzb(k5c.g(iZzH, i4, "Senc sample count ", " is different from fragment sample count", new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i4).length())), null);
        }
        Arrays.fill(zzangVar.zzl, 0, iZzH, z);
        zzangVar.zza(zzeyVar.zzd());
        zzey zzeyVar2 = zzangVar.zzn;
        zzeyVar.zzm(zzeyVar2.zzi(), 0, zzeyVar2.zze());
        zzeyVar2.zzh(0);
        zzangVar.zzo = false;
    }

    private static Pair zzm(zzey zzeyVar, long j) throws zzat {
        long jZzJ;
        long jZzJ2;
        zzey zzeyVar2 = zzeyVar;
        zzeyVar2.zzh(8);
        int iZzB = zzeyVar2.zzB();
        int i2 = zzamd.zza;
        zzeyVar2.zzk(4);
        int i3 = (iZzB >> 24) & 255;
        long jZzz = zzeyVar2.zzz();
        if (i3 == 0) {
            jZzJ = zzeyVar2.zzz();
            jZzJ2 = zzeyVar2.zzz();
        } else {
            jZzJ = zzeyVar2.zzJ();
            jZzJ2 = zzeyVar2.zzJ();
        }
        long j2 = jZzJ2 + j;
        long jZzw = zzfq.zzw(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
        zzeyVar2.zzk(2);
        int iZzt = zzeyVar2.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j3 = j2;
        long j4 = jZzw;
        int i4 = 0;
        while (i4 < iZzt) {
            int iZzB2 = zzeyVar2.zzB();
            if ((Integer.MIN_VALUE & iZzB2) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzeyVar2.zzz();
            iArr[i4] = iZzB2 & Integer.MAX_VALUE;
            jArr[i4] = j3;
            jArr3[i4] = j4;
            jZzJ += jZzz2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jZzw2 = zzfq.zzw(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
            jArr4[i4] = jZzw2 - jArr5[i4];
            zzeyVar2.zzk(4);
            j3 += (long) iArr[i4];
            i4++;
            zzeyVar2 = zzeyVar;
            iZzt = iZzt;
            j4 = jZzw2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jZzw), new zzagc(iArr, jArr, jArr2, jArr3));
    }

    @Nullable
    private static zzq zzn(List list) {
        int i2;
        UUID[] uuidArr;
        zzamz zzamzVar;
        int size = list.size();
        int i3 = 0;
        ArrayList arrayList = null;
        while (i3 < size) {
            zzge zzgeVar = (zzge) list.get(i3);
            if (zzgeVar.zzd == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrZzi = zzgeVar.zza.zzi();
                zzey zzeyVar = new zzey(bArrZzi);
                if (zzeyVar.zze() < 32) {
                    i2 = i3;
                    zzamzVar = null;
                } else {
                    zzeyVar.zzh(0);
                    int iZzd = zzeyVar.zzd();
                    int iZzB = zzeyVar.zzB();
                    if (iZzB != iZzd) {
                        zzeh.zzc("PsshAtomUtil", k5c.g(iZzB, iZzd, "Advertised atom size (", ") does not match buffer size: ", new StringBuilder(String.valueOf(iZzB).length() + 52 + String.valueOf(iZzd).length())));
                    } else {
                        int iZzB2 = zzeyVar.zzB();
                        if (iZzB2 != 1886614376) {
                            k5c.v(new StringBuilder(String.valueOf(iZzB2).length() + 23), "Atom type is not pssh: ", iZzB2, "PsshAtomUtil");
                        } else {
                            int iZzB3 = zzeyVar.zzB();
                            int i4 = zzamd.zza;
                            int i5 = (iZzB3 >> 24) & 255;
                            if (i5 > 1) {
                                k5c.v(new StringBuilder(String.valueOf(i5).length() + 26), "Unsupported pssh version: ", i5, "PsshAtomUtil");
                            } else {
                                UUID uuid = new UUID(zzeyVar.zzD(), zzeyVar.zzD());
                                if (i5 == 1) {
                                    int iZzH = zzeyVar.zzH();
                                    uuidArr = new UUID[iZzH];
                                    int i6 = 0;
                                    while (i6 < iZzH) {
                                        UUID[] uuidArr2 = uuidArr;
                                        int i7 = i6;
                                        uuidArr2[i7] = new UUID(zzeyVar.zzD(), zzeyVar.zzD());
                                        i6 = i7 + 1;
                                        i3 = i3;
                                        uuidArr = uuidArr2;
                                    }
                                } else {
                                    uuidArr = null;
                                }
                                i2 = i3;
                                int iZzH2 = zzeyVar.zzH();
                                int iZzd2 = zzeyVar.zzd();
                                if (iZzH2 != iZzd2) {
                                    zzeh.zzc("PsshAtomUtil", k5c.g(iZzH2, iZzd2, "Atom data size (", ") does not match the bytes left: ", new StringBuilder(String.valueOf(iZzH2).length() + 49 + String.valueOf(iZzd2).length())));
                                    zzamzVar = null;
                                } else {
                                    byte[] bArr = new byte[iZzH2];
                                    zzeyVar.zzm(bArr, 0, iZzH2);
                                    zzamzVar = new zzamz(uuid, i5, bArr, uuidArr);
                                }
                            }
                        }
                    }
                    i2 = i3;
                    zzamzVar = null;
                }
                UUID uuid2 = zzamzVar == null ? null : zzamzVar.zza;
                if (uuid2 == null) {
                    zzeh.zzc("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new zzp(uuid2, null, MimeTypes.VIDEO_MP4, bArrZzi));
                }
                i3 = i2 + 1;
            } else {
                i2 = i3;
            }
            i3 = i2 + 1;
        }
        if (arrayList == null) {
            return null;
        }
        return new zzq(arrayList);
    }

    private final void zzo(zzahr zzahrVar, zzaho zzahoVar) {
        this.zzI.zzx(zzahrVar);
        this.zzL = true;
        zzahoVar.zza = this.zzO;
        zzi();
    }

    private static final zzame zzp(SparseArray sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return (zzame) sparseArray.valueAt(0);
        }
        zzame zzameVar = (zzame) sparseArray.get(i2);
        zzameVar.getClass();
        return zzameVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzahv zzahvVarZza = zzanc.zza(zzagpVar);
        this.zzr = zzahvVarZza != null ? zzgzb.zzj(zzahvVarZza) : zzgzb.zzi();
        return zzahvVarZza == null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        int i2;
        int i3 = this.zzd;
        if ((i3 & 32) == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzc);
        }
        this.zzI = zzagrVar;
        zzi();
        zzaia[] zzaiaVarArr = new zzaia[2];
        this.zzJ = zzaiaVarArr;
        int i4 = 100;
        int i5 = 0;
        if ((i3 & 4) != 0) {
            zzaiaVarArr[0] = this.zzI.zzt(100, 5);
            i2 = 1;
            i4 = 101;
        } else {
            i2 = 0;
        }
        zzaia[] zzaiaVarArr2 = (zzaia[]) zzfq.zzb(this.zzJ, i2);
        this.zzJ = zzaiaVarArr2;
        for (zzaia zzaiaVar : zzaiaVarArr2) {
            zzaiaVar.zzD(zzb);
        }
        List list = this.zze;
        this.zzK = new zzaia[list.size()];
        while (i5 < this.zzK.length) {
            zzaia zzaiaVarZzt = this.zzI.zzt(i4, 3);
            zzaiaVarZzt.zzD((zzv) list.get(i5));
            this.zzK[i5] = zzaiaVarZzt;
            i5++;
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:396:0x0911  */
    /* JADX WARN: Code duplicated, block: B:398:0x091a A[LOOP:1: B:397:0x0918->B:398:0x091a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:401:0x092d  */
    /* JADX WARN: Code duplicated, block: B:402:0x093a  */
    /* JADX WARN: Code duplicated, block: B:496:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a5a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:502:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:90:0x019b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean z;
        zzamk zzamkVar;
        char c;
        int iZza;
        int iZzc;
        int iZzi;
        int i2;
        int i3;
        SparseArray sparseArray;
        long j;
        long jZzz;
        long j2;
        long jZzw;
        long jZzz2;
        String str;
        String str2;
        long j3;
        int i4;
        int i5;
        long j4;
        long j5;
        SparseArray sparseArray2;
        int size;
        int i6;
        while (true) {
            int i7 = this.zzs;
            char c2 = 2;
            int i8 = 8;
            z = false;
            if (i7 == 0) {
                if (this.zzv == 0) {
                    zzey zzeyVar = this.zzm;
                    if (!zzagpVar.zzb(zzeyVar.zzi(), 0, 8, true)) {
                        long j6 = this.zzN;
                        if (j6 == -1) {
                            this.zzp.zze();
                            return -1;
                        }
                        zzahoVar.zza = j6;
                        this.zzN = -1L;
                        this.zzI.zzx(this.zzq.zzb());
                        this.zzM = true;
                        return 1;
                    }
                    this.zzv = 8;
                    zzeyVar.zzh(0);
                    this.zzu = zzeyVar.zzz();
                    this.zzt = zzeyVar.zzB();
                }
                long j7 = this.zzu;
                if (j7 == 1) {
                    zzey zzeyVar2 = this.zzm;
                    zzagpVar.zzc(zzeyVar2.zzi(), 8, 8);
                    this.zzv += 8;
                    this.zzu = zzeyVar2.zzJ();
                } else if (j7 == 0) {
                    long jZzo = zzagpVar.zzo();
                    if (jZzo == -1) {
                        ArrayDeque arrayDeque = this.zzn;
                        jZzo = !arrayDeque.isEmpty() ? ((zzgd) arrayDeque.peek()).zza : -1L;
                    }
                    if (jZzo != -1) {
                        this.zzu = (jZzo - zzagpVar.zzn()) + ((long) this.zzv);
                    }
                }
                long j8 = this.zzu;
                int i9 = this.zzv;
                long j9 = i9;
                if (j8 < j9) {
                    if (this.zzt != 1718773093 || i9 != 8) {
                        throw zzat.zzc("Atom size less than header length (unsupported).");
                    }
                    this.zzu = j9;
                    j8 = j9;
                }
                if (this.zzN != -1) {
                    if (this.zzt == 1936286840) {
                        zzey zzeyVar3 = this.zzk;
                        zzeyVar3.zza((int) j8);
                        System.arraycopy(this.zzm.zzi(), 0, zzeyVar3.zzi(), 0, 8);
                        zzagpVar.zzc(zzeyVar3.zzi(), 8, (int) (this.zzu - ((long) this.zzv)));
                        this.zzq.zza((zzagc) zzm(new zzge(1936286840, zzeyVar3).zza, zzagpVar.zzm()).second);
                    } else {
                        zzagpVar.zze((int) (j8 - j9), true);
                    }
                    zzi();
                } else {
                    long jZzn = zzagpVar.zzn() - j9;
                    int i10 = this.zzt;
                    if (!(i10 == 1836019558 || i10 == 1835295092) || this.zzL) {
                        if (this.zzt == 1836019558) {
                            sparseArray2 = this.zzf;
                            size = sparseArray2.size();
                            for (i6 = 0; i6 < size; i6++) {
                                zzang zzangVar = ((zzamk) sparseArray2.valueAt(i6)).zzb;
                                zzangVar.zzc = jZzn;
                                zzangVar.zzb = jZzn;
                            }
                        }
                        i5 = this.zzt;
                        if (i5 == 1835295092) {
                            this.zzC = null;
                            this.zzx = jZzn + this.zzu;
                            this.zzs = 2;
                        } else if (i5 != 1836019574) {
                            long jZzn2 = zzagpVar.zzn();
                            j4 = this.zzu;
                            long j10 = jZzn2 + j4;
                            if (j4 != this.zzv) {
                                zzey zzeyVar4 = this.zzk;
                                zzeyVar4.zza(8);
                                zzagpVar.zzi(zzeyVar4.zzi(), 0, 8);
                                zzamd.zze(zzeyVar4);
                                zzagpVar.zzf(zzeyVar4.zzg());
                                zzagpVar.zzl();
                            }
                            j5 = j10 - 8;
                            this.zzn.push(new zzgd(this.zzt, j5));
                            if (this.zzu == this.zzv) {
                                zzj(j5);
                            } else {
                                zzi();
                            }
                        } else {
                            long jZzn3 = zzagpVar.zzn();
                            j4 = this.zzu;
                            long j11 = jZzn3 + j4;
                            if (j4 != this.zzv) {
                                zzey zzeyVar5 = this.zzk;
                                zzeyVar5.zza(8);
                                zzagpVar.zzi(zzeyVar5.zzi(), 0, 8);
                                zzamd.zze(zzeyVar5);
                                zzagpVar.zzf(zzeyVar5.zzg());
                                zzagpVar.zzl();
                            }
                            j5 = j11 - 8;
                            this.zzn.push(new zzgd(this.zzt, j5));
                            if (this.zzu == this.zzv) {
                                zzj(j5);
                            } else {
                                zzi();
                            }
                        }
                    } else if (zzagpVar.zzo() == -1 || this.zzO != -1 || (this.zzd & 512) == 0) {
                        this.zzI.zzx(new zzahq(this.zzA, jZzn));
                        this.zzL = true;
                        if (this.zzt == 1836019558) {
                            sparseArray2 = this.zzf;
                            size = sparseArray2.size();
                            while (i6 < size) {
                                zzang zzangVar2 = ((zzamk) sparseArray2.valueAt(i6)).zzb;
                                zzangVar2.zzc = jZzn;
                                zzangVar2.zzb = jZzn;
                            }
                        }
                        i5 = this.zzt;
                        if (i5 == 1835295092) {
                            this.zzC = null;
                            this.zzx = jZzn + this.zzu;
                            this.zzs = 2;
                        } else if (i5 != 1836019574 || i5 == 1953653099 || i5 == 1835297121 || i5 == 1835626086 || i5 == 1937007212 || i5 == 1836019558 || i5 == 1953653094 || i5 == 1836475768 || i5 == 1701082227 || i5 == 1835365473) {
                            long jZzn4 = zzagpVar.zzn();
                            j4 = this.zzu;
                            long j12 = jZzn4 + j4;
                            if (j4 != this.zzv && i5 == 1835365473) {
                                zzey zzeyVar6 = this.zzk;
                                zzeyVar6.zza(8);
                                zzagpVar.zzi(zzeyVar6.zzi(), 0, 8);
                                zzamd.zze(zzeyVar6);
                                zzagpVar.zzf(zzeyVar6.zzg());
                                zzagpVar.zzl();
                            }
                            j5 = j12 - 8;
                            this.zzn.push(new zzgd(this.zzt, j5));
                            if (this.zzu == this.zzv) {
                                zzj(j5);
                            } else {
                                zzi();
                            }
                        } else if (i5 == 1751411826 || i5 == 1835296868 || i5 == 1836476516 || i5 == 1936286840 || i5 == 1937011556 || i5 == 1937011827 || i5 == 1668576371 || i5 == 1937011555 || i5 == 1937011578 || i5 == 1937013298 || i5 == 1937007471 || i5 == 1668232756 || i5 == 1937011571 || i5 == 1952867444 || i5 == 1952868452 || i5 == 1953196132 || i5 == 1953654136 || i5 == 1953658222 || i5 == 1886614376 || i5 == 1935763834 || i5 == 1935763823 || i5 == 1936027235 || i5 == 1970628964 || i5 == 1935828848 || i5 == 1936158820 || i5 == 1701606260 || i5 == 1835362404 || i5 == 1701671783 || i5 == 1969517665 || i5 == 1801812339 || i5 == 1768715124) {
                            if (this.zzv != 8) {
                                throw zzat.zzc("Leaf atom defines extended atom size (unsupported).");
                            }
                            if (this.zzu > 2147483647L) {
                                throw zzat.zzc("Leaf atom with length > 2147483647 (unsupported).");
                            }
                            zzey zzeyVar7 = new zzey((int) this.zzu);
                            System.arraycopy(this.zzm.zzi(), 0, zzeyVar7.zzi(), 0, 8);
                            this.zzw = zzeyVar7;
                            this.zzs = 1;
                        } else {
                            if (this.zzu > 2147483647L) {
                                throw zzat.zzc("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            this.zzw = null;
                            this.zzs = 1;
                        }
                    } else {
                        this.zzO = jZzn;
                        zzahoVar.zza = zzagpVar.zzo() - 16;
                        this.zzs = 5;
                    }
                }
                if (this.zzs == 5) {
                    return 1;
                }
            } else if (i7 != 1) {
                long j13 = Long.MAX_VALUE;
                if (i7 == 2) {
                    SparseArray sparseArray3 = this.zzf;
                    int size2 = sparseArray3.size();
                    zzamk zzamkVar2 = null;
                    for (int i11 = 0; i11 < size2; i11++) {
                        zzang zzangVar3 = ((zzamk) sparseArray3.valueAt(i11)).zzb;
                        if (zzangVar3.zzo) {
                            long j14 = zzangVar3.zzc;
                            if (j14 < j13) {
                                zzamkVar2 = (zzamk) sparseArray3.valueAt(i11);
                                j13 = j14;
                            }
                        }
                    }
                    if (zzamkVar2 == null) {
                        this.zzs = 3;
                    } else {
                        int iZzn = (int) (j13 - zzagpVar.zzn());
                        if (iZzn < 0) {
                            throw zzat.zzb("Offset to encryption data was negative.", null);
                        }
                        zzagpVar.zzf(iZzn);
                        zzang zzangVar4 = zzamkVar2.zzb;
                        zzey zzeyVar8 = zzangVar4.zzn;
                        zzagpVar.zzc(zzeyVar8.zzi(), 0, zzeyVar8.zze());
                        zzeyVar8.zzh(0);
                        zzangVar4.zzo = false;
                    }
                } else if (i7 == 5) {
                    zzey zzeyVar9 = this.zzk;
                    zzeyVar9.zza(16);
                    if (zzagpVar.zzb(zzeyVar9.zzi(), 0, 16, true)) {
                        zzeyVar9.zzh(0);
                        int iZzB = zzeyVar9.zzB();
                        int iZzB2 = zzeyVar9.zzB();
                        if (iZzB == 16 && iZzB2 == 1835430511) {
                            zzeyVar9.zzk(4);
                            long jZzz3 = zzeyVar9.zzz();
                            long jZzo2 = zzagpVar.zzo() - jZzz3;
                            if (jZzz3 <= 0 || jZzz3 > 2147483647L || jZzo2 < 0 || jZzo2 < this.zzO) {
                                zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                            } else {
                                zzahoVar.zza = jZzo2;
                                this.zzs = 6;
                            }
                        } else {
                            zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                        }
                    } else {
                        zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                    }
                    int i12 = this.zzs;
                    if (i12 == 6 || i12 == 0) {
                        return 1;
                    }
                } else if (i7 != 6) {
                    zzamkVar = this.zzC;
                    if (zzamkVar != null) {
                        c = 2;
                        break;
                    }
                    SparseArray sparseArray4 = this.zzf;
                    int size3 = sparseArray4.size();
                    zzamk zzamkVar3 = null;
                    int i13 = 0;
                    while (i13 < size3) {
                        char c3 = c2;
                        zzamk zzamkVar4 = (zzamk) sparseArray4.valueAt(i13);
                        if ((zzamkVar4.zzo() || zzamkVar4.zzf != zzamkVar4.zzd.zzb) && (!zzamkVar4.zzo() || zzamkVar4.zzh != zzamkVar4.zzb.zzd)) {
                            long jZze = zzamkVar4.zze();
                            if (jZze < j13) {
                                zzamkVar3 = zzamkVar4;
                                j13 = jZze;
                            }
                        }
                        i13++;
                        c2 = c3;
                    }
                    c = c2;
                    if (zzamkVar3 != null) {
                        int iZze = (int) (zzamkVar3.zze() - zzagpVar.zzn());
                        if (iZze < 0) {
                            zzeh.zzc("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZze = 0;
                        }
                        zzagpVar.zzf(iZze);
                        this.zzC = zzamkVar3;
                        zzamkVar = zzamkVar3;
                        break;
                    }
                    int iZzn2 = (int) (this.zzx - zzagpVar.zzn());
                    if (iZzn2 < 0) {
                        throw zzat.zzb("Offset to end of mdat was negative.", null);
                    }
                    zzagpVar.zzf(iZzn2);
                    zzi();
                } else {
                    int i14 = 2;
                    long jZzo3 = zzagpVar.zzo() - zzagpVar.zzn();
                    zzey zzeyVar10 = this.zzk;
                    zzeyVar10.zza(8);
                    if (zzagpVar.zzh(zzeyVar10.zzi(), 0, 8, true)) {
                        zzeyVar10.zzh(0);
                        int iZzB3 = zzeyVar10.zzB();
                        if (zzeyVar10.zzB() != 1835430497) {
                            zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                        } else {
                            int i15 = (int) jZzo3;
                            zzey zzeyVar11 = new zzey(i15);
                            zzagpVar.zzc(zzeyVar11.zzi(), 0, i15);
                            zzeyVar11.zzh(iZzB3 == 1 ? 16 : 8);
                            SparseArray sparseArray5 = new SparseArray();
                            SparseArray sparseArray6 = new SparseArray();
                            while (zzeyVar11.zzd() >= i8) {
                                int iZzg = zzeyVar11.zzg();
                                long jZzz4 = zzeyVar11.zzz();
                                int iZzB4 = zzeyVar11.zzB();
                                if (jZzz4 == 1) {
                                    if (zzeyVar11.zzd() < i8) {
                                        break;
                                    }
                                    jZzz4 = zzeyVar11.zzD();
                                } else if (jZzz4 == 0) {
                                    jZzz4 = ((long) zzeyVar11.zze()) - ((long) iZzg);
                                }
                                int i16 = jZzz4 == 1 ? 16 : i8;
                                if (jZzz4 < i16) {
                                    break;
                                }
                                long j15 = iZzg;
                                int i17 = i16;
                                if (jZzz4 > ((long) zzeyVar11.zze()) - j15) {
                                    break;
                                }
                                if (iZzB4 != 1952871009) {
                                    sparseArray = sparseArray6;
                                    j = jZzz4;
                                } else if (jZzz4 < i17 + 16) {
                                    zzeyVar11.zzh((int) (j15 + jZzz4));
                                } else {
                                    int iZzB5 = zzeyVar11.zzB();
                                    int i18 = zzamd.zza;
                                    int i19 = iZzB5 >> 24;
                                    int iZzB6 = zzeyVar11.zzB();
                                    zzamk zzamkVar5 = (zzamk) this.zzf.get(iZzB6);
                                    if (zzamkVar5 == null) {
                                        zzeyVar11.zzh((int) (j15 + jZzz4));
                                    } else {
                                        int i20 = i19 & 255;
                                        long j16 = zzamkVar5.zzd.zza.zzc;
                                        int iZzB7 = zzeyVar11.zzB();
                                        int i21 = iZzB7 >> 4;
                                        int i22 = iZzB7 >> 2;
                                        int i23 = iZzB7 & 3;
                                        SparseArray sparseArray7 = sparseArray6;
                                        long jZzz5 = zzeyVar11.zzz();
                                        int i24 = (i21 & 3) + 1;
                                        j = jZzz4;
                                        int i25 = (i22 & 3) + 1;
                                        int i26 = i23 + 1;
                                        if (((i20 == 1 ? 16L : 8L) + ((long) i24) + ((long) i25) + ((long) i26)) * jZzz5 > zzeyVar11.zzd()) {
                                            zzeyVar11.zzh((int) (j15 + j));
                                            sparseArray6 = sparseArray7;
                                        } else {
                                            int i27 = (int) jZzz5;
                                            long[] jArr = new long[i27];
                                            long[] jArr2 = new long[i27];
                                            int i28 = 0;
                                            while (i28 < i27) {
                                                int i29 = i27;
                                                if (i20 == 1) {
                                                    jZzz = zzeyVar11.zzJ();
                                                    i20 = 1;
                                                } else {
                                                    jZzz = zzeyVar11.zzz();
                                                }
                                                long jZzJ = i20 == 1 ? zzeyVar11.zzJ() : zzeyVar11.zzz();
                                                zzeyVar11.zzk(i24 + i25 + i26);
                                                jArr[i28] = zzfq.zzw(jZzz, 1000000L, j16, RoundingMode.DOWN);
                                                jArr2[i28] = jZzJ;
                                                i28++;
                                                i27 = i29;
                                                i20 = i20;
                                            }
                                            sparseArray5.put(iZzB6, jArr);
                                            sparseArray = sparseArray7;
                                            sparseArray.put(iZzB6, jArr2);
                                        }
                                        i8 = 8;
                                    }
                                }
                                zzeyVar11.zzh((int) (j15 + j));
                                sparseArray6 = sparseArray;
                                i8 = 8;
                            }
                            SparseArray sparseArray8 = sparseArray6;
                            if (sparseArray5.size() == 0) {
                                zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                            } else {
                                int iKeyAt = -1;
                                int i30 = -1;
                                int i31 = 0;
                                while (i31 < sparseArray5.size()) {
                                    int iKeyAt2 = sparseArray5.keyAt(i31);
                                    zzamk zzamkVar6 = (zzamk) this.zzf.get(iKeyAt2);
                                    if (zzamkVar6 != null) {
                                        int i32 = zzamkVar6.zzd.zza.zzb;
                                        if (iKeyAt != -1) {
                                            i3 = iKeyAt;
                                        } else if (i32 == i14) {
                                            iKeyAt = iKeyAt2;
                                        } else {
                                            i3 = -1;
                                        }
                                        if (i30 == -1) {
                                            i30 = i32 == 1 ? iKeyAt2 : -1;
                                        }
                                        iKeyAt = i3;
                                    }
                                    i31++;
                                    i14 = 2;
                                }
                                if (iKeyAt != -1) {
                                    i2 = iKeyAt;
                                } else if (i30 != -1) {
                                    i2 = i30;
                                } else {
                                    iKeyAt = sparseArray5.keyAt(0);
                                    i2 = iKeyAt;
                                }
                                zzo(new zzamj(sparseArray5, sparseArray8, this.zzA, this.zzO, i2, null), zzahoVar);
                            }
                        }
                    } else {
                        zzo(new zzahq(this.zzA, this.zzO), zzahoVar);
                    }
                    if (this.zzs == 0) {
                        return 1;
                    }
                }
            } else {
                long j17 = this.zzu - ((long) this.zzv);
                zzey zzeyVar12 = this.zzw;
                int i33 = (int) j17;
                if (zzeyVar12 != null) {
                    zzagpVar.zzc(zzeyVar12.zzi(), 8, i33);
                    zzge zzgeVar = new zzge(this.zzt, zzeyVar12);
                    ArrayDeque arrayDeque2 = this.zzn;
                    if (arrayDeque2.isEmpty()) {
                        int i34 = zzgeVar.zzd;
                        if (i34 == 1936286840) {
                            Pair pairZzm = zzm(zzgeVar.zza, zzagpVar.zzn());
                            zzagd zzagdVar = this.zzq;
                            zzagdVar.zza((zzagc) pairZzm.second);
                            this.zzB = ((Long) pairZzm.first).longValue();
                            if (this.zzM) {
                                i4 = 1;
                            } else {
                                i4 = 1;
                                this.zzI.zzx(zzagdVar.zzc() == 1 ? (zzahr) pairZzm.second : zzagdVar.zzb());
                                this.zzL = true;
                            }
                            if ((this.zzd & 256) != 0 && !this.zzM && zzagdVar.zzc() > i4) {
                                this.zzN = zzagpVar.zzn();
                            }
                        } else if (i34 == 1701671783) {
                            zzey zzeyVar13 = zzgeVar.zza;
                            if (this.zzJ.length != 0) {
                                zzeyVar13.zzh(8);
                                int iZzB8 = zzeyVar13.zzB();
                                int i35 = zzamd.zza;
                                int i36 = (iZzB8 >> 24) & 255;
                                if (i36 == 0) {
                                    String strZzM = zzeyVar13.zzM((char) 0);
                                    strZzM.getClass();
                                    String strZzM2 = zzeyVar13.zzM((char) 0);
                                    strZzM2.getClass();
                                    long jZzz6 = zzeyVar13.zzz();
                                    long jZzz7 = zzeyVar13.zzz();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    long jZzw2 = zzfq.zzw(jZzz7, 1000000L, jZzz6, roundingMode);
                                    long j18 = this.zzB;
                                    long j19 = j18 != C.TIME_UNSET ? j18 + jZzw2 : -9223372036854775807L;
                                    long jZzw3 = zzfq.zzw(zzeyVar13.zzz(), 1000L, jZzz6, roundingMode);
                                    long j20 = j19;
                                    j2 = jZzw2;
                                    jZzw = j20;
                                    jZzz2 = zzeyVar13.zzz();
                                    str = strZzM;
                                    str2 = strZzM2;
                                    j3 = jZzw3;
                                } else if (i36 != 1) {
                                    k5c.v(new StringBuilder(String.valueOf(i36).length() + 35), "Skipping unsupported emsg version: ", i36, "FragmentedMp4Extractor");
                                } else {
                                    long jZzz8 = zzeyVar13.zzz();
                                    long jZzJ2 = zzeyVar13.zzJ();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    jZzw = zzfq.zzw(jZzJ2, 1000000L, jZzz8, roundingMode2);
                                    long jZzw4 = zzfq.zzw(zzeyVar13.zzz(), 1000L, jZzz8, roundingMode2);
                                    long jZzz9 = zzeyVar13.zzz();
                                    String strZzM3 = zzeyVar13.zzM((char) 0);
                                    strZzM3.getClass();
                                    String strZzM4 = zzeyVar13.zzM((char) 0);
                                    strZzM4.getClass();
                                    jZzz2 = jZzz9;
                                    str = strZzM3;
                                    str2 = strZzM4;
                                    j3 = jZzw4;
                                    j2 = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[zzeyVar13.zzd()];
                                zzeyVar13.zzm(bArr, 0, zzeyVar13.zzd());
                                zzey zzeyVar14 = new zzey(this.zzl.zza(new zzajs(str, str2, j3, jZzz2, bArr)));
                                int iZzd = zzeyVar14.zzd();
                                for (zzaia zzaiaVar : this.zzJ) {
                                    zzeyVar14.zzh(0);
                                    zzaiaVar.zzc(zzeyVar14, iZzd);
                                }
                                ArrayDeque arrayDeque3 = this.zzo;
                                if (jZzw == C.TIME_UNSET) {
                                    arrayDeque3.addLast(new zzami(j2, true, iZzd));
                                    this.zzy += iZzd;
                                } else if (arrayDeque3.isEmpty()) {
                                    for (zzaia zzaiaVar2 : this.zzJ) {
                                        zzaiaVar2.zze(jZzw, 1, iZzd, 0, null);
                                    }
                                } else {
                                    arrayDeque3.addLast(new zzami(jZzw, false, iZzd));
                                    this.zzy += iZzd;
                                }
                            }
                        }
                    } else {
                        ((zzgd) arrayDeque2.peek()).zza(zzgeVar);
                    }
                } else {
                    zzagpVar.zzf(i33);
                }
                zzj(zzagpVar.zzn());
            }
        }
        if (this.zzs == 3) {
            this.zzD = zzamkVar.zzf();
            String str3 = zzamkVar.zzd.zza.zzg.zzp;
            this.zzG = !(!Objects.equals(str3, "video/avc") ? !Objects.equals(str3, "video/hevc") || (this.zzd & 128) == 0 : (this.zzd & 64) == 0);
            if (zzamkVar.zzf < zzamkVar.zzi) {
                zzagpVar.zzf(this.zzD);
                zzanf zzanfVarZzj = zzamkVar.zzj();
                if (zzanfVarZzj != null) {
                    zzang zzangVar5 = zzamkVar.zzb;
                    zzey zzeyVar15 = zzangVar5.zzn;
                    int i37 = zzanfVarZzj.zzd;
                    if (i37 != 0) {
                        zzeyVar15.zzk(i37);
                    }
                    if (zzangVar5.zzb(zzamkVar.zzf)) {
                        zzeyVar15.zzk(zzeyVar15.zzt() * 6);
                    }
                }
                if (!zzamkVar.zzh()) {
                    this.zzC = null;
                }
                this.zzs = 3;
                return 0;
            }
            if (zzamkVar.zzd.zza.zzh == 1) {
                this.zzD -= 8;
                zzagpVar.zzf(8);
            }
            boolean zEquals = "audio/ac4".equals(zzamkVar.zzd.zza.zzg.zzp);
            int i38 = this.zzD;
            if (zEquals) {
                this.zzE = zzamkVar.zzi(i38, 7);
                int i39 = this.zzD;
                zzey zzeyVar16 = this.zzk;
                zzafr.zzc(i39, zzeyVar16);
                zzamkVar.zza.zzc(zzeyVar16, 7);
                iZzi = this.zzE + 7;
                this.zzE = iZzi;
            } else {
                iZzi = zzamkVar.zzi(i38, 0);
                this.zzE = iZzi;
            }
            this.zzD += iZzi;
            this.zzs = 4;
            this.zzF = 0;
        }
        zzane zzaneVar = zzamkVar.zzd.zza;
        zzaia zzaiaVar3 = zzamkVar.zza;
        long jZzd = zzamkVar.zzd();
        int i40 = zzaneVar.zzk;
        if (i40 == 0) {
            zzv zzvVarZzk = zzamkVar.zzk();
            if (zzvVarZzk != null && zzagn.zza(zzaneVar.zzg.zzp)) {
                zzamkVar.zzn(zzagn.zzi(zzagpVar, this.zzD, zzamkVar.zzm()));
                zzt zztVarZza = zzamkVar.zzm().zza();
                zztVarZza.zzs(zzvVarZzk.zzt);
                zzaiaVar3.zzD(zztVarZza.zzQ());
                zzamkVar.zzl(null);
            }
            while (true) {
                int i41 = this.zzE;
                int i42 = this.zzD;
                if (i41 >= i42) {
                    break;
                }
                this.zzE += zzaiaVar3.zza(zzagpVar, i42 - i41, false);
            }
        } else {
            zzey zzeyVar17 = this.zzh;
            byte[] bArrZzi = zzeyVar17.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[c] = 0;
            int i43 = 4 - i40;
            while (this.zzE < this.zzD) {
                int i44 = this.zzF;
                if (i44 == 0) {
                    if (this.zzK.length > 0 || !this.zzG) {
                        iZzc = zzgv.zzc(zzaneVar.zzg);
                        if (i40 + iZzc > this.zzD - this.zzE) {
                            iZzc = z ? 1 : 0;
                        }
                    } else {
                        iZzc = z ? 1 : 0;
                    }
                    zzagpVar.zzc(bArrZzi, i43, i40 + iZzc);
                    zzeyVar17.zzh(z ? 1 : 0);
                    int iZzB9 = zzeyVar17.zzB();
                    if (iZzB9 < 0) {
                        throw zzat.zzb("Invalid NAL length", null);
                    }
                    this.zzF = iZzB9 - iZzc;
                    zzey zzeyVar18 = this.zzg;
                    zzeyVar18.zzh(z ? 1 : 0);
                    zzaiaVar3.zzc(zzeyVar18, 4);
                    this.zzE += 4;
                    this.zzD += i43;
                    this.zzH = (this.zzK.length <= 0 || iZzc <= 0 || !zzgv.zzb(zzaneVar.zzg, bArrZzi, 4)) ? z ? 1 : 0 : true;
                    zzaiaVar3.zzc(zzeyVar17, iZzc);
                    this.zzE += iZzc;
                    if (iZzc > 0 && !this.zzG && zzgv.zzd(bArrZzi, 4, iZzc, zzaneVar.zzg)) {
                        this.zzG = true;
                    }
                } else {
                    if (this.zzH) {
                        zzey zzeyVar19 = this.zzi;
                        zzeyVar19.zza(i44);
                        zzagpVar.zzc(zzeyVar19.zzi(), z ? 1 : 0, this.zzF);
                        zzaiaVar3.zzc(zzeyVar19, this.zzF);
                        iZza = this.zzF;
                        int iZza2 = zzgv.zza(zzeyVar19.zzi(), zzeyVar19.zze());
                        zzeyVar19.zzh(z ? 1 : 0);
                        zzeyVar19.zzf(iZza2);
                        int i45 = zzaneVar.zzg.zzr;
                        zzhg zzhgVar = this.zzp;
                        if (i45 == -1) {
                            if (zzhgVar.zzb() != 0) {
                                zzhgVar.zza(0);
                            }
                        } else if (zzhgVar.zzb() != i45) {
                            zzhgVar.zza(i45);
                        }
                        zzhg zzhgVar2 = this.zzp;
                        zzhgVar2.zzc(jZzd, zzeyVar19);
                        if ((zzamkVar.zzg() & 4) != 0) {
                            zzhgVar2.zze();
                        }
                    } else {
                        iZza = zzaiaVar3.zza(zzagpVar, i44, z);
                    }
                    this.zzE += iZza;
                    this.zzF -= iZza;
                    z = false;
                }
            }
        }
        int iZzg2 = zzamkVar.zzg();
        if (!this.zzG) {
            iZzg2 |= 67108864;
        }
        int i46 = iZzg2;
        zzanf zzanfVarZzj2 = zzamkVar.zzj();
        zzaiaVar3.zze(jZzd, i46, this.zzD, 0, zzanfVarZzj2 != null ? zzanfVarZzj2.zzc : null);
        while (true) {
            ArrayDeque arrayDeque4 = this.zzo;
            if (arrayDeque4.isEmpty()) {
                break;
            }
            zzami zzamiVar = (zzami) arrayDeque4.removeFirst();
            int i47 = this.zzy;
            int i48 = zzamiVar.zzc;
            this.zzy = i47 - i48;
            long j21 = zzamiVar.zza;
            if (zzamiVar.zzb) {
                j21 += jZzd;
            }
            long j22 = j21;
            for (zzaia zzaiaVar4 : this.zzJ) {
                zzaiaVar4.zze(j22, 1, i48, this.zzy, null);
            }
        }
        if (!zzamkVar.zzh()) {
            this.zzC = null;
        }
        this.zzs = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzamk) sparseArray.valueAt(i2)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        this.zzO = -1L;
        zzi();
    }

    public final /* synthetic */ void zzh(long j, zzey zzeyVar) {
        zzagb.zza(j, zzeyVar, this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    @Deprecated
    public zzaml() {
        this(zzaof.zza, 32, null, null, zzgzb.zzi(), null);
    }
}
