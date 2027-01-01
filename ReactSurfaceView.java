package com.facebook.react.runtime;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.ReactRootView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.cl8;
import defpackage.h36;
import defpackage.mh5;
import defpackage.ph5;
import defpackage.rv;
import defpackage.xi3;
import java.util.Objects;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/runtime/ReactSurfaceView;", "Lcom/facebook/react/ReactRootView;", "", "isFabric", "", "setIsFabric", "(Z)V", "", "getUIManagerType", "()I", "", "getJSModuleName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/ReactContext;", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "Landroid/graphics/Point;", "getViewportOffset", "()Landroid/graphics/Point;", "viewportOffset", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactSurfaceView extends ReactRootView {
    public final cl8 p;
    public final ph5 q;
    public final mh5 r;
    public boolean s;
    public int t;
    public int u;

    public ReactSurfaceView(Context context, cl8 cl8Var) {
        super(context);
        this.p = cl8Var;
        this.q = new ph5(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.r = new mh5(this);
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    @Override // com.facebook.react.ReactRootView, defpackage.h09
    public final void a(ViewGroup viewGroup, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        cl8 cl8Var = this.p;
        ReactHostImpl reactHostImplC = cl8Var.c();
        if (reactHostImplC != null) {
            ReactInstance reactInstance = reactHostImplC.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = h36.f;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        ReactHostImpl reactHostImplC2 = cl8Var.c();
        this.q.c(motionEvent, eventDispatcher, reactHostImplC2 != null ? reactHostImplC2.c() : null);
        mh5 mh5Var = this.r;
        if (mh5Var != null) {
            mh5Var.f(viewGroup, motionEvent, eventDispatcher);
        }
    }

    @Override // com.facebook.react.ReactRootView, defpackage.h09
    public final void b(ViewGroup viewGroup, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        ReactHostImpl reactHostImplC = this.p.c();
        if (reactHostImplC != null) {
            ReactInstance reactInstance = reactHostImplC.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = h36.f;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        ph5 ph5Var = this.q;
        ph5Var.getClass();
        ph5Var.d = false;
        mh5 mh5Var = this.r;
        if (mh5Var != null) {
            mh5Var.a = -1;
        }
    }

    @Override // com.facebook.react.ReactRootView
    public final void d(MotionEvent motionEvent, boolean z) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        mh5 mh5Var = this.r;
        if (mh5Var == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                xi3.o("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        ReactHostImpl reactHostImplC = this.p.c();
        if (reactHostImplC != null) {
            ReactInstance reactInstance = reactHostImplC.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = h36.f;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher != null) {
            mh5Var.d(motionEvent, eventDispatcher, z);
        } else {
            xi3.o("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
        }
    }

    @Override // com.facebook.react.ReactRootView
    public final void e(MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        cl8 cl8Var = this.p;
        ReactHostImpl reactHostImplC = cl8Var.c();
        if (reactHostImplC != null) {
            ReactInstance reactInstance = reactHostImplC.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = h36.f;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            xi3.o("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
        } else {
            ReactHostImpl reactHostImplC2 = cl8Var.c();
            this.q.b(motionEvent, eventDispatcher, reactHostImplC2 != null ? reactHostImplC2.c() : null);
        }
    }

    @Override // com.facebook.react.ReactRootView
    public final void f(StackOverflowError stackOverflowError) {
        String string = Objects.toString(stackOverflowError.getMessage(), "");
        string.getClass();
        IllegalViewOperationException illegalViewOperationException = new IllegalViewOperationException(string, this, stackOverflowError);
        ReactHostImpl reactHostImplC = this.p.c();
        if (reactHostImplC == null) {
            throw illegalViewOperationException;
        }
        reactHostImplC.g(illegalViewOperationException);
    }

    @Override // com.facebook.react.ReactRootView
    public final boolean g() {
        cl8 cl8Var = this.p;
        if (cl8Var.c() == null) {
            return false;
        }
        ReactHostImpl reactHostImplC = cl8Var.c();
        return (reactHostImplC != null ? reactHostImplC.c() : null) != null;
    }

    @Override // com.facebook.react.ReactRootView
    @Nullable
    public ReactContext getCurrentReactContext() {
        ReactHostImpl reactHostImplC;
        cl8 cl8Var = this.p;
        if (cl8Var.c() == null || (reactHostImplC = cl8Var.c()) == null) {
            return null;
        }
        return reactHostImplC.c();
    }

    @Override // com.facebook.react.ReactRootView, defpackage.fk8
    @NotNull
    public String getJSModuleName() {
        return this.p.a.b();
    }

    @Override // com.facebook.react.ReactRootView, defpackage.fk8
    public int getUIManagerType() {
        return 2;
    }

    @Override // com.facebook.react.ReactRootView
    public final boolean h() {
        ReactHostImpl reactHostImplC;
        cl8 cl8Var = this.p;
        return (cl8Var.c() == null || (reactHostImplC = cl8Var.c()) == null || reactHostImplC.j == null) ? false : true;
    }

    @Override // com.facebook.react.ReactRootView
    public final boolean j() {
        return this.p.c() != null;
    }

    @Override // com.facebook.react.ReactRootView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.s && z) {
            Point viewportOffset = getViewportOffset();
            this.p.g(this.t, this.u, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // com.facebook.react.ReactRootView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size;
        int size2;
        rv.f("ReactSurfaceView.onMeasure");
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                iMax = Math.max(iMax, childAt.getPaddingRight() + childAt.getPaddingLeft() + childAt.getMeasuredWidth() + childAt.getLeft());
            }
            size = iMax;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int iMax2 = 0;
            for (int i5 = 0; i5 < childCount2; i5++) {
                View childAt2 = getChildAt(i5);
                iMax2 = Math.max(iMax2, childAt2.getPaddingBottom() + childAt2.getPaddingTop() + childAt2.getMeasuredHeight() + childAt2.getTop());
            }
            size2 = iMax2;
        } else {
            size2 = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, size2);
        this.s = true;
        this.t = i2;
        this.u = i3;
        Point viewportOffset = getViewportOffset();
        this.p.g(i2, i3, viewportOffset.x, viewportOffset.y);
        Trace.endSection();
    }

    @Override // com.facebook.react.ReactRootView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // com.facebook.react.ReactRootView
    public void setIsFabric(boolean isFabric) {
        super.setIsFabric(true);
    }
}
