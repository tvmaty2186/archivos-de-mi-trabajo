package com.moloco.sdk.internal.services;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.px8;
import defpackage.y02;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o implements n {
    public final Context a;

    public o(Context context) {
        this.a = context;
    }

    public final c0 a() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(this.a));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        c0 lVar = null;
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) objH;
        m mVar = m.a;
        if (info == null) {
            return mVar;
        }
        if (info.isLimitAdTrackingEnabled()) {
            lVar = mVar;
        } else {
            String id = info.getId();
            if (id != null) {
                lVar = new l(id);
            }
        }
        return lVar != null ? lVar : mVar;
    }
}
