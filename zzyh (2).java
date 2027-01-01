package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.j2b;
import defpackage.v10;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyh implements zzxr, zzxq {
    private final zzxr[] zza;
    private final boolean[] zzb;

    @Nullable
    private zzxq zzf;

    @Nullable
    private zzzx zzg;
    private final ArrayList zzd = new ArrayList();
    private final HashMap zze = new HashMap();
    private zzzo zzi = new zzxc(zzgzb.zzi(), zzgzb.zzi());
    private final IdentityHashMap zzc = new IdentityHashMap();
    private zzxr[] zzh = new zzxr[0];

    public zzyh(zzxd zzxdVar, long[] jArr, zzxr... zzxrVarArr) {
        this.zza = zzxrVarArr;
        this.zzb = new boolean[zzxrVarArr.length];
        for (int i2 = 0; i2 < zzxrVarArr.length; i2++) {
            long j = jArr[i2];
            if (j != 0) {
                this.zzb[i2] = true;
                this.zza[i2] = new zzzu(zzxrVarArr[i2], j);
            }
        }
    }

    public final zzxr zza(int i2) {
        boolean z = this.zzb[i2];
        zzxr[] zzxrVarArr = this.zza;
        return z ? ((zzzu) zzxrVarArr[i2]).zza() : zzxrVarArr[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        return this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        return this.zzi.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        ArrayList arrayList = this.zzd;
        if (arrayList.isEmpty()) {
            return this.zzi.zzd(zzmiVar);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzxr) arrayList.get(i2)).zzd(zzmiVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zzi.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        this.zzi.zzf(j);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzf = zzxqVar;
        ArrayList arrayList = this.zzd;
        zzxr[] zzxrVarArr = this.zza;
        Collections.addAll(arrayList, zzxrVarArr);
        for (zzxr zzxrVar : zzxrVarArr) {
            zzxrVar.zzl(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        int i2 = 0;
        while (true) {
            zzxr[] zzxrVarArr = this.zza;
            if (i2 >= zzxrVarArr.length) {
                return;
            }
            zzxrVarArr[i2].zzm();
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        zzzx zzzxVar = this.zzg;
        zzzxVar.getClass();
        return zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        int length;
        int length2 = zzabkVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = zzabkVarArr.length;
            if (i3 >= length) {
                break;
            }
            zzzm zzzmVar = zzzmVarArr[i3];
            Integer num = zzzmVar == null ? null : (Integer) this.zzc.get(zzzmVar);
            iArr[i3] = num == null ? -1 : num.intValue();
            zzabk zzabkVar = zzabkVarArr[i3];
            if (zzabkVar != null) {
                String str = zzabkVar.zza().zzb;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        IdentityHashMap identityHashMap = this.zzc;
        identityHashMap.clear();
        zzxr[] zzxrVarArr = this.zza;
        zzzm[] zzzmVarArr2 = new zzzm[length];
        zzzm[] zzzmVarArr3 = new zzzm[length];
        zzabk[] zzabkVarArr2 = new zzabk[length];
        ArrayList arrayList = new ArrayList(zzxrVarArr.length);
        long j2 = j;
        int i4 = 0;
        while (i4 < zzxrVarArr.length) {
            int i5 = i2;
            while (i5 < zzabkVarArr.length) {
                zzzmVarArr3[i5] = iArr[i5] == i4 ? zzzmVarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    zzabk zzabkVar2 = zzabkVarArr[i5];
                    zzabkVar2.getClass();
                    zzbg zzbgVar = (zzbg) this.zze.get(zzabkVar2.zza());
                    zzbgVar.getClass();
                    zzabkVarArr2[i5] = new zzyg(zzabkVar2, zzbgVar);
                } else {
                    zzabkVarArr2[i5] = null;
                }
                i5++;
                iArr2 = iArr2;
            }
            int[] iArr3 = iArr2;
            ArrayList arrayList2 = arrayList;
            int i6 = i4;
            long jZzo = zzxrVarArr[i4].zzo(zzabkVarArr2, zArr, zzzmVarArr3, zArr2, j2);
            if (i6 == 0) {
                j2 = jZzo;
            } else if (jZzo != j2) {
                j2b.h("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i7 = 0; i7 < zzabkVarArr.length; i7++) {
                if (iArr3[i7] == i6) {
                    zzzm zzzmVar2 = zzzmVarArr3[i7];
                    zzzmVar2.getClass();
                    zzzmVarArr2[i7] = zzzmVar2;
                    identityHashMap.put(zzzmVar2, Integer.valueOf(i6));
                    z = true;
                } else if (iArr[i7] == i6) {
                    zzgvz.zzh(zzzmVarArr3[i7] == null);
                }
            }
            if (z) {
                arrayList2.add(zzxrVarArr[i6]);
            }
            i4 = i6 + 1;
            arrayList = arrayList2;
            iArr2 = iArr3;
            i2 = 0;
        }
        int i8 = i2;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(zzzmVarArr2, i8, zzzmVarArr, i8, length);
        this.zzh = (zzxr[]) arrayList3.toArray(new zzxr[i8]);
        this.zzi = new zzxc(arrayList3, zzhab.zzc(arrayList3, zzyf.zza));
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        for (zzxr zzxrVar : this.zzh) {
            zzxrVar.zzp(j, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        ArrayList arrayList = this.zzd;
        arrayList.remove(zzxrVar);
        if (arrayList.isEmpty()) {
            zzxr[] zzxrVarArr = this.zza;
            int i2 = 0;
            for (zzxr zzxrVar2 : zzxrVarArr) {
                i2 += zzxrVar2.zzn().zzb;
            }
            zzbg[] zzbgVarArr = new zzbg[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < zzxrVarArr.length; i4++) {
                zzzx zzzxVarZzn = zzxrVarArr[i4].zzn();
                int i5 = zzzxVarZzn.zzb;
                int i6 = 0;
                while (i6 < i5) {
                    zzbg zzbgVarZza = zzzxVarZzn.zza(i6);
                    int i7 = zzbgVarZza.zza;
                    zzv[] zzvVarArr = new zzv[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        zzv zzvVarZza = zzbgVarZza.zza(i8);
                        zzt zztVarZza = zzvVarZza.zza();
                        String str = zzvVarZza.zza;
                        if (str == null) {
                            str = "";
                        }
                        zzxr[] zzxrVarArr2 = zzxrVarArr;
                        int i9 = i3;
                        StringBuilder sb = new StringBuilder(str.length() + v10.a(i4, 1));
                        sb.append(i4);
                        sb.append(":");
                        sb.append(str);
                        zztVarZza.zza(sb.toString());
                        String str2 = zzvVarZza.zzn;
                        if (str2 != null) {
                            StringBuilder sb2 = new StringBuilder(v10.a(i4, 1) + str2.length());
                            sb2.append(i4);
                            sb2.append(":");
                            sb2.append(str2);
                            zztVarZza.zzm(sb2.toString());
                        }
                        zzvVarArr[i8] = zztVarZza.zzQ();
                        i8++;
                        zzxrVarArr = zzxrVarArr2;
                        i3 = i9;
                    }
                    zzxr[] zzxrVarArr3 = zzxrVarArr;
                    int i10 = i3;
                    String str3 = zzbgVarZza.zzb;
                    StringBuilder sb3 = new StringBuilder(v10.a(i4, 1) + String.valueOf(str3).length());
                    sb3.append(i4);
                    sb3.append(":");
                    sb3.append(str3);
                    zzbg zzbgVar = new zzbg(sb3.toString(), zzvVarArr);
                    this.zze.put(zzbgVar, zzbgVarZza);
                    i3 = i10 + 1;
                    zzbgVarArr[i10] = zzbgVar;
                    i6++;
                    zzxrVarArr = zzxrVarArr3;
                }
            }
            this.zzg = new zzzx(zzbgVarArr);
            zzxq zzxqVar = this.zzf;
            zzxqVar.getClass();
            zzxqVar.zzq(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        int i2 = 0;
        while (true) {
            zzxr[] zzxrVarArr = this.zza;
            if (i2 >= zzxrVarArr.length) {
                return;
            }
            zzxrVarArr[i2].zzr();
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        long j = -9223372036854775807L;
        for (zzxr zzxrVar : this.zzh) {
            long jZzs = zzxrVar.zzs();
            if (jZzs == C.TIME_UNSET) {
                if (j != C.TIME_UNSET && zzxrVar.zzu(j) != j) {
                    j2b.h("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j == C.TIME_UNSET) {
                for (zzxr zzxrVar2 : this.zzh) {
                    if (zzxrVar2 == zzxrVar) {
                        break;
                    }
                    if (zzxrVar2.zzu(jZzs) != jZzs) {
                        j2b.h("Unexpected child seekToUs result.");
                        return 0L;
                    }
                }
                j = jZzs;
            } else if (jZzs != j) {
                j2b.h("Conflicting discontinuities.");
                return 0L;
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        zzxq zzxqVar = this.zzf;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        long jZzu = this.zzh[0].zzu(j);
        int i2 = 1;
        while (true) {
            zzxr[] zzxrVarArr = this.zzh;
            if (i2 >= zzxrVarArr.length) {
                return jZzu;
            }
            if (zzxrVarArr[i2].zzu(jZzu) != jZzu) {
                j2b.h("Unexpected child seekToUs result.");
                return 0L;
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        zzxr[] zzxrVarArr = this.zzh;
        return (zzxrVarArr.length > 0 ? zzxrVarArr[0] : this.zza[0]).zzv(j, zznqVar);
    }
}
