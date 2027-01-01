package com.google.android.gms.internal.ads;

import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzikk implements zzihi {
    static final zzihi zza = new zzikk();

    private zzikk() {
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    public final boolean zza(int i2) {
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 1999) {
            return true;
        }
        switch (i2) {
            case 1000:
            case 1001:
            case 1002:
            case 1003:
            case 1004:
            case 1005:
            case 1006:
            case 1007:
            case 1008:
            case 1009:
            case TTAdConstant.IMAGE_MODE_1010 /* 1010 */:
                return true;
            default:
                return false;
        }
    }
}
