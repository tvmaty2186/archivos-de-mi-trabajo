package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzqq extends zzqn {
    public zzqq() {
        super(4);
    }

    public final zzqq zzb(Object obj) {
        int length = this.zza.length;
        int iZza = zzqo.zza(length, this.zzb + 1);
        if (iZza > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZza);
            this.zzc = false;
        }
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        this.zzb = i2 + 1;
        objArr[i2] = obj;
        return this;
    }

    public final zzqu zzc() {
        this.zzc = true;
        return zzqu.zzm(this.zza, this.zzb);
    }
}
