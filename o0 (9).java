package com.moloco.sdk.internal;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o0 {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f a;

    public o0(com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar) {
        fVar.getClass();
        this.a = fVar;
    }

    public final boolean a(String str, long j, e0 e0Var) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar;
        str.getClass();
        if (e0Var != null) {
            try {
                cVar = e0Var.b;
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "SdkEventUrlTrackerImpl", e.toString(), null, false, 12, null);
                return false;
            }
        } else {
            cVar = null;
        }
        if (cVar != null) {
            String strA = cVar.a();
            strA.getClass();
            str = kotlin.text.d.u(str, "[ERROR_CODE]", strA, false);
        }
        Uri uriBuild = Uri.parse(kotlin.text.d.u(str, "[HAPPENED_AT_TS]", String.valueOf(j), false)).buildUpon().build();
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar = this.a;
        String string = uriBuild.toString();
        string.getClass();
        fVar.a(string);
        return true;
    }
}
