package com.google.android.gms.common;

import android.content.Context;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzw {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;

    public /* synthetic */ zzw(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, byte[] bArr) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z4;
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final zzp zzb(Context context) {
        return new zzp(this.zza, this.zzb, false, new vb7(context), false, true, false);
    }
}
