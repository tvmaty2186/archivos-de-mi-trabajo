package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.g;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l0 {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i a;
    public final com.moloco.sdk.internal.error.b b;

    public l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar, com.moloco.sdk.internal.error.b bVar) {
        this.a = iVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(h0 h0Var, String str, ContinuationImpl continuationImpl) throws Throwable {
        n.a aVar;
        String str2;
        Object objS;
        l0 l0Var = this;
        h0 h0Var2 = h0Var;
        String str3 = str;
        if (continuationImpl instanceof n.a) {
            aVar = (n.a) continuationImpl;
            int i2 = aVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.g = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new n.a(l0Var, continuationImpl);
            }
        } else {
            aVar = new n.a(l0Var, continuationImpl);
        }
        Object obj = aVar.e;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.g;
        h0 h0Var3 = null;
        if (i3 == 0) {
            kotlin.b.b(obj);
            i0 i0Var = h0Var2.f1723h;
            if (i0Var == null || (str2 = i0Var.b) == null) {
                l0Var.b.a("DEC_LOADED_WITH_NO_APP_ICON", str3 != null ? new com.moloco.sdk.internal.error.a(str3) : new com.moloco.sdk.internal.error.a("UNKNOWN_MTID"));
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "DECLoaderImpl", "can't precache DEC: appIconUri is null", false, 4, null);
                return h0Var2;
            }
            aVar.a = l0Var;
            aVar.b = h0Var2;
            aVar.c = str3;
            aVar.d = str2;
            aVar.g = 1;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar = l0Var.a;
            pa2 pa2Var = ow2.a;
            objS = ki1.S(u82.b, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j.b(str2, iVar, null), aVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = (String) aVar.d;
            String str5 = (String) aVar.c;
            h0 h0Var4 = (h0) aVar.b;
            l0 l0Var2 = (l0) aVar.a;
            kotlin.b.b(obj);
            str2 = str4;
            l0Var = l0Var2;
            objS = obj;
            str3 = str5;
            h0Var2 = h0Var4;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.h hVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.h) objS;
        if (hVar instanceof g) {
            h0Var3 = new h0(h0Var2.a, h0Var2.b, h0Var2.c, h0Var2.d, h0Var2.e, h0Var2.f, h0Var2.g, new i0(h0Var2.f1723h.a, ((g) hVar).a.getAbsolutePath(), h0Var2.f1723h.c), h0Var2.f1724i);
        } else {
            l0Var.b.a("DEC_FAILED_TO_LOAD", str3 != null ? new com.moloco.sdk.internal.error.a(str3) : new com.moloco.sdk.internal.error.a("UNKNOWN_MTID"));
            StringBuilder sb = new StringBuilder("dec loading error: ");
            sb.append(hVar);
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "DECLoaderImpl", dv9.l(sb, ": `Not found` for ", str2), false, 4, null);
        }
        return h0Var3 == null ? h0Var2 : h0Var3;
    }
}
