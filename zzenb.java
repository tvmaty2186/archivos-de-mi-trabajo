package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.a;
import defpackage.k84;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzenb {
    private final Context zza;

    public zzenb(Context context) {
        this.zza = context;
    }

    public final zu5 zza(boolean z) {
        try {
            new k84(z);
            Context context = this.zza;
            context.getClass();
            a.a(context);
            return zzheh.zzc(new IllegalStateException());
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }
}
