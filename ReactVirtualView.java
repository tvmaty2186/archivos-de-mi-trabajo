package com.facebook.react.views.virtual.view;

import android.graphics.Rect;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import com.newleaf.app.android.victor.R;
import defpackage.d12;
import defpackage.dm8;
import defpackage.do3;
import defpackage.em8;
import defpackage.fk8;
import defpackage.hh8;
import defpackage.j2b;
import defpackage.jib;
import defpackage.l2c;
import defpackage.qba;
import defpackage.rj8;
import defpackage.rv;
import defpackage.vk8;
import defpackage.xi3;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010+\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/facebook/react/views/virtual/view/ReactVirtualView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/ViewGroup;", "getParentScrollView", "()Landroid/view/ViewGroup;", "Lcom/facebook/react/views/virtual/VirtualViewMode;", "v", "Lcom/facebook/react/views/virtual/VirtualViewMode;", "getMode$ReactAndroid_release", "()Lcom/facebook/react/views/virtual/VirtualViewMode;", "setMode$ReactAndroid_release", "(Lcom/facebook/react/views/virtual/VirtualViewMode;)V", "mode", "Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "w", "Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "getRenderState$ReactAndroid_release", "()Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "setRenderState$ReactAndroid_release", "(Lcom/facebook/react/views/virtual/VirtualViewRenderState;)V", "renderState", "Ljib;", "x", "Ljib;", "getModeChangeEmitter$ReactAndroid_release", "()Ljib;", "setModeChangeEmitter$ReactAndroid_release", "(Ljib;)V", "modeChangeEmitter", "", "y", "D", "getPrerenderRatio$ReactAndroid_release", "()D", "setPrerenderRatio$ReactAndroid_release", "(D)V", "prerenderRatio", "", "z", "Z", "getDebugLogEnabled$ReactAndroid_release", "()Z", "debugLogEnabled", "", "getNativeId$ReactAndroid_release", "()Ljava/lang/String;", "nativeId", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactVirtualView extends ReactViewGroup implements View.OnLayoutChangeListener {
    public static final /* synthetic */ int K = 0;
    public final double A;
    public final dm8 B;
    public ViewGroup C;
    public final Rect D;
    public final Rect E;
    public final Rect F;
    public final Rect G;
    public int H;
    public int I;
    public boolean J;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public VirtualViewMode mode;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public VirtualViewRenderState renderState;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public jib modeChangeEmitter;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public double prerenderRatio;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final boolean debugLogEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactVirtualView(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.renderState = VirtualViewRenderState.Unknown;
        rj8 rj8Var = d12.c;
        this.prerenderRatio = rj8Var.virtualViewPrerenderRatio();
        this.debugLogEnabled = rj8Var.enableVirtualViewDebugFeatures();
        this.A = rj8Var.virtualViewHysteresisRatio();
        this.B = rj8Var.enableVirtualViewWindowFocusDetection() ? new dm8(this, 0) : null;
        this.D = new Rect();
        this.E = new Rect();
        this.F = new Rect();
        this.G = new Rect();
    }

    private final ViewGroup getParentScrollView() {
        return t(true);
    }

    public static boolean s(Rect rect, Rect rect2) {
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, defpackage.hh8
    public final void g(Set set) {
        if (get_removeClippedSubviews$ReactAndroid_release()) {
            if (this.C == null) {
                super.g(set);
                return;
            }
            Rect clippingRect = getClippingRect();
            if (clippingRect == null) {
                j2b.h("Required value was null.");
                return;
            }
            ViewParent viewParent = this.C;
            if (viewParent == null) {
                j2b.h("Required value was null.");
                return;
            }
            hh8 hh8Var = (hh8) viewParent;
            if (d12.c.enableVirtualViewClippingWithoutScrollViewClipping()) {
                if (hh8Var.get_removeClippedSubviews()) {
                    hh8Var.f(clippingRect);
                } else {
                    ((View) hh8Var).getDrawingRect(clippingRect);
                }
            } else {
                if (!hh8Var.get_removeClippedSubviews()) {
                    super.g(set);
                    return;
                }
                hh8Var.f(clippingRect);
            }
            Rect rect = this.E;
            clippingRect.intersect(rect);
            clippingRect.offset(-rect.left, -rect.top);
            Rect rect2 = this.G;
            if (Intrinsics.b(rect2, clippingRect)) {
                return;
            }
            o(clippingRect, set);
            rect2.set(clippingRect);
        }
    }

    /* JADX INFO: renamed from: getDebugLogEnabled$ReactAndroid_release, reason: from getter */
    public final boolean getDebugLogEnabled() {
        return this.debugLogEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: getMode$ReactAndroid_release, reason: from getter */
    public final VirtualViewMode getMode() {
        return this.mode;
    }

    @Nullable
    /* JADX INFO: renamed from: getModeChangeEmitter$ReactAndroid_release, reason: from getter */
    public final jib getModeChangeEmitter() {
        return this.modeChangeEmitter;
    }

    @Nullable
    public final String getNativeId$ReactAndroid_release() {
        Object tag = getTag(R.id.view_tag_native_id);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: getPrerenderRatio$ReactAndroid_release, reason: from getter */
    public final double getPrerenderRatio() {
        return this.prerenderRatio;
    }

    @NotNull
    /* JADX INFO: renamed from: getRenderState$ReactAndroid_release, reason: from getter */
    public final VirtualViewRenderState getRenderState() {
        return this.renderState;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public final void l() {
        vk8.n(this);
        vk8.m(this);
        t(false);
        this.mode = null;
        this.modeChangeEmitter = null;
        this.D.setEmpty();
        this.C = null;
        this.H = 0;
        this.I = 0;
        this.J = false;
        this.G.setEmpty();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup parentScrollView = getParentScrollView();
        if (parentScrollView != null) {
            this.J = true;
            vk8.a.add(new WeakReference(this));
            vk8.b.add(new WeakReference(this));
        } else {
            parentScrollView = null;
        }
        this.C = parentScrollView;
        if (getDebugLogEnabled()) {
            xi3.o("ReactVirtualView:onAttachedToWindow", " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
        }
        dm8 dm8Var = this.B;
        if (dm8Var != null) {
            getViewTreeObserver().addOnWindowFocusChangeListener(dm8Var);
        }
        r(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vk8.n(this);
        vk8.m(this);
        dm8 dm8Var = this.B;
        if (dm8Var != null) {
            getViewTreeObserver().removeOnWindowFocusChangeListener(dm8Var);
        }
        t(false);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (z) {
            this.J = true;
            r(false);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.J = (!this.J && i6 == i2 && i7 == i3) ? false : true;
        r(true);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        r(true);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01a3  */
    public final void r(boolean z) {
        ViewGroup viewGroup;
        boolean zS;
        VirtualViewMode virtualViewMode;
        if (this.modeChangeEmitter == null || (viewGroup = this.C) == null) {
            return;
        }
        if (this.J) {
            this.H = 0;
            this.I = 0;
            this.J = false;
            for (ViewParent parent = getParent(); parent != null && !parent.equals(viewGroup); parent = parent.getParent()) {
                if (parent instanceof View) {
                    View view = (View) parent;
                    this.H = view.getLeft() + this.H;
                    this.I = view.getTop() + this.I;
                }
            }
        }
        int left = getLeft() + this.H;
        int top = getTop() + this.I;
        int right = getRight() + this.H;
        int bottom = getBottom() + this.I;
        Rect rect = this.E;
        rect.set(left, top, right, bottom);
        Rect rect2 = this.F;
        viewGroup.getDrawingRect(rect2);
        int iHeight = rect2.height();
        int iWidth = rect2.width();
        if ((rect.width() == 0 && rect.height() == 0) || rect2.isEmpty()) {
            if (getDebugLogEnabled()) {
                String strJ = do3.j("empty rects target=", rect.toShortString(), " threshold=", rect2.toShortString());
                xi3.o("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) strJ) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                return;
            }
            return;
        }
        g(null);
        if (z) {
            Rect rect3 = this.D;
            if (!rect3.isEmpty() && rect3.equals(rect)) {
                if (getDebugLogEnabled()) {
                    xi3.o("ReactVirtualView:dispatchOnModeChangeIfNeeded", "no rect change [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                    return;
                }
                return;
            }
            rect3.set(rect);
        }
        if (s(rect, rect2)) {
            virtualViewMode = (this.B == null || hasWindowFocus()) ? VirtualViewMode.Visible : VirtualViewMode.Prerender;
        } else {
            double d = this.prerenderRatio;
            if (d > 0.0d) {
                rect2.inset((int) (((double) (-iWidth)) * d), (int) (((double) (-iHeight)) * d));
                zS = s(rect, rect2);
            } else {
                zS = false;
            }
            if (zS) {
                virtualViewMode = VirtualViewMode.Prerender;
            } else {
                VirtualViewMode virtualViewMode2 = this.mode;
                if (virtualViewMode2 != null) {
                    double d2 = this.A;
                    if (d2 > 0) {
                        rect2.inset((int) (((double) (-iWidth)) * d2), (int) (((double) (-iHeight)) * d2));
                        if (s(rect, rect2)) {
                            if (getDebugLogEnabled()) {
                                int id = getId();
                                String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
                                xi3.o("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) ("hysteresis, mode=" + virtualViewMode2)) + " [" + id + "][" + nativeId$ReactAndroid_release + "]");
                            }
                            virtualViewMode = virtualViewMode2;
                        } else {
                            virtualViewMode = VirtualViewMode.Hidden;
                            rect2.setEmpty();
                        }
                    } else {
                        virtualViewMode = VirtualViewMode.Hidden;
                        rect2.setEmpty();
                    }
                } else {
                    virtualViewMode = VirtualViewMode.Hidden;
                    rect2.setEmpty();
                }
            }
        }
        if (getDebugLogEnabled()) {
            String str = "mode=" + this.mode + " target=" + rect.toShortString() + " threshold=" + rect2.toShortString();
            xi3.o("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
        }
        VirtualViewMode virtualViewMode3 = this.mode;
        if (virtualViewMode == virtualViewMode3) {
            return;
        }
        this.mode = virtualViewMode;
        if (getDebugLogEnabled()) {
            int id2 = getId();
            String nativeId$ReactAndroid_release2 = getNativeId$ReactAndroid_release();
            xi3.o("ReactVirtualView:Mode change", ((Object) (virtualViewMode3 + "->" + virtualViewMode)) + " [" + id2 + "][" + nativeId$ReactAndroid_release2 + "]");
        }
        Trace.beginSection(rv.r0("VirtualView::mode change " + virtualViewMode3 + " -> " + virtualViewMode + ", nativeID=" + getNativeId$ReactAndroid_release()));
        int i2 = em8.$EnumSwitchMapping$0[virtualViewMode.ordinal()];
        if (i2 == 1) {
            VirtualViewRenderState virtualViewRenderState = this.renderState;
            if (virtualViewRenderState == VirtualViewRenderState.Unknown) {
                VirtualViewMode virtualViewMode4 = VirtualViewMode.Visible;
                jib jibVar = this.modeChangeEmitter;
                if (jibVar != null) {
                    jibVar.a(virtualViewMode4, rect, rect2, true);
                }
            } else if (virtualViewMode3 != VirtualViewMode.Prerender || virtualViewRenderState != VirtualViewRenderState.Rendered) {
                VirtualViewMode virtualViewMode5 = VirtualViewMode.Visible;
                jib jibVar2 = this.modeChangeEmitter;
                if (jibVar2 != null) {
                    jibVar2.a(virtualViewMode5, rect, rect2, true);
                }
            }
        } else if (i2 != 2) {
            if (i2 != 3) {
                l2c.g();
                return;
            }
            VirtualViewMode virtualViewMode6 = VirtualViewMode.Hidden;
            jib jibVar3 = this.modeChangeEmitter;
            if (jibVar3 != null) {
                jibVar3.a(virtualViewMode6, rect, rect2, false);
            }
        } else if (virtualViewMode3 != VirtualViewMode.Visible) {
            VirtualViewMode virtualViewMode7 = VirtualViewMode.Prerender;
            jib jibVar4 = this.modeChangeEmitter;
            if (jibVar4 != null) {
                jibVar4.a(virtualViewMode7, rect, rect2, false);
            }
        }
        Trace.endSection();
    }

    public final void setMode$ReactAndroid_release(@Nullable VirtualViewMode virtualViewMode) {
        this.mode = virtualViewMode;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(@Nullable jib jibVar) {
        this.modeChangeEmitter = jibVar;
    }

    public final void setPrerenderRatio$ReactAndroid_release(double d) {
        this.prerenderRatio = d;
    }

    public final void setRenderState$ReactAndroid_release(@NotNull VirtualViewRenderState virtualViewRenderState) {
        virtualViewRenderState.getClass();
        this.renderState = virtualViewRenderState;
    }

    public final ViewGroup t(boolean z) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ReactScrollView) {
                return (ViewGroup) parent;
            }
            if (parent instanceof ReactHorizontalScrollView) {
                return (ViewGroup) parent;
            }
            if (parent instanceof fk8) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }
}
