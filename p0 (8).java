package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.net.Uri;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.xy1;
import defpackage.yy1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements o0 {
    public final Context a;

    public p0(Context context) {
        this.a = context;
    }

    public final boolean a(String str) {
        str.getClass();
        Context context = this.a;
        try {
            xy1 xy1Var = new xy1();
            xy1Var.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            yy1 yy1VarA = xy1Var.a();
            yy1VarA.a.addFlags(268435456);
            yy1VarA.a(context, Uri.parse(str));
            return true;
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "Xenoss", "tryStartCustomTabs exception", e, false, 8, null);
            return false;
        }
    }
}
