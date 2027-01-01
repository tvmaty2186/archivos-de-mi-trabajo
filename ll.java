package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.d;
import androidx.work.impl.e;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.crazymaple.eventtracking.internal.db.a;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.h0;
import com.facebook.internal.s0;
import com.facebook.react.runtime.ReactHostImpl;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.vungle.ads.internal.executor.g;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ll implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ll(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        ServiceInfo serviceInfo;
        String str;
        int i2;
        b8a b8aVarF;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        int i3 = 1;
        String str2 = null;
        switch (this.a) {
            case 0:
                return AndroidDiagnosticEventRepository.flush$lambda$7((AndroidDiagnosticEventRepository) this.b, (List) this.c);
            case 1:
                it0 it0Var = (it0) this.b;
                px0 px0Var = (px0) this.c;
                px0Var.getClass();
                it0Var.g.R(px0Var);
                fw2 fw2Var = it0Var.a;
                synchronized (fw2Var.l) {
                    try {
                        ArrayList arrayListE = hya.E(px0Var);
                        for (int i4 = 0; i4 < arrayListE.size(); i4++) {
                            String str3 = (String) arrayListE.get(i4);
                            fw2Var.g.remove(str3);
                            fw2Var.d.remove(str3);
                        }
                    } catch (IOException e) {
                        p57 p57Var = fw2Var.f2805i;
                        CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                        e.getMessage();
                        p57Var.getClass();
                    }
                    break;
                }
                return null;
            case 2:
                Function1 function1 = (Function1) this.b;
                DynamicRoomEventStore dynamicRoomEventStore = (DynamicRoomEventStore) this.c;
                a aVar = DynamicRoomEventStore.d;
                return function1.invoke(dynamicRoomEventStore.a.getOpenHelper().getWritableDatabase());
            case 3:
                Context context = (Context) this.b;
                Intent intent = (Intent) this.c;
                ve9 ve9VarF = ve9.F();
                ((ArrayDeque) ve9VarF.e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (ve9VarF) {
                    try {
                        String str4 = (String) ve9VarF.b;
                        if (str4 != null) {
                            str2 = str4;
                        } else {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str.startsWith(".")) {
                                    ve9VarF.b = context.getPackageName() + serviceInfo.name;
                                } else {
                                    ve9VarF.b = serviceInfo.name;
                                }
                                str2 = (String) ve9VarF.b;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str2 != null) {
                    intent2.setClassName(context.getPackageName(), str2);
                }
                try {
                    if ((ve9VarF.M(context) ? jr0.R(context, intent2) : context.startService(intent2)) == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i2 = 404;
                    } else {
                        i2 = -1;
                    }
                } catch (IllegalStateException e2) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e2);
                    i2 = TTAdConstant.AD_ID_IS_NULL_CODE;
                } catch (SecurityException e3) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e3);
                    i2 = TTAdConstant.MATE_IS_NULL_CODE;
                }
                return Integer.valueOf(i2);
            case 4:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.b;
                String str5 = (String) this.c;
                if (!lottieAnimationView.j) {
                    return a26.b(lottieAnimationView.getContext(), str5, null);
                }
                Context context2 = lottieAnimationView.getContext();
                HashMap map = a26.a;
                return a26.b(context2, str5, "asset_" + str5);
            case 5:
                return a26.e((InputStream) this.b, (String) this.c);
            case 6:
                return a26.h(null, (ZipInputStream) this.b, (String) this.c);
            case 7:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.b;
                String str6 = (String) this.c;
                b8a b8aVar = reactHostImpl.y;
                Executor executor = reactHostImpl.d;
                if (b8aVar != null) {
                    reactHostImpl.n.e("reload()", "Waiting for destroy to finish, before reloading React Native.");
                    b8aVarF = b8aVar.b(new oi8(reactHostImpl, str6, i3), executor);
                    if (b8aVarF == null) {
                        b8aVarF = reactHostImpl.f(str6);
                    }
                } else {
                    b8aVarF = reactHostImpl.f(str6);
                }
                return b8aVarF.b(new pi8(i3), jr0.f3418h).b(new ki8(reactHostImpl, i3), executor);
            case 8:
                AtomicReference atomicReference = (AtomicReference) this.b;
                Function0 function0 = (Function0) this.c;
                function0.getClass();
                k39.a.set(Boolean.TRUE);
                atomicReference.set(Thread.currentThread());
                try {
                    return function0.invoke();
                } finally {
                    ThreadLocal threadLocal = k39.a;
                    k39.a.remove();
                }
            case 9:
                wvb wvbVar = (wvb) this.b;
                d dVar = (d) this.c;
                if (wvbVar instanceof uvb) {
                    fv5 cv5Var = ((uvb) wvbVar).a;
                    fvb fvbVar = dVar.j;
                    String str7 = dVar.c;
                    jvb jvbVar = (jvb) fvbVar;
                    WorkInfo$State workInfo$StateG = jvbVar.g(str7);
                    ((pq) dVar.f284i.workProgressDao()).e(str7);
                    if (workInfo$StateG != null) {
                        if (workInfo$StateG == WorkInfo$State.RUNNING) {
                            evb evbVar = dVar.a;
                            String str8 = dVar.m;
                            if (cv5Var instanceof ev5) {
                                String str9 = e.a;
                                vy5.c().d(str9, "Worker result SUCCESS for " + str8);
                                if (evbVar.j()) {
                                    dVar.e();
                                } else {
                                    jvbVar.n(WorkInfo$State.SUCCEEDED, str7);
                                    androidx.work.a aVar2 = ((ev5) cv5Var).a;
                                    aVar2.getClass();
                                    jvbVar.m(str7, aVar2);
                                    dVar.g.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    py5 py5Var = (py5) dVar.k;
                                    ArrayList arrayListY = py5Var.y(str7);
                                    int size = arrayListY.size();
                                    int i5 = 0;
                                    while (i5 < size) {
                                        Object obj = arrayListY.get(i5);
                                        i5++;
                                        String str10 = (String) obj;
                                        if (jvbVar.g(str10) == WorkInfo$State.BLOCKED) {
                                            e09 e09VarA = e09.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                                            e09VarA.t(1, str10);
                                            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) py5Var.b;
                                            workDatabase_Impl.assertNotSuspendingTransaction();
                                            Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
                                            try {
                                                Object[] objArr = cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0;
                                                cursorQuery.close();
                                                e09VarA.release();
                                                if (objArr != false) {
                                                    vy5.c().d(e.a, "Setting status to enqueued for ".concat(str10));
                                                    jvbVar.n(WorkInfo$State.ENQUEUED, str10);
                                                    jvbVar.l(jCurrentTimeMillis, str10);
                                                }
                                            } catch (Throwable th2) {
                                                cursorQuery.close();
                                                e09VarA.release();
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            } else if (cv5Var instanceof dv5) {
                                String str11 = e.a;
                                vy5.c().d(str11, "Worker result RETRY for " + str8);
                                dVar.d(-256);
                                z = true;
                            } else {
                                String str12 = e.a;
                                vy5.c().d(str12, "Worker result FAILURE for " + str8);
                                if (evbVar.j()) {
                                    dVar.e();
                                } else {
                                    if (cv5Var == null) {
                                        cv5Var = new cv5();
                                    }
                                    dVar.f(cv5Var);
                                }
                            }
                        } else if (!workInfo$StateG.isFinished()) {
                            dVar.d(-512);
                            z = true;
                        }
                    }
                } else if (wvbVar instanceof tvb) {
                    dVar.f(((tvb) wvbVar).a);
                } else {
                    if (!(wvbVar instanceof vvb)) {
                        l2c.g();
                        return null;
                    }
                    int i6 = ((vvb) wvbVar).a;
                    fvb fvbVar2 = dVar.j;
                    String str13 = dVar.c;
                    jvb jvbVar2 = (jvb) fvbVar2;
                    WorkInfo$State workInfo$StateG2 = jvbVar2.g(str13);
                    if (workInfo$StateG2 == null || workInfo$StateG2.isFinished()) {
                        String str14 = e.a;
                        vy5 vy5VarC = vy5.c();
                        Objects.toString(workInfo$StateG2);
                        vy5VarC.getClass();
                    } else {
                        String str15 = e.a;
                        vy5 vy5VarC2 = vy5.c();
                        workInfo$StateG2.toString();
                        vy5VarC2.getClass();
                        jvbVar2.n(WorkInfo$State.ENQUEUED, str13);
                        jvbVar2.o(i6, str13);
                        jvbVar2.j(-1L, str13);
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 10:
                s0 s0Var = (s0) this.b;
                h0 h0Var = (h0) this.c;
                CountDownLatch countDownLatch = s0Var.b;
                try {
                    s0Var.a = h0Var.call();
                    return null;
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            default:
                return g.a((Callable) this.b, (Function0) this.c);
        }
    }
}
