package com.newleaf.app.android.victor.util;

import android.os.Build;
import android.text.TextUtils;
import com.crazymaple.common.base.AppConfig;
import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.aj1;
import defpackage.bq7;
import defpackage.dq8;
import defpackage.eq8;
import defpackage.gg9;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lf8;
import defpackage.lj3;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.ps6;
import defpackage.px8;
import defpackage.s2b;
import defpackage.u82;
import defpackage.xh5;
import defpackage.xxa;
import defpackage.y02;
import defpackage.zi1;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();
    public static volatile zi1 b;

    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {, blocks: (B:31:0x005e, B:33:0x0062), top: B:53:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(b bVar, ContinuationImpl continuationImpl) {
        CommonNetWorkUtils$checkLoginState$1 commonNetWorkUtils$checkLoginState$1;
        xh5 xh5Var;
        xh5 xh5Var2;
        bVar.getClass();
        if (continuationImpl instanceof CommonNetWorkUtils$checkLoginState$1) {
            commonNetWorkUtils$checkLoginState$1 = (CommonNetWorkUtils$checkLoginState$1) continuationImpl;
            int i2 = commonNetWorkUtils$checkLoginState$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                commonNetWorkUtils$checkLoginState$1.label = i2 - Integer.MIN_VALUE;
            } else {
                commonNetWorkUtils$checkLoginState$1 = new CommonNetWorkUtils$checkLoginState$1(bVar, continuationImpl);
            }
        } else {
            commonNetWorkUtils$checkLoginState$1 = new CommonNetWorkUtils$checkLoginState$1(bVar, continuationImpl);
        }
        Object objM = commonNetWorkUtils$checkLoginState$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = commonNetWorkUtils$checkLoginState$1.label;
        boolean z = false;
        if (i3 == 0) {
            kotlin.b.b(objM);
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            if (lVar.W()) {
                return Boxing.boxBoolean(true);
            }
            synchronized (bVar) {
                xh5 xh5Var3 = b;
                if (xh5Var3 == null) {
                    com.newleaf.app.android.victor.manager.l.G0(lVar, false, null, 5);
                    synchronized (bVar) {
                        xh5Var = b;
                        xh5Var2 = xh5Var;
                        if (xh5Var == null) {
                            Boolean boolValueOf = Boolean.valueOf(lVar.W());
                            aj1 aj1Var = new aj1();
                            aj1Var.e0(boolValueOf);
                            xh5Var2 = aj1Var;
                        }
                    }
                } else {
                    if (!((kotlinx.coroutines.d) xh5Var3).isActive()) {
                        xh5Var2 = xh5Var3;
                        xh5Var2 = null;
                    }
                    if (xh5Var2 == null) {
                        com.newleaf.app.android.victor.manager.l.G0(lVar, false, null, 5);
                        synchronized (bVar) {
                            xh5Var = b;
                            xh5Var2 = xh5Var;
                            if (xh5Var == null) {
                                Boolean boolValueOf2 = Boolean.valueOf(lVar.W());
                                aj1 aj1Var2 = new aj1();
                                aj1Var2.e0(boolValueOf2);
                                xh5Var2 = aj1Var2;
                            }
                        }
                    }
                }
            }
            commonNetWorkUtils$checkLoginState$1.label = 1;
            objM = ((aj1) xh5Var2).m(commonNetWorkUtils$checkLoginState$1);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objM);
        }
        if (((Boolean) objM).booleanValue() && xxa.a.W()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public static final void b(b bVar, UserInfo userInfo) {
        UserInfoDetail user_info;
        bVar.getClass();
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        lVar.w0(userInfo);
        m();
        if (userInfo != null && (user_info = userInfo.getUser_info()) != null && user_info.getSid() == 0) {
            g gVar = g.a;
            g.b0(null);
        }
        j();
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post(userInfo);
        com.newleaf.app.android.victor.fcm.b.b();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.v1(cVar.a);
        if (userInfo != null && userInfo.getIs_next_day_login() == 1) {
            com.newleaf.app.android.victor.report.kissreport.a.c();
            lj3.b();
        }
        if (!TextUtils.isEmpty(lVar.g)) {
            k(lVar.g);
        }
        ps6 ps6Var = os6.a;
        cVar.i1(ji1.b(ps6Var.d()));
        boolean z = pq1.checkSelfPermission(ps6Var.d(), "android.permission.WRITE_CALENDAR") == 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("calendar", Integer.valueOf(z ? 1 : 2));
        if (Build.VERSION.SDK_INT >= 31) {
            linkedHashMap.put("PIP_stat", Integer.valueOf(bq7.d() ? 1 : 2));
        }
        cVar.I("m_custom_event", "user_preferrence_conf_lf", linkedHashMap);
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null ? userInfoB.getIs_russia_user() : false) {
            Lazy lazy = s2b.a;
            if (s2b.q()) {
                return;
            }
            h();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(b bVar, ContinuationImpl continuationImpl) {
        CommonNetWorkUtils$requestSysConfig$1 commonNetWorkUtils$requestSysConfig$1;
        Throwable th;
        Ref$ObjectRef ref$ObjectRef;
        bVar.getClass();
        if (continuationImpl instanceof CommonNetWorkUtils$requestSysConfig$1) {
            commonNetWorkUtils$requestSysConfig$1 = (CommonNetWorkUtils$requestSysConfig$1) continuationImpl;
            int i2 = commonNetWorkUtils$requestSysConfig$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                commonNetWorkUtils$requestSysConfig$1.label = i2 - Integer.MIN_VALUE;
            } else {
                commonNetWorkUtils$requestSysConfig$1 = new CommonNetWorkUtils$requestSysConfig$1(bVar, continuationImpl);
            }
        } else {
            commonNetWorkUtils$requestSysConfig$1 = new CommonNetWorkUtils$requestSysConfig$1(bVar, continuationImpl);
        }
        Object obj = commonNetWorkUtils$requestSysConfig$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = commonNetWorkUtils$requestSysConfig$1.label;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            try {
                Object objN = ji1.n(gi1.class);
                objN.getClass();
                commonNetWorkUtils$requestSysConfig$1.L$0 = ref$ObjectRefO;
                commonNetWorkUtils$requestSysConfig$1.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                commonNetWorkUtils$requestSysConfig$1.L$2 = SpillingKt.nullOutSpilledVariable(bVar);
                commonNetWorkUtils$requestSysConfig$1.I$0 = 0;
                commonNetWorkUtils$requestSysConfig$1.I$1 = 0;
                commonNetWorkUtils$requestSysConfig$1.label = 1;
                String str = Build.BRAND;
                str.getClass();
                Object objC = ((gi1) objN).C(str, commonNetWorkUtils$requestSysConfig$1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objC;
                ref$ObjectRef = ref$ObjectRefO;
            } catch (Throwable th2) {
                th = th2;
                ref$ObjectRef = ref$ObjectRefO;
                th.printStackTrace();
                Unit unit = Unit.a;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) commonNetWorkUtils$requestSysConfig$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                Unit unit2 = Unit.a;
            }
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isResponceOk()) {
            ref$ObjectRef.element = baseResp.data;
        }
        Unit unit3 = Unit.a;
        return ref$ObjectRef.element;
    }

    public static Object d(Function2 function2, SuspendLambda suspendLambda) {
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new CommonNetWorkUtils$checkLogin$2(function2, null), suspendLambda);
    }

    public static void f() {
        Lazy lazy = c.a;
        c.c(null, "api/video/sys/domainSpeedTest", null, new CommonNetWorkUtils$requestDomainSpeedTest$1(null));
        c.c(null, "api/video/sys/domainSpeedTest", null, new CommonNetWorkUtils$requestDomainSpeedTestBack$1(null));
    }

    public static void h() {
        Lazy lazy = c.a;
        c.c(null, "api/video/user/getChecusAttribution", new CommonNetWorkUtils$queryRussiaAttribute$1(null), new CommonNetWorkUtils$queryRussiaAttribute$2(null));
    }

    public static void i() {
        Lazy lazy = c.a;
        c.c(null, "api/video/sys/getSysCfg", null, new CommonNetWorkUtils$querySysConfig$1(null));
    }

    public static void j() {
        Lazy lazy = c.a;
        c.c(null, "api/video/sys/getUserCfg", new CommonNetWorkUtils$queryUserSysConfig$1(null), new CommonNetWorkUtils$queryUserSysConfig$2(null));
    }

    public static void k(String str) {
        if (str != null) {
            Lazy lazy = c.a;
            c.c(null, "api/video/user/reportAAA", null, new CommonNetWorkUtils$requestADConfig$1$1(str, null));
        }
    }

    public static void l() {
        com.fingerprintjs.android.fingerprint.a.b(com.fingerprintjs.android.fingerprint.b.a(AppConfig.INSTANCE.getApplication()), Fingerprinter$Version.V_5, StabilityLevel.STABLE, new a());
    }

    public static void m() {
        dq8 dq8VarB = eq8.a.b();
        Lazy lazy = c.a;
        c.c(null, "api/video/hall/redPoint", new CommonNetWorkUtils$updateMsgRedPoint$1(null), new CommonNetWorkUtils$updateMsgRedPoint$2(dq8VarB, null));
    }

    public static void n(gg9 gg9Var) {
        lf8 lf8Var = lf8.a;
        lf8.a();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Lazy lazy = c.a;
        c.c(null, "api/video/user/userLogout,api/video/user/userLogin", new CommonNetWorkUtils$userLogout$1(gg9Var, ref$BooleanRef, null), new CommonNetWorkUtils$userLogout$2(ref$BooleanRef, gg9Var, null));
    }

    public final void e(zi1 zi1Var, boolean z) {
        ((aj1) zi1Var).e0(Boolean.valueOf(z));
        synchronized (this) {
            try {
                if (b == zi1Var) {
                    b = null;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:14:0x001d A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x000b, B:14:0x001d), top: B:44:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    /* JADX WARN: Code duplicated, block: B:48:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, aj1, zi1] */
    public final void g(HashMap map, boolean z, Function1 function1) {
        Throwable th;
        T t;
        boolean z2;
        zi1 zi1Var;
        Object objH;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (this) {
            try {
                xh5 xh5Var = b;
                if (xh5Var == null) {
                    t = 0;
                    if (t != 0) {
                        ref$ObjectRef.element = t;
                        z2 = false;
                    } else {
                        ?? aj1Var = new aj1();
                        ref$ObjectRef.element = aj1Var;
                        b = aj1Var;
                        z2 = true;
                    }
                    Unit unit = Unit.a;
                    zi1Var = (zi1) ref$ObjectRef.element;
                    if (function1 != null) {
                        Lazy lazy = c.a;
                        c.c(null, null, null, new CommonNetWorkUtils$observeLoginResult$1(zi1Var, function1, null));
                    }
                    if (z2) {
                        px8 px8Var = Result.Companion;
                        Lazy lazy2 = c.a;
                        objH = Result.m806constructorimpl(c.c(null, "api/video/user/userLogin", new CommonNetWorkUtils$login$2$1(ref$ObjectRef, this, null), new CommonNetWorkUtils$login$2$2(map, this, ref$ObjectRef, z, null)));
                        if (Result.m809exceptionOrNullimpl(objH) == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                try {
                    if (((kotlinx.coroutines.d) xh5Var).isActive()) {
                        t = xh5Var;
                    } else {
                        t = 0;
                    }
                    if (t != 0) {
                        ref$ObjectRef.element = t;
                        z2 = false;
                    } else {
                        try {
                            ?? aj1Var2 = new aj1();
                            ref$ObjectRef.element = aj1Var2;
                            b = aj1Var2;
                            z2 = true;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    Unit unit2 = Unit.a;
                    zi1Var = (zi1) ref$ObjectRef.element;
                    if (function1 != null) {
                        Lazy lazy3 = c.a;
                        c.c(null, null, null, new CommonNetWorkUtils$observeLoginResult$1(zi1Var, function1, null));
                    }
                    if (z2) {
                        return;
                    }
                    try {
                        px8 px8Var2 = Result.Companion;
                        Lazy lazy4 = c.a;
                        objH = Result.m806constructorimpl(c.c(null, "api/video/user/userLogin", new CommonNetWorkUtils$login$2$1(ref$ObjectRef, this, null), new CommonNetWorkUtils$login$2$2(map, this, ref$ObjectRef, z, null)));
                    } catch (Throwable th3) {
                        px8 px8Var3 = Result.Companion;
                        objH = y02.h(th3);
                    }
                    if (Result.m809exceptionOrNullimpl(objH) == null && ((kotlinx.coroutines.d) ((zi1) ref$ObjectRef.element)).isActive()) {
                        a.e((zi1) ref$ObjectRef.element, false);
                        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_TIMEOUT).post("");
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            throw th;
        }
    }
}
