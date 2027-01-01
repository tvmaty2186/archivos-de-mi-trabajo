package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.js1;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahp {
    public final zzahs zza;
    public final zzahs zzb;

    public zzahp(zzahs zzahsVar, zzahs zzahsVar2) {
        this.zza = zzahsVar;
        this.zzb = zzahsVar2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahp.class == obj.getClass()) {
            zzahp zzahpVar = (zzahp) obj;
            if (this.zza.equals(zzahpVar.zza) && this.zzb.equals(zzahpVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        zzahs zzahsVar = this.zza;
        zzahs zzahsVar2 = this.zzb;
        String string = zzahsVar.toString();
        String strConcat = zzahsVar.equals(zzahsVar2) ? "" : ", ".concat(zzahsVar2.toString());
        return v10.j(new StringBuilder(js1.d(string.length() + 1, 1, strConcat)), "[", string, strConcat, "]");
    }
}
