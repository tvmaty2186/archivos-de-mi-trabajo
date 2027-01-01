package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzre {
    private ArrayList zza = new ArrayList();
    private zzrb zzb = zzrb.zza;
    private Integer zzc = null;

    public final zzre zza(zzkj zzkjVar, int i2, zzks zzksVar) {
        ArrayList arrayList = this.zza;
        if (arrayList != null) {
            arrayList.add(new zzrg(zzkjVar, i2, zzksVar, null));
            return this;
        }
        j2b.h("addEntry cannot be called after build()");
        return null;
    }

    public final zzre zzb(zzrb zzrbVar) {
        if (this.zza != null) {
            this.zzb = zzrbVar;
            return this;
        }
        j2b.h("setAnnotations cannot be called after build()");
        return null;
    }

    public final zzre zzc(int i2) {
        if (this.zza != null) {
            this.zzc = Integer.valueOf(i2);
            return this;
        }
        j2b.h("setPrimaryKeyId cannot be called after build()");
        return null;
    }

    public final zzri zzd() throws GeneralSecurityException {
        if (this.zza == null) {
            j2b.h("cannot call build() twice");
            return null;
        }
        Integer num = this.zzc;
        if (num != null) {
            int iIntValue = num.intValue();
            ArrayList arrayList = this.zza;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                if (((zzrg) arrayList.get(i2)).zza() != iIntValue) {
                    i2 = i3;
                }
            }
            j2b.m("primary key ID is not present in entries");
            return null;
        }
        zzri zzriVar = new zzri(this.zzb, Collections.unmodifiableList(this.zza), this.zzc, null);
        this.zza = null;
        return zzriVar;
    }
}
