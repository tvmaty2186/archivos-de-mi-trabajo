package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import com.facebook.g0;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ak8;
import defpackage.am8;
import defpackage.bk8;
import defpackage.dv9;
import defpackage.e94;
import defpackage.ei8;
import defpackage.f94;
import defpackage.f9b;
import defpackage.ff2;
import defpackage.hh8;
import defpackage.hj8;
import defpackage.i9b;
import defpackage.ih8;
import defpackage.im8;
import defpackage.j2b;
import defpackage.ji7;
import defpackage.jl5;
import defpackage.ke7;
import defpackage.lu0;
import defpackage.nh5;
import defpackage.nk;
import defpackage.qh;
import defpackage.sq0;
import defpackage.v10;
import defpackage.vq5;
import defpackage.x18;
import defpackage.xi3;
import defpackage.zg0;
import defpackage.zl8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002\\]J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010\u001cJ\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001d¢\u0006\u0004\b$\u0010 R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u00100\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0018R$\u00106\u001a\u00020\b2\u0006\u00101\u001a\u00020\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010;\u001a\u0004\u0018\u00010%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010)\"\u0004\b9\u0010:R$\u0010?\u001a\u0004\u0018\u00010%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010'\u001a\u0004\b=\u0010)\"\u0004\b>\u0010:R\"\u0010G\u001a\u00020@8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010O\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010S\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010.\"\u0004\bR\u0010\u0018R(\u0010T\u001a\u0004\u0018\u00010\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010 R\u0014\u0010[\u001a\u00020X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewGroup;", "Lhj8;", "Lhh8;", "Lbk8;", "Lei8;", "Lim8;", "Lak8;", "", TtmlNode.ATTR_TTS_COLOR, "", "setBackgroundColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "background", "setTranslucentBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Lke7;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnInterceptTouchEventListener", "(Lke7;)V", "", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "(Z)V", "", "borderRadius", "setBorderRadius", "(F)V", "", "style", "setBorderStyle", "(Ljava/lang/String;)V", "opacity", "setOpacityIfPossible", "backfaceVisibility", "setBackfaceVisibility", "Landroid/graphics/Rect;", "a", "Landroid/graphics/Rect;", "getOverflowInset", "()Landroid/graphics/Rect;", "overflowInset", "c", "Z", "get_removeClippedSubviews$ReactAndroid_release", "()Z", "set_removeClippedSubviews$ReactAndroid_release", "_removeClippedSubviews", "value", "f", "I", "getAllChildrenCount$ReactAndroid_release", "()I", "allChildrenCount", "g", "getClippingRect$ReactAndroid_release", "setClippingRect$ReactAndroid_release", "(Landroid/graphics/Rect;)V", "clippingRect", "h", "getHitSlopRect", "setHitSlopRect", "hitSlopRect", "Lcom/facebook/react/uimanager/PointerEvents;", "i", "Lcom/facebook/react/uimanager/PointerEvents;", "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "setPointerEvents", "(Lcom/facebook/react/uimanager/PointerEvents;)V", "pointerEvents", "", "j", "Ljava/util/List;", "getAxOrderList", "()Ljava/util/List;", "setAxOrderList", "(Ljava/util/List;)V", "axOrderList", "newValue", "getRemoveClippedSubviews", "setRemoveClippedSubviews", "removeClippedSubviews", "overflow", "getOverflow", "()Ljava/lang/String;", "setOverflow", "Lf9b;", "getDrawingOrderHelper", "()Lf9b;", "drawingOrderHelper", "qh", "kl4", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ReactViewGroup extends ViewGroup implements hj8, hh8, bk8, ei8, im8, ak8 {
    public static final ViewGroup.LayoutParams u = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Rect overflowInset;
    public int b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean _removeClippedSubviews;
    public volatile boolean d;
    public View[] e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int allChildrenCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Rect clippingRect;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Rect hitSlopRect;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public PointerEvents pointerEvents;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List axOrderList;
    public qh k;
    public ke7 l;
    public boolean m;
    public float n;
    public boolean o;
    public LinkedHashSet p;
    public zl8 q;
    public boolean r;
    public f9b s;
    public Overflow t;

    public ReactViewGroup(Context context) {
        super(context);
        this.overflowInset = new Rect();
        this.pointerEvents = PointerEvents.AUTO;
        j();
    }

    private final f9b getDrawingOrderHelper() {
        if (this.s == null) {
            this.s = new f9b(this);
        }
        f9b f9bVar = this.s;
        if (f9bVar != null) {
            return f9bVar;
        }
        zg0.p("Required value was null.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener, zl8] */
    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        arrayList.getClass();
        Object tag = getTag(R.id.accessibility_order_parent);
        List list = tag instanceof ReactViewGroup ? ((ReactViewGroup) tag).axOrderList : null;
        List list2 = this.axOrderList;
        int i2 = 0;
        if (list2 == null) {
            if (list == null) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (!isFocusable()) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (!isFocusable() || (getContentDescription() != null && !Intrinsics.b(getContentDescription(), ""))) {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                Intrinsics.b(getContentDescription(), "");
                return;
            }
            super.addChildrenForAccessibility(arrayList);
            int childCount = getChildCount();
            while (i2 < childCount) {
                View childAt = getChildAt(i2);
                childAt.getClass();
                e94.r(childAt, list);
                i2++;
            }
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.q == null && accessibilityManager != 0) {
            ?? r3 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: zl8
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z) {
                    ViewGroup.LayoutParams layoutParams = ReactViewGroup.u;
                    if (z) {
                        return;
                    }
                    ReactViewGroup reactViewGroup = this.a;
                    int childCount2 = reactViewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount2; i3++) {
                        View childAt2 = reactViewGroup.getChildAt(i3);
                        childAt2.getClass();
                        e94.L(childAt2);
                    }
                }
            };
            accessibilityManager.addAccessibilityStateChangeListener(r3);
            this.q = r3;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount2 = getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = getChildAt(i3);
            childAt2.getClass();
            e94.i(childAt2, this, list2, viewArr);
        }
        while (i2 < size) {
            View view = viewArr[i2];
            if (view != null) {
                if (view.isFocusable()) {
                    arrayList.add(view);
                } else {
                    view.addChildrenForAccessibility(arrayList);
                }
            }
            i2++;
        }
    }

    public final void c(View view, boolean z) {
        if (this.d) {
            Object tag = view.getTag(R.id.view_clipped);
            if (!Boolean.valueOf(z).equals(tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z));
            }
        }
        if (this._removeClippedSubviews) {
            view.setTag(R.id.view_clipped, Boolean.valueOf(z));
        } else {
            view.setTag(R.id.view_clipped, null);
        }
    }

    public final void d() {
        this.r = false;
        super.clearFocus();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.t != Overflow.VISIBLE || getTag(R.id.filter) != null) {
            lu0.p(this, canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        x18 x18Var = PointerEvents.Companion;
        PointerEvents pointerEvents = getPointerEvents();
        x18Var.getClass();
        pointerEvents.getClass();
        if (pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_NONE) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        try {
            super.dispatchProvideStructure(viewStructure);
        } catch (NullPointerException e) {
            xi3.g("ReactNative", "NullPointerException when executing dispatchProvideStructure", e);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (Build.VERSION.SDK_INT < 29 || e94.x(getId()) != 2 || !nk.m(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b A[PHI: r4
      0x006b: PHI (r4v1 android.graphics.BlendMode) = 
      (r4v0 android.graphics.BlendMode)
      (r4v0 android.graphics.BlendMode)
      (r4v0 android.graphics.BlendMode)
      (r4v3 android.graphics.BlendMode)
     binds: [B:9:0x001e, B:11:0x0029, B:13:0x002f, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        canvas.getClass();
        view.getClass();
        boolean z = view.getElevation() > 0.0f;
        if (z) {
            nk.e(canvas, true);
        }
        BlendMode blendModeA = null;
        if (Build.VERSION.SDK_INT >= 29 && e94.x(getId()) == 2 && nk.m(this)) {
            Object tag = view.getTag(R.id.mix_blend_mode);
            blendModeA = tag instanceof BlendMode ? g0.a(tag) : null;
            if (blendModeA != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendModeA);
                Rect overflowInset = getOverflowInset();
                canvas2 = canvas;
                canvas2.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j);
        if (blendModeA != null) {
            canvas2.restore();
        }
        if (z) {
            nk.e(canvas2, false);
        }
        return zDrawChild;
    }

    @Override // defpackage.ak8
    public final void e(int i2, int i3, int i4, int i5) {
        if (nk.m(this) && (getOverflowInset().left != i2 || getOverflowInset().top != i3 || getOverflowInset().right != i4 || getOverflowInset().bottom != i5)) {
            invalidate();
        }
        getOverflowInset().set(i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        super.endViewTransition(view);
        LinkedHashSet linkedHashSet = this.p;
        if (linkedHashSet != null) {
            linkedHashSet.remove(Integer.valueOf(view.getId()));
        }
    }

    @Override // defpackage.hh8
    public final void f(Rect rect) {
        rect.getClass();
        Rect rect2 = this.clippingRect;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            j2b.h("Required value was null.");
        }
    }

    @Override // defpackage.hh8
    public void g(Set set) {
        if (this._removeClippedSubviews) {
            Rect rect = this.clippingRect;
            if (rect == null) {
                j2b.h("Required value was null.");
            } else {
                ih8.a(this, rect);
                o(rect, set);
            }
        }
    }

    /* JADX INFO: renamed from: getAllChildrenCount$ReactAndroid_release, reason: from getter */
    public final int getAllChildrenCount() {
        return this.allChildrenCount;
    }

    @Nullable
    public final List<String> getAxOrderList() {
        return this.axOrderList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        UiThreadUtil.assertOnUiThread();
        return !h() ? getDrawingOrderHelper().a(i2, i3) : i3;
    }

    @Nullable
    /* JADX INFO: renamed from: getClippingRect$ReactAndroid_release, reason: from getter */
    public final Rect getClippingRect() {
        return this.clippingRect;
    }

    @Override // defpackage.ei8
    @Nullable
    public Rect getHitSlopRect() {
        return this.hitSlopRect;
    }

    @Override // defpackage.ak8
    @Nullable
    public String getOverflow() {
        Overflow overflow = this.t;
        int i2 = overflow == null ? -1 : am8.$EnumSwitchMapping$0[overflow.ordinal()];
        if (i2 == 1) {
            return TJAdUnitConstants.String.HIDDEN;
        }
        if (i2 == 2) {
            return "scroll";
        }
        if (i2 != 3) {
            return null;
        }
        return TJAdUnitConstants.String.VISIBLE;
    }

    @Override // defpackage.ak8
    @NotNull
    public Rect getOverflowInset() {
        return this.overflowInset;
    }

    @Override // defpackage.bk8
    @NotNull
    public PointerEvents getPointerEvents() {
        return this.pointerEvents;
    }

    /* JADX INFO: renamed from: getRemoveClippedSubviews, reason: from getter */
    public boolean get_removeClippedSubviews() {
        return this._removeClippedSubviews;
    }

    public final boolean get_removeClippedSubviews$ReactAndroid_release() {
        return this._removeClippedSubviews;
    }

    public final boolean h() {
        return getId() != -1 && e94.x(getId()) == 2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.m;
    }

    public final int i(int i2) {
        UiThreadUtil.assertOnUiThread();
        return (h() || getDrawingOrderHelper().b <= 0) ? i2 : getDrawingOrderHelper().a(getChildCount(), i2);
    }

    public final void j() {
        setClipChildren(false);
        this._removeClippedSubviews = false;
        this.d = false;
        this.e = null;
        this.allChildrenCount = 0;
        this.clippingRect = null;
        setHitSlopRect(null);
        this.t = Overflow.VISIBLE;
        setPointerEvents(PointerEvents.AUTO);
        this.k = null;
        this.l = null;
        this.m = false;
        this.s = null;
        this.n = 1.0f;
        this.o = true;
        this.p = null;
    }

    public final boolean k(View view, Integer num) {
        if (view == null) {
            j2b.h("Required value was null.");
            return false;
        }
        Object tag = view.getTag(R.id.view_clipped);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        LinkedHashSet linkedHashSet = this.p;
        boolean z = linkedHashSet != null && linkedHashSet.contains(Integer.valueOf(view.getId()));
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + z));
        }
        if (parent == null || z) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        j2b.h("Check failed.");
        return false;
    }

    public void l() {
        qh qhVar;
        this.b++;
        View[] viewArr = this.e;
        if (viewArr != null && (qhVar = this.k) != null) {
            if (qhVar != null) {
                qhVar.b = null;
            }
            int i2 = this.allChildrenCount;
            for (int i3 = 0; i3 < i2; i3++) {
                View view = viewArr[i3];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.k);
                }
            }
        }
        j();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
        super.setBackground(null);
        setPointerEvents(PointerEvents.AUTO);
        this.r = false;
    }

    public final void m() {
        if (isAttachedToWindow()) {
            super.requestFocus(130, null);
        } else {
            this.r = true;
        }
    }

    public final void n() {
        if (this.o) {
            setAlpha(this.n);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(0.0f);
        } else {
            setAlpha(this.n);
        }
    }

    public final void o(Rect rect, Set set) {
        rect.getClass();
        View[] viewArr = this.e;
        if (viewArr == null) {
            j2b.h("Required value was null.");
            return;
        }
        this.d = true;
        int i2 = this.allChildrenCount;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            try {
                q(rect, i4, i3, set);
                if (k(viewArr[i4], Integer.valueOf(i4))) {
                    i3++;
                }
                if (i4 - i3 > getChildCount()) {
                    int childCount = getChildCount();
                    int i5 = this.allChildrenCount;
                    int i6 = this.b;
                    int size = set != null ? set.size() : 0;
                    StringBuilder sbM = jl5.m(i4, i3, "Invalid clipping state. i=", " clippedSoFar=", " count=");
                    dv9.r(childCount, i5, " allChildrenCount=", " recycleCount=", sbM);
                    throw new IllegalStateException(v10.d(i6, size, "  excludedViews=", sbM));
                }
            } catch (IndexOutOfBoundsException e) {
                HashSet hashSet = new HashSet();
                int i7 = 0;
                for (int i8 = 0; i8 < i4; i8++) {
                    i7 += k(viewArr[i8], Integer.valueOf(i8)) ? 1 : 0;
                    hashSet.add(viewArr[i8]);
                }
                int childCount2 = getChildCount();
                int i9 = this.allChildrenCount;
                int i10 = this.b;
                int size2 = hashSet.size();
                int size3 = set != null ? set.size() : 0;
                StringBuilder sbM2 = jl5.m(i4, i3, "Invalid clipping state. i=", " clippedSoFar=", " count=");
                dv9.r(childCount2, i9, " allChildrenCount=", " recycleCount=", sbM2);
                dv9.r(i10, i7, " realClippedSoFar=", " uniqueViewsCount=", sbM2);
                throw new IllegalStateException(v10.d(size2, size3, " excludedViews=", sbM2), e);
            }
        }
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this._removeClippedSubviews) {
            g(null);
        }
        if (this.r) {
            m();
            this.r = false;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!ReactFeatureFlags.dispatchPointerEvents) {
            return super.onHoverEvent(motionEvent);
        }
        x18 x18Var = PointerEvents.Companion;
        PointerEvents pointerEvents = getPointerEvents();
        x18Var.getClass();
        pointerEvents.getClass();
        return pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_ONLY;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i2;
        motionEvent.getClass();
        ke7 ke7Var = this.l;
        if (ke7Var != null && (i2 = ((nh5) ke7Var).a) != -1 && motionEvent.getAction() != 1 && getId() == i2) {
            return true;
        }
        x18 x18Var = PointerEvents.Companion;
        PointerEvents pointerEvents = getPointerEvents();
        x18Var.getClass();
        pointerEvents.getClass();
        if (pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_NONE) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        f94.f(i2, i3);
        setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this._removeClippedSubviews) {
            g(null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        x18 x18Var = PointerEvents.Companion;
        PointerEvents pointerEvents = getPointerEvents();
        x18Var.getClass();
        pointerEvents.getClass();
        return pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_ONLY;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        c(view, false);
        if (h()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            f9b drawingOrderHelper = getDrawingOrderHelper();
            drawingOrderHelper.getClass();
            ViewGroupManager.Companion.getClass();
            if (i9b.a(view) != null) {
                drawingOrderHelper.b++;
            }
            drawingOrderHelper.c = null;
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().b > 0);
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        c(view, true);
        if (h()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            f9b drawingOrderHelper = getDrawingOrderHelper();
            drawingOrderHelper.getClass();
            ViewGroupManager.Companion.getClass();
            if (i9b.a(view) != null) {
                drawingOrderHelper.b--;
            }
            drawingOrderHelper.c = null;
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().b > 0);
        }
        if (view.getParent() != null) {
            int id = view.getId();
            if (this.p == null) {
                this.p = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = this.p;
            if (linkedHashSet != null) {
                linkedHashSet.add(Integer.valueOf(id));
            }
        }
        super.onViewRemoved(view);
    }

    public final void p() {
        if (h()) {
            return;
        }
        getDrawingOrderHelper().b();
        setChildrenDrawingOrderEnabled(getDrawingOrderHelper().b > 0);
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void q(Rect rect, int i2, int i3, Set set) {
        View view;
        boolean z;
        boolean z2;
        hh8 hh8Var;
        View view2;
        UiThreadUtil.assertOnUiThread();
        View[] viewArr = this.e;
        if (viewArr != null) {
            view2 = viewArr[i2];
        } else {
            view = 0;
        }
        if (view == 0) {
            view = view2;
            j2b.h("Required value was null.");
            return;
        }
        boolean zIntersects = rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        Animation animation = view.getAnimation();
        boolean z3 = false;
        if (animation == null || animation.hasEnded()) {
            view = view2;
            view = view2;
            z = false;
        } else {
            z = true;
        }
        if (set == null || !set.contains(Integer.valueOf(view.getId()))) {
            view = view2;
            view = view2;
            z2 = false;
        } else {
            z2 = true;
        }
        if (set != null) {
            view = view2;
            z3 = true;
        }
        view = view2;
        if (!zIntersects && !k(view, Integer.valueOf(i2)) && !z && view != getFocusedChild() && !z2) {
            view.setTag(R.id.view_clipped, Boolean.TRUE);
            removeViewInLayout(view);
        } else {
            if ((!z2 && !zIntersects) || !k(view, Integer.valueOf(i2))) {
                if (zIntersects) {
                }
                if (z3) {
                    hh8Var = view instanceof hh8 ? (hh8) view : null;
                    if (hh8Var == null && hh8Var.get_removeClippedSubviews()) {
                        ((hh8) view).g(set);
                        return;
                    }
                }
            }
            int i4 = i2 - i3;
            if (i4 < 0) {
                j2b.h("Check failed.");
                return;
            } else {
                view.setTag(R.id.view_clipped, Boolean.FALSE);
                addViewInLayout(view, i4, u, true);
                invalidate();
            }
        }
        z3 = true;
        if (z3) {
            if (view instanceof hh8) {
            }
            if (hh8Var == null) {
            }
        }
    }

    public final void setAxOrderList(@Nullable List<String> list) {
        this.axOrderList = list;
    }

    public final void setBackfaceVisibility(@NotNull String backfaceVisibility) {
        backfaceVisibility.getClass();
        this.o = TJAdUnitConstants.String.VISIBLE.equals(backfaceVisibility);
        n();
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        lu0.n0(this, Integer.valueOf(color));
    }

    @ff2
    public final void setBorderRadius(float borderRadius) {
        lu0.p0(this, BorderRadiusProp.BORDER_RADIUS, Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
    }

    public final void setBorderStyle(@Nullable String style) {
        BorderStyle borderStyleA;
        if (style != null) {
            BorderStyle.Companion.getClass();
            borderStyleA = sq0.a(style);
        } else {
            borderStyleA = null;
        }
        lu0.q0(this, borderStyleA);
    }

    public final void setClippingRect$ReactAndroid_release(@Nullable Rect rect) {
        this.clippingRect = rect;
    }

    public void setHitSlopRect(@Nullable Rect rect) {
        this.hitSlopRect = rect;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean needsOffscreenAlphaCompositing) {
        this.m = needsOffscreenAlphaCompositing;
    }

    @Override // defpackage.hj8
    public void setOnInterceptTouchEventListener(@NotNull ke7 listener) {
        listener.getClass();
        this.l = listener;
    }

    public final void setOpacityIfPossible(float opacity) {
        this.n = opacity;
        n();
    }

    public void setOverflow(@Nullable String str) {
        Overflow overflowA;
        if (str == null) {
            overflowA = Overflow.VISIBLE;
        } else {
            Overflow.Companion.getClass();
            overflowA = ji7.a(str);
        }
        this.t = overflowA;
        invalidate();
    }

    public void setPointerEvents(@NotNull PointerEvents pointerEvents) {
        pointerEvents.getClass();
        this.pointerEvents = pointerEvents;
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z == this._removeClippedSubviews) {
            return;
        }
        this._removeClippedSubviews = z;
        this.p = null;
        if (z) {
            Rect rect = new Rect();
            ih8.a(this, rect);
            this.clippingRect = rect;
            int childCount = getChildCount();
            this.allChildrenCount = childCount;
            View[] viewArr = new View[Math.max(12, childCount)];
            qh qhVar = new qh();
            qhVar.b = this;
            this.k = qhVar;
            int i2 = this.allChildrenCount;
            for (int i3 = 0; i3 < i2; i3++) {
                View childAt = getChildAt(i3);
                viewArr[i3] = childAt;
                childAt.addOnLayoutChangeListener(this.k);
                childAt.setTag(R.id.view_clipped, Boolean.FALSE);
            }
            this.e = viewArr;
            g(null);
            return;
        }
        View[] viewArr2 = this.e;
        if (viewArr2 == null) {
            j2b.h("Required value was null.");
            return;
        }
        if (this.k == null) {
            j2b.h("Required value was null.");
            return;
        }
        int i4 = this.allChildrenCount;
        for (int i5 = 0; i5 < i4; i5++) {
            View view = viewArr2[i5];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.k);
            }
        }
        Rect rect2 = this.clippingRect;
        if (rect2 == null) {
            j2b.h("Required value was null.");
            return;
        }
        getDrawingRect(rect2);
        o(rect2, null);
        this.e = null;
        this.clippingRect = null;
        this.allChildrenCount = 0;
        this.k = null;
    }

    @ff2
    public final void setTranslucentBackgroundDrawable(@Nullable Drawable background) {
        lu0.u0(this, background);
    }

    public final void set_removeClippedSubviews$ReactAndroid_release(boolean z) {
        this._removeClippedSubviews = z;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
