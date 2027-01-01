package com.crazymaple.im.client;

import com.crazymaple.im.token.ConnectionTokenGetter;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import defpackage.jd7;
import java.net.Proxy;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\b2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010#¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020)¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020)¢\u0006\u0004\b/\u0010+J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020)¢\u0006\u0004\b1\u0010.J\r\u00102\u001a\u00020)¢\u0006\u0004\b2\u0010+J\u0015\u00104\u001a\u00020\b2\u0006\u00103\u001a\u00020)¢\u0006\u0004\b4\u0010.J\r\u00105\u001a\u00020)¢\u0006\u0004\b5\u0010+J\u0015\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020)¢\u0006\u0004\b7\u0010.J\u000f\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u000108¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u0004\u0018\u00010>¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010\u00042\b\u0010E\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\b2\b\u0010M\u001a\u0004\u0018\u00010J¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bR\u0010SJ!\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bR\u0010VJ\u000f\u0010W\u001a\u0004\u0018\u00010P¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u0004\u0018\u00010T¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\b2\b\u0010\\\u001a\u0004\u0018\u00010[¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u0004\u0018\u00010[¢\u0006\u0004\b_\u0010`¨\u0006a"}, d2 = {"Lcom/crazymaple/im/client/Options;", "", "<init>", "()V", "", "getToken", "()Ljava/lang/String;", BidResponsed.KEY_TOKEN, "", "setToken", "(Ljava/lang/String;)V", "Lcom/crazymaple/im/token/ConnectionTokenGetter;", "getTokenGetter", "()Lcom/crazymaple/im/token/ConnectionTokenGetter;", "tokenGetter", "setTokenGetter", "(Lcom/crazymaple/im/token/ConnectionTokenGetter;)V", "", "getUseTokenGetterForInitialConnect", "()Z", "useTokenGetterForInitialConnect", "setUseTokenGetterForInitialConnect", "(Z)V", "getName", "name", "setName", "getVersion", "version", "setVersion", "", "getData", "()[B", "data", "setData", "([B)V", "", "headers", "setHeaders", "(Ljava/util/Map;)V", "getHeaders", "()Ljava/util/Map;", "", "getTimeout", "()I", "timeout", "setTimeout", "(I)V", "getMinReconnectDelay", "minReconnectDelay", "setMinReconnectDelay", "getMaxReconnectDelay", "maxReconnectDelay", "setMaxReconnectDelay", "getMaxServerPingDelay", "maxServerPingDelay", "setMaxServerPingDelay", "Ljd7;", "getOkHttpClient", "()Ljd7;", "okHttpClient", "setOkHttpClient", "(Ljd7;)V", "Ljava/net/Proxy;", "proxy", "setProxy", "(Ljava/net/Proxy;)V", "getProxy", "()Ljava/net/Proxy;", "login", "password", "setProxyCredentials", "(Ljava/lang/String;Ljava/lang/String;)V", "getProxyLogin", "getProxyPassword", "Lcom/crazymaple/im/client/Dns;", "getDns", "()Lcom/crazymaple/im/client/Dns;", "dns", "setDns", "(Lcom/crazymaple/im/client/Dns;)V", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "setSSLSocketFactory", "(Ljavax/net/ssl/SSLSocketFactory;)V", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)V", "getSSLSocketFactory", "()Ljavax/net/ssl/SSLSocketFactory;", "getTrustManager", "()Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "setHostnameVerifier", "(Ljavax/net/ssl/HostnameVerifier;)V", "getHostnameVerifier", "()Ljavax/net/ssl/HostnameVerifier;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Options {
    public ConnectionTokenGetter b;
    public byte[] f;
    public Map g;
    public jd7 l;
    public Proxy m;
    public String n;
    public String o;
    public Dns p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public HostnameVerifier s;
    public String a = "";
    public boolean c = true;
    public String d = "Android";
    public String e = "1.0.0.0";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f771h = 10000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f772i = 500;
    public int j = 20000;
    public int k = 10000;

    @Nullable
    /* JADX INFO: renamed from: getData, reason: from getter */
    public final byte[] getF() {
        return this.f;
    }

    @Nullable
    /* JADX INFO: renamed from: getDns, reason: from getter */
    public final Dns getP() {
        return this.p;
    }

    @Nullable
    public final Map<String, String> getHeaders() {
        return this.g;
    }

    @Nullable
    /* JADX INFO: renamed from: getHostnameVerifier, reason: from getter */
    public final HostnameVerifier getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: getMaxReconnectDelay, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: getMaxServerPingDelay, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: getMinReconnectDelay, reason: from getter */
    public final int getF772i() {
        return this.f772i;
    }

    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getD() {
        return this.d;
    }

    @Nullable
    /* JADX INFO: renamed from: getOkHttpClient, reason: from getter */
    public final jd7 getL() {
        return this.l;
    }

    @Nullable
    /* JADX INFO: renamed from: getProxy, reason: from getter */
    public final Proxy getM() {
        return this.m;
    }

    @Nullable
    /* JADX INFO: renamed from: getProxyLogin, reason: from getter */
    public final String getN() {
        return this.n;
    }

    @Nullable
    /* JADX INFO: renamed from: getProxyPassword, reason: from getter */
    public final String getO() {
        return this.o;
    }

    @Nullable
    /* JADX INFO: renamed from: getSSLSocketFactory, reason: from getter */
    public final SSLSocketFactory getQ() {
        return this.q;
    }

    /* JADX INFO: renamed from: getTimeout, reason: from getter */
    public final int getF771h() {
        return this.f771h;
    }

    @NotNull
    /* JADX INFO: renamed from: getToken, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @Nullable
    /* JADX INFO: renamed from: getTokenGetter, reason: from getter */
    public final ConnectionTokenGetter getB() {
        return this.b;
    }

    @Nullable
    /* JADX INFO: renamed from: getTrustManager, reason: from getter */
    public final X509TrustManager getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: getUseTokenGetterForInitialConnect, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: getVersion, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void setData(@Nullable byte[] data) {
        this.f = data;
    }

    public final void setDns(@Nullable Dns dns) {
        this.p = dns;
    }

    public final void setHeaders(@Nullable Map<String, String> headers) {
        this.g = headers;
    }

    public final void setHostnameVerifier(@Nullable HostnameVerifier hostnameVerifier) {
        this.s = hostnameVerifier;
    }

    public final void setMaxReconnectDelay(int maxReconnectDelay) {
        this.j = maxReconnectDelay;
    }

    public final void setMaxServerPingDelay(int maxServerPingDelay) {
        this.k = maxServerPingDelay;
    }

    public final void setMinReconnectDelay(int minReconnectDelay) {
        this.f772i = minReconnectDelay;
    }

    public final void setName(@Nullable String name) {
        if (name == null) {
            name = "";
        }
        this.d = name;
    }

    public final void setOkHttpClient(@Nullable jd7 okHttpClient) {
        this.l = okHttpClient;
    }

    public final void setProxy(@Nullable Proxy proxy) {
        this.m = proxy;
    }

    public final void setProxyCredentials(@Nullable String login, @Nullable String password) {
        this.n = login;
        this.o = password;
    }

    public final void setSSLSocketFactory(@Nullable SSLSocketFactory sslSocketFactory, @Nullable X509TrustManager trustManager) {
        this.q = sslSocketFactory;
        this.r = trustManager;
    }

    public final void setTimeout(int timeout) {
        this.f771h = timeout;
    }

    public final void setToken(@Nullable String token) {
        if (token == null) {
            token = "";
        }
        this.a = token;
    }

    public final void setTokenGetter(@Nullable ConnectionTokenGetter tokenGetter) {
        this.b = tokenGetter;
    }

    public final void setUseTokenGetterForInitialConnect(boolean useTokenGetterForInitialConnect) {
        this.c = useTokenGetterForInitialConnect;
    }

    public final void setVersion(@Nullable String version) {
        if (version == null) {
            version = "";
        }
        this.e = version;
    }

    public final void setSSLSocketFactory(@Nullable SSLSocketFactory sslSocketFactory) {
        this.q = sslSocketFactory;
    }
}
