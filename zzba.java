package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.JsonReader;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.internal.ads.zzcch;
import com.google.android.gms.internal.ads.zzegq;
import com.google.android.gms.internal.ads.zzeid;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzheh;
import defpackage.zu5;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzba implements zzhdo {
    private final Executor zza;
    private final zzegq zzb;

    public zzba(Executor executor, zzegq zzegqVar) {
        this.zza = executor;
        this.zzb = zzegqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* bridge */ /* synthetic */ zu5 zza(Object obj) throws Exception {
        final zzcch zzcchVar = (zzcch) obj;
        return zzheh.zzj(this.zzb.zza(zzcchVar), new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj2) {
                zzeid zzeidVar = (zzeid) obj2;
                zzbc zzbcVar = new zzbc(new JsonReader(new InputStreamReader(zzeidVar.zza())), zzeidVar.zzb());
                try {
                    zzbcVar.zzb = com.google.android.gms.ads.internal.client.zzay.zza().zzo(zzcchVar.zza).toString();
                } catch (JSONException unused) {
                    zzbcVar.zzb = JsonUtils.EMPTY_JSON;
                }
                return zzheh.zza(zzbcVar);
            }
        }, this.zza);
    }
}
