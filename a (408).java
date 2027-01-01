package com.newleaf.app.android.victor.cmsrn.engine;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.facebook.react.f;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactSurfaceView;
import com.facebook.react.runtime.hermes.HermesInstance;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import defpackage.au0;
import defpackage.b46;
import defpackage.b72;
import defpackage.b8a;
import defpackage.cl8;
import defpackage.cu0;
import defpackage.cx0;
import defpackage.gz6;
import defpackage.h9c;
import defpackage.hb;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nb1;
import defpackage.ow2;
import defpackage.p26;
import defpackage.pa2;
import defpackage.px8;
import defpackage.r46;
import defpackage.tw0;
import defpackage.uw0;
import defpackage.vw0;
import defpackage.xw0;
import defpackage.y02;
import defpackage.yz7;
import defpackage.yzb;
import defpackage.zg0;
import defpackage.zn5;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final CMSReactActivity a;
    public final tw0 b;
    public final gz6 c = new gz6(9);
    public cu0 d;
    public final zn5 e;
    public final long f;
    public final ReactHostImpl g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cl8 f1920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1921i;
    public boolean j;
    public volatile boolean k;
    public volatile au0 l;
    public volatile String m;
    public h9c n;

    public a(CMSReactActivity cMSReactActivity, tw0 tw0Var) {
        this.a = cMSReactActivity;
        this.b = tw0Var;
        zn5 zn5Var = new zn5();
        this.e = zn5Var;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = xw0.a;
        String str = tw0Var.a;
        CMSReactEngine$2 cMSReactEngine$2 = new CMSReactEngine$2(this);
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        Context applicationContext = cMSReactActivity.getApplicationContext();
        applicationContext.getClass();
        ArrayList arrayList = new ArrayList(Arrays.asList(new r46(), new p26(), new nb1(1)));
        arrayList.addAll(emptyList);
        arrayList.add(new nb1(0));
        DefaultReactHostDelegate defaultReactHostDelegate = new DefaultReactHostDelegate(str, zn5Var, arrayList, new HermesInstance(HermesInstance.initHybrid(false)), cMSReactEngine$2, new b72(3));
        ComponentFactory componentFactory = new ComponentFactory();
        DefaultComponentsRegistry.register(componentFactory);
        this.g = new ReactHostImpl((Application) applicationContext, defaultReactHostDelegate, componentFactory);
        this.f = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(a aVar, f fVar, String str, Bundle bundle, ContinuationImpl continuationImpl) {
        CMSReactEngine$renderSurface$1 cMSReactEngine$renderSurface$1;
        cl8 cl8Var;
        aVar.getClass();
        if (continuationImpl instanceof CMSReactEngine$renderSurface$1) {
            cMSReactEngine$renderSurface$1 = (CMSReactEngine$renderSurface$1) continuationImpl;
            int i2 = cMSReactEngine$renderSurface$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cMSReactEngine$renderSurface$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cMSReactEngine$renderSurface$1 = new CMSReactEngine$renderSurface$1(aVar, continuationImpl);
            }
        } else {
            cMSReactEngine$renderSurface$1 = new CMSReactEngine$renderSurface$1(aVar, continuationImpl);
        }
        Object obj = cMSReactEngine$renderSurface$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cMSReactEngine$renderSurface$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            cl8 cl8Var2 = aVar.f1920h;
            if (cl8Var2 == null) {
                CMSReactActivity cMSReactActivity = aVar.a;
                ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
                reactHostImpl.getClass();
                str.getClass();
                cl8 cl8Var3 = new cl8(cMSReactActivity, str, bundle);
                ReactSurfaceView reactSurfaceView = new ReactSurfaceView(cMSReactActivity, cl8Var3);
                reactSurfaceView.setShouldLogContentAppeared(true);
                cl8Var3.b(reactSurfaceView);
                cl8Var3.a(reactHostImpl);
                aVar.f1920h = cl8Var3;
                cl8Var2 = cl8Var3;
            }
            b8a b8aVarE = cl8Var2.e();
            b8aVarE.getClass();
            cMSReactEngine$renderSurface$1.L$0 = SpillingKt.nullOutSpilledVariable(fVar);
            cMSReactEngine$renderSurface$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            cMSReactEngine$renderSurface$1.L$2 = SpillingKt.nullOutSpilledVariable(bundle);
            cMSReactEngine$renderSurface$1.L$3 = cl8Var2;
            cMSReactEngine$renderSurface$1.label = 1;
            if (d(b8aVarE, cMSReactEngine$renderSurface$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            cl8Var = cl8Var2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cl8Var = (cl8) cMSReactEngine$renderSurface$1.L$3;
            kotlin.b.b(obj);
        }
        ReactSurfaceView reactSurfaceViewD = cl8Var.d();
        if (reactSurfaceViewD == null) {
            zg0.p("ReactSurface.view is null after start()");
            return null;
        }
        if (reactSurfaceViewD.getChildCount() == 0) {
            reactSurfaceViewD.setOnHierarchyChangeListener(new vw0(aVar, 0));
            return reactSurfaceViewD;
        }
        h9c h9cVar = aVar.n;
        if (h9cVar == null) {
            return reactSurfaceViewD;
        }
        cx0 cx0Var = ((CMSReactActivity) h9cVar.b).I;
        if (cx0Var == null) {
            Intrinsics.h("pageState");
            throw null;
        }
        f0 f0Var = cx0Var.a;
        Boolean bool = Boolean.TRUE;
        f0Var.getClass();
        f0Var.k(null, bool);
        return reactSurfaceViewD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(a aVar, ContinuationImpl continuationImpl) {
        CMSReactEngine$resetAttemptState$1 cMSReactEngine$resetAttemptState$1;
        cl8 cl8Var;
        aVar.getClass();
        if (continuationImpl instanceof CMSReactEngine$resetAttemptState$1) {
            cMSReactEngine$resetAttemptState$1 = (CMSReactEngine$resetAttemptState$1) continuationImpl;
            int i2 = cMSReactEngine$resetAttemptState$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cMSReactEngine$resetAttemptState$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cMSReactEngine$resetAttemptState$1 = new CMSReactEngine$resetAttemptState$1(aVar, continuationImpl);
            }
        } else {
            cMSReactEngine$resetAttemptState$1 = new CMSReactEngine$resetAttemptState$1(aVar, continuationImpl);
        }
        Object obj = cMSReactEngine$resetAttemptState$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cMSReactEngine$resetAttemptState$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            aVar.f();
            cl8 cl8Var2 = aVar.f1920h;
            if (cl8Var2 != null) {
                b8a b8aVarF = cl8Var2.f();
                b8aVarF.getClass();
                cMSReactEngine$resetAttemptState$1.L$0 = cl8Var2;
                cMSReactEngine$resetAttemptState$1.I$0 = 0;
                cMSReactEngine$resetAttemptState$1.label = 1;
                if (d(b8aVarF, cMSReactEngine$resetAttemptState$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cl8Var = cl8Var2;
            }
            ((ConcurrentHashMap) aVar.c.b).clear();
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        cl8Var = (cl8) cMSReactEngine$resetAttemptState$1.L$0;
        kotlin.b.b(obj);
        cl8Var.getClass();
        UiThreadUtil.runOnUiThread(new yz7(cl8Var, 7));
        ((ConcurrentHashMap) aVar.c.b).clear();
        return Unit.a;
    }

    public static final cu0 c(a aVar, au0 au0Var, String str, hb hbVar) {
        aVar.f();
        Map mapH = kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c));
        yzb.F("rn_bundle_load_count", mapH);
        cu0 cu0Var = new cu0(str, mapH, hbVar);
        aVar.d = cu0Var;
        ReactMarker.addListener(cu0Var);
        return cu0Var;
    }

    public static Object d(b8a b8aVar, ContinuationImpl continuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        uw0 uw0Var = new uw0(zz0Var);
        b8a b8aVar2 = b8a.g;
        b8aVar.a(uw0Var, jr0.f3418h);
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
    }

    public final Object e(au0 au0Var, String str, Bundle bundle, Continuation continuation) {
        pa2 pa2Var = ow2.a;
        return ki1.S(b46.a, new CMSReactEngine$openInstalled$2(this, au0Var, str, bundle, null), continuation);
    }

    public final void f() {
        Object objH;
        cu0 cu0Var = this.d;
        if (cu0Var != null) {
            try {
                px8 px8Var = Result.Companion;
                ReactMarker.removeListener(cu0Var);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m805boximpl(objH);
        }
        this.d = null;
    }
}
