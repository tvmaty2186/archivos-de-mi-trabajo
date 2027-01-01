package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactSurfaceView;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cl8 {
    public final SurfaceHandlerBinding a;
    public Context b;
    public final AtomicReference c;
    public final AtomicReference d;

    public cl8(Context context, String str, Bundle bundle) {
        context.getClass();
        str.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = new SurfaceHandlerBinding(str);
        this.a = surfaceHandlerBinding;
        this.b = context;
        NativeMap nativeMap = null;
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
        if (bundle != null) {
            Object objFromBundle = Arguments.fromBundle(bundle);
            objFromBundle.getClass();
            nativeMap = (NativeMap) objFromBundle;
        }
        surfaceHandlerBinding.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
        boolean z = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
        boolean zA = f94.A(context);
        d94.y(context);
        surfaceHandlerBinding.f(iMakeMeasureSpec, iMakeMeasureSpec2, 0, 0, z, zA, d94.v().density);
    }

    public final void a(ReactHostImpl reactHostImpl) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.d;
            if (atomicReference.compareAndSet(null, reactHostImpl)) {
                return;
            }
        } while (atomicReference.get() == null);
        j2b.h("This surface is already attached to a host!");
    }

    public final void b(ReactSurfaceView reactSurfaceView) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.c;
            if (atomicReference.compareAndSet(null, reactSurfaceView)) {
                Context context = reactSurfaceView.getContext();
                context.getClass();
                this.b = context;
                return;
            }
        } while (atomicReference.get() == null);
        j2b.h("Trying to call ReactSurface.attachView(), but the view is already attached.");
    }

    public final ReactHostImpl c() {
        return (ReactHostImpl) this.d.get();
    }

    public final ReactSurfaceView d() {
        return (ReactSurfaceView) this.c.get();
    }

    public final b8a e() {
        if (this.c.get() == null) {
            b8a b8aVar = b8a.g;
            return ds8.i(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
        }
        ReactHostImpl reactHostImplC = c();
        if (reactHostImplC == null) {
            b8a b8aVar2 = b8a.g;
            return ds8.i(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached."));
        }
        String strK = ij6.k(this.a.c(), "startSurface(surfaceId = ", ")");
        reactHostImplC.n.e(strK, "Schedule");
        reactHostImplC.n.e("attachSurface(surfaceId = " + this.a.c() + ")", null);
        synchronized (reactHostImplC.f936h) {
            reactHostImplC.f936h.add(this);
        }
        Executor executor = reactHostImplC.d;
        int i2 = 0;
        ji8 ji8Var = new ji8(reactHostImplC, strK, this, i2);
        b8a b8aVar3 = b8a.g;
        return ds8.h(new qi8(reactHostImplC, 1), executor).g(new si8(reactHostImplC, strK, ji8Var, i2), executor);
    }

    public final b8a f() {
        ReactHostImpl reactHostImplC = c();
        if (reactHostImplC == null) {
            b8a b8aVar = b8a.g;
            return ds8.i(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached."));
        }
        String strK = ij6.k(this.a.c(), "stopSurface(surfaceId = ", ")");
        reactHostImplC.n.e(strK, "Schedule");
        reactHostImplC.n.e("detachSurface(surfaceId = " + this.a.c() + ")", null);
        synchronized (reactHostImplC.f936h) {
            reactHostImplC.f936h.remove(this);
        }
        int i2 = 1;
        return ((b8a) reactHostImplC.f937i.a()).g(new si8(reactHostImplC, strK, new ji8(reactHostImplC, strK, this, i2), i2), reactHostImplC.d).b(new pi8(i2), jr0.f3418h);
    }

    public final synchronized void g(int i2, int i3, int i4, int i5) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.a;
        Context context = this.b;
        context.getClass();
        boolean z = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
        boolean zA = f94.A(this.b);
        d94.y(this.b);
        surfaceHandlerBinding.f(i2, i3, i4, i5, z, zA, d94.v().density);
    }
}
