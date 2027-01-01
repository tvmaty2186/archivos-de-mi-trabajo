package com.moloco.sdk.internal.error;

import com.facebook.d;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.g;
import defpackage.do3;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final com.moloco.sdk.internal.services.config.a a;
    public final d b;

    public b(com.moloco.sdk.internal.services.config.a aVar, d dVar) {
        aVar.getClass();
        this.a = aVar;
        this.b = dVar;
    }

    public final void a(String str, a aVar) {
        com.moloco.sdk.internal.services.config.a aVar2 = this.a;
        aVar2.getClass();
        LinkedHashMap linkedHashMap = aVar2.b;
        if (!linkedHashMap.containsKey("ReportSDKError")) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ErrorReportingServiceImpl", "Error reporting is disabled. Tried to report error: ".concat(str), null, false, 12, null);
            return;
        }
        String str2 = (String) linkedHashMap.get("ReportSDKError");
        if (str2 == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "ErrorReportingServiceImpl", "Error reporting is enabled but with invalid url", null, false, 12, null);
            return;
        }
        d dVar = this.b;
        ((g) dVar.b).getClass();
        String strU = kotlin.text.d.u(kotlin.text.d.u(str2, "[ERROR_CODE]", str, false), "[HAPPENED_AT_TS]", String.valueOf(System.currentTimeMillis()), false);
        String str3 = aVar.a;
        if (str3 != null) {
            strU = kotlin.text.d.u(strU, "[MTID]", str3, false);
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ErrorReportingApi", do3.j("Reporting error: ", str, " to url: ", strU), null, false, 12, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a aVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a) dVar.c;
        aVar3.getClass();
        aVar3.a.a(strU);
    }
}
