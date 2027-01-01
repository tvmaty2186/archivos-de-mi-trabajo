package defpackage;

import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Protocol;
import okhttp3.d;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kf8 extends nc3 {
    public int a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3483i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public Protocol r;
    public int s;

    public static double b(long j) {
        if (j < 0) {
            return 0.0d;
        }
        return (j / 10000) / 100.0d;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x023d A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0249 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0258 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:109:0x025f A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0276 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f6 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0202 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:93:0x020a  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0219 A[Catch: all -> 0x0207, TryCatch #0 {all -> 0x0207, blocks: (B:86:0x01ec, B:88:0x01f6, B:90:0x0202, B:95:0x020d, B:97:0x0219, B:99:0x0225, B:101:0x022d, B:102:0x0231, B:110:0x026e, B:112:0x0276, B:113:0x0283, B:103:0x023d, B:105:0x0249, B:106:0x024c, B:108:0x0258, B:109:0x025f), top: B:121:0x01ec }] */
    public final void a(fy0 fy0Var, IOException iOException) {
        HashMap mapA;
        HashMap map;
        boolean zContainsKey;
        HashMap map2;
        HashMap map3;
        HashMap map4;
        HashMap map5;
        Integer num;
        Integer num2;
        int i2;
        String str;
        fy0Var.getClass();
        String path = fy0Var.request().a.m().getPath();
        path.getClass();
        int iIntValue = 0;
        if (StringsKt.M(path, "api/video/search/search", false) && iOException != null && ((iOException instanceof SocketException) || (iOException instanceof StreamResetException))) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("apiurl", fy0Var.request().a.m());
        linkedHashMap.put("dnstime", Double.valueOf(b(this.d)));
        linkedHashMap.put("tcptime", Double.valueOf(b(this.f)));
        linkedHashMap.put("tlstime", Double.valueOf(b(this.l - this.m)));
        linkedHashMap.put("send_time", Double.valueOf(b(this.j - this.g)));
        linkedHashMap.put("wait_time", Double.valueOf(b(this.k)));
        linkedHashMap.put("recv_time", Double.valueOf(b(this.f3483i - this.f3482h)));
        linkedHashMap.put("total_time", Double.valueOf(b((this.f3483i - this.g) + this.f + this.d)));
        linkedHashMap.put("send_size", Long.valueOf(this.n + this.o));
        linkedHashMap.put("recv_size", Long.valueOf(this.p + this.q));
        linkedHashMap.put("response_code", Integer.valueOf(this.s));
        linkedHashMap.put("start_time", Long.valueOf(this.b));
        Protocol protocol = this.r;
        if (protocol != null) {
            int i3 = jf8.$EnumSwitchMapping$0[protocol.ordinal()];
            if (i3 == 1) {
                str = "h1";
            } else if (i3 == 2) {
                str = "h1.1";
            } else if (i3 != 3) {
                str = i3 != 4 ? "" : "h3";
            } else {
                str = "h2";
            }
            linkedHashMap.put("protocol", str);
        }
        int i4 = -10010;
        if (iOException != null) {
            if (!ji1.v()) {
                i2 = -10003;
            } else if (iOException instanceof UnknownHostException) {
                i2 = ModuleConfig.THIRD_PAY_DO_NOTHING_BACK;
            } else if (iOException instanceof MalformedURLException) {
                i2 = -10002;
            } else if (iOException instanceof SSLHandshakeException) {
                i2 = -10004;
            } else {
                i2 = iOException instanceof SocketTimeoutException ? -10005 : -10010;
            }
            linkedHashMap.put("error_code", Integer.valueOf(i2));
            String message = iOException.getMessage();
            if (message == null) {
                message = "";
            }
            linkedHashMap.put("error_info", message);
        }
        int i5 = this.s;
        if (i5 == 0 || (200 <= i5 && i5 < 300)) {
            i4 = 0;
        } else if (i5 == 401) {
            i4 = -10006;
        } else if (i5 == 403) {
            i4 = -10007;
        } else if (i5 == 500) {
            i4 = -10008;
        } else if (i5 == 502) {
            i4 = -10009;
        }
        if (i4 != 0) {
            linkedHashMap.put("error_code", Integer.valueOf(i4));
        }
        if (iOException == null || this.a >= 1) {
            Lazy lazy = rz6.a;
            String path2 = fy0Var.request().a.m().getPath();
            path2.getClass();
            String strF0 = mq5.f0(System.currentTimeMillis());
            HashMap map6 = (HashMap) rz6.a().get(path2);
            if (map6 == null || (num2 = (Integer) map6.get(strF0)) == null) {
                synchronized (rz6.a()) {
                    try {
                        if (rz6.a().containsKey(path2)) {
                            map = (HashMap) rz6.a().get(path2);
                            if (map != null) {
                                zContainsKey = map.containsKey(strF0);
                            } else {
                                zContainsKey = false;
                            }
                            if (zContainsKey) {
                                map4 = (HashMap) rz6.a().get(path2);
                                if (map4 != null) {
                                    map5 = (HashMap) rz6.a().get(path2);
                                    if (map5 != null && (num = (Integer) map5.get(strF0)) != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                            } else {
                                map2 = (HashMap) rz6.a().get(path2);
                                if (map2 != null) {
                                    map2.clear();
                                }
                                map3 = (HashMap) rz6.a().get(path2);
                                if (map3 != null) {
                                }
                            }
                        } else {
                            HashMap mapA2 = rz6.a();
                            HashMap map7 = new HashMap();
                            map7.put(strF0, 1);
                            mapA2.put(path2, map7);
                        }
                        g58 g58Var = bu8.a;
                        mapA = rz6.a();
                        if (mapA != null) {
                            bu8.a.j("network_monitor", qc4.a.toJson(mapA));
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                tt8.a.m("m_performance_event", "network_monitor", linkedHashMap);
            } else {
                int iIntValue2 = num2.intValue();
                k.k.getClass();
                g58 g58Var2 = g.b;
                if (g58Var2 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                if (iIntValue2 < g58Var2.b(30, "network_monitor_count").intValue()) {
                    synchronized (rz6.a()) {
                        if (rz6.a().containsKey(path2)) {
                            map = (HashMap) rz6.a().get(path2);
                            if (map != null) {
                                zContainsKey = map.containsKey(strF0);
                            } else {
                                zContainsKey = false;
                            }
                            if (zContainsKey) {
                                map4 = (HashMap) rz6.a().get(path2);
                                if (map4 != null) {
                                    map5 = (HashMap) rz6.a().get(path2);
                                    if (map5 != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                            } else {
                                map2 = (HashMap) rz6.a().get(path2);
                                if (map2 != null) {
                                    map2.clear();
                                }
                                map3 = (HashMap) rz6.a().get(path2);
                                if (map3 != null) {
                                }
                            }
                        } else {
                            HashMap mapA3 = rz6.a();
                            HashMap map8 = new HashMap();
                            map8.put(strF0, 1);
                            mapA3.put(path2, map8);
                        }
                        g58 g58Var3 = bu8.a;
                        mapA = rz6.a();
                        if (mapA != null) {
                            bu8.a.j("network_monitor", qc4.a.toJson(mapA));
                        }
                        Unit unit2 = Unit.a;
                        tt8.a.m("m_performance_event", "network_monitor", linkedHashMap);
                    }
                }
            }
        }
        if (iOException != null) {
            this.a++;
        }
    }

    @Override // defpackage.nc3
    public final void cacheConditionalHit(fy0 fy0Var, fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    @Override // defpackage.nc3
    public final void cacheHit(fy0 fy0Var, fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    @Override // defpackage.nc3
    public final void cacheMiss(fy0 fy0Var) {
        fy0Var.getClass();
    }

    @Override // defpackage.nc3
    public final void callEnd(fy0 fy0Var) {
        fy0Var.getClass();
        System.nanoTime();
        System.nanoTime();
        a(fy0Var, null);
    }

    @Override // defpackage.nc3
    public final void callFailed(fy0 fy0Var, IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
    }

    @Override // defpackage.nc3
    public final void callStart(fy0 fy0Var) {
        fy0Var.getClass();
        System.nanoTime();
        this.b = System.currentTimeMillis();
    }

    @Override // defpackage.nc3
    public final void canceled(fy0 fy0Var) {
        fy0Var.getClass();
    }

    @Override // defpackage.nc3
    public final void connectEnd(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.f = System.nanoTime() - this.e;
        this.r = protocol;
    }

    @Override // defpackage.nc3
    public final void connectFailed(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.r = null;
        a(fy0Var, iOException);
    }

    @Override // defpackage.nc3
    public final void connectStart(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.e = System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void connectionAcquired(fy0 fy0Var, bn1 bn1Var) {
        fy0Var.getClass();
        bn1Var.getClass();
    }

    @Override // defpackage.nc3
    public final void connectionReleased(fy0 fy0Var, bn1 bn1Var) {
        fy0Var.getClass();
        bn1Var.getClass();
    }

    @Override // defpackage.nc3
    public final void dnsEnd(fy0 fy0Var, String str, List list) {
        fy0Var.getClass();
        str.getClass();
        this.d = System.nanoTime() - this.c;
    }

    @Override // defpackage.nc3
    public final void dnsStart(fy0 fy0Var, String str) {
        fy0Var.getClass();
        str.getClass();
        this.c = System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void requestBodyEnd(fy0 fy0Var, long j) {
        fy0Var.getClass();
        System.nanoTime();
        this.j = System.nanoTime();
        this.n = j;
    }

    @Override // defpackage.nc3
    public final void requestBodyStart(fy0 fy0Var) {
        fy0Var.getClass();
        System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void requestFailed(fy0 fy0Var, IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
        a(fy0Var, iOException);
    }

    @Override // defpackage.nc3
    public final void requestHeadersEnd(fy0 fy0Var, ou8 ou8Var) {
        fy0Var.getClass();
        ou8Var.getClass();
        System.nanoTime();
        this.j = System.nanoTime();
        this.o = ou8Var.c.b();
    }

    @Override // defpackage.nc3
    public final void requestHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
        this.g = System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void responseBodyEnd(fy0 fy0Var, long j) {
        fy0Var.getClass();
        this.f3483i = System.nanoTime();
        this.p = j;
    }

    @Override // defpackage.nc3
    public final void responseBodyStart(fy0 fy0Var) {
        fy0Var.getClass();
        System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void responseFailed(fy0 fy0Var, IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
        a(fy0Var, iOException);
    }

    @Override // defpackage.nc3
    public final void responseHeadersEnd(fy0 fy0Var, fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
        System.nanoTime();
        this.q = fx8Var.f.b();
        this.r = fx8Var.b;
        this.s = fx8Var.d;
        if (fx8Var.h().a) {
            return;
        }
        fx8Var.h();
    }

    @Override // defpackage.nc3
    public final void responseHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
        this.f3482h = System.nanoTime();
        this.k = System.nanoTime() - this.j;
    }

    @Override // defpackage.nc3
    public final void satisfactionFailure(fy0 fy0Var, fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    @Override // defpackage.nc3
    public final void secureConnectEnd(fy0 fy0Var, d dVar) {
        fy0Var.getClass();
        this.l = System.nanoTime();
    }

    @Override // defpackage.nc3
    public final void secureConnectStart(fy0 fy0Var) {
        fy0Var.getClass();
        this.m = System.nanoTime();
    }
}
