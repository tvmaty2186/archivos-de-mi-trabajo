package defpackage;

import android.os.SystemClock;
import com.newleaf.app.android.victor.bean.CdnInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q21 {
    public static List b;
    public static volatile boolean e;
    public static volatile long f;
    public static final p21 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ExecutorService f3930h;
    public static final q21 a = new q21();
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();

    static {
        p21 p21Var = new p21();
        p21Var.a = false;
        g = p21Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[RETURN] */
    public static boolean b(String str) {
        str.getClass();
        for (Object obj : d) {
            CdnInfo cdnInfo = (CdnInfo) obj;
            String host = cdnInfo.getHost();
            if (host != null && host.length() != 0 && Intrinsics.b(cdnInfo.getHost(), str)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public static void c(q21 q21Var, String str, long j, long j2, Exception exc, int i2) {
        String string;
        if ((i2 & 2) != 0) {
            j = -1;
        }
        if ((i2 & 4) != 0) {
            j2 = -1;
        }
        if ((i2 & 8) != 0) {
            exc = null;
        }
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMapO = jl5.o("cdn", str);
        linkedHashMapO.put("api_speed", Long.valueOf(j));
        linkedHashMapO.put("download_speed", Long.valueOf(j2));
        if (exc != null) {
            if (ji1.v()) {
                string = exc.toString();
            } else {
                string = "Network disconnection : " + exc;
            }
            linkedHashMapO.put("_err_info", string);
            rv.C("CdnManager", "_err_info : " + string);
        }
        Unit unit = Unit.a;
        aa4Var.m("m_custom_log", "speed_test_stat", linkedHashMapO);
    }

    public static String d(String str) {
        if (xxa.a.d0()) {
            try {
                CdnInfo cdnInfo = (CdnInfo) CollectionsKt.firstOrNull(c);
                if (cdnInfo != null && str != null && str.length() != 0) {
                    um4 um4Var = new um4();
                    um4Var.e(null, str);
                    vm4 vm4VarB = um4Var.b();
                    String str2 = vm4VarB.d;
                    if (!Intrinsics.b(str2, cdnInfo.getHost()) && b(str2)) {
                        um4 um4VarF = vm4VarB.f();
                        String host = cdnInfo.getHost();
                        host.getClass();
                        um4VarF.d(host);
                        return um4VarF.b().f4393i;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }
        return str;
    }

    public static void e() {
        if (b == null || SystemClock.elapsedRealtime() - f < 900000 || e) {
            return;
        }
        e = true;
        f = SystemClock.elapsedRealtime();
        if (f3930h == null) {
            f3930h = Executors.newCachedThreadPool(new bza("reelshort-cdn-", 4));
        }
        ExecutorService executorService = f3930h;
        if (executorService != null) {
            executorService.execute(new s(9));
        }
    }

    public final void a(CdnInfo cdnInfo) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = SystemClock.elapsedRealtime();
        try {
            mu8 mu8Var = new mu8();
            mu8Var.h(cdnInfo.getCdn() + cdnInfo.getTestPath());
            mu8Var.d();
            ou8 ou8VarB = mu8Var.b();
            uw8 uw8Var = new uw8(false, 10, 10, 10, 30);
            jd7 jd7Var = ow8.a;
        } catch (Exception e2) {
            cdnInfo.setType(-2);
            c(this, cdnInfo.getCdn(), 0L, 0L, e2, 6);
        }
    }
}
