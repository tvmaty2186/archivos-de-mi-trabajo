package defpackage;

import android.util.Base64;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.database.DatabaseHelper;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wt8 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public wt8(int i2) {
        switch (i2) {
            case 1:
                this.b = new Object();
                this.c = new LinkedHashSet();
                break;
            default:
                this.a = false;
                this.d = Executors.newSingleThreadExecutor(new bza("reelshort-report-performance-db-", 4));
                this.e = Executors.newSingleThreadExecutor(new bza("reelshort-report-performance-io-", 4));
                break;
        }
    }

    public static Call a(wt8 wt8Var, List list) {
        cg6 cg6VarE;
        ArrayList arrayList = new ArrayList();
        ((PerformanceParams) list.get(0)).id.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) qc4.a.fromJson(((PerformanceParams) it.next()).reportParams, vt8.a.getType());
            Object obj = linkedHashMap.get(TrackingParamKeys.APP_USER_ID);
            if (obj == null) {
                linkedHashMap.put(TrackingParamKeys.APP_USER_ID, xxa.a.A());
            } else if (MBridgeConstans.ENDCARD_URL_TYPE_PL.equals((String) obj)) {
                linkedHashMap.put(TrackingParamKeys.APP_USER_ID, xxa.a.A());
            }
            arrayList.add(linkedHashMap);
        }
        String strEncodeToString = Base64.encodeToString(rv.p(qc4.a.toJson(arrayList).getBytes()), 2);
        byte[] bytes = strEncodeToString.getBytes();
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E("application/gzip");
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        tu8 tu8VarCreate = tu8.create(bytes, cg6VarE);
        if (((gi1) wt8Var.b) == null) {
            wt8Var.b = (gi1) st8.b.a().create(gi1.class);
        }
        return ((gi1) wt8Var.b).f(tu8VarCreate, strEncodeToString);
    }

    public static void c(xz0 xz0Var, Object obj, Throwable th) {
        Object objH;
        if (xz0Var.isActive()) {
            if (th == null) {
                px8 px8Var = Result.Companion;
                if (obj == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                objH = Result.m806constructorimpl(obj);
            } else {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            xz0Var.resumeWith(objH);
        }
    }

    public void b(cx cxVar, Throwable th) {
        synchronized (this.b) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.d = cxVar;
            this.e = th;
            List listQ0 = CollectionsKt.q0((LinkedHashSet) this.c);
            ((LinkedHashSet) this.c).clear();
            Unit unit = Unit.a;
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                c((xz0) it.next(), cxVar, th);
            }
        }
    }

    public Object d(ContinuationImpl continuationImpl) {
        Object obj;
        Throwable th;
        boolean z = true;
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        synchronized (this.b) {
            try {
                if (this.a) {
                    obj = this.d;
                    z = false;
                    th = (Throwable) this.e;
                } else {
                    ((LinkedHashSet) this.c).add(zz0Var);
                    obj = null;
                    th = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            zz0Var.y(new cr1(2, this, zz0Var));
        } else {
            c(zz0Var, obj, th);
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
    }

    public VictorRoomDao e() {
        DatabaseHelper databaseHelper;
        if (((VictorRoomDao) this.c) == null && (databaseHelper = DatabaseHelper.getInstance()) != null) {
            this.c = databaseHelper.getDatabase().victorDao();
        }
        return (VictorRoomDao) this.c;
    }
}
