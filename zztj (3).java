package com.google.android.gms.internal.ads;

import android.os.Build;
import com.tapjoy.TJAdUnitConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zztj implements zzgwr {
    static final /* synthetic */ zztj zza = new zztj();

    private /* synthetic */ zztj() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
    public final /* synthetic */ Object zza() {
        int i2 = zztn.zza;
        boolean z = false;
        if (Build.VERSION.SDK_INT > 37 && Objects.equals(zzfq.zzW("persist.audio.compressed_offload_implicit_aac"), TJAdUnitConstants.String.FALSE)) {
            z = true;
        }
        return new Boolean(z);
    }
}
