package com.newleaf.app.android.victor.view.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.nq4;
import defpackage.u2b;
import defpackage.v2b;
import defpackage.y94;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0001\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR2\u0010\u0015\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/view/refresh/VictorRefreshLayoutV3;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lnq4;", "victorRefresh", "", "setVictorRefresh", "(Lnq4;)V", "Lkotlin/Function1;", "Lcom/newleaf/app/android/victor/common/Direction;", "a", "Lkotlin/jvm/functions/Function1;", "getOnListenerScrollDirection", "()Lkotlin/jvm/functions/Function1;", "setOnListenerScrollDirection", "(Lkotlin/jvm/functions/Function1;)V", "onListenerScrollDirection", "v2b", "l", "Lkotlin/Lazy;", "getMAnimatorListener", "()Lv2b;", "mAnimatorListener", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorRefreshLayoutV3 extends FrameLayout {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 onListenerScrollDirection;
    public nq4 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2421i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy mAnimatorListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VictorRefreshLayoutV3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f = -1;
        this.mAnimatorListener = a.b(new u2b(this, 0));
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final v2b getMAnimatorListener() {
        return (v2b) this.mAnimatorListener.getValue();
    }

    public final void a() {
        LottieAnimationView lottieAnimationViewG;
        nq4 nq4Var = this.b;
        if (nq4Var == null || (lottieAnimationViewG = nq4Var.g()) == null || !lottieAnimationViewG.e.j()) {
            return;
        }
        lottieAnimationViewG.j();
        lottieAnimationViewG.d();
    }

    public final void b() {
        LottieAnimationView lottieAnimationViewG;
        try {
            try {
                if (this.c == 1) {
                    nq4 nq4Var = this.b;
                    if (nq4Var != null && (lottieAnimationViewG = nq4Var.g()) != null) {
                        lottieAnimationViewG.d();
                        lottieAnimationViewG.o(0.8f, 1.0f);
                        lottieAnimationViewG.setRepeatCount(0);
                        lottieAnimationViewG.j();
                        lottieAnimationViewG.c(getMAnimatorListener());
                        lottieAnimationViewG.i();
                    }
                } else {
                    c();
                }
            } catch (Exception unused) {
                c();
            }
        } finally {
            Map map = y94.a;
            y94.d(this);
            this.c = 0;
        }
    }

    public final void c() {
        ImageView imageViewE;
        XSlidingTabLayout2 xSlidingTabLayout2G;
        View viewJ;
        View viewC;
        LottieAnimationView lottieAnimationViewG;
        nq4 nq4Var = this.b;
        if (nq4Var != null && (lottieAnimationViewG = nq4Var.g()) != null) {
            lottieAnimationViewG.setAlpha(0.0f);
            lottieAnimationViewG.setTranslationY(0.0f);
        }
        nq4 nq4Var2 = this.b;
        if (nq4Var2 != null && (viewC = nq4Var2.c()) != null) {
            viewC.setAlpha(0.0f);
        }
        nq4 nq4Var3 = this.b;
        if (nq4Var3 != null && (viewJ = nq4Var3.j()) != null) {
            viewJ.setAlpha(1.0f);
            viewJ.setTranslationY(0.0f);
        }
        nq4 nq4Var4 = this.b;
        if (nq4Var4 != null && (xSlidingTabLayout2G = nq4Var4.G()) != null) {
            xSlidingTabLayout2G.setAlpha(1.0f);
            xSlidingTabLayout2G.setTranslationY(0.0f);
        }
        nq4 nq4Var5 = this.b;
        if (nq4Var5 == null || (imageViewE = nq4Var5.E()) == null) {
            return;
        }
        imageViewE.setAlpha(1.0f);
        imageViewE.setTranslationY(0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.onListenerScrollDirection == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.f2421i = false;
            this.j = false;
            this.f = motionEvent.getPointerId(0);
            this.d = (int) (motionEvent.getX() + 0.5f);
            this.e = (int) (motionEvent.getY() + 0.5f);
        } else if (actionMasked == 1) {
            this.f2421i = false;
            this.j = false;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f);
            if (iFindPointerIndex < 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int i2 = x - this.d;
            int i3 = y - this.e;
            boolean z = this.j;
            int i4 = this.g;
            if (!z && Math.abs(i2) > i4) {
                this.f2421i = true;
            }
            if (!this.f2421i && Math.abs(i3) > i4) {
                this.j = true;
            }
            if (this.j) {
                Direction direction = i3 > 0 ? Direction.UP : Direction.DOWN;
                Function1 function1 = this.onListenerScrollDirection;
                if (function1 != null) {
                    function1.invoke(direction);
                }
            }
        } else if (actionMasked == 3) {
            this.f2421i = false;
            this.j = false;
        } else if (actionMasked == 5) {
            this.f2421i = false;
            this.j = false;
            this.f = motionEvent.getPointerId(actionIndex);
            this.d = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.e = (int) (motionEvent.getY(actionIndex) + 0.5f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public final Function1<Direction, Unit> getOnListenerScrollDirection() {
        return this.onListenerScrollDirection;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        if (1 == r6.c) goto L38;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L7
            boolean r6 = super.onTouchEvent(r7)
            return r6
        L7:
            int r0 = r7.getActionMasked()
            int r1 = r7.getActionIndex()
            r2 = 1056964608(0x3f000000, float:0.5)
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L97
            if (r0 == r4) goto L8f
            r5 = 2
            if (r0 == r5) goto L3c
            r4 = 3
            if (r0 == r4) goto L8f
            r4 = 5
            if (r0 == r4) goto L22
            goto Lbb
        L22:
            int r0 = r7.getPointerId(r1)
            r6.f = r0
            float r0 = r7.getX(r1)
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.d = r0
            float r0 = r7.getY(r1)
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.e = r0
            r6.k = r3
            goto Lbb
        L3c:
            int r0 = r6.f
            int r0 = r7.findPointerIndex(r0)
            if (r0 >= 0) goto L45
            return r3
        L45:
            float r1 = r7.getX(r0)
            float r1 = r1 + r2
            int r1 = (int) r1
            float r0 = r7.getY(r0)
            float r0 = r0 + r2
            int r0 = (int) r0
            int r2 = r6.d
            int r1 = r1 - r2
            int r2 = r6.e
            int r0 = r0 - r2
            int r2 = java.lang.Math.abs(r1)
            int r5 = java.lang.Math.abs(r0)
            if (r2 <= r5) goto L72
            int r0 = r6.c
            if (r4 != r0) goto L66
            goto Lba
        L66:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            boolean r6 = super.onInterceptTouchEvent(r7)
            return r6
        L72:
            int r1 = java.lang.Math.abs(r1)
            if (r0 <= r1) goto L83
            nq4 r0 = r6.b
            if (r0 == 0) goto L83
            boolean r0 = r0.f()
            if (r0 != r4) goto L83
            goto Lba
        L83:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            boolean r6 = super.onInterceptTouchEvent(r7)
            return r6
        L8f:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto Lbb
        L97:
            int r0 = r7.getPointerId(r3)
            r6.f = r0
            float r0 = r7.getX()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.d = r0
            float r0 = r7.getY()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.e = r0
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
            r6.k = r3
            int r0 = r6.c
            if (r4 != r0) goto Lbb
        Lba:
            return r4
        Lbb:
            boolean r6 = super.onInterceptTouchEvent(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x032d, code lost:
    
        if (1 == r13.c) goto L209;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 821
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setOnListenerScrollDirection(@Nullable Function1<? super Direction, Unit> function1) {
        this.onListenerScrollDirection = function1;
    }

    public final void setVictorRefresh(@NotNull nq4 victorRefresh) {
        victorRefresh.getClass();
        this.b = victorRefresh;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VictorRefreshLayoutV3(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ VictorRefreshLayoutV3(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
