package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzyk extends zzxa {
    private static final zzak zza;
    private final zzxv[] zzb;
    private final List zzc;
    private final zzbf[] zzd;
    private final ArrayList zze;
    private int zzf = -1;
    private long[][] zzg;

    @Nullable
    private zzyi zzh;
    private final zzxd zzi;

    static {
        zzz zzzVar = new zzz();
        zzzVar.zza("MergingMediaSource");
        zza = zzzVar.zzc();
    }

    public zzyk(boolean z, boolean z2, zzxd zzxdVar, zzxv... zzxvVarArr) {
        this.zzb = zzxvVarArr;
        this.zzi = zzxdVar;
        this.zze = new ArrayList(Arrays.asList(zzxvVarArr));
        this.zzc = new ArrayList(zzxvVarArr.length);
        int i2 = 0;
        while (true) {
            int length = zzxvVarArr.length;
            if (i2 >= length) {
                this.zzd = new zzbf[length];
                this.zzg = new long[0][];
                new HashMap();
                zzhaq.zzb(8).zzb(2).zza();
                return;
            }
            this.zzc.add(new ArrayList());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzB(zzak zzakVar) {
        this.zzb[0].zzB(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzE(zzxr zzxrVar) {
        zzyh zzyhVar = (zzyh) zzxrVar;
        int i2 = 0;
        while (true) {
            zzxv[] zzxvVarArr = this.zzb;
            if (i2 >= zzxvVarArr.length) {
                return;
            }
            List list = (List) this.zzc.get(i2);
            zzxr zzxrVarZza = zzyhVar.zza(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((zzyj) list.get(i3)).zzb().equals(zzxrVarZza)) {
                    list.remove(i3);
                    break;
                }
            }
            zzxvVarArr[i2].zzE(zzyhVar.zza(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzxr zzH(zzxt zzxtVar, zzabv zzabvVar, long j) {
        zzbf[] zzbfVarArr = this.zzd;
        zzxv[] zzxvVarArr = this.zzb;
        int length = zzxvVarArr.length;
        zzxr[] zzxrVarArr = new zzxr[length];
        int iZze = zzbfVarArr[0].zze(zzxtVar.zza);
        for (int i2 = 0; i2 < length; i2++) {
            zzxt zzxtVarZza = zzxtVar.zza(zzbfVarArr[i2].zzf(iZze));
            zzxrVarArr[i2] = zzxvVarArr[i2].zzH(zzxtVarZza, zzabvVar, j - this.zzg[iZze][i2]);
            ((List) this.zzc.get(i2)).add(new zzyj(zzxtVarZza, zzxrVarArr[i2], null));
        }
        return new zzyh(this.zzi, this.zzg[iZze], zzxrVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzak zzK() {
        zzxv[] zzxvVarArr = this.zzb;
        return zzxvVarArr.length > 0 ? zzxvVarArr[0].zzK() : zza;
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzwt
    public final void zza(@Nullable zziu zziuVar) {
        super.zza(zziuVar);
        int i2 = 0;
        while (true) {
            zzxv[] zzxvVarArr = this.zzb;
            if (i2 >= zzxvVarArr.length) {
                return;
            }
            zzw(Integer.valueOf(i2), zzxvVarArr[i2]);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzwt
    public final void zzd() {
        super.zzd();
        Arrays.fill(this.zzd, (Object) null);
        this.zzf = -1;
        this.zzh = null;
        ArrayList arrayList = this.zze;
        arrayList.clear();
        Collections.addAll(arrayList, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzxv
    public final void zzu() throws IOException {
        zzyi zzyiVar = this.zzh;
        if (zzyiVar != null) {
            throw zzyiVar;
        }
        super.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ void zzv(Object obj, zzxv zzxvVar, zzbf zzbfVar) {
        int iZzc;
        Integer num = (Integer) obj;
        if (this.zzh != null) {
            return;
        }
        if (this.zzf == -1) {
            iZzc = zzbfVar.zzc();
            this.zzf = iZzc;
        } else {
            int iZzc2 = zzbfVar.zzc();
            int i2 = this.zzf;
            if (iZzc2 != i2) {
                this.zzh = new zzyi(0);
                return;
            }
            iZzc = i2;
        }
        if (this.zzg.length == 0) {
            this.zzg = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iZzc, this.zzd.length);
        }
        ArrayList arrayList = this.zze;
        arrayList.remove(zzxvVar);
        zzbf[] zzbfVarArr = this.zzd;
        zzbfVarArr[num.intValue()] = zzbfVar;
        if (arrayList.isEmpty()) {
            zze(zzbfVarArr[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    @Nullable
    public final /* bridge */ /* synthetic */ zzxt zzy(Object obj, zzxt zzxtVar) {
        int iIntValue = ((Integer) obj).intValue();
        List list = this.zzc;
        List list2 = (List) list.get(iIntValue);
        for (int i2 = 0; i2 < list2.size(); i2++) {
            if (((zzyj) list2.get(i2)).zza().equals(zzxtVar)) {
                return ((zzyj) ((List) list.get(0)).get(i2)).zza();
            }
        }
        return null;
    }
}
