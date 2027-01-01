package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzevs implements zzfdv {
    private final Clock zza;
    private final zzfmj zzb;
    private final long zzc;

    public zzevs(Clock clock, zzfmj zzfmjVar, long j) {
        this.zza = clock;
        this.zzb = zzfmjVar;
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zza(new zzevt(this.zzb, this.zza.currentTimeMillis(), this.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 4;
    }
}
