package com.google.android.gms.internal.ads;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzwl implements zzwo {
    static final /* synthetic */ zzwl zza = new zzwl();

    private /* synthetic */ zzwl() {
    }

    @Override // com.google.android.gms.internal.ads.zzwo
    public final /* synthetic */ int zza(Object obj) {
        int i2 = zzwp.zza;
        String str = ((zzvy) obj).zza;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
