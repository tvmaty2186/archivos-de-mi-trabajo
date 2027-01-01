package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@ShowFirstParty
public final class zzgag {
    public static zzgbm zza(Context context, int i2, zzbet zzbetVar, String str, String str2, String str3, zzfzx zzfzxVar) {
        return new zzgaf(context, 1, zzbetVar, str, str2, "1", zzfzxVar).zza(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS);
    }
}
