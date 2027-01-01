package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgd extends zzgf {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzgd(int i2, long j) {
        super(i2, null);
        this.zza = j;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzgf
    public final String toString() {
        List list = this.zzb;
        String strZze = zzgf.zze(this.zzd);
        String string = Arrays.toString(list.toArray());
        String string2 = Arrays.toString(this.zzc.toArray());
        int length = strZze.length();
        StringBuilder sb = new StringBuilder(length + 9 + String.valueOf(string).length() + 13 + String.valueOf(string2).length());
        dv9.x(sb, strZze, " leaves: ", string, " containers: ");
        sb.append(string2);
        return sb.toString();
    }

    public final void zza(zzge zzgeVar) {
        this.zzb.add(zzgeVar);
    }

    public final void zzb(zzgd zzgdVar) {
        this.zzc.add(zzgdVar);
    }

    @Nullable
    public final zzge zzc(int i2) {
        List list = this.zzb;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzge zzgeVar = (zzge) list.get(i3);
            if (zzgeVar.zzd == i2) {
                return zzgeVar;
            }
        }
        return null;
    }

    @Nullable
    public final zzgd zzd(int i2) {
        List list = this.zzc;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzgd zzgdVar = (zzgd) list.get(i3);
            if (zzgdVar.zzd == i2) {
                return zzgdVar;
            }
        }
        return null;
    }
}
