package com.alibaba.netspeed.network;

import android.content.Context;
import com.aliyun.sls.android.producer.LogProducerClient;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.aliyun.sls.android.producer.LogProducerException;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.tiktok.util.UrlConst;
import com.unity3d.ads.BuildConfig;
import defpackage.jl5;
import defpackage.xy5;
import defpackage.yk7;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Log {
    public static xy5 a;
    public static String b = jl5.i(UrlConst.HTTPS, "c", "n-hangz", "hou", ".log.aliyuncs.com");
    public static String c = "ipa-business";
    public static String d = "ipa-business-raw";
    public static String e = jl5.h("https://ap-southeast-1.log.a", "liyuncs.com");
    public static String f = "ipa-business-sg";
    public static String g = "ipa-business-raw";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f488i;
    public static String j;
    public static String k;
    public static String l;
    public static String m;
    public static LogProducerConfig n;
    public static LogProducerClient o;

    public static void a(String str, String str2) {
        xy5 xy5Var = a;
        if (xy5Var != null) {
            xy5Var.debug(str, str2);
        }
    }

    public static void b(String str, String str2) {
        xy5 xy5Var = a;
        if (xy5Var != null) {
            xy5Var.error(str, str2);
        } else {
            android.util.Log.e(str, str2);
        }
    }

    public static void c(String str, String str2) {
        xy5 xy5Var = a;
        if (xy5Var != null) {
            xy5Var.info(str, str2);
        } else {
            android.util.Log.i(str, str2);
        }
    }

    public static void d(Object obj, String str) {
        xy5 xy5Var;
        if (str == null) {
            return;
        }
        String strOptString = (obj == null || !(obj instanceof JSONObject)) ? null : ((JSONObject) obj).optString("reportType");
        if (strOptString == null || strOptString.equalsIgnoreCase("")) {
            strOptString = BuildConfig.FLAVOR;
        }
        if ((strOptString.equalsIgnoreCase(BuildConfig.FLAVOR) || strOptString.equalsIgnoreCase("all")) && (xy5Var = a) != null) {
            xy5Var.report(obj, str);
            if (strOptString.equalsIgnoreCase(BuildConfig.FLAVOR)) {
                return;
            }
        }
        if (o == null) {
            f();
            if (o == null) {
                return;
            }
        }
        com.aliyun.sls.android.producer.Log log = new com.aliyun.sls.android.producer.Log();
        log.putContent("network_diagnosis", str);
        o.addLog(log, 1);
    }

    public static void e() {
        if (o != null) {
            f();
        }
    }

    public static void f() {
        if (n == null) {
            Context applicationContext = yk7.s().getApplicationContext();
            String str = yk7.A() ? e : b;
            String str2 = yk7.A() ? f : c;
            String str3 = yk7.A() ? g : d;
            try {
                LogProducerConfig logProducerConfig = new LogProducerConfig(applicationContext);
                n = logProducerConfig;
                logProducerConfig.setEndpoint(str);
                logProducerConfig.setProject(str2);
                logProducerConfig.setLogstore(str3);
                logProducerConfig.setTopic("ipa-business");
                logProducerConfig.addTag("ipa", "Android");
                logProducerConfig.setPacketLogBytes(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                logProducerConfig.setPacketLogCount(1024);
                logProducerConfig.setPacketTimeout(3000);
                logProducerConfig.setMaxBufferLimit(67108864);
                logProducerConfig.setSendThreadCount(1);
                logProducerConfig.setPersistent(1);
                logProducerConfig.setPersistentFilePath(applicationContext.getFilesDir() + "/.ipa_log.dat");
                logProducerConfig.setPersistentForceFlush(0);
                logProducerConfig.setPersistentMaxFileCount(10);
                logProducerConfig.setPersistentMaxFileSize(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                logProducerConfig.setPersistentMaxLogCount(65536);
            } catch (LogProducerException e2) {
                e2.printStackTrace();
            }
        }
        n.setEndpoint(yk7.A() ? e : b);
        n.setProject(yk7.A() ? f : c);
        n.setLogstore(yk7.A() ? g : d);
        if (yk7.A()) {
            if (!yk7.z(k) && !yk7.z(l) && !yk7.z(m)) {
                n.resetSecurityToken(k, l, m);
                a("logger-debug", "set oversea ak sk token ");
            }
        } else if (!yk7.z(f487h) && !yk7.z(f488i) && !yk7.z(j)) {
            n.resetSecurityToken(f487h, f488i, j);
            a("logger-debug", "set ak sk token ");
        }
        try {
            o = new LogProducerClient(n);
            a("logger-debug", "new logClient");
        } catch (LogProducerException e3) {
            e3.printStackTrace();
        }
    }

    public static void g(String str, String str2) {
        xy5 xy5Var = a;
        if (xy5Var != null) {
            xy5Var.warm(str, str2);
        }
    }

    public static native void setCred(Object obj);
}
