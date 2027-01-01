package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.ij6;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzamx implements zzago {
    public static final /* synthetic */ int zza = 0;
    private boolean zzA;
    private int zzB;
    private int zzC;
    private long zzD;
    private zzagr zzE;
    private zzamw[] zzF;

    @Nullable
    private long[][] zzG;
    private int zzH;
    private final zzaof zzb;
    private final int zzc;
    private final zzey zzd;
    private final zzey zze;
    private final zzey zzf;
    private final zzey zzg;
    private final ArrayDeque zzh;
    private final zzanb zzi;
    private final List zzj;
    private final List zzk;
    private final List zzl;
    private zzgzb zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private int zzq;

    @Nullable
    private zzey zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private long zzz;

    public zzamx(zzaof zzaofVar, int i2) {
        this.zzb = zzaofVar;
        this.zzc = i2;
        this.zzm = zzgzb.zzi();
        this.zzn = (i2 & 4) != 0 ? 3 : 0;
        this.zzi = new zzanb();
        this.zzj = new ArrayList();
        this.zzg = new zzey(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzey(zzgv.zza);
        this.zze = new zzey(6);
        this.zzf = new zzey();
        this.zzs = -1;
        this.zzE = zzagr.zza;
        this.zzF = new zzamw[0];
        this.zzk = new ArrayList();
        this.zzl = new ArrayList();
    }

    public static /* synthetic */ long zzh(zzanh zzanhVar, long j, long j2) {
        int iZzl = zzl(zzanhVar, j);
        return iZzl == -1 ? j2 : Math.min(zzanhVar.zzc[iZzl], j2);
    }

    private final void zzj() {
        this.zzn = 0;
        this.zzq = 0;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x030c  */
    /* JADX WARN: Code duplicated, block: B:149:0x031d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0324  */
    /* JADX WARN: Code duplicated, block: B:156:0x0348  */
    /* JADX WARN: Code duplicated, block: B:160:0x0351  */
    /* JADX WARN: Code duplicated, block: B:163:0x035b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0369 A[EDGE_INSN: B:166:0x0369->B:167:0x036b BREAK  A[LOOP:6: B:161:0x0355->B:256:?]] */
    /* JADX WARN: Code duplicated, block: B:169:0x036f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0453  */
    /* JADX WARN: Code duplicated, block: B:206:0x0455  */
    /* JADX WARN: Code duplicated, block: B:220:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[LOOP:6: B:161:0x0355->B:256:?, LOOP_END, SYNTHETIC] */
    private final void zzk(long j) throws zzat {
        zzap zzapVarZzd;
        ArrayDeque arrayDeque;
        int i2;
        zzap zzapVarZzb;
        int i3;
        ArrayDeque arrayDeque2;
        int i4;
        List list;
        int i5;
        long j2;
        ArrayList arrayList;
        int i6;
        String str;
        ArrayList arrayList2;
        long j3;
        long j4;
        zzap zzapVar;
        List list2;
        zzap zzapVar2;
        zzap zzapVar3;
        zzap zzapVar4;
        zzv zzvVarZzQ;
        String str2;
        boolean z;
        int i7;
        boolean z2;
        zzamw zzamwVar;
        ArrayList arrayList3;
        Iterator it;
        int i8;
        zzgb zzgbVar;
        int i9;
        while (true) {
            ArrayDeque arrayDeque3 = this.zzh;
            if (arrayDeque3.isEmpty() || ((zzgd) arrayDeque3.peek()).zza != j) {
                break;
            }
            zzgd zzgdVar = (zzgd) arrayDeque3.pop();
            if (zzgdVar.zzd == 1836019574) {
                zzgd zzgdVarZzd = zzgdVar.zzd(1835365473);
                ArrayList arrayList4 = new ArrayList();
                if (zzgdVarZzd != null) {
                    zzapVarZzd = zzamd.zzd(zzgdVarZzd);
                    if (this.zzA) {
                        zzapVarZzd.getClass();
                        zzgb zzgbVar2 = (zzgb) zzapVarZzd.zzc(zzgb.class, zzamq.zza);
                        if (zzgbVar2 != null && zzgbVar2.zzb[0] == 0) {
                            this.zzD = this.zzz + 16;
                        }
                        zzgb zzgbVar3 = (zzgb) zzapVarZzd.zzc(zzgb.class, zzamr.zza);
                        zzgbVar3.getClass();
                        List listZzb = zzgbVar3.zzb();
                        ArrayList arrayList5 = new ArrayList(listZzb.size());
                        for (int i10 = 0; i10 < listZzb.size(); i10++) {
                            int iIntValue = ((Integer) listZzb.get(i10)).intValue();
                            if (iIntValue == 0) {
                                i9 = 1;
                            } else if (iIntValue != 1) {
                                i9 = 3;
                                if (iIntValue != 2) {
                                    i9 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i9 = 2;
                            }
                            arrayList5.add(Integer.valueOf(i9));
                        }
                        arrayList4 = arrayList5;
                    } else {
                        if (zzapVarZzd != null && (this.zzc & 64) != 0 && (zzgbVar = (zzgb) zzapVarZzd.zzc(zzgb.class, zzamp.zza)) != null) {
                            long jZzJ = new zzey(zzgbVar.zzb).zzJ();
                            if (jZzJ > 0) {
                                this.zzz = jZzJ;
                                this.zzy = true;
                                arrayDeque = arrayDeque3;
                            }
                        }
                        arrayDeque.clear();
                        if (this.zzy) {
                            if (true != this.zzk.isEmpty()) {
                                i2 = 4;
                            } else {
                                i2 = 2;
                            }
                            this.zzn = i2;
                        }
                    }
                } else {
                    zzapVarZzd = null;
                }
                ArrayList arrayList6 = new ArrayList();
                int i11 = this.zzH;
                ArrayList arrayList7 = arrayList4;
                zzahh zzahhVar = new zzahh();
                zzge zzgeVarZzc = zzgdVar.zzc(1969517665);
                if (zzgeVarZzc != null) {
                    zzapVarZzb = zzamd.zzb(zzgeVarZzc, false);
                    zzahhVar.zza(zzapVarZzb);
                } else {
                    zzapVarZzb = null;
                }
                zzge zzgeVarZzc2 = zzgdVar.zzc(1836476516);
                zzgeVarZzc2.getClass();
                boolean z3 = 1 == i11;
                zzap zzapVar5 = new zzap(C.TIME_UNSET, zzamd.zzc(zzgeVarZzc2.zza));
                int i12 = this.zzc;
                ArrayList arrayList8 = arrayList7;
                ArrayList arrayList9 = arrayList6;
                zzap zzapVar6 = zzapVarZzb;
                zzap zzapVar7 = zzapVar5;
                List<zzanh> listZza = zzamd.zza(zzgdVar, zzahhVar, C.TIME_UNSET, null, 1 == (i12 & 1), z3, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzamu
                    @Override // com.google.android.gms.internal.ads.zzgvq
                    public final /* synthetic */ Object apply(Object obj) {
                        zzane zzaneVar = (zzane) obj;
                        if (zzaneVar == null) {
                            return null;
                        }
                        return zzaneVar;
                    }
                }, false);
                if (this.zzA) {
                    boolean z4 = arrayList8.size() == listZza.size();
                    Locale locale = Locale.US;
                    zzgvz.zzi(z4, ij6.j(arrayList8.size(), listZza.size(), "The number of auxiliary track types from metadata (", ") is not same as the number of auxiliary tracks (", ")"));
                }
                ArrayList arrayList10 = new ArrayList();
                Iterator it2 = listZza.iterator();
                while (true) {
                    i3 = -1;
                    if (!it2.hasNext()) {
                        break;
                    }
                    int i13 = ((zzanh) it2.next()).zza.zzl;
                    if (i13 != -1) {
                        Integer numValueOf = Integer.valueOf(i13);
                        if (!arrayList10.contains(numValueOf)) {
                            arrayList10.add(numValueOf);
                        }
                    }
                }
                List list3 = this.zzk;
                list3.clear();
                for (zzanh zzanhVar : listZza) {
                    if (arrayList10.contains(Integer.valueOf(zzanhVar.zza.zza))) {
                        list3.add(zzanhVar);
                    }
                }
                String strZza = zzamo.zza(listZza);
                long j5 = -9223372036854775807L;
                long j6 = -9223372036854775807L;
                int size = -1;
                int i14 = 0;
                int i15 = 0;
                while (i14 < listZza.size()) {
                    zzanh zzanhVar2 = (zzanh) listZza.get(i14);
                    int i16 = zzanhVar2.zzb;
                    if (i16 == 0) {
                        arrayDeque2 = arrayDeque3;
                    } else {
                        zzane zzaneVar = zzanhVar2.zza;
                        arrayDeque2 = arrayDeque3;
                        if (zzaneVar.zzm) {
                            zzagr zzagrVar = this.zzE;
                            i4 = i15 + 1;
                            list = list3;
                            int i17 = zzaneVar.zzb;
                            zzamw zzamwVar2 = new zzamw(zzaneVar, zzanhVar2, zzagrVar.zzt(i15, i17));
                            int i18 = i12;
                            long j7 = zzaneVar.zze;
                            if (j7 == j6) {
                                j7 = zzanhVar2.zzi;
                            }
                            i5 = i18;
                            zzaia zzaiaVar = zzamwVar2.zzc;
                            zzaiaVar.zzU(j7);
                            long jMax = Math.max(j5, j7);
                            zzv zzvVar = zzaneVar.zzg;
                            j2 = jMax;
                            String str3 = zzvVar.zzp;
                            boolean zEquals = MimeTypes.AUDIO_TRUEHD.equals(str3);
                            int i19 = zzanhVar2.zze;
                            int i20 = zEquals ? i19 * 16 : i19 + 30;
                            zzt zztVarZza = zzvVar.zza();
                            zztVarZza.zzp(i20);
                            if (i17 == 2) {
                                int i21 = zzvVar.zzf;
                                if ((i5 & 8) != 0) {
                                    i21 |= size == -1 ? 1 : 2;
                                }
                                if (this.zzA) {
                                    arrayList = arrayList8;
                                    zztVarZza.zzh(((Integer) arrayList.get(i14)).intValue());
                                    i21 |= 32768;
                                } else {
                                    arrayList = arrayList8;
                                }
                                zztVarZza.zzg(i21);
                                i17 = 2;
                            } else {
                                arrayList = arrayList8;
                            }
                            if (zzas.zzb(str3) && zzanhVar2.zza()) {
                                i6 = i14;
                                boolean z5 = zzanhVar2.zzj;
                                arrayList2 = arrayList;
                                int iMin = Math.min(!z5 ? zzanhVar2.zzh.length : i16, 20);
                                zzgvz.zzh(j7 != j6);
                                str = str3;
                                long jMin = Math.min(j7, 10000000L);
                                int i22 = 0;
                                int i23 = 0;
                                int i24 = -1;
                                while (i22 < iMin) {
                                    int i25 = z5 ? i22 : zzanhVar2.zzh[i22];
                                    int i26 = iMin;
                                    long j8 = zzanhVar2.zzf[i25];
                                    if (j8 > jMin) {
                                        break;
                                    }
                                    if (j8 >= 0 && (i8 = zzanhVar2.zzd[i25]) > i23) {
                                        i23 = i8;
                                        i24 = i25;
                                    }
                                    i22++;
                                    iMin = i26;
                                }
                                if (i24 != -1) {
                                    j3 = zzanhVar2.zzf[i24];
                                }
                                if (j3 != j6) {
                                    j4 = j6;
                                    zzapVar = new zzap(j4, new zzajr(j3));
                                } else {
                                    j4 = j6;
                                    zzapVar = null;
                                }
                                zzamn.zzb(i17, zzahhVar, zztVarZza);
                                zzap zzapVar8 = zzvVar.zzl;
                                list2 = this.zzj;
                                if (list2.isEmpty()) {
                                    zzapVar2 = null;
                                } else {
                                    zzapVar2 = new zzap(list2);
                                }
                                zzapVar3 = zzapVar6;
                                zzapVar4 = zzapVar7;
                                zzamn.zza(i17, zzapVarZzd, zztVarZza, zzapVar8, zzapVar2, zzapVar3, zzapVar4, zzapVar);
                                zztVarZza.zzn(strZza);
                                zzvVarZzQ = zztVarZza.zzQ();
                                str2 = str;
                                if (!Objects.equals(str2, MimeTypes.AUDIO_MPEG) || zzagn.zza(str2)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                i7 = zzaneVar.zzl;
                                if (i7 != -1) {
                                    z2 = false;
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((zzanh) it.next()).zza.zza == i7) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                if (!z || z2) {
                                    zzamwVar = zzamwVar2;
                                    zzamwVar.zzd(zzvVarZzQ);
                                } else {
                                    zzaiaVar.zzD(zzvVarZzQ);
                                    zzamwVar = zzamwVar2;
                                }
                                i3 = -1;
                                if (i17 == 2 && size == -1) {
                                    size = arrayList9.size();
                                }
                                arrayList3 = arrayList9;
                                arrayList3.add(zzamwVar);
                            } else {
                                i6 = i14;
                                str = str3;
                                arrayList2 = arrayList;
                            }
                            j3 = j6;
                            if (j3 != j6) {
                                j4 = j6;
                                zzapVar = new zzap(j4, new zzajr(j3));
                            } else {
                                j4 = j6;
                                zzapVar = null;
                            }
                            zzamn.zzb(i17, zzahhVar, zztVarZza);
                            zzap zzapVar9 = zzvVar.zzl;
                            list2 = this.zzj;
                            if (list2.isEmpty()) {
                                zzapVar2 = null;
                            } else {
                                zzapVar2 = new zzap(list2);
                            }
                            zzapVar3 = zzapVar6;
                            zzapVar4 = zzapVar7;
                            zzamn.zza(i17, zzapVarZzd, zztVarZza, zzapVar9, zzapVar2, zzapVar3, zzapVar4, zzapVar);
                            zztVarZza.zzn(strZza);
                            zzvVarZzQ = zztVarZza.zzQ();
                            str2 = str;
                            if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                                z = true;
                            } else {
                                z = true;
                            }
                            i7 = zzaneVar.zzl;
                            if (i7 != -1) {
                                z2 = false;
                                break;
                            }
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((zzanh) it.next()).zza.zza == i7) {
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                            }
                            if (z) {
                                zzamwVar = zzamwVar2;
                                zzamwVar.zzd(zzvVarZzQ);
                            } else {
                                zzamwVar = zzamwVar2;
                                zzamwVar.zzd(zzvVarZzQ);
                            }
                            i3 = -1;
                            if (i17 == 2) {
                                size = arrayList9.size();
                            }
                            arrayList3 = arrayList9;
                            arrayList3.add(zzamwVar);
                        }
                        i14 = i6 + 1;
                        arrayList9 = arrayList3;
                        zzapVar6 = zzapVar3;
                        zzapVar7 = zzapVar4;
                        j6 = j4;
                        arrayDeque3 = arrayDeque2;
                        listZza = listZza;
                        i15 = i4;
                        list3 = list;
                        i12 = i5;
                        j5 = j2;
                        arrayList8 = arrayList2;
                    }
                    list = list3;
                    i4 = i15;
                    j2 = j5;
                    i5 = i12;
                    j4 = j6;
                    arrayList2 = arrayList8;
                    arrayList3 = arrayList9;
                    zzapVar3 = zzapVar6;
                    zzapVar4 = zzapVar7;
                    i3 = -1;
                    i6 = i14;
                    i14 = i6 + 1;
                    arrayList9 = arrayList3;
                    zzapVar6 = zzapVar3;
                    zzapVar7 = zzapVar4;
                    j6 = j4;
                    arrayDeque3 = arrayDeque2;
                    listZza = listZza;
                    i15 = i4;
                    list3 = list;
                    i12 = i5;
                    j5 = j2;
                    arrayList8 = arrayList2;
                }
                arrayDeque = arrayDeque3;
                zzamw[] zzamwVarArr = (zzamw[]) arrayList9.toArray(new zzamw[0]);
                this.zzF = zzamwVarArr;
                int length = zzamwVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i27 = 0; i27 < zzamwVarArr.length; i27++) {
                    jArr[i27] = new long[zzamwVarArr[i27].zzb.zzb];
                    jArr2[i27] = zzamwVarArr[i27].zzb.zzf[0];
                }
                int i28 = 0;
                long j9 = 0;
                while (i28 < zzamwVarArr.length) {
                    long j10 = Long.MAX_VALUE;
                    int i29 = i3;
                    for (int i30 = 0; i30 < zzamwVarArr.length; i30++) {
                        if (!zArr[i30]) {
                            long j11 = jArr2[i30];
                            if (j11 <= j10) {
                                i29 = i30;
                                j10 = j11;
                            }
                        }
                    }
                    int i31 = iArr[i29];
                    long[] jArr3 = jArr[i29];
                    jArr3[i31] = j9;
                    zzanh zzanhVar3 = zzamwVarArr[i29].zzb;
                    zzamw[] zzamwVarArr2 = zzamwVarArr;
                    boolean[] zArr2 = zArr;
                    j9 += (long) zzanhVar3.zzd[i31];
                    int i32 = i31 + 1;
                    iArr[i29] = i32;
                    if (i32 < jArr3.length) {
                        jArr2[i29] = zzanhVar3.zzf[i32];
                    } else {
                        zArr2[i29] = true;
                        i28++;
                    }
                    zzamwVarArr = zzamwVarArr2;
                    zArr = zArr2;
                    i3 = -1;
                }
                this.zzG = jArr;
                this.zzE.zzw();
                this.zzE.zzx(new zzamv(j5, this.zzF, size));
                arrayDeque.clear();
                if (this.zzy) {
                    if (true != this.zzk.isEmpty()) {
                        i2 = 4;
                    } else {
                        i2 = 2;
                    }
                    this.zzn = i2;
                }
            } else if (!arrayDeque3.isEmpty()) {
                ((zzgd) arrayDeque3.peek()).zzb(zzgdVar);
            }
        }
        int i33 = this.zzn;
        if (i33 == 4 || i33 == 2) {
            return;
        }
        zzj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzl(zzanh zzanhVar, long j) {
        int iZzb = zzanhVar.zzb(j);
        return iZzb == -1 ? zzanhVar.zzc(j) : iZzb;
    }

    private static int zzm(int i2) {
        return i2 != 1903435808 ? 0 : 1;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzahv zzahvVarZzb = zzanc.zzb(zzagpVar);
        this.zzm = zzahvVarZzb != null ? zzgzb.zzj(zzahvVarZzb) : zzgzb.zzi();
        return zzahvVarZzb == null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final /* synthetic */ List zzb() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if ((this.zzc & 16) == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzb);
        }
        this.zzE = zzagrVar;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:144:0x02df  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:220:0x0497 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        long j;
        long j2;
        byte b;
        long j3;
        char c;
        int i2;
        int i3;
        int iZzc;
        int i4;
        int iZzB;
        long j4;
        byte b2;
        boolean z;
        int i5;
        while (true) {
            int i6 = this.zzn;
            boolean z2 = true;
            byte b3 = 0;
            if (i6 == 0) {
                if (this.zzq == 0) {
                    zzey zzeyVar = this.zzg;
                    if (!zzagpVar.zzb(zzeyVar.zzi(), 0, 8, true)) {
                        return -1;
                    }
                    this.zzq = 8;
                    zzeyVar.zzh(0);
                    this.zzp = zzeyVar.zzz();
                    this.zzo = zzeyVar.zzB();
                }
                long j5 = this.zzp;
                if (j5 == 1) {
                    zzey zzeyVar2 = this.zzg;
                    zzagpVar.zzc(zzeyVar2.zzi(), 8, 8);
                    this.zzq += 8;
                    this.zzp = zzeyVar2.zzJ();
                } else if (j5 == 0) {
                    long jZzo = zzagpVar.zzo();
                    if (jZzo == -1) {
                        zzgd zzgdVar = (zzgd) this.zzh.peek();
                        jZzo = zzgdVar != null ? zzgdVar.zza : -1L;
                    }
                    if (jZzo != -1) {
                        this.zzp = (jZzo - zzagpVar.zzn()) + ((long) this.zzq);
                    }
                }
                long j6 = this.zzp;
                int i7 = this.zzq;
                long j7 = i7;
                if (j6 < j7) {
                    if (this.zzo != 1718773093 || i7 != 8) {
                        throw zzat.zzc("Atom size less than header length (unsupported).");
                    }
                    this.zzp = j7;
                    i7 = 8;
                }
                int i8 = this.zzo;
                if (i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1701082227 || i8 == 1835365473 || i8 == 1635284069 || i8 == 1953654118) {
                    long jZzn = zzagpVar.zzn();
                    long j8 = this.zzp;
                    long j9 = jZzn + j8;
                    long j10 = this.zzq;
                    if (j8 != j10 && this.zzo == 1835365473) {
                        zzey zzeyVar3 = this.zzf;
                        zzeyVar3.zza(8);
                        zzagpVar.zzi(zzeyVar3.zzi(), 0, 8);
                        zzamd.zze(zzeyVar3);
                        zzagpVar.zzf(zzeyVar3.zzg());
                        zzagpVar.zzl();
                    }
                    long j11 = j9 - j10;
                    this.zzh.push(new zzgd(this.zzo, j11));
                    if (this.zzp == this.zzq) {
                        zzk(j11);
                    } else {
                        zzj();
                    }
                } else {
                    if (i8 == 1835296868 || i8 == 1836476516 || i8 == 1751411826 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1937011571 || i8 == 1668576371 || i8 == 1701606260 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1953196132 || i8 == 1718909296 || i8 == 1969517665 || i8 == 1801812339 || i8 == 1768715124 || i8 == 1667785072) {
                        zzgvz.zzh(i7 == 8);
                        zzgvz.zzh(this.zzp <= 2147483647L);
                        zzey zzeyVar4 = new zzey((int) this.zzp);
                        System.arraycopy(this.zzg.zzi(), 0, zzeyVar4.zzi(), 0, 8);
                        this.zzr = zzeyVar4;
                    } else {
                        this.zzr = null;
                    }
                    this.zzn = 1;
                }
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            this.zzi.zzb(zzagpVar, zzahoVar, this.zzj);
                            if (zzahoVar.zza != 0) {
                                return 1;
                            }
                            zzj();
                            return 1;
                        }
                        List list = this.zzk;
                        zzanh zzanhVar = (zzanh) list.get(this.zzB);
                        int i9 = this.zzC;
                        int i10 = zzanhVar.zzb;
                        if (i9 < i10) {
                            long j12 = zzanhVar.zzc[i9];
                            if (zzagpVar.zzn() != j12) {
                                zzahoVar.zza = j12;
                                return 1;
                            }
                            int i11 = zzanhVar.zzd[this.zzC];
                            zzey zzeyVar5 = this.zzf;
                            zzeyVar5.zza(i11);
                            zzagpVar.zzc(zzeyVar5.zzi(), 0, i11);
                            String strZzK = zzeyVar5.zzK(Math.min(zzeyVar5.zzt(), zzeyVar5.zzd()), StandardCharsets.UTF_8);
                            long[] jArr = zzanhVar.zzf;
                            long jZzs = zzfq.zzs(jArr[this.zzC]);
                            int i12 = this.zzC + 1;
                            long jZzs2 = i12 < i10 ? zzfq.zzs(jArr[i12]) : zzfq.zzs(zzanhVar.zzi);
                            List list2 = this.zzl;
                            zzajm zzajmVar = new zzajm();
                            zzajmVar.zza(jZzs);
                            zzajmVar.zzb(jZzs2);
                            zzajmVar.zzd(new zzx(null, strZzK));
                            list2.add(zzajmVar.zze());
                            this.zzC++;
                            return 0;
                        }
                        zzamw[] zzamwVarArr = this.zzF;
                        int length = zzamwVarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            zzamw zzamwVar = zzamwVarArr[i13];
                            if (zzamwVar.zza.zzl == zzanhVar.zza.zza) {
                                zzv zzvVarZzc = zzamwVar.zzc();
                                zzvVarZzc.getClass();
                                zzap zzapVar = zzvVarZzc.zzl;
                                ArrayList arrayList = new ArrayList();
                                if (zzapVar != null) {
                                    arrayList.addAll(zzapVar.zze(zzao.class, zzams.zza));
                                }
                                arrayList.addAll(this.zzl);
                                zzt zztVarZza = zzvVarZzc.zza();
                                zztVarZza.zzl(new zzap(arrayList));
                                zzv zzvVarZzQ = zztVarZza.zzQ();
                                String str = zzvVarZzQ.zzp;
                                if (Objects.equals(str, MimeTypes.AUDIO_MPEG) || zzagn.zza(str)) {
                                    zzamwVar.zzd(zzvVarZzQ);
                                } else {
                                    zzamwVar.zzc.zzD(zzvVarZzQ);
                                    zzamwVar.zzd(null);
                                }
                            } else {
                                z2 = z2;
                            }
                            i13++;
                            z2 = z2;
                        }
                        this.zzB++;
                        this.zzC = 0;
                        this.zzl.clear();
                        if (this.zzB != list.size()) {
                            return 0;
                        }
                        this.zzn = 2;
                        return 0;
                    }
                    long jZzn2 = zzagpVar.zzn();
                    int i14 = this.zzs;
                    if (i14 == -1) {
                        j = 0;
                        int i15 = -1;
                        int i16 = -1;
                        int i17 = -1;
                        int i18 = 0;
                        byte b4 = 1;
                        byte b5 = 1;
                        long jMin = Long.MAX_VALUE;
                        long j13 = Long.MAX_VALUE;
                        long j14 = Long.MAX_VALUE;
                        long j15 = Long.MAX_VALUE;
                        long j16 = Long.MAX_VALUE;
                        j3 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                        while (true) {
                            zzamw[] zzamwVarArr2 = this.zzF;
                            if (i18 >= zzamwVarArr2.length) {
                                break;
                            }
                            zzamw zzamwVar2 = zzamwVarArr2[i18];
                            int i19 = zzamwVar2.zze;
                            zzanh zzanhVar2 = zzamwVar2.zzb;
                            byte b6 = b3;
                            if (i19 == zzanhVar2.zzb) {
                                j4 = jZzn2;
                            } else {
                                j4 = jZzn2;
                                long j17 = zzanhVar2.zzf[i19];
                                if (zzamwVar2.zza()) {
                                    jMin = Math.min(jMin, j17);
                                } else if (zzamwVar2.zzb() && j17 < j14) {
                                    i15 = i18;
                                    j14 = j17;
                                }
                                long j18 = zzanhVar2.zzc[i19];
                                long[][] jArr2 = this.zzG;
                                jArr2.getClass();
                                long j19 = jArr2[i18][i19];
                                long j20 = j18 - j4;
                                byte b7 = (j20 < 0 || j20 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) ? (byte) 1 : b6;
                                if (b7 == 0) {
                                    if (b5 == 0) {
                                        b2 = b6;
                                    } else {
                                        i17 = i18;
                                        b2 = b7;
                                        j16 = j20;
                                        j15 = j19;
                                    }
                                    if (j19 < j13) {
                                        i16 = i18;
                                        b4 = b7;
                                        j13 = j19;
                                    }
                                    b5 = b2;
                                } else {
                                    b2 = b5;
                                }
                                if (b7 == b2 && j20 < j16) {
                                    i17 = i18;
                                    b2 = b7;
                                    j16 = j20;
                                    j15 = j19;
                                }
                                if (j19 < j13) {
                                    i16 = i18;
                                    b4 = b7;
                                    j13 = j19;
                                }
                                b5 = b2;
                            }
                            i18++;
                            b3 = b6;
                            jZzn2 = j4;
                        }
                        j2 = jZzn2;
                        b = b3;
                        if (jMin == Long.MAX_VALUE || i15 == -1 || j14 > jMin) {
                            i14 = (j13 == Long.MAX_VALUE || b4 == 0 || j15 < j13 + 10485760) ? i17 : i16;
                        } else {
                            i14 = i15;
                        }
                        this.zzs = i14;
                        if (i14 == -1) {
                            return -1;
                        }
                    } else {
                        j = 0;
                        j2 = jZzn2;
                        b = 0;
                        j3 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                    }
                    zzamw zzamwVar3 = this.zzF[i14];
                    zzaia zzaiaVar = zzamwVar3.zzc;
                    int i20 = zzamwVar3.zze;
                    zzanh zzanhVar3 = zzamwVar3.zzb;
                    long j21 = zzanhVar3.zzc[i20] + this.zzD;
                    int[] iArr = zzanhVar3.zzd;
                    int i21 = iArr[i20];
                    zzaib zzaibVar = zzamwVar3.zzd;
                    long j22 = (j21 - j2) + ((long) this.zzt);
                    if (j22 < j || j22 >= j3) {
                        zzahoVar.zza = j21;
                        return 1;
                    }
                    zzane zzaneVar = zzamwVar3.zza;
                    if (zzaneVar.zzh == 1) {
                        j22 += 8;
                        i21 -= 8;
                    }
                    zzagpVar.zzf((int) j22);
                    zzv zzvVar = zzaneVar.zzg;
                    String str2 = zzvVar.zzp;
                    if (!Objects.equals(str2, "video/avc") ? !(!Objects.equals(str2, "video/hevc") ? !Objects.equals(str2, "video/apv") : (this.zzc & 128) == 0) : (this.zzc & 32) == 0) {
                        c = 1;
                    } else {
                        c = 1;
                        this.zzw = true;
                    }
                    int i22 = zzaneVar.zzk;
                    if (i22 == 0) {
                        zzv zzvVarZzc2 = zzamwVar3.zzc();
                        if ("audio/ac4".equals(str2)) {
                            if (this.zzu == 0) {
                                zzey zzeyVar6 = this.zzf;
                                zzafr.zzc(i21, zzeyVar6);
                                zzaiaVar.zzc(zzeyVar6, 7);
                                this.zzu += 7;
                            }
                            i21 += 7;
                        } else if (zzvVarZzc2 != null && Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                            zzey zzeyVar7 = this.zzf;
                            zzeyVar7.zza(4);
                            zzagpVar.zzi(zzeyVar7.zzi(), 0, 4);
                            zzagpVar.zzl();
                            zzahl zzahlVar = new zzahl();
                            if (zzahlVar.zza(zzeyVar7.zzB()) && !Objects.equals(zzvVarZzc2.zzp, zzahlVar.zzb)) {
                                zzt zztVarZza2 = zzvVarZzc2.zza();
                                String str3 = zzahlVar.zzb;
                                str3.getClass();
                                zztVarZza2.zzo(str3);
                                zzvVarZzc2 = zztVarZza2.zzQ();
                            }
                            zzaiaVar.zzD(zzvVarZzc2);
                            zzamwVar3.zzd(null);
                        } else if (zzvVarZzc2 != null && zzagn.zza(str2)) {
                            zzaiaVar.zzD(zzagn.zzi(zzagpVar, i21, zzvVarZzc2));
                            zzamwVar3.zzd(null);
                        } else if (zzaibVar != null) {
                            zzaibVar.zzb(zzagpVar);
                        }
                        while (true) {
                            int i23 = this.zzu;
                            if (i23 >= i21) {
                                break;
                            }
                            int iZza = zzaiaVar.zza(zzagpVar, i21 - i23, false);
                            this.zzt += iZza;
                            this.zzu += iZza;
                            this.zzv -= iZza;
                        }
                    } else {
                        zzey zzeyVar8 = this.zze;
                        byte[] bArrZzi = zzeyVar8.zzi();
                        bArrZzi[b] = b;
                        bArrZzi[c] = b;
                        bArrZzi[2] = b;
                        int i24 = 4 - i22;
                        i21 += i24;
                        while (true) {
                            if (this.zzu >= i21) {
                                break;
                            }
                            int i25 = this.zzv;
                            if (i25 == 0) {
                                if (this.zzw) {
                                    i2 = i22;
                                } else {
                                    i2 = i22;
                                    if (zzgv.zzc(zzvVar) + i22 <= iArr[i20] - this.zzt) {
                                        iZzc = zzgv.zzc(zzvVar);
                                        i3 = i2 + iZzc;
                                    }
                                    zzagpVar.zzc(bArrZzi, i24, i3);
                                    this.zzt += i3;
                                    i4 = b;
                                    zzeyVar8.zzh(i4);
                                    iZzB = zzeyVar8.zzB();
                                    if (iZzB >= 0) {
                                        throw zzat.zzb("Invalid NAL length", null);
                                    }
                                    this.zzv = iZzB - iZzc;
                                    zzey zzeyVar9 = this.zzd;
                                    zzeyVar9.zzh(i4);
                                    zzaiaVar.zzc(zzeyVar9, 4);
                                    this.zzu += 4;
                                    if (iZzc > 0) {
                                        zzaiaVar.zzc(zzeyVar8, iZzc);
                                        this.zzu += iZzc;
                                        if (zzgv.zzd(bArrZzi, 4, iZzc, zzvVar)) {
                                            this.zzw = true;
                                        }
                                    }
                                }
                                i3 = i2;
                                iZzc = b;
                                zzagpVar.zzc(bArrZzi, i24, i3);
                                this.zzt += i3;
                                i4 = b;
                                zzeyVar8.zzh(i4);
                                iZzB = zzeyVar8.zzB();
                                if (iZzB >= 0) {
                                    throw zzat.zzb("Invalid NAL length", null);
                                }
                                this.zzv = iZzB - iZzc;
                                zzey zzeyVar10 = this.zzd;
                                zzeyVar10.zzh(i4);
                                zzaiaVar.zzc(zzeyVar10, 4);
                                this.zzu += 4;
                                if (iZzc > 0) {
                                    zzaiaVar.zzc(zzeyVar8, iZzc);
                                    this.zzu += iZzc;
                                    if (zzgv.zzd(bArrZzi, 4, iZzc, zzvVar)) {
                                        this.zzw = true;
                                    }
                                }
                            } else {
                                i2 = i22;
                                int iZza2 = zzaiaVar.zza(zzagpVar, i25, b);
                                this.zzt += iZza2;
                                this.zzu += iZza2;
                                this.zzv -= iZza2;
                            }
                            i22 = i2;
                            b = 0;
                        }
                    }
                    long j23 = zzanhVar3.zzf[i20];
                    int i26 = zzanhVar3.zzg[i20];
                    if (!this.zzw) {
                        i26 |= 67108864;
                    }
                    int i27 = i26;
                    if (zzaibVar != null) {
                        zzaibVar.zzc(zzaiaVar, j23, i27, i21, 0, null);
                        if (i20 + 1 == zzanhVar3.zzb) {
                            zzaibVar.zzd(zzaiaVar, null);
                        }
                    } else {
                        zzaiaVar.zze(j23, i27, i21, 0, null);
                    }
                    zzamwVar3.zze++;
                    this.zzs = -1;
                    this.zzt = 0;
                    this.zzu = 0;
                    this.zzv = 0;
                    this.zzw = false;
                    return 0;
                }
                long j24 = this.zzp - ((long) this.zzq);
                long jZzn3 = zzagpVar.zzn() + j24;
                zzey zzeyVar11 = this.zzr;
                if (zzeyVar11 != null) {
                    zzagpVar.zzc(zzeyVar11.zzi(), this.zzq, (int) j24);
                    if (this.zzo == 1718909296) {
                        this.zzx = true;
                        zzeyVar11.zzh(8);
                        if (zzm(zzeyVar11.zzB()) == 0) {
                            zzeyVar11.zzk(4);
                            while (true) {
                                if (zzeyVar11.zzd() <= 0) {
                                    i5 = 0;
                                    break;
                                }
                                if (zzm(zzeyVar11.zzB()) != 0) {
                                    i5 = 1;
                                    break;
                                }
                            }
                        } else {
                            i5 = 1;
                            break;
                        }
                        this.zzH = i5;
                    } else {
                        ArrayDeque arrayDeque = this.zzh;
                        if (!arrayDeque.isEmpty()) {
                            ((zzgd) arrayDeque.peek()).zza(new zzge(this.zzo, zzeyVar11));
                        }
                    }
                } else {
                    if (!this.zzx && this.zzo == 1835295092) {
                        this.zzH = 1;
                    }
                    if (j24 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        zzagpVar.zzf((int) j24);
                    } else {
                        zzahoVar.zza = zzagpVar.zzn() + j24;
                        z = true;
                    }
                    zzk(jZzn3);
                    if (this.zzy) {
                        this.zzA = true;
                        zzahoVar.zza = this.zzz;
                        this.zzy = false;
                    } else if (!z) {
                        continue;
                    }
                    if (this.zzn != 2) {
                        return 1;
                    }
                }
                z = false;
                zzk(jZzn3);
                if (this.zzy) {
                    this.zzA = true;
                    zzahoVar.zza = this.zzz;
                    this.zzy = false;
                } else if (!z) {
                    continue;
                }
                if (this.zzn != 2) {
                    return 1;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzh.clear();
        this.zzq = 0;
        this.zzs = -1;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
        this.zzw = false;
        this.zzB = 0;
        this.zzC = 0;
        this.zzk.clear();
        this.zzl.clear();
        if (j == 0) {
            if (this.zzn != 3) {
                zzj();
                return;
            } else {
                this.zzi.zza();
                this.zzj.clear();
                return;
            }
        }
        for (zzamw zzamwVar : this.zzF) {
            zzanh zzanhVar = zzamwVar.zzb;
            int iZzb = zzanhVar.zzb(j2);
            if (iZzb == -1) {
                iZzb = zzanhVar.zzc(j2);
            }
            zzamwVar.zze = iZzb;
            zzaib zzaibVar = zzamwVar.zzd;
            if (zzaibVar != null) {
                zzaibVar.zza();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    @Deprecated
    public zzamx() {
        this(zzaof.zza, 16);
    }
}
