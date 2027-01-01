package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
public final class zzno {
    public static zzoj zza(Context context, int i2, int i3, String str, String str2, String str3, zznf zznfVar) {
        return new zznn(context, 1, i3, str, str2, "1", zznfVar).zza(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS);
    }
}
