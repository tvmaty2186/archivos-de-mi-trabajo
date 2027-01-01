package com.facebook.react.runtime;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import com.facebook.react.b;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.f;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.UIManagerModule;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.a0b;
import defpackage.ar1;
import defpackage.as0;
import defpackage.b8a;
import defpackage.cf;
import defpackage.cl8;
import defpackage.ds8;
import defpackage.ee6;
import defpackage.f82;
import defpackage.ih2;
import defpackage.ij6;
import defpackage.jd7;
import defpackage.jh2;
import defpackage.jr0;
import defpackage.js1;
import defpackage.k05;
import defpackage.le1;
import defpackage.li8;
import defpackage.mi8;
import defpackage.mu8;
import defpackage.ni8;
import defpackage.oi8;
import defpackage.ou8;
import defpackage.ox2;
import defpackage.pcc;
import defpackage.pj8;
import defpackage.qr8;
import defpackage.ri8;
import defpackage.s62;
import defpackage.si8;
import defpackage.w7a;
import defpackage.wd0;
import defpackage.yi8;
import defpackage.yz0;
import defpackage.yz7;
import defpackage.yzb;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lcom/facebook/react/f;", "", "message", "", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "format", "", "quality", "captureScreenshot", "(Ljava/lang/String;I)Ljava/lang/String;", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "vi8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactHostImpl implements f {
    public static final AtomicInteger z = new AtomicInteger(0);
    public final Application a;
    public final DefaultReactHostDelegate b;
    public final ComponentFactory c;
    public final Executor d;
    public final Executor e;
    public final jh2 f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final as0 f937i;
    public ReactInstance j;
    public final as0 k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final a0b n;
    public final ee6 o;
    public ri8 p;
    public f82 q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public ReactHostInspectorTarget t;
    public FrameTimingsObserver u;
    public volatile boolean v;
    public b8a w;
    public b8a x;
    public b8a y;

    public ReactHostImpl(Application application, DefaultReactHostDelegate defaultReactHostDelegate, ComponentFactory componentFactory) {
        pcc pccVar = jr0.g;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        b8a b8aVar = b8a.g;
        this.a = application;
        this.b = defaultReactHostDelegate;
        this.c = componentFactory;
        this.d = executorServiceNewSingleThreadExecutor;
        this.e = pccVar;
        new yi8(this);
        application.getApplicationContext().getClass();
        this.f = new qr8();
        this.g = new b(application);
        this.f936h = new HashSet();
        b8a b8aVar2 = b8a.g;
        this.f937i = new as0(ds8.j(null));
        this.k = new as0(null);
        int andIncrement = z.getAndIncrement();
        this.l = new AtomicReference();
        this.m = new AtomicReference(new WeakReference(null));
        a0b a0bVar = new a0b(andIncrement, 6);
        this.n = a0bVar;
        this.o = new ee6(a0bVar);
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
    }

    @ox2
    private final String captureScreenshot(String format, int quality) {
        Window window;
        Bitmap.CompressFormat compressFormat;
        Activity activityB = b();
        if (activityB == null || (window = activityB.getWindow()) == null) {
            return null;
        }
        View rootView = window.getDecorView().getRootView();
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        rootView.draw(new Canvas(bitmapCreateBitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Intrinsics.b(format, "jpeg")) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else if (Intrinsics.b(format, "webp")) {
            compressFormat = Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
        } else {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        if (quality < 0 || quality >= 101) {
            quality = 80;
        }
        bitmapCreateBitmap.compress(compressFormat, quality, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    @ox2
    private final Map<String, String> getHostMetadata() {
        return k05.c(this.a);
    }

    @ox2
    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        url.getClass();
        listener.getClass();
        try {
            mu8 mu8Var = new mu8();
            mu8Var.h(url);
            ou8 ou8VarB = mu8Var.b();
            jd7 jd7Var = ih2.a;
            jd7Var.getClass();
            new RealCall(jd7Var, ou8VarB, false).enqueue(new cf(listener, 6));
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: ".concat(url));
        }
    }

    @ox2
    private final void setPausedInDebuggerMessage(String message) {
        jh2 jh2Var = this.f;
        if (message == null) {
            jh2Var.getClass();
        } else {
            new s62(this);
            jh2Var.getClass();
        }
    }

    public final void a(String str, String str2, WritableNativeArray writableNativeArray) {
        str.getClass();
        str2.getClass();
        writableNativeArray.getClass();
        StringBuilder sb = new StringBuilder("callFunctionOnModule(\"");
        sb.append(str);
        String strQ = ij6.q(sb, "\", \"", str2, "\")");
        wd0 wd0Var = new wd0(str, 21, str2, writableNativeArray);
        b8a b8aVar = b8a.g;
        ((b8a) this.f937i.a()).g(new si8(this, strQ, wd0Var, 1), jr0.f3418h);
    }

    public final Activity b() {
        return (Activity) this.l.get();
    }

    public final ReactContext c() {
        return (ReactContext) this.k.b();
    }

    public final NativeModule d(Class cls) {
        pj8 pj8Var;
        cls.getClass();
        if (cls.equals(UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.j;
        if (reactInstance == null || (pj8Var = (pj8) cls.getAnnotation(pj8.class)) == null) {
            return null;
        }
        return reactInstance.d(pj8Var.name());
    }

    public final b8a e(String str, Exception exc) {
        Object objA;
        Executor executor = this.d;
        Executor executor2 = this.e;
        String str2 = "getOrCreateDestroyTask()";
        a0b a0bVar = this.n;
        a0bVar.e("getOrCreateDestroyTask()", null);
        i(exc, "getOrCreateDestroyTask()", str);
        b8a b8aVar = this.y;
        if (b8aVar != null) {
            return b8aVar;
        }
        le1 le1Var = new le1(this, "Destroy", str, str2, 4);
        a0bVar.e("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        as0 as0Var = this.f937i;
        synchronized (as0Var) {
            objA = as0Var.a();
            as0Var.d();
        }
        int i2 = 0;
        b8a b8aVarA = ((b8a) objA).b(new mi8(this, le1Var, str, i2), executor2).b(new ni8(le1Var, this, i2), executor).b(new mi8(le1Var, this, str), executor2).b(new ni8(le1Var, this, 1), executor).a(new oi8(this, str, 0), jr0.f3418h);
        this.y = b8aVarA;
        return b8aVarA;
    }

    public final b8a f(String str) {
        Object objA;
        Executor executor = this.e;
        Executor executor2 = this.d;
        String str2 = "getOrCreateReloadTask()";
        a0b a0bVar = this.n;
        a0bVar.e("getOrCreateReloadTask()", null);
        i(null, "getOrCreateReloadTask()", str);
        b8a b8aVar = this.x;
        if (b8aVar != null) {
            return b8aVar;
        }
        le1 le1Var = new le1(this, "Reload", str, str2, 4);
        a0bVar.e("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        as0 as0Var = this.f937i;
        synchronized (as0Var) {
            objA = as0Var.a();
            as0Var.d();
        }
        int i2 = 2;
        b8a b8aVarB = ((b8a) objA).b(new mi8(this, le1Var, str, i2), executor).b(new ni8(le1Var, this, i2), executor2).b(new ni8(le1Var, this, 3), executor).b(new ni8(le1Var, this, 4), executor2).b(new ni8(le1Var, this, 5), executor2).b(new oi8(this, str, 2), executor2);
        this.x = b8aVarB;
        return b8aVarB;
    }

    public final void g(Exception exc) {
        exc.getClass();
        this.n.e(yz0.h("handleHostException(message = \"", exc.getMessage(), "\")"), null);
        DefaultReactHostDelegate defaultReactHostDelegate = this.b;
        defaultReactHostDelegate.getClass();
        defaultReactHostDelegate.d.invoke(exc);
    }

    public final boolean h(Class cls) {
        cls.getClass();
        ReactInstance reactInstance = this.j;
        if (reactInstance != null) {
            cls.getClass();
            pj8 pj8Var = (pj8) cls.getAnnotation(pj8.class);
            if (pj8Var != null) {
                return reactInstance.b.hasModule(pj8Var.name());
            }
        }
        return false;
    }

    public final void i(Exception exc, String str, String str2) {
        String strH = yz0.h("raiseSoftException(", str, ")");
        this.n.e(strH, str2);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(js1.i(strH, ": ", str2), exc));
    }

    public final void j(Activity activity) {
        this.l.set(activity);
        if (activity != null) {
            this.m.set(new WeakReference(activity));
        }
    }

    public final void k(String str, ReactInstance reactInstance) {
        this.n.e(str, "Stopping all React Native surfaces");
        synchronized (this.f936h) {
            try {
                for (cl8 cl8Var : this.f936h) {
                    reactInstance.h(cl8Var);
                    UiThreadUtil.runOnUiThread(new yz7(cl8Var, 7));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.t;
                boolean z2 = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z2 = true;
                }
                yzb.e(z2, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    public final b8a m(final int i2) {
        b8a b8aVar = this.x;
        a0b a0bVar = this.n;
        if (b8aVar != null) {
            a0bVar.e("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return b8aVar;
        }
        b8a b8aVar2 = this.y;
        if (b8aVar2 != null) {
            if (i2 < 4) {
                a0bVar.e("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i2 + ").");
                ar1 ar1Var = new ar1() { // from class: ui8
                    @Override // defpackage.ar1
                    public final Object a(b8a b8aVar3) {
                        AtomicInteger atomicInteger = ReactHostImpl.z;
                        return this.a.m(i2 + 1);
                    }
                };
                Executor executor = this.d;
                executor.getClass();
                return b8aVar2.b(new w7a(ar1Var, 1), executor);
            }
            i(null, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.");
        }
        a0bVar.e("getOrCreateReactInstanceTask()", null);
        return (b8a) this.f937i.c(new li8(this, 0));
    }
}
