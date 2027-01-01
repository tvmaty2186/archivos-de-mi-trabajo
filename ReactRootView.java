package com.facebook.react;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.facebook.g0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.newleaf.app.android.victor.R;
import defpackage.d12;
import defpackage.d94;
import defpackage.e94;
import defpackage.fk8;
import defpackage.h09;
import defpackage.jr0;
import defpackage.kd4;
import defpackage.l55;
import defpackage.mq5;
import defpackage.nk;
import defpackage.rv;
import defpackage.xi3;
import defpackage.yzb;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ReactRootView extends FrameLayout implements h09, fk8 {
    public Bundle a;
    public m b;
    public int c;
    public boolean d;
    public boolean e;
    public final e f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f931i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final AtomicInteger o;

    public ReactRootView(Context context) {
        super(context);
        this.c = 0;
        this.f = new e();
        this.g = false;
        this.f930h = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f931i = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.j = 0;
        this.k = 0;
        this.l = Integer.MIN_VALUE;
        this.m = Integer.MIN_VALUE;
        this.n = 1;
        this.o = new AtomicInteger(0);
        i();
    }

    private m getCustomGlobalLayoutListener() {
        if (this.b == null) {
            this.b = new m(this);
        }
        return this.b;
    }

    @Override // defpackage.h09
    public void a(ViewGroup viewGroup, MotionEvent motionEvent) {
        if (g() && j()) {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
        } else {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        }
    }

    @Override // defpackage.h09
    public void b(ViewGroup viewGroup, MotionEvent motionEvent) {
        if (g() && j()) {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
        } else {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        }
    }

    public final void c() {
        Trace.beginSection(rv.r0("attachToReactInstanceManager"));
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new IllegalViewOperationException("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (this.d) {
                ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
                Trace.endSection();
            } else {
                this.d = true;
                yzb.f(null);
                throw null;
            }
        } catch (Throwable th) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Trace.endSection();
            throw th;
        }
    }

    public void d(MotionEvent motionEvent, boolean z) {
        if (!g() || !j()) {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        } else if (ReactFeatureFlags.dispatchPointerEvents) {
            xi3.o("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            f(e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!g() || !j()) {
            xi3.o("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            e eVar = this.f;
            eVar.getClass();
            keyEvent.getClass();
            int keyCode = keyEvent.getKeyCode();
            int action = keyEvent.getAction();
            if (action == 1 || action == 0) {
                Map map = e.b;
                if (map.containsKey(Integer.valueOf(keyCode))) {
                    e.a(currentReactContext, (String) map.get(Integer.valueOf(keyCode)), eVar.a, action);
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        BlendMode blendModeA;
        if (Build.VERSION.SDK_INT >= 29 && e94.x(getId()) == 2 && nk.m(this)) {
            blendModeA = g0.a(view.getTag(R.id.mix_blend_mode));
            if (blendModeA != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendModeA);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            blendModeA = null;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j);
        if (blendModeA != null) {
            canvas2.restore();
        }
        return zDrawChild;
    }

    public void e(MotionEvent motionEvent) {
        if (g() && j()) {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
        } else {
            xi3.o("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        }
    }

    public void f(StackOverflowError stackOverflowError) {
        if (!g()) {
            kd4.k(stackOverflowError);
        } else {
            getCurrentReactContext().handleException(new IllegalViewOperationException(stackOverflowError.getMessage(), this, stackOverflowError));
        }
    }

    public final void finalize() throws Throwable {
        super.finalize();
        yzb.e(!this.d, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    public boolean g() {
        return false;
    }

    @Nullable
    public Bundle getAppProperties() {
        return this.a;
    }

    @Nullable
    public ReactContext getCurrentReactContext() {
        return null;
    }

    public int getHeightMeasureSpec() {
        return this.f931i;
    }

    @Override // defpackage.fk8
    public String getJSModuleName() {
        yzb.f(null);
        return null;
    }

    @Nullable
    public g getReactInstanceManager() {
        return null;
    }

    @Override // defpackage.fk8
    public int getRootViewTag() {
        return this.c;
    }

    public AtomicInteger getState() {
        return this.o;
    }

    @Override // defpackage.fk8
    @Nullable
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // defpackage.fk8
    public int getUIManagerType() {
        return this.n;
    }

    public int getWidthMeasureSpec() {
        return this.f930h;
    }

    public boolean h() {
        return false;
    }

    public final void i() {
        setRootViewTag(mq5.D());
        setClipChildren(false);
        if (d12.c.enableFontScaleChangesUpdatingLayout()) {
            d94.x(getContext().getApplicationContext());
        }
    }

    public boolean j() {
        return this.d;
    }

    public final void k(String str, WritableMap writableMap) {
        if (h()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    public final void l(int i2, int i3, boolean z) {
        UIManager uIManagerZ;
        int i4;
        int i5;
        int i6;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!h()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            xi3.o("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean z2 = getUIManagerType() == 2;
        if (z2 && ((i6 = this.c) == 0 || i6 == -1)) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            xi3.f("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerZ = jr0.z(currentReactContext, getUIManagerType(), true)) != null) {
            if (z2) {
                Point pointK = l55.K(this);
                int i7 = pointK.x;
                i5 = pointK.y;
                i4 = i7;
            } else {
                i4 = 0;
                i5 = 0;
            }
            if (z || i4 != this.l || i5 != this.m) {
                uIManagerZ.updateRootLayoutSpecs(getRootViewTag(), i2, i3, i4, i5);
            }
            this.l = i4;
            this.m = i5;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (j()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (j()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        if (!g() || !j()) {
            xi3.o("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z, i2, rect);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            e eVar = this.f;
            eVar.getClass();
            int i3 = eVar.a;
            if (i3 != -1) {
                e.a(currentReactContext, "blur", i3, -1);
            }
            eVar.a = -1;
        }
        super.onFocusChanged(z, i2, rect);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        d(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        d(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e(motionEvent);
        d(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.g && getUIManagerType() == 2) {
            l(this.f930h, this.f931i, false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int iMax;
        int iMax2;
        Trace.beginSection(rv.r0("ReactRootView.onMeasure"));
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z = (i2 == this.f930h && i3 == this.f931i) ? false : true;
            this.f930h = i2;
            this.f931i = i3;
            int mode = View.MeasureSpec.getMode(i2);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    View childAt = getChildAt(i4);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i2);
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    View childAt2 = getChildAt(i5);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i3);
            }
            setMeasuredDimension(iMax, iMax2);
            this.g = true;
            if (h() && !j()) {
                c();
            } else if (z || this.j != iMax || this.k != iMax2) {
                l(this.f930h, this.f931i, true);
            }
            this.j = iMax;
            this.k = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e(motionEvent);
        d(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.e) {
            this.e = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.c);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!g() || !j()) {
            xi3.o("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            e eVar = this.f;
            eVar.getClass();
            view2.getClass();
            if (eVar.a != view2.getId()) {
                int i2 = eVar.a;
                if (i2 != -1) {
                    e.a(currentReactContext, "blur", i2, -1);
                }
                eVar.a = view2.getId();
                e.a(currentReactContext, "focus", view2.getId(), -1);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAppProperties(@Nullable Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.a = bundle;
        int i2 = this.c;
        if (i2 == 0 || i2 == -1) {
            return;
        }
        Trace.beginSection(rv.r0("ReactRootView.runApplication"));
        try {
            if (h() && j()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.g) {
                    l(this.f930h, this.f931i, true);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.e = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setIsFabric(boolean z) {
        this.n = z ? 2 : 1;
    }

    @Override // defpackage.fk8
    public void setRootViewTag(int i2) {
        this.c = i2;
    }

    public void setShouldLogContentAppeared(boolean z) {
        this.e = z;
    }

    public ViewGroup getRootViewGroup() {
        return this;
    }

    public void setEventListener(@Nullable n nVar) {
    }

    public ReactRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        this.f = new e();
        this.g = false;
        this.f930h = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f931i = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.j = 0;
        this.k = 0;
        this.l = Integer.MIN_VALUE;
        this.m = Integer.MIN_VALUE;
        this.n = 1;
        this.o = new AtomicInteger(0);
        i();
    }

    public ReactRootView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = 0;
        this.f = new e();
        this.g = false;
        this.f930h = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f931i = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.j = 0;
        this.k = 0;
        this.l = Integer.MIN_VALUE;
        this.m = Integer.MIN_VALUE;
        this.n = 1;
        this.o = new AtomicInteger(0);
        i();
    }
}
