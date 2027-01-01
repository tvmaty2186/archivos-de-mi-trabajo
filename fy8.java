package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.GsonBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.net.HttpException;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultDoubleDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultIntegerDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultLongDeserializer;
import java.net.Proxy;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import retrofit2.ExceptionCallAdapterFactory;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fy8 {
    public static final fy8 j = new fy8();
    public jw a;
    public Retrofit g;
    public boolean b = false;
    public volatile long c = 0;
    public boolean d = false;
    public String e = "";
    public String f = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f2813h = Executors.newSingleThreadExecutor(new bza("auto-switch-host", 4));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final by8 f2814i = new by8();

    public fy8() {
        g();
    }

    public static void a(fy8 fy8Var, ou8 ou8Var, Exception exc) {
        k.k.getClass();
        if (k.a() && !ModuleConfig.STATIC.equals(ou8Var.c.c(ModuleConfig.REQUEST_TYPE)) && ji1.v()) {
            if ((exc instanceof SocketException) || (exc instanceof SSLException) || (exc instanceof UnknownHostException) || (exc instanceof HttpException)) {
                String str = ou8Var.a.d;
                String string = exc.toString();
                fy8Var.f2813h.execute(new m91(17, str, fy8Var, exc.getMessage(), string));
            }
        }
    }

    public static ou8 b(fy8 fy8Var, ou8 ou8Var, int i2) {
        if (i2 <= 0 || TextUtils.equals(ou8Var.c.c("isAutoRetry"), "1")) {
            return ou8Var;
        }
        mu8 mu8VarB = ou8Var.b();
        mu8VarB.a("isAutoRetry", "1");
        mu8VarB.a("autoRetryCount", i2 + "");
        return mu8VarB.b();
    }

    public static fy8 d() {
        return j;
    }

    public final void c(String str, String str2, String str3) {
        String str4 = this.e;
        k.k.getClass();
        if (!k.a() || TextUtils.isEmpty(str4)) {
            return;
        }
        um4 um4Var = new um4();
        um4Var.e(null, str4);
        if (TextUtils.equals(um4Var.b().d, str2)) {
            um4 um4Var2 = new um4();
            um4Var2.e(null, "https://v-api.crazymaplestudios.com/");
            if (TextUtils.equals(um4Var2.b().d, str2)) {
                lt8.a.getClass();
                c.M(str, "https://d1k8g7qaebqd28.cloudfront.net/", "https://v-api.crazymaplestudios.com/", str3);
            } else {
                lt8.a.getClass();
                c.M(str, "https://v-api.crazymaplestudios.com/", "https://d1k8g7qaebqd28.cloudfront.net/", str3);
            }
            this.e = "";
            this.f = "";
        }
    }

    public final Retrofit e() {
        if (this.g == null) {
            g();
        }
        return this.g;
    }

    public final String f() {
        jw jwVar = this.a;
        return jwVar != null ? (String) jwVar.b : "";
    }

    public final void g() {
        String str;
        id7 id7Var;
        int i2;
        ArrayList arrayList;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        String str2 = "";
        if (this.a == null) {
            jw jwVar = new jw(5);
            jwVar.b = "";
            jwVar.c = new ArrayList();
            jwVar.d = new ArrayList();
            this.a = jwVar;
        }
        try {
            str = AppConfig.INSTANCE.getChannelFuture().get();
            while (true) {
                int size = ((ArrayList) this.a.c).size();
                jw jwVar2 = this.a;
                if (i2 >= size) {
                    jwVar2.getClass();
                    jd7 jd7Var = new jd7(id7Var);
                    Retrofit.Builder builder = new Retrofit.Builder();
                    builder.baseUrl((String) this.a.b);
                    builder.callFactory(new ey8(jd7Var));
                    builder.addCallAdapterFactory(ExceptionCallAdapterFactory.INSTANCE.create());
                    builder.addConverterFactory(GsonConverterFactory.create(new GsonBuilder().registerTypeHierarchyAdapter(Integer.class, new GsonUtil$DefaultIntegerDeserializer()).registerTypeHierarchyAdapter(Integer.TYPE, new GsonUtil$DefaultIntegerDeserializer()).registerTypeHierarchyAdapter(Double.class, new GsonUtil$DefaultDoubleDeserializer()).registerTypeHierarchyAdapter(Double.TYPE, new GsonUtil$DefaultDoubleDeserializer()).registerTypeHierarchyAdapter(Long.class, new GsonUtil$DefaultLongDeserializer()).registerTypeHierarchyAdapter(Long.TYPE, new GsonUtil$DefaultLongDeserializer()).create()));
                    this.g = builder.build();
                    return;
                }
                r35 r35Var = (r35) ((ArrayList) jwVar2.c).get(i2);
                r35Var.getClass();
                arrayList.add(r35Var);
                i2++;
            }
        } catch (Exception e) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            try {
                String str3 = (String) executorServiceNewSingleThreadExecutor.submit(this.f2814i).get(300L, timeUnit);
                executorServiceNewSingleThreadExecutor.shutdown();
                str2 = str3;
            } catch (Exception unused) {
                executorServiceNewSingleThreadExecutor.shutdown();
            } catch (Throwable th) {
                executorServiceNewSingleThreadExecutor.shutdown();
                throw th;
            }
            rv.C("fy8", "Build.Version >= N get channel error " + e.toString());
            str = str2;
        }
        if (TextUtils.isEmpty(str)) {
            str = AppConstants.ONLINE_CHANNEL;
        }
        this.a.b = "https://v-api.crazymaplestudios.com/";
        AppConstants.updateChannelId(str);
        id7Var = new id7();
        mw2 mw2Var = new mw2();
        mw2Var.e(10);
        id7Var.a = mw2Var;
        i2 = 0;
        id7Var.f = false;
        this.a.getClass();
        id7Var.a(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, timeUnit);
        this.a.getClass();
        id7Var.d(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, timeUnit);
        id7Var.e = new xj6(27);
        qs0 qs0Var = new qs0(this);
        dy8 dy8Var = new dy8(this, i2);
        dy8 dy8Var2 = new dy8(this, 1);
        arrayList = id7Var.c;
        arrayList.add(qs0Var);
        arrayList.add(dy8Var2);
        arrayList.add(dy8Var);
        arrayList.add(qs0.b);
        id7Var.c(Proxy.NO_PROXY);
        for (int i3 = 0; i3 < ((ArrayList) this.a.d).size(); i3++) {
            r35 r35Var2 = (r35) ((ArrayList) this.a.d).get(i3);
            r35Var2.getClass();
            id7Var.d.add(r35Var2);
        }
    }

    public final synchronized void h(String str) {
        this.d = true;
        this.c = SystemClock.elapsedRealtime();
        this.b = true ^ "https://v-api.crazymaplestudios.com/".equals(str);
        this.a.b = str;
    }
}
