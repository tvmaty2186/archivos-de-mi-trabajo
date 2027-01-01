package com.facebook.react.views.virtual.viewexperimental;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import com.newleaf.app.android.victor.R;
import defpackage.cib;
import defpackage.d12;
import defpackage.dib;
import defpackage.do3;
import defpackage.fk8;
import defpackage.fm8;
import defpackage.hh8;
import defpackage.j2b;
import defpackage.jib;
import defpackage.l2c;
import defpackage.qba;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/View$OnLayoutChangeListener;", "Lcib;", "getScrollView", "()Lcib;", "Lcom/facebook/react/views/virtual/VirtualViewMode;", "v", "Lcom/facebook/react/views/virtual/VirtualViewMode;", "getMode$ReactAndroid_release", "()Lcom/facebook/react/views/virtual/VirtualViewMode;", "setMode$ReactAndroid_release", "(Lcom/facebook/react/views/virtual/VirtualViewMode;)V", "mode", "Ljib;", "w", "Ljib;", "getModeChangeEmitter$ReactAndroid_release", "()Ljib;", "setModeChangeEmitter$ReactAndroid_release", "(Ljib;)V", "modeChangeEmitter", "Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "x", "Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "getRenderState$ReactAndroid_release", "()Lcom/facebook/react/views/virtual/VirtualViewRenderState;", "setRenderState$ReactAndroid_release", "(Lcom/facebook/react/views/virtual/VirtualViewRenderState;)V", "renderState", "Landroid/graphics/Rect;", "B", "Landroid/graphics/Rect;", "getContainerRelativeRect", "()Landroid/graphics/Rect;", "containerRelativeRect", "", "getNativeId$ReactAndroid_release", "()Ljava/lang/String;", "nativeId", "getVirtualViewID", "virtualViewID", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactVirtualViewExperimental extends ReactViewGroup implements View.OnLayoutChangeListener {
    public final Rect A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Rect containerRelativeRect;
    public int C;
    public int D;
    public boolean E;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public VirtualViewMode mode;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public jib modeChangeEmitter;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public VirtualViewRenderState renderState;
    public cib y;
    public final Rect z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactVirtualViewExperimental(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.renderState = VirtualViewRenderState.Unknown;
        this.z = new Rect();
        this.A = new Rect();
        this.containerRelativeRect = new Rect();
    }

    private final cib getScrollView() {
        return t(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, defpackage.hh8
    public final void g(Set set) {
        if (get_removeClippedSubviews$ReactAndroid_release()) {
            if (this.y == null) {
                super.g(set);
                return;
            }
            Rect clippingRect$ReactAndroid_release = getClippingRect();
            if (clippingRect$ReactAndroid_release == null) {
                j2b.h("Required value was null.");
                return;
            }
            cib cibVar = this.y;
            if (cibVar == null) {
                j2b.h("Required value was null.");
                return;
            }
            hh8 hh8Var = (hh8) cibVar;
            if (d12.c.enableVirtualViewClippingWithoutScrollViewClipping()) {
                if (hh8Var.get_removeClippedSubviews()) {
                    hh8Var.f(clippingRect$ReactAndroid_release);
                } else {
                    ((View) hh8Var).getDrawingRect(clippingRect$ReactAndroid_release);
                }
            } else {
                if (!hh8Var.get_removeClippedSubviews()) {
                    super.g(set);
                    return;
                }
                hh8Var.f(clippingRect$ReactAndroid_release);
            }
            clippingRect$ReactAndroid_release.intersect(getContainerRelativeRect());
            clippingRect$ReactAndroid_release.offset(-getContainerRelativeRect().left, -getContainerRelativeRect().top);
            Rect rect = this.A;
            if (Intrinsics.b(rect, clippingRect$ReactAndroid_release)) {
                return;
            }
            o(clippingRect$ReactAndroid_release, set);
            rect.set(clippingRect$ReactAndroid_release);
        }
    }

    @NotNull
    public Rect getContainerRelativeRect() {
        return this.containerRelativeRect;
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

    @NotNull
    /* JADX INFO: renamed from: getRenderState$ReactAndroid_release, reason: from getter */
    public final VirtualViewRenderState getRenderState() {
        return this.renderState;
    }

    @NotNull
    public String getVirtualViewID() {
        String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
        if (nativeId$ReactAndroid_release == null) {
            nativeId$ReactAndroid_release = "unknown";
        }
        return do3.e(getId(), nativeId$ReactAndroid_release, ":::");
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public final void l() {
        dib virtualViewContainerState;
        t(false);
        cib cibVar = this.y;
        if (cibVar != null && (virtualViewContainerState = cibVar.getVirtualViewContainerState()) != null) {
            virtualViewContainerState.a().remove(this);
        }
        this.y = null;
        this.mode = null;
        this.modeChangeEmitter = null;
        this.E = false;
        this.z.setEmpty();
        this.A.setEmpty();
        getContainerRelativeRect().setEmpty();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = getScrollView();
        if (this.E) {
            u();
            s();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.E = true;
        if (z) {
            Rect containerRelativeRect = getContainerRelativeRect();
            int i6 = this.C;
            int i7 = this.D;
            containerRelativeRect.set(i2 + i6, i3 + i7, i4 + i6, i5 + i7);
            s();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i6 == i2 && i7 == i3) {
            return;
        }
        u();
        s();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        getContainerRelativeRect().set(getLeft() + this.C, getTop() + this.D, getRight() + this.C, getBottom() + this.D);
        s();
    }

    public final void r(VirtualViewMode virtualViewMode, Rect rect) {
        jib jibVar;
        jib jibVar2;
        virtualViewMode.getClass();
        rect.getClass();
        if (this.modeChangeEmitter == null || this.y == null) {
            return;
        }
        VirtualViewMode virtualViewMode2 = VirtualViewMode.Visible;
        if (virtualViewMode == virtualViewMode2) {
            g(null);
        }
        VirtualViewMode virtualViewMode3 = this.mode;
        if (virtualViewMode == virtualViewMode3) {
            return;
        }
        this.mode = virtualViewMode;
        if (virtualViewMode3 == virtualViewMode2) {
            g(null);
        }
        int i2 = fm8.$EnumSwitchMapping$0[virtualViewMode.ordinal()];
        if (i2 == 1) {
            VirtualViewRenderState virtualViewRenderState = this.renderState;
            if (virtualViewRenderState == VirtualViewRenderState.Unknown) {
                jib jibVar3 = this.modeChangeEmitter;
                if (jibVar3 != null) {
                    jibVar3.a(virtualViewMode2, getContainerRelativeRect(), rect, true);
                    return;
                }
                return;
            }
            if ((virtualViewMode3 == VirtualViewMode.Prerender && virtualViewRenderState == VirtualViewRenderState.Rendered) || (jibVar = this.modeChangeEmitter) == null) {
                return;
            }
            jibVar.a(virtualViewMode2, getContainerRelativeRect(), rect, true);
            return;
        }
        if (i2 == 2) {
            if (virtualViewMode3 == virtualViewMode2 || (jibVar2 = this.modeChangeEmitter) == null) {
                return;
            }
            jibVar2.a(VirtualViewMode.Prerender, getContainerRelativeRect(), rect, false);
            return;
        }
        if (i2 != 3) {
            l2c.g();
            return;
        }
        jib jibVar4 = this.modeChangeEmitter;
        if (jibVar4 != null) {
            jibVar4.a(VirtualViewMode.Hidden, getContainerRelativeRect(), rect, false);
        }
    }

    public final void s() {
        cib cibVar;
        Rect containerRelativeRect = getContainerRelativeRect();
        Rect rect = this.z;
        if (Intrinsics.b(rect, containerRelativeRect) || (cibVar = this.y) == null) {
            return;
        }
        dib virtualViewContainerState = cibVar.getVirtualViewContainerState();
        if (virtualViewContainerState != null) {
            virtualViewContainerState.b(this);
        }
        rect.set(getContainerRelativeRect());
    }

    public final void setMode$ReactAndroid_release(@Nullable VirtualViewMode virtualViewMode) {
        this.mode = virtualViewMode;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(@Nullable jib jibVar) {
        this.modeChangeEmitter = jibVar;
    }

    public final void setRenderState$ReactAndroid_release(@NotNull VirtualViewRenderState virtualViewRenderState) {
        virtualViewRenderState.getClass();
        this.renderState = virtualViewRenderState;
    }

    public final cib t(boolean z) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof cib) {
                return (cib) parent;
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

    public final void u() {
        cib cibVar = this.y;
        if (cibVar == null) {
            return;
        }
        this.C = 0;
        this.D = 0;
        for (ViewParent parent = getParent(); parent != null && !parent.equals(cibVar); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                this.C = view.getLeft() + this.C;
                this.D = view.getTop() + this.D;
            }
        }
        getContainerRelativeRect().set(getLeft() + this.C, getTop() + this.D, getRight() + this.C, getBottom() + this.D);
    }
}
