package com.google.ads.interactivemedia.pal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.pal.zzagb;
import com.google.android.gms.internal.pal.zzid;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaj implements zzagb {
    public static final Handler zza() {
        return new zzid(Looper.getMainLooper());
    }
}
