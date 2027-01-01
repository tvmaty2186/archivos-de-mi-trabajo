package com.aliyun.sls.android.network_diagnosis.trace;

import com.alibaba.netspeed.network.Diagnosis;
import defpackage.yz0;
import io.opentelemetry.sdk.trace.SdkTracerProviderBuilder;
import io.opentelemetry.sdk.trace.export.BatchSpanProcessor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkDiagnosisHelper {
    private static String sEndpoint;
    private static String sLogstore;
    private static String sProject;

    private NetworkDiagnosisHelper() {
    }

    public static void setupTracer(SdkTracerProviderBuilder sdkTracerProviderBuilder) {
        sdkTracerProviderBuilder.addSpanProcessor(BatchSpanProcessor.builder(Diagnosis.genExporter(sEndpoint, sProject, yz0.h("ipa-", sLogstore, "-raw"), "", "", null)).build());
    }

    public static void updateWorkspace(String str, String str2, String str3) {
        sEndpoint = str;
        sProject = str2;
        sLogstore = str3;
    }
}
