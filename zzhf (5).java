package com.google.android.gms.internal.measurement;

import android.content.Context;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.k2a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhf extends zzie {
    private final Context zza;
    private final k2a zzb;

    public zzhf(Context context, k2a k2aVar) {
        if (context == null) {
            j2b.o("Null context");
            throw null;
        }
        this.zza = context;
        this.zzb = k2aVar;
    }

    public final boolean equals(Object obj) {
        k2a k2aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzie) {
            zzie zzieVar = (zzie) obj;
            if (this.zza.equals(zzieVar.zza()) && ((k2aVar = this.zzb) != null ? k2aVar.equals(zzieVar.zzb()) : zzieVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        k2a k2aVar = this.zzb;
        return (k2aVar == null ? 0 : k2aVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return jl5.i("FlagsContext{context=", String.valueOf(this.zza), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    public final k2a zzb() {
        return this.zzb;
    }
}
