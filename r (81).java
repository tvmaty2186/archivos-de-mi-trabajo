package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.u;
import defpackage.js1;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r extends Lambda implements Function1 {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str) {
        super(1);
        this.a = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        String str = this.a;
        if (Result.m813isSuccessimpl(value)) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 1L, null, str, 4);
            boolean z = u.a;
            com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Pre-download succeeded: " + str);
        }
        String str2 = this.a;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
        if (thM809exceptionOrNullimpl != null) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 2L, null, str2, 4);
            boolean z2 = u.a;
            StringBuilder sbO = js1.o("Pre-download failed: ", str2, ", error: ");
            sbO.append(thM809exceptionOrNullimpl.getMessage());
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbO.toString());
        }
        return Unit.a;
    }
}
