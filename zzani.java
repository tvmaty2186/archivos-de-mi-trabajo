package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.js1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzani implements zzahv {
    public final int zza;
    public final zzhcn zzb;

    public zzani(int i2, @Nullable int[] iArr) {
        this.zza = i2;
        this.zzb = iArr != null ? zzhcn.zzf(iArr) : zzhcn.zza();
    }

    public final String toString() {
        zzhcn zzhcnVar = this.zzb;
        ArrayList arrayList = new ArrayList(zzhcnVar.zzg());
        for (int i2 = 0; i2 < zzhcnVar.zzg(); i2++) {
            arrayList.add(zzfq.zzA(zzhcnVar.zzh(i2)));
        }
        String strZzA = zzfq.zzA(this.zza);
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder(js1.d(strZzA.length() + 37, 1, string));
        sb.append("UnsupportedBrands{major=");
        sb.append(strZzA);
        sb.append(", compatible=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
