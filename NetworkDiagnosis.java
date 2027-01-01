package com.aliyun.sls.android.network_diagnosis;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.sdk.trace.SdkTracerProviderBuilder;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class NetworkDiagnosis implements INetworkDiagnosis {
    public INetworkDiagnosis networkDiagnosis;
    public OpenTelemetry openTelemetrySdk;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Holder {
        private static final NetworkDiagnosis INSTANCE = new NetworkDiagnosis();

        private Holder() {
        }
    }

    public static NetworkDiagnosis getInstance() {
        return Holder.INSTANCE;
    }

    public boolean checkNetworkDiagnosis() {
        return this.networkDiagnosis != null;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void disableExNetworkInfo() {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.disableExNetworkInfo();
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void dns(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.http(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void registerCallback(INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.registerCallback(callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void registerHttpCredentialCallback(INetworkDiagnosis.HttpCredentialCallback httpCredentialCallback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.registerHttpCredentialCallback(httpCredentialCallback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setMultiplePortsDetect(boolean z) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setMultiplePortsDetect(z);
        }
    }

    public void setNetworkDiagnosis(INetworkDiagnosis iNetworkDiagnosis) {
        this.networkDiagnosis = iNetworkDiagnosis;
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setOpenTelemetrySdk(this.openTelemetrySdk);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setOpenTelemetrySdk(OpenTelemetry openTelemetry) {
        this.openTelemetrySdk = openTelemetry;
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setOpenTelemetrySdk(this.openTelemetrySdk);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setPolicyDomain(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setPolicyDomain(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setUserTags(String[] strArr) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setUserTags(strArr);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void setupTracer(SdkTracerProviderBuilder sdkTracerProviderBuilder) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.setupTracer(sdkTracerProviderBuilder);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void startWithTag(String str, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.startWithTag(str, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tag(String str) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tag(str);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void tcpPing(String str, int i2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(str, i2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void udp(INetworkDiagnosis.UdpRequest udpRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.udp(udpRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void updateExtensions(Map<String, String> map) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.updateExtensions(map);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void dns(String str, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(str, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.http(str, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(str, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void registerCallback(INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.registerCallback(callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tag(String str, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tag(str, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void tcpPing(String str, int i2, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(str, i2, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void udp(INetworkDiagnosis.UdpRequest udpRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.udp(udpRequest, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void dns(String str, String str2, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(str, str2, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void http(String str, INetworkDiagnosis.Callback callback, INetworkDiagnosis.HttpCredential httpCredential) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.http(str, callback, httpCredential);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str, int i2, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str, i2, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, int i2, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(str, i2, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void tcpPing(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(str, i2, i3, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void dns(String str, String str2, String str3, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(str, str2, str3, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void http(INetworkDiagnosis.HttpRequest httpRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.http(httpRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str, i2, i3, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, int i2, int i3, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(str, i2, i3, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void tcpPing(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(str, i2, i3, i4, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void dns(String str, String str2, String str3, int i2, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(str, str2, str3, i2, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void http(INetworkDiagnosis.HttpRequest httpRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.http(httpRequest, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str, i2, i3, i4, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void ping(String str, int i2, int i3, int i4, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(str, i2, i3, i4, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(INetworkDiagnosis.TcpPingRequest tcpPingRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(tcpPingRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(INetworkDiagnosis.DnsRequest dnsRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(dnsRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    @Deprecated
    public void mtr(String str, int i2, int i3, int i4, int i5, INetworkDiagnosis.Callback callback) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(str, i2, i3, i4, i5, callback);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void ping(INetworkDiagnosis.PingRequest pingRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(pingRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void tcpPing(INetworkDiagnosis.TcpPingRequest tcpPingRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.tcpPing(tcpPingRequest, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void dns(INetworkDiagnosis.DnsRequest dnsRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.dns(dnsRequest, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(INetworkDiagnosis.MtrRequest mtrRequest) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(mtrRequest);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void ping(INetworkDiagnosis.PingRequest pingRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.ping(pingRequest, callback2);
        }
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis
    public void mtr(INetworkDiagnosis.MtrRequest mtrRequest, INetworkDiagnosis.Callback2 callback2) {
        if (checkNetworkDiagnosis()) {
            this.networkDiagnosis.mtr(mtrRequest, callback2);
        }
    }
}
