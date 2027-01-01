package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaft {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final float zzk;

    @Nullable
    public final String zzl;

    private zzaft(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, @Nullable String str) {
        this.zza = list;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = i7;
        this.zzh = i8;
        this.zzi = i9;
        this.zzj = i10;
        this.zzk = f;
        this.zzl = str;
    }

    public static zzaft zza(zzey zzeyVar) throws zzat {
        String strZzb;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        try {
            zzeyVar.zzk(4);
            int iZzs = (zzeyVar.zzs() & 3) + 1;
            if (iZzs == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzs2 = zzeyVar.zzs() & 31;
            for (int i10 = 0; i10 < iZzs2; i10++) {
                arrayList.add(zzb(zzeyVar));
            }
            int iZzs3 = zzeyVar.zzs();
            for (int i11 = 0; i11 < iZzs3; i11++) {
                arrayList.add(zzb(zzeyVar));
            }
            if (iZzs2 > 0) {
                zzgu zzguVarZze = zzgv.zze((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                int i12 = zzguVarZze.zze;
                int i13 = zzguVarZze.zzf;
                int i14 = zzguVarZze.zzh + 8;
                int i15 = zzguVarZze.zzi + 8;
                int i16 = zzguVarZze.zzj;
                int i17 = zzguVarZze.zzk;
                int i18 = zzguVarZze.zzl;
                int i19 = zzguVarZze.zzm;
                float f2 = zzguVarZze.zzg;
                strZzb = zzdr.zzb(zzguVarZze.zza, zzguVarZze.zzb, zzguVarZze.zzc);
                i6 = i18;
                i7 = i19;
                f = f2;
                i5 = i15;
                i8 = i16;
                i9 = i17;
                i2 = i12;
                i3 = i13;
                i4 = i14;
            } else {
                strZzb = null;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = 16;
                f = 1.0f;
                i8 = -1;
                i9 = -1;
            }
            return new zzaft(arrayList, iZzs, i2, i3, i4, i5, i8, i9, i6, i7, f, strZzb);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzat.zzb("Error parsing AVC config", e);
        }
    }

    private static byte[] zzb(zzey zzeyVar) {
        int iZzt = zzeyVar.zzt();
        int iZzg = zzeyVar.zzg();
        zzeyVar.zzk(iZzt);
        return zzdr.zzh(zzeyVar.zzi(), iZzg, iZzt);
    }
}
