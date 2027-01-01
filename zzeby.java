package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeby extends zzecc {
    private final long zza;
    private final int zzb;

    public /* synthetic */ zzeby(long j, int i2, byte[] bArr) {
        this.zza = j;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzecc) {
            zzecc zzeccVar = (zzecc) obj;
            if (this.zza == zzeccVar.zza() && this.zzb == zzeccVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zza;
        return this.zzb ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 34 + String.valueOf(i2).length() + 1);
        ij6.y(sb, j, "OnDeviceStorageKey{id=", ", eventType=");
        return js1.k(sb, "}", i2);
    }

    @Override // com.google.android.gms.internal.ads.zzecc
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzecc
    public final int zzb() {
        return this.zzb;
    }
}
