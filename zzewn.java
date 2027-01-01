package com.google.android.gms.internal.ads;

import android.os.Bundle;
import defpackage.zu5;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewn implements zzfdv {
    private final zzher zza;
    private final zzdyn zzb;
    private final zzedh zzc;
    private final zzewp zzd;

    public zzewn(zzher zzherVar, zzdyn zzdynVar, zzedh zzedhVar, zzewp zzewpVar) {
        this.zza = zzherVar;
        this.zzb = zzdynVar;
        this.zzc = zzedhVar;
        this.zzd = zzewpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzbji zzbjiVar = zzbjr.zzny;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            zzewp zzewpVar = this.zzd;
            if (zzewpVar.zzd() != null) {
                zzewo zzewoVarZzd = zzewpVar.zzd();
                zzewoVarZzd.getClass();
                return zzheh.zza(zzewoVarZzd);
            }
        }
        if (zzgwq.zzc((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzck)) || (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && (this.zzd.zzb() || !this.zzc.zze()))) {
            return zzheh.zza(new zzewo(new Bundle()));
        }
        this.zzd.zza(true);
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzewm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 1;
    }

    public final /* synthetic */ zzewo zzc() {
        List<String> listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzck)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : listAsList) {
            try {
                zzfnh zzfnhVarZza = this.zzb.zza(str, new JSONObject());
                zzfnhVarZza.zzn();
                boolean zZze = this.zzc.zze();
                Bundle bundle2 = new Bundle();
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzny)).booleanValue() || zZze) {
                    try {
                        zzbyu zzbyuVarZzC = zzfnhVarZza.zzC();
                        if (zzbyuVarZzC != null) {
                            bundle2.putString("sdk_version", zzbyuVarZzC.toString());
                        }
                    } catch (zzfmq unused) {
                    }
                }
                try {
                    zzbyu zzbyuVarZzB = zzfnhVarZza.zzB();
                    if (zzbyuVarZzB != null) {
                        bundle2.putString("adapter_version", zzbyuVarZzB.toString());
                    }
                } catch (zzfmq unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (zzfmq unused3) {
            }
        }
        zzewo zzewoVar = new zzewo(bundle);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzny)).booleanValue()) {
            this.zzd.zzc(zzewoVar);
        }
        return zzewoVar;
    }
}
