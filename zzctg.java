package com.google.android.gms.internal.ads;

import defpackage.l84;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzctg implements zzhdo {
    static final /* synthetic */ zzctg zza = new zzctg();

    private /* synthetic */ zzctg() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ zu5 zza(Object obj) {
        Throwable th = (Throwable) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmi)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzj(th, "GetTopicsApiWithRecordObservationActionHandlerUnsampled");
        } else {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "GetTopicsApiWithRecordObservationActionHandler");
        }
        return zzheh.zza(new l84(zzgzb.zzi()));
    }
}
