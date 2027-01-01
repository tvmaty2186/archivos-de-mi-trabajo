package com.google.android.gms.internal.pal;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzkz extends zzks {
    private final String zza;
    private final int zzb;

    public /* synthetic */ zzkz(String str, int i2, zzky zzkyVar) {
        this.zza = str;
        this.zzb = i2;
    }

    public final String toString() {
        String str;
        String str2 = this.zza;
        int i2 = this.zzb - 2;
        if (i2 == 1) {
            str = "TINK";
        } else if (i2 == 2) {
            str = "LEGACY";
        } else if (i2 != 3) {
            str = i2 != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        return jl5.i("(typeUrl=", str2, ", outputPrefixType=", str, ")");
    }
}
