package defpackage;

import android.app.ActivityManager;
import android.os.Process;
import android.os.SystemClock;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEventLogger;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.s;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sj implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sj(cn5 cn5Var, cn5 cn5Var2, long j, dn5 dn5Var, long j2) {
        this.c = cn5Var;
        this.d = cn5Var2;
        this.b = j;
        this.e = dn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM806constructorimpl;
        Object objM806constructorimpl2;
        int i2 = this.a;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                AnalyticsClient.b((Sdk.SDKMetric.SDKMetricType) obj3, j, (s) obj2, (String) obj);
                return;
            case 1:
                final cn5 cn5Var = (cn5) obj3;
                cn5 cn5Var2 = (cn5) obj2;
                final long j2 = this.b;
                dn5 dn5Var = (dn5) obj;
                try {
                    SystemClock.elapsedRealtime();
                    if (cn5.g(cn5Var2, j2, dn5Var)) {
                        Function0 function0 = cn5Var.e;
                        try {
                            px8 px8Var = Result.Companion;
                            objM806constructorimpl = Result.m806constructorimpl(function0.invoke());
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                        }
                        Object obj4 = null;
                        if (Result.m812isFailureimpl(objM806constructorimpl)) {
                            objM806constructorimpl = null;
                        }
                        Double d = (Double) objM806constructorimpl;
                        if (d != null) {
                            final double dDoubleValue = d.doubleValue();
                            SystemClock.elapsedRealtime();
                            if (cn5Var.f.a) {
                                try {
                                    xz8.G("incident.pss.cost");
                                    Process.myPid();
                                    SystemClock.elapsedRealtime();
                                    break;
                                } catch (Throwable unused) {
                                }
                            }
                            if (cn5.g(cn5Var2, j2, dn5Var)) {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    Object systemService = cn5Var.a.a.getSystemService("activity");
                                    systemService.getClass();
                                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                                    objM806constructorimpl2 = Result.m806constructorimpl(new JSONObject().put("available_bytes", memoryInfo.availMem).put(DownloadModel.TOTAL_BYTES, memoryInfo.totalMem).put("low_memory_threshold_bytes", memoryInfo.threshold).put("low_memory", memoryInfo.lowMemory).put("captured_elapsed_ms", SystemClock.elapsedRealtime()).put("source", "activity_manager_memory_info"));
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th2));
                                }
                                if (!Result.m812isFailureimpl(objM806constructorimpl2)) {
                                    obj4 = objM806constructorimpl2;
                                }
                                final JSONObject jSONObject = (JSONObject) obj4;
                                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                final boolean zG = cn5.g(cn5Var2, j2, dn5Var);
                                cn5Var.i(new Function0() { // from class: bn5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() throws JSONException {
                                        Long l;
                                        boolean z = zG;
                                        cn5 cn5Var3 = cn5Var;
                                        long j3 = j2;
                                        double d2 = dDoubleValue;
                                        long j4 = jElapsedRealtime;
                                        JSONObject jSONObject2 = jSONObject;
                                        if (z && (l = cn5Var3.m) != null && l.longValue() == j3 && d2 > 0.0d) {
                                            cn5Var3.q = new Pair(Long.valueOf(j4), Double.valueOf(d2));
                                            if (cn5Var3.l.length() > 0) {
                                                JSONArray jSONArray = cn5Var3.l;
                                                jSONArray.getJSONObject(jSONArray.length() - 1).put("memory_footprint_mb", d2).put("memory_sample_elapsed_ms", j4);
                                            }
                                            cn5Var3.e().put("memory_mb", d2).put("memory_sample_elapsed_ms", j4);
                                            if (jSONObject2 != null) {
                                                cn5Var3.e().put("system_memory", jSONObject2);
                                            }
                                            cn5Var3.a.j.b();
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                        }
                        break;
                    }
                    cn5Var.o.set(false);
                    return;
                } catch (Throwable th3) {
                    cn5Var.o.set(false);
                    throw th3;
                }
            default:
                ((TTAppEventLogger) obj3).lambda$initConfig$1((AtomicBoolean) obj2, (TikTokBusinessSdk.TTInitCallback) obj, j);
                return;
        }
    }

    public /* synthetic */ sj(TTAppEventLogger tTAppEventLogger, AtomicBoolean atomicBoolean, TikTokBusinessSdk.TTInitCallback tTInitCallback, long j) {
        this.c = tTAppEventLogger;
        this.d = atomicBoolean;
        this.e = tTInitCallback;
        this.b = j;
    }

    public /* synthetic */ sj(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, s sVar, String str) {
        this.c = sDKMetricType;
        this.b = j;
        this.d = sVar;
        this.e = str;
    }
}
