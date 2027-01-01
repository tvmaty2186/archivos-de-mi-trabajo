package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzevw implements zzfdv {
    private final zzher zza;
    private final zzfmj zzb;

    public zzevw(zzher zzherVar, zzfmj zzfmjVar, zzfmz zzfmzVar) {
        this.zza = zzherVar;
        this.zzb = zzfmjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 5;
    }

    public final /* synthetic */ zzevx zzc() {
        List listAsList;
        String strZza = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzil)).booleanValue()) {
            String strZzc = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(this.zzb.zzd);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzin)).booleanValue()) {
                listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzio)).split(","));
            } else {
                listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzim)).split(","));
            }
            if (listAsList.contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(strZzc))) {
                strZza = zzfmz.zza();
            }
        }
        return new zzevx(strZza);
    }
}
