package com.newleaf.app.android.victor.view.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.Direction;
import defpackage.goa;
import defpackage.i2b;
import defpackage.oq4;
import defpackage.r32;
import defpackage.w2b;
import defpackage.x2b;
import defpackage.y94;
import defpackage.zy5;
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
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\b\u0007*\u0001\u001e\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR2\u0010\u0015\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/view/refresh/VictorRefreshLayoutV4;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Loq4;", "victorRefresh", "", "setVictorRefresh", "(Loq4;)V", "Lkotlin/Function1;", "Lcom/newleaf/app/android/victor/common/Direction;", "a", "Lkotlin/jvm/functions/Function1;", "getOnListenerScrollDirection", "()Lkotlin/jvm/functions/Function1;", "setOnListenerScrollDirection", "(Lkotlin/jvm/functions/Function1;)V", "onListenerScrollDirection", "", "l", "Z", "getEnableRefresh", "()Z", "setEnableRefresh", "(Z)V", "enableRefresh", "x2b", "m", "Lkotlin/Lazy;", "getMAnimatorListener", "()Lx2b;", "mAnimatorListener", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorRefreshLayoutV4 extends FrameLayout {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 onListenerScrollDirection;
    public oq4 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2423i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean enableRefresh;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy mAnimatorListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VictorRefreshLayoutV4(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f = -1;
        this.enableRefresh = true;
        this.mAnimatorListener = a.b(new w2b(this, 0));
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final x2b getMAnimatorListener() {
        return (x2b) this.mAnimatorListener.getValue();
    }

    public final void a() {
        LottieAnimationView lottieAnimationViewG;
        oq4 oq4Var = this.b;
        if (oq4Var == null || (lottieAnimationViewG = oq4Var.g()) == null || !lottieAnimationViewG.e.j()) {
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
                    oq4 oq4Var = this.b;
                    if (oq4Var != null && (lottieAnimationViewG = oq4Var.g()) != null) {
                        try {
                            lottieAnimationViewG.d();
                            lottieAnimationViewG.o(0.8f, 1.0f);
                            lottieAnimationViewG.setRepeatCount(0);
                            lottieAnimationViewG.j();
                            lottieAnimationViewG.c(getMAnimatorListener());
                            lottieAnimationViewG.i();
                        } catch (Exception e) {
                            zy5.a.e("VictorRefreshLayoutV4", "finishRefresh playAnimation Exception " + e);
                            d();
                        }
                    }
                } else {
                    d();
                }
            } catch (Exception unused) {
                d();
            }
        } finally {
            Map map = y94.a;
            y94.d(this);
            this.c = 0;
        }
    }

    public final void c(float f) {
        LottieAnimationView lottieAnimationViewG;
        float fE = f / goa.e(72.0f);
        float fE2 = 0.0f;
        if (fE < 0.0f) {
            fE = 0.0f;
        } else if (fE > 1.0f) {
            fE = 1.0f;
        }
        oq4 oq4Var = this.b;
        if (oq4Var != null && (lottieAnimationViewG = oq4Var.g()) != null) {
            if (lottieAnimationViewG.e.j()) {
                lottieAnimationViewG.h();
            }
            lottieAnimationViewG.o(0.0f, 0.4f);
            float f2 = (float) (((double) fE) * 0.4d);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            lottieAnimationViewG.setProgress(f2 <= 0.4f ? f2 : 0.4f);
            float f3 = fE * 1.0f;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            } else if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            lottieAnimationViewG.setAlpha(f3);
            float fE3 = goa.e(4.0f) * fE;
            if (fE3 >= 0.0f) {
                fE2 = fE3 > ((float) goa.e(4.0f)) ? goa.e(4.0f) : fE3;
            }
            lottieAnimationViewG.setTranslationY(fE2);
        }
        try {
            if (r32.z().booleanValue() || fE < 1.0f || this.k) {
                return;
            }
            this.k = true;
            i2b.b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void d() {
        FrameLayout frameLayoutQ;
        ConstraintLayout constraintLayoutL;
        View viewC;
        LottieAnimationView lottieAnimationViewG;
        oq4 oq4Var = this.b;
        if (oq4Var != null && (lottieAnimationViewG = oq4Var.g()) != null) {
            lottieAnimationViewG.setAlpha(0.0f);
            lottieAnimationViewG.setTranslationY(0.0f);
        }
        oq4 oq4Var2 = this.b;
        if (oq4Var2 != null && (viewC = oq4Var2.c()) != null) {
            viewC.setAlpha(0.0f);
        }
        oq4 oq4Var3 = this.b;
        if (oq4Var3 != null && (constraintLayoutL = oq4Var3.L()) != null) {
            constraintLayoutL.setAlpha(1.0f);
            constraintLayoutL.setTranslationY(0.0f);
        }
        oq4 oq4Var4 = this.b;
        if (oq4Var4 == null || (frameLayoutQ = oq4Var4.q()) == null) {
            return;
        }
        frameLayoutQ.setAlpha(1.0f);
        frameLayoutQ.setTranslationY(0.0f);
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
            this.f2423i = false;
            this.j = false;
            this.f = motionEvent.getPointerId(0);
            this.d = (int) (motionEvent.getX() + 0.5f);
            this.e = (int) (motionEvent.getY() + 0.5f);
        } else if (actionMasked == 1) {
            this.f2423i = false;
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
                this.f2423i = true;
            }
            if (!this.f2423i && Math.abs(i3) > i4) {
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
            this.f2423i = false;
            this.j = false;
        } else if (actionMasked == 5) {
            this.f2423i = false;
            this.j = false;
            this.f = motionEvent.getPointerId(actionIndex);
            this.d = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.e = (int) (motionEvent.getY(actionIndex) + 0.5f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        LottieAnimationView lottieAnimationViewG;
        if (this.c != 1) {
            c(goa.e(72.0f));
            h(goa.e(72.0f));
            f(goa.e(72.0f));
            g(goa.e(72.0f));
            oq4 oq4Var = this.b;
            if (oq4Var != null && (lottieAnimationViewG = oq4Var.g()) != null) {
                lottieAnimationViewG.o(0.4f, 0.8f);
                lottieAnimationViewG.setRepeatCount(-1);
                lottieAnimationViewG.i();
            }
        }
        this.c = 1;
        oq4 oq4Var2 = this.b;
        if (oq4Var2 != null) {
            oq4Var2.e();
        }
    }

    public final void f(float f) {
        goa.e(72.0f);
    }

    public final void g(float f) {
        FrameLayout frameLayoutQ;
        ConstraintLayout constraintLayoutL;
        float fE = f / goa.e(72.0f);
        float fE2 = 0.0f;
        float f2 = 1.0f;
        if (fE < 0.0f) {
            fE = 0.0f;
        } else if (fE > 1.0f) {
            fE = 1.0f;
        }
        oq4 oq4Var = this.b;
        if (oq4Var != null && (constraintLayoutL = oq4Var.L()) != null) {
            float f3 = 1.0f - (fE * 1.0f);
            if (f3 < 0.0f) {
                f3 = 0.0f;
            } else if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            constraintLayoutL.setAlpha(f3);
            float fE3 = goa.e(4.0f) * fE;
            if (fE3 < 0.0f) {
                fE3 = 0.0f;
            } else if (fE3 > goa.e(4.0f)) {
                fE3 = goa.e(4.0f);
            }
            constraintLayoutL.setTranslationY(fE3);
        }
        oq4 oq4Var2 = this.b;
        if (oq4Var2 == null || (frameLayoutQ = oq4Var2.q()) == null) {
            return;
        }
        float f4 = 1.0f - (fE * 1.0f);
        if (f4 < 0.0f) {
            f2 = 0.0f;
        } else if (f4 <= 1.0f) {
            f2 = f4;
        }
        frameLayoutQ.setAlpha(f2);
        float fE4 = goa.e(4.0f) * fE;
        if (fE4 >= 0.0f) {
            fE2 = fE4 > ((float) goa.e(4.0f)) ? goa.e(4.0f) : fE4;
        }
        frameLayoutQ.setTranslationY(fE2);
    }

    public final boolean getEnableRefresh() {
        return this.enableRefresh;
    }

    @Nullable
    public final Function1<Direction, Unit> getOnListenerScrollDirection() {
        return this.onListenerScrollDirection;
    }

    public final void h(float f) {
        View viewC;
        float fE = f / goa.e(72.0f);
        float f2 = 0.0f;
        if (fE < 0.0f) {
            fE = 0.0f;
        } else if (fE > 1.0f) {
            fE = 1.0f;
        }
        oq4 oq4Var = this.b;
        if (oq4Var == null || (viewC = oq4Var.c()) == null) {
            return;
        }
        float f3 = fE * 0.2f;
        if (f3 >= 0.0f) {
            f2 = f3 > 0.2f ? 0.2f : f3;
        }
        viewC.setAlpha(f2);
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
            oq4 r0 = r6.b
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
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c1, code lost:
    
        if (1 == r9.c) goto L89;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setEnableRefresh(boolean z) {
        this.enableRefresh = z;
    }

    public final void setOnListenerScrollDirection(@Nullable Function1<? super Direction, Unit> function1) {
        this.onListenerScrollDirection = function1;
    }

    public final void setVictorRefresh(@NotNull oq4 victorRefresh) {
        victorRefresh.getClass();
        this.b = victorRefresh;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VictorRefreshLayoutV4(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ VictorRefreshLayoutV4(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
