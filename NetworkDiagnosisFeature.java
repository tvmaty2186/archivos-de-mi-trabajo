package com.aliyun.sls.android.network_diagnosis;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.aliyun.sls.android.core.SLSLog;
import com.aliyun.sls.android.core.configuration.Configuration;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.core.feature.SdkFeature;
import com.aliyun.sls.android.core.sender.SdkSender;
import com.aliyun.sls.android.core.sender.Sender;
import com.aliyun.sls.android.core.utdid.Utdid;
import com.aliyun.sls.android.core.utils.AppUtils;
import com.aliyun.sls.android.network_diagnosis.trace.NetworkDiagnosisHelper;
import com.aliyun.sls.android.network_diagnosis.trace.TraceNode;
import com.aliyun.sls.android.ot.Attribute;
import com.aliyun.sls.android.ot.ISpanProcessor;
import com.aliyun.sls.android.ot.SpanBuilder;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.aliyun.sls.android.producer.internal.HttpHeader;
import com.aliyun.sls.android.producer.internal.LogProducerHttpHeaderInjector;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import defpackage.aqa;
import defpackage.dq7;
import defpackage.fz6;
import defpackage.js1;
import defpackage.jz6;
import defpackage.k8a;
import defpackage.kw3;
import defpackage.kz6;
import defpackage.nx2;
import defpackage.qp6;
import defpackage.ul4;
import defpackage.wl4;
import defpackage.xy5;
import defpackage.yz0;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.sdk.trace.SdkTracerProviderBuilder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkDiagnosisFeature extends SdkFeature implements INetworkDiagnosis {
    private static final String TAG = "NetworkDiagnosisFeature";
    private static final TaskIdGenerator TASK_ID_GENERATOR = new TaskIdGenerator();
    private NetworkDiagnosisSender networkDiagnosisSender;
    private OpenTelemetry openTelemetrySdk;
    public boolean enableMultiplePortsDetect = false;
    private IDiagnosis diagnosis = new NetSpeedDiagnosis();
    private Utdid utdid = Utdid.getInstance();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class NetworkDiagnosisHttpHeaderInjector implements LogProducerHttpHeaderInjector {
        private final NetworkDiagnosisFeature feature;

        public NetworkDiagnosisHttpHeaderInjector(NetworkDiagnosisFeature networkDiagnosisFeature) {
            this.feature = networkDiagnosisFeature;
        }

        @Override // com.aliyun.sls.android.producer.internal.LogProducerHttpHeaderInjector
        public String[] injectHeaders(String[] strArr, int i2) {
            return HttpHeader.getHeadersWithUA(strArr, js1.i(this.feature.name(), "/", this.feature.version()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class TaskIdGenerator {
        private long index;
        private final String prefix;

        private TaskIdGenerator() {
            this.prefix = String.valueOf(System.nanoTime());
            this.index = 0L;
        }

        @SuppressLint({"DefaultLocale"})
        public synchronized String generate() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dns$10(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        if (callback != null) {
            callback.onComplete(response.type, response.content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$dns$11(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.DNS, str));
        }
        traceNode.end();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$http$2(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        if (callback != null) {
            callback.onComplete(response.type, response.content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$http$3(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            INetworkDiagnosis.Response response = new INetworkDiagnosis.Response();
            response.context = obj;
            response.type = INetworkDiagnosis.Type.HTTP;
            response.content = str;
            callback2.onComplete(response);
        }
        traceNode.end();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$mtr$8(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        if (callback != null) {
            callback.onComplete(response.type, response.content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$mtr$9(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.MTR, str));
        }
        traceNode.end();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ping$4(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        if (callback != null) {
            callback.onComplete(response.type, response.content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$ping$5(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.PING, str));
        }
        traceNode.end();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerCallback$0(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        if (callback != null) {
            callback.onComplete(response.type, response.content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ wl4 lambda$registerHttpCredentialCallback$1(INetworkDiagnosis.HttpCredentialCallback httpCredentialCallback, String str, Object obj) {
        INetworkDiagnosis.HttpCredential credential;
        if (httpCredentialCallback == null || (credential = httpCredentialCallback.getCredential(str, obj)) == null) {
            return null;
        }
        return new wl4(credential.getSslContext(), credential.getTrustManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$tag$13(INetworkDiagnosis.Callback2 callback2, INetworkDiagnosis.Response response) {
        if (callback2 != null) {
            callback2.onComplete(response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$tcpPing$6(INetworkDiagnosis.Callback callback, INetworkDiagnosis.Response response) {
        callback.onComplete(response.type, response.content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$tcpPing$7(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.TCPPING, str));
        }
        traceNode.end();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$udp$12(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, Object obj, String str) {
        if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.UDP, str));
        }
        traceNode.end();
        return 0;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void disableExNetworkInfo() {
        this.diagnosis.disableExNetworkInfo();
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(INetworkDiagnosis.DnsRequest dnsRequest, INetworkDiagnosis.Callback2 callback2) {
        if (dnsRequest == null || TextUtils.isEmpty(dnsRequest.domain)) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("DnsRequest is null or domain is empty.", INetworkDiagnosis.Type.DNS));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, "dns", dnsRequest, this.context);
        nx2 nx2Var = new nx2(TASK_ID_GENERATOR.generate(), dnsRequest.nameServer, dnsRequest.domain, dnsRequest.type, dnsRequest.timeout, new kz6(callback2, traceNode, 5), dnsRequest.context);
        nx2Var.j = this.enableMultiplePortsDetect || dnsRequest.multiplePortsDetect;
        if (dnsRequest.extension != null) {
            nx2Var.a(new HashMap(dnsRequest.extension));
        }
        traceNode.setDetectConfig(nx2Var);
        this.diagnosis.startDns(nx2Var);
    }

    public String getIPAIdBySecretKey(String str) {
        try {
            return new JSONObject(new String(Base64.decode(str.getBytes(Charset.forName(C.UTF8_NAME)), 0), Charset.forName(C.UTF8_NAME))).optString("ipa_app_id").toLowerCase();
        } catch (JSONException unused) {
            return "";
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void http(INetworkDiagnosis.HttpRequest httpRequest, INetworkDiagnosis.Callback2 callback2) {
        if (httpRequest == null || TextUtils.isEmpty(httpRequest.domain)) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("HttpRequest is null or domain is empty.", INetworkDiagnosis.Type.HTTP));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, HttpHost.DEFAULT_SCHEME_NAME, httpRequest, this.context);
        String strGenerate = TASK_ID_GENERATOR.generate();
        String str = httpRequest.domain;
        String str2 = httpRequest.ip;
        int i2 = httpRequest.timeout;
        int i3 = httpRequest.downloadBytesLimit;
        boolean z = httpRequest.headerOnly;
        INetworkDiagnosis.HttpCredential httpCredential = httpRequest.credential;
        wl4 wl4Var = httpCredential != null ? new wl4(httpCredential.getSslContext(), httpRequest.credential.getTrustManager()) : null;
        kz6 kz6Var = new kz6(callback2, traceNode, 2);
        Object obj = httpRequest.context;
        ul4 ul4Var = new ul4();
        ul4Var.a = strGenerate;
        ul4Var.m = str;
        ul4Var.n = str2;
        ul4Var.p = wl4Var;
        ul4Var.f350i = kz6Var;
        ul4Var.f349h = obj;
        ul4Var.j = false;
        if (i2 > 0) {
            ul4Var.q = i2;
        } else {
            ul4Var.q = 30000;
        }
        if (i3 > 0) {
            ul4Var.r = i3;
        } else {
            ul4Var.r = 65536;
        }
        ul4Var.s = z;
        ul4Var.j = this.enableMultiplePortsDetect || httpRequest.multiplePortsDetect;
        if (httpRequest.extension != null) {
            ul4Var.a(new HashMap(httpRequest.extension));
        }
        traceNode.setDetectConfig(ul4Var);
        this.diagnosis.startHttpPing(ul4Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(INetworkDiagnosis.MtrRequest mtrRequest, INetworkDiagnosis.Callback2 callback2) {
        if (mtrRequest == null || TextUtils.isEmpty(mtrRequest.domain)) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("MtrRequest is null or domain is empty.", INetworkDiagnosis.Type.MTR));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, "mtr", mtrRequest, this.context);
        qp6 qp6Var = new qp6(TASK_ID_GENERATOR.generate(), mtrRequest.domain, mtrRequest.maxTTL, mtrRequest.maxPaths, mtrRequest.maxTimes, mtrRequest.timeout, new kz6(callback2, traceNode, 4), mtrRequest.context);
        qp6Var.o = mtrRequest.protocol.protocol;
        qp6Var.j = this.enableMultiplePortsDetect || mtrRequest.multiplePortsDetect;
        if (mtrRequest.extension != null) {
            qp6Var.a(new HashMap(mtrRequest.extension));
        }
        traceNode.setDetectConfig(qp6Var);
        this.diagnosis.startMtr(qp6Var);
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature, com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public String name() {
        return "network_diagnosis";
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public SpanBuilder newSpanBuilder(String str) {
        return new SpanBuilder(str, this.networkDiagnosisSender, this.configuration.spanProvider);
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public void onInitialize(Context context, Credentials credentials, Configuration configuration) {
        Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
        if (networkDiagnosisCredentials == null) {
            SLSLog.w(TAG, "NetworkDiagnosisCredentials must not be null.");
        } else {
            this.diagnosis.init(networkDiagnosisCredentials.secretKey, this.utdid.getUtdid(context), networkDiagnosisCredentials.siteId, networkDiagnosisCredentials.extension);
        }
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public void onPreInit(Context context, Credentials credentials, Configuration configuration) {
        Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
        if (networkDiagnosisCredentials == null) {
            SLSLog.w(TAG, "NetworkDiagnosisCredentials must not be null.");
            return;
        }
        if (!TextUtils.isEmpty(networkDiagnosisCredentials.secretKey)) {
            networkDiagnosisCredentials.instanceId = getIPAIdBySecretKey(networkDiagnosisCredentials.secretKey);
        }
        NetworkDiagnosisHelper.updateWorkspace(networkDiagnosisCredentials.endpoint, networkDiagnosisCredentials.project, networkDiagnosisCredentials.instanceId);
        this.diagnosis.preInit(networkDiagnosisCredentials.secretKey, this.utdid.getUtdid(context), networkDiagnosisCredentials.siteId, networkDiagnosisCredentials.extension);
        this.diagnosis.enableDebug(configuration.debuggable && AppUtils.debuggable(context));
        NetworkDiagnosisSender networkDiagnosisSender = new NetworkDiagnosisSender(context, this);
        this.networkDiagnosisSender = networkDiagnosisSender;
        networkDiagnosisSender.initialize(credentials);
        this.diagnosis.registerLogger(this, this.networkDiagnosisSender);
        NetworkDiagnosis.getInstance().setNetworkDiagnosis(this);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void ping(INetworkDiagnosis.PingRequest pingRequest, INetworkDiagnosis.Callback2 callback2) {
        if (pingRequest == null || TextUtils.isEmpty(pingRequest.domain)) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("PingRequest is null or domain is empty.", INetworkDiagnosis.Type.PING));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, "ping", pingRequest, this.context);
        dq7 dq7Var = new dq7(TASK_ID_GENERATOR.generate(), pingRequest.domain, pingRequest.size, pingRequest.maxTimes, pingRequest.timeout, new kz6(callback2, traceNode, 3), pingRequest.context);
        dq7Var.j = this.enableMultiplePortsDetect || pingRequest.multiplePortsDetect;
        if (pingRequest.extension != null) {
            dq7Var.a(new HashMap(pingRequest.extension));
        }
        traceNode.setDetectConfig(dq7Var);
        this.diagnosis.startPing(dq7Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void registerCallback(INetworkDiagnosis.Callback callback) {
        registerCallback(new jz6(callback, 0));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void registerHttpCredentialCallback(INetworkDiagnosis.HttpCredentialCallback httpCredentialCallback) {
        this.diagnosis.registerHttpCredentialCallback(new kw3(httpCredentialCallback, 22));
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public void setCallback(Sender.Callback callback) {
        super.setCallback(callback);
        NetworkDiagnosisSender networkDiagnosisSender = this.networkDiagnosisSender;
        if (networkDiagnosisSender != null) {
            networkDiagnosisSender.setCallback(callback);
        }
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature, com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public void setCredentials(Credentials credentials) {
        super.setCredentials(credentials);
        if (this.networkDiagnosisSender == null) {
            return;
        }
        Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
        if (networkDiagnosisCredentials != null && !TextUtils.isEmpty(networkDiagnosisCredentials.secretKey)) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials2 = credentials.networkDiagnosisCredentials;
            networkDiagnosisCredentials2.instanceId = getIPAIdBySecretKey(networkDiagnosisCredentials2.secretKey);
        }
        this.networkDiagnosisSender.setCredentials(credentials);
    }

    public void setDiagnosis(IDiagnosis iDiagnosis) {
        this.diagnosis = iDiagnosis;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setMultiplePortsDetect(boolean z) {
        this.enableMultiplePortsDetect = z;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setOpenTelemetrySdk(OpenTelemetry openTelemetry) {
        this.openTelemetrySdk = openTelemetry;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setPolicyDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.diagnosis.setPolicyDomain(str);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setUserTags(String[] strArr) {
        this.diagnosis.setUserTags(strArr);
    }

    public void setUtdid(Utdid utdid) {
        this.utdid = utdid;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setupTracer(SdkTracerProviderBuilder sdkTracerProviderBuilder) {
        NetworkDiagnosisHelper.setupTracer(sdkTracerProviderBuilder);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void startWithTag(String str, INetworkDiagnosis.Callback2 callback2) {
        this.diagnosis.startWithTag(str, callback2);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tag(String str, INetworkDiagnosis.Callback2 callback2) {
        if (!TextUtils.isEmpty(str)) {
            this.diagnosis.startWithTag(str, new fz6(callback2));
        } else if (callback2 != null) {
            callback2.onComplete(INetworkDiagnosis.Response.error("Tag is null or empty.", INetworkDiagnosis.Type.TAG));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(INetworkDiagnosis.TcpPingRequest tcpPingRequest, INetworkDiagnosis.Callback2 callback2) {
        if (tcpPingRequest == null || TextUtils.isEmpty(tcpPingRequest.domain) || -1 == tcpPingRequest.port) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("TcpPingRequest is null or domain is empty or port is INVALID.", INetworkDiagnosis.Type.TCPPING));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, "tcpping", tcpPingRequest, this.context);
        k8a k8aVar = new k8a(TASK_ID_GENERATOR.generate(), tcpPingRequest.domain, tcpPingRequest.port, tcpPingRequest.maxTimes, tcpPingRequest.timeout, new kz6(callback2, traceNode, 0 == true ? 1 : 0), tcpPingRequest.context);
        k8aVar.n = tcpPingRequest.payload;
        k8aVar.j = this.enableMultiplePortsDetect || tcpPingRequest.multiplePortsDetect;
        if (tcpPingRequest.extension != null) {
            k8aVar.a(new HashMap(tcpPingRequest.extension));
        }
        traceNode.setDetectConfig(k8aVar);
        this.diagnosis.startTcpPing(k8aVar);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void udp(INetworkDiagnosis.UdpRequest udpRequest, INetworkDiagnosis.Callback2 callback2) {
        if (udpRequest == null || TextUtils.isEmpty(udpRequest.domain) || -1 == udpRequest.port) {
            if (callback2 != null) {
                callback2.onComplete(INetworkDiagnosis.Response.error("UdpRequest is null or domain is empty or port is INVALID.", INetworkDiagnosis.Type.UDP));
                return;
            }
            return;
        }
        TraceNode traceNode = new TraceNode(this.openTelemetrySdk, "udp", udpRequest, this.context);
        boolean z = true;
        z = true;
        aqa aqaVar = new aqa(TASK_ID_GENERATOR.generate(), udpRequest.domain, udpRequest.port, udpRequest.payload, udpRequest.maxTimes, udpRequest.timeout, new kz6(callback2, traceNode, z ? 1 : 0), udpRequest.context);
        if (!this.enableMultiplePortsDetect && !udpRequest.multiplePortsDetect) {
            z = false;
        }
        aqaVar.j = z;
        if (udpRequest.extension != null) {
            aqaVar.a(new HashMap(udpRequest.extension));
        }
        traceNode.setDetectConfig(aqaVar);
        this.diagnosis.startUdp(aqaVar);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void updateExtensions(Map<String, String> map) {
        if (map == null) {
            return;
        }
        this.diagnosis.updateExtension(new HashMap(map));
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature, com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public String version() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void registerCallback(INetworkDiagnosis.Callback2 callback2) {
        NetworkDiagnosisSender networkDiagnosisSender = this.networkDiagnosisSender;
        if (networkDiagnosisSender != null) {
            networkDiagnosisSender.registerGlobalCallback(callback2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class NetworkDiagnosisSender extends SdkSender implements xy5, ISpanProcessor {
        private INetworkDiagnosis.Callback2 callback;
        private NetworkDiagnosisFeature feature;
        private NetworkDiagnosisHttpHeaderInjector httpHeaderInjector;

        public NetworkDiagnosisSender(Context context, NetworkDiagnosisFeature networkDiagnosisFeature) {
            super(context);
            this.TAG = "NetworkDiagnosisSender";
            this.httpHeaderInjector = new NetworkDiagnosisHttpHeaderInjector(networkDiagnosisFeature);
            this.feature = networkDiagnosisFeature;
        }

        public SpanBuilder createSpanBuilder(String str, NetworkDiagnosisFeature networkDiagnosisFeature) {
            if (TextUtils.isEmpty(str)) {
                SLSLog.w(this.TAG, "msg is empty.");
                return null;
            }
            try {
                String strOptString = new JSONObject(str).optString(TJAdUnitConstants.String.METHOD);
                boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                String str2 = this.TAG;
                if (zIsEmpty) {
                    SLSLog.w(str2, "method is empty.");
                    return null;
                }
                SLSLog.v(str2, "network diagnosis result: method=" + strOptString + ", result: " + str);
                SpanBuilder spanBuilderNewSpanBuilder = networkDiagnosisFeature.newSpanBuilder("network_diagnosis");
                spanBuilderNewSpanBuilder.addAttribute(Attribute.of(Pair.create("t", "net_d"), Pair.create("net.type", strOptString), Pair.create("net.origin", str)));
                return spanBuilderNewSpanBuilder;
            } catch (JSONException e) {
                SLSLog.w(this.TAG, "msg to json error. e: " + e.getMessage());
                return null;
            }
        }

        @Override // defpackage.xy5
        public void debug(String str, String str2) {
            SLSLog.d(str, str2);
        }

        @Override // defpackage.xy5
        public void error(String str, String str2) {
            SLSLog.e(str, str2);
        }

        public void handleCallback(INetworkDiagnosis.Callback2 callback2, Object obj, String str) {
            if (callback2 == null) {
                return;
            }
            try {
                callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.of(new JSONObject(str).optString(TJAdUnitConstants.String.METHOD)), str));
            } catch (JSONException e) {
                SLSLog.w(this.TAG, "msg to json error. e: " + e.getMessage());
            }
        }

        @Override // defpackage.xy5
        public void info(String str, String str2) {
            SLSLog.i(str, str2);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideAccessKeyId(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            return (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.accessKeyId)) ? super.provideAccessKeyId(credentials) : super.provideAccessKeyId(networkDiagnosisCredentials);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideAccessKeySecret(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            return (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.accessKeySecret)) ? super.provideAccessKeySecret(credentials) : super.provideAccessKeySecret(networkDiagnosisCredentials);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideEndpoint(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            return (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.endpoint)) ? super.provideEndpoint(credentials) : super.provideEndpoint(networkDiagnosisCredentials);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideFeatureName() {
            return this.feature.name();
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideLogFileName() {
            return "net_d";
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public void provideLogProducerConfig(LogProducerConfig logProducerConfig) {
            super.provideLogProducerConfig(logProducerConfig);
            logProducerConfig.setHttpHeaderInjector(this.httpHeaderInjector);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideLogstoreName(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            if (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.instanceId)) {
                return null;
            }
            return yz0.h("ipa-", credentials.networkDiagnosisCredentials.instanceId, "-raw");
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideProjectName(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            return (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.project)) ? super.provideProjectName(credentials) : super.provideProjectName(networkDiagnosisCredentials);
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public String provideSecurityToken(Credentials credentials) {
            Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.networkDiagnosisCredentials;
            return (networkDiagnosisCredentials == null || TextUtils.isEmpty(networkDiagnosisCredentials.securityToken)) ? super.provideSecurityToken(credentials) : super.provideSecurityToken(networkDiagnosisCredentials);
        }

        public void registerGlobalCallback(INetworkDiagnosis.Callback2 callback2) {
            this.callback = callback2;
        }

        @Override // defpackage.xy5
        public void report(Object obj, String str) {
            SpanBuilder spanBuilderCreateSpanBuilder = createSpanBuilder(str, this.feature);
            if (spanBuilderCreateSpanBuilder == null) {
                return;
            }
            spanBuilderCreateSpanBuilder.build().end();
            handleCallback(this.callback, obj, str);
        }

        public void setFeature(NetworkDiagnosisFeature networkDiagnosisFeature) {
            this.feature = networkDiagnosisFeature;
        }

        @Override // defpackage.xy5
        public void warm(String str, String str2) {
            SLSLog.w(str, str2);
        }

        public NetworkDiagnosisSender(Context context) {
            super(context);
        }
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public void onPostInitialize(Context context) {
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public void onPostStop(Context context) {
    }

    @Override // com.aliyun.sls.android.core.feature.SdkFeature
    public void onStop(Context context) {
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tag(String str) {
        tag(str, null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(String str, INetworkDiagnosis.Callback callback) {
        dns(null, str, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, INetworkDiagnosis.Callback callback) {
        ping(str, 64, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(String str, String str2, INetworkDiagnosis.Callback callback) {
        dns(str, str2, INetworkDiagnosis.DNS_TYPE_IPv4, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, int i2, INetworkDiagnosis.Callback callback) {
        ping(str, i2, 10, 2000, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(String str, String str2, String str3, INetworkDiagnosis.Callback callback) {
        dns(str, str2, str3, 2000, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        ping(str, 64, i2, i3, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(String str, String str2, String str3, int i2, INetworkDiagnosis.Callback callback) {
        INetworkDiagnosis.DnsRequest dnsRequest = new INetworkDiagnosis.DnsRequest();
        dnsRequest.nameServer = str;
        dnsRequest.domain = str2;
        dnsRequest.type = str3;
        dnsRequest.timeout = i2;
        dnsRequest.context = this.context;
        dns(dnsRequest, new jz6(callback, 2));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void ping(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        INetworkDiagnosis.PingRequest pingRequest = new INetworkDiagnosis.PingRequest();
        pingRequest.domain = str;
        pingRequest.size = i2;
        pingRequest.maxTimes = i3;
        pingRequest.timeout = i4;
        pingRequest.context = this;
        ping(pingRequest, new jz6(callback, 5));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void udp(INetworkDiagnosis.UdpRequest udpRequest) {
        udp(udpRequest, null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(String str, int i2, INetworkDiagnosis.Callback callback) {
        tcpPing(str, i2, 10, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        tcpPing(str, i2, i3, 2000, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str, INetworkDiagnosis.Callback callback) {
        mtr(str, 30, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        INetworkDiagnosis.TcpPingRequest tcpPingRequest = new INetworkDiagnosis.TcpPingRequest();
        tcpPingRequest.domain = str;
        tcpPingRequest.port = i2;
        tcpPingRequest.maxTimes = i3;
        tcpPingRequest.timeout = i4;
        tcpPingRequest.context = this;
        tcpPing(tcpPingRequest, new jz6(callback, 4));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str, int i2, INetworkDiagnosis.Callback callback) {
        mtr(str, i2, 1, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(INetworkDiagnosis.DnsRequest dnsRequest) {
        dns(dnsRequest, (INetworkDiagnosis.Callback2) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        mtr(str, i2, i3, 10, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void ping(INetworkDiagnosis.PingRequest pingRequest) {
        ping(pingRequest, (INetworkDiagnosis.Callback2) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(String str) {
        dns(str, (INetworkDiagnosis.Callback) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        mtr(str, i2, i3, i4, 2000, callback);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str) {
        ping(str, (INetworkDiagnosis.Callback) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str, int i2, int i3, int i4, int i5, INetworkDiagnosis.Callback callback) {
        INetworkDiagnosis.MtrRequest mtrRequest = new INetworkDiagnosis.MtrRequest();
        mtrRequest.domain = str;
        mtrRequest.maxTTL = i2;
        mtrRequest.maxPaths = i3;
        mtrRequest.maxTimes = i4;
        mtrRequest.timeout = i5;
        mtrRequest.context = this;
        mtr(mtrRequest, new jz6(callback, 1));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(INetworkDiagnosis.TcpPingRequest tcpPingRequest) {
        tcpPing(tcpPingRequest, (INetworkDiagnosis.Callback2) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(String str, int i2) {
        tcpPing(str, i2, null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(INetworkDiagnosis.MtrRequest mtrRequest) {
        mtr(mtrRequest, (INetworkDiagnosis.Callback2) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(String str) {
        mtr(str, (INetworkDiagnosis.Callback) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str, INetworkDiagnosis.Callback callback) {
        http(str, callback, null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str, INetworkDiagnosis.Callback callback, INetworkDiagnosis.HttpCredential httpCredential) {
        INetworkDiagnosis.HttpRequest httpRequest = new INetworkDiagnosis.HttpRequest();
        httpRequest.domain = str;
        httpRequest.credential = httpCredential;
        httpRequest.context = this;
        http(httpRequest, new jz6(callback, 3));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void http(INetworkDiagnosis.HttpRequest httpRequest) {
        http(httpRequest, (INetworkDiagnosis.Callback2) null);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str) {
        http(str, (INetworkDiagnosis.Callback) null);
    }
}
