package com.aliyun.sls.android.network_diagnosis.trace;

import android.content.Context;
import com.aliyun.sls.android.core.SLSLog;
import com.aliyun.sls.android.core.utdid.Utdid;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import defpackage.at3;
import defpackage.bh2;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.sdk.trace.ReadableSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class TraceNode {
    private static final String TAG = "TraceNode";
    private Context context;
    private OpenTelemetry openTelemetrySdk;
    private INetworkDiagnosis.Request request;
    private Span span;
    private String type;

    public TraceNode(OpenTelemetry openTelemetry, String str, INetworkDiagnosis.Request request, Context context) {
        this.openTelemetrySdk = openTelemetry;
        this.type = str;
        this.request = request;
        this.context = context;
        start();
    }

    private void start() {
        OpenTelemetry openTelemetry = this.openTelemetrySdk;
        if (openTelemetry == null) {
            SLSLog.e(TAG, "You should call setOpenTelemetry() method first.");
            return;
        }
        Span spanStartSpan = openTelemetry.getTracer("network_diagnosis").spanBuilder(this.type).setParent(io.opentelemetry.context.Context.current()).startSpan();
        this.span = spanStartSpan;
        spanStartSpan.setAttribute("detection.type", this.type);
        this.span.setAttribute("detection.domain", this.request.domain);
        if ("tcpping".equalsIgnoreCase(this.type)) {
            this.span.setAttribute("detection.port", ((INetworkDiagnosis.TcpPingRequest) this.request).port);
            this.span.setAttribute("detection.maxTimes", ((INetworkDiagnosis.TcpPingRequest) this.request).maxTimes);
            this.span.setAttribute("detection.timeout", ((INetworkDiagnosis.TcpPingRequest) this.request).timeout);
        }
        Span span = this.span;
        span.setAttribute("detection.traceId", span.getSpanContext().getTraceId());
        Span span2 = this.span;
        span2.setAttribute("detection.spanId", span2.getSpanContext().getSpanId());
        this.span.setAttribute("detection.deviceId", Utdid.getInstance().getUtdid(this.context));
    }

    public void end() {
        Span span = this.span;
        if (span != null) {
            span.end();
        }
    }

    public void setDetectConfig(bh2 bh2Var) {
        Span span = this.span;
        if (span == null) {
            return;
        }
        String str = this.type;
        String traceId = span.getSpanContext().getTraceId();
        String spanId = this.span.getSpanContext().getSpanId();
        ReadableSpan readableSpan = this.span;
        String spanId2 = readableSpan instanceof ReadableSpan ? readableSpan.getParentSpanContext().getSpanId() : "";
        at3 at3Var = new at3();
        at3Var.a = str;
        at3Var.b = traceId;
        at3Var.c = spanId;
        at3Var.d = spanId2;
        bh2Var.l = at3Var;
    }
}
