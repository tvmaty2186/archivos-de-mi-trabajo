package com.newleaf.app.android.victor.view.floatview;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle$State;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatView;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import defpackage.ae;
import defpackage.de0;
import defpackage.ds5;
import defpackage.ee0;
import defpackage.fe0;
import defpackage.ge0;
import defpackage.gf8;
import defpackage.m96;
import defpackage.qr5;
import defpackage.y94;
import defpackage.z69;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b$\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H$¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH$¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\rJ\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\rJ\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\rR\"\u0010.\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010-R\"\u00102\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010\r\"\u0004\b1\u0010-R\"\u00106\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u0010*\u001a\u0004\b4\u0010\r\"\u0004\b5\u0010-R\"\u0010:\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u0010*\u001a\u0004\b8\u0010\r\"\u0004\b9\u0010-R$\u0010@\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010\u001c¨\u0006A"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnTouchListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getTopAvoidHeight", "()I", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "getAdsorbType", "", "getAdsorbTime", "()J", "Lee0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnFloatClickListener", "(Lee0;)V", "", "distance", "setDragDistance", "(D)V", "getViewWidth", "getViewHeight", "getAdsorbHeight", "()D", "getAdsorbWidth", "getScreenHeight", "getScreenWidth", "getContentHeight", "a", "I", "getMViewWidth", "setMViewWidth", "(I)V", "mViewWidth", "b", "getMViewHeight", "setMViewHeight", "mViewHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMTopAvoidHeight", "setMTopAvoidHeight", "mTopAvoidHeight", "e", "getMBottomAvoidHeight", "setMBottomAvoidHeight", "mBottomAvoidHeight", "m", "Lee0;", "getMOnFloatClickListener", "()Lee0;", "setMOnFloatClickListener", "mOnFloatClickListener", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseFloatView extends FrameLayout implements View.OnTouchListener {
    public static final /* synthetic */ int z = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int mViewWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int mViewHeight;
    public final int c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mTopAvoidHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int mBottomAvoidHeight;
    public double f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2414i;
    public boolean j;
    public qr5 k;
    public final ge0 l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ee0 mOnFloatClickListener;
    public boolean n;
    public final Handler o;
    public final de0 p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final fe0 y;

    static {
        new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.c = e(95.0f) + z69.j();
        this.mBottomAvoidHeight = e(59.0f);
        this.f = 0.5d;
        this.g = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f2413h = true;
        this.l = new ge0(this, 0);
        this.o = new Handler(Looper.getMainLooper());
        this.p = new de0(this, 0);
        this.y = new fe0(0);
        h();
    }

    public static void a(BaseFloatView baseFloatView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseFloatView, "x", baseFloatView.getX() > ((float) (baseFloatView.getScreenWidth() / 2)) ? baseFloatView.getScreenWidth() - ((baseFloatView.getViewWidth() * 2) / 5) : ((-baseFloatView.getWidth()) * 3) / 5);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(baseFloatView, "alpha", 0.6f);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(400L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            gf8.f(animatorSet, null, 3);
        } else {
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            pVar.a(objectAnimatorOfFloat2);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.d(400L);
            pVar.e(new DecelerateInterpolator());
            pVar.g();
        }
        baseFloatView.n = true;
    }

    private final double getAdsorbHeight() {
        return ((double) getScreenHeight()) * this.f;
    }

    private final double getAdsorbWidth() {
        return ((double) getScreenWidth()) * this.f;
    }

    private final int getContentHeight() {
        Window window;
        View decorView;
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        FrameLayout frameLayout = null;
        if (activityB == null) {
            activityB = null;
        }
        if (activityB != null && (window = activityB.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
        }
        if (frameLayout != null) {
            return frameLayout.getBottom();
        }
        return 0;
    }

    private final int getScreenHeight() {
        return z69.f();
    }

    private final int getScreenWidth() {
        boolean z2 = z69.a;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) AppConfig.INSTANCE.getApplication().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    private final int getViewHeight() {
        if (this.mViewHeight == 0) {
            this.mViewHeight = getHeight();
        }
        return this.mViewHeight;
    }

    private final int getViewWidth() {
        if (this.mViewWidth == 0) {
            this.mViewWidth = getWidth();
        }
        return this.mViewWidth;
    }

    public final void b(MotionEvent motionEvent) {
        int i2 = this.r;
        int screenWidth = getScreenWidth() / 2;
        fe0 fe0Var = this.y;
        if (i2 < screenWidth) {
            if (Math.abs(motionEvent.getRawX() - this.r) + (getViewWidth() / 2) < getAdsorbWidth()) {
                animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(e(c())).setListener(fe0Var).start();
            } else {
                animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x((getScreenWidth() - getViewWidth()) - e(d())).setListener(fe0Var).start();
            }
        } else {
            if (Math.abs(motionEvent.getRawX() - this.r) + (getViewWidth() / 2) < getAdsorbWidth() || j()) {
                animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x((getScreenWidth() - getViewWidth()) - e(d())).setListener(fe0Var).start();
            } else {
                animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(e(c())).setListener(fe0Var).start();
            }
        }
        if (getY() < this.mTopAvoidHeight) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).y(this.mTopAvoidHeight + 0.0f).start();
        } else if (getY() > getContentHeight() - (getViewHeight() + this.mBottomAvoidHeight)) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).y(getContentHeight() - (getViewHeight() + this.mBottomAvoidHeight)).start();
        }
    }

    public abstract float c();

    public abstract float d();

    public final int e(float f) {
        return (int) (f * getContext().getResources().getDisplayMetrics().density);
    }

    public abstract void f();

    public long getAdsorbTime() {
        return 0L;
    }

    public abstract int getAdsorbType();

    @NotNull
    public abstract View getChildView();

    public abstract boolean getIsCanDrag();

    public final int getMBottomAvoidHeight() {
        return this.mBottomAvoidHeight;
    }

    @Nullable
    public final ee0 getMOnFloatClickListener() {
        return this.mOnFloatClickListener;
    }

    public final int getMTopAvoidHeight() {
        return this.mTopAvoidHeight;
    }

    public final int getMViewHeight() {
        return this.mViewHeight;
    }

    public final int getMViewWidth() {
        return this.mViewWidth;
    }

    public int getTopAvoidHeight() {
        return getViewHeight();
    }

    public void h() {
        f();
        addView(getChildView());
        setOnTouchListener(this);
        post(new de0(this, 1));
        k();
    }

    public boolean j() {
        return this instanceof PlayStatisticsFloatView;
    }

    public final void k() {
        qr5 lifecycle;
        if (this.k != null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        ComponentCallbacks2 componentCallbacks2B = com.newleaf.app.android.victor.common.a.b(context);
        ds5 ds5Var = componentCallbacks2B instanceof ds5 ? (ds5) componentCallbacks2B : null;
        if (ds5Var == null || (lifecycle = ds5Var.getLifecycle()) == null || lifecycle.b() == Lifecycle$State.DESTROYED) {
            return;
        }
        this.k = lifecycle;
        lifecycle.a(this.l);
    }

    public final void l() {
        qr5 qr5Var = this.k;
        if (qr5Var != null) {
            qr5Var.c(this.l);
        }
        this.k = null;
        try {
            this.o.removeCallbacksAndMessages(null);
            this.mOnFloatClickListener = null;
            animate().cancel();
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        ee0 ee0Var;
        view.getClass();
        motionEvent.getClass();
        int action = motionEvent.getAction();
        Handler handler = this.o;
        de0 de0Var = this.p;
        boolean z2 = true;
        if (action != 0) {
            int i2 = this.g;
            if (action == 1) {
                float f = i2;
                if (Math.abs(motionEvent.getRawX() - this.u) > f || Math.abs(motionEvent.getRawY() - this.v) > f) {
                    this.s = true;
                }
                if (!this.s && this.f2413h && (ee0Var = this.mOnFloatClickListener) != null) {
                    ee0Var.onClick(view);
                }
                if (getAdsorbType() == 1001) {
                    if (Math.abs(motionEvent.getRawY() - this.q) + (getViewHeight() / 2) < getAdsorbHeight()) {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).y(getContentHeight() - getViewHeight()).start();
                    } else {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).y(this.c + 0.0f).start();
                    }
                    if (motionEvent.getRawX() < getViewWidth()) {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(0.0f).start();
                    } else if (motionEvent.getRawX() > getScreenWidth() - getViewWidth()) {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(getScreenWidth() - getViewWidth()).start();
                    }
                } else if (getAdsorbType() == 1002) {
                    if (!this.j || System.currentTimeMillis() - this.f2414i >= 500) {
                        b(motionEvent);
                    } else {
                        postDelayed(new ae(25, this, motionEvent), 100L);
                    }
                }
                i(1, this.s);
                this.s = false;
                this.t = false;
                if (getAdsorbTime() > 0 && !this.n) {
                    handler.removeCallbacks(de0Var);
                    handler.postDelayed(de0Var, getAdsorbTime());
                }
            } else if (action == 2) {
                float f2 = i2;
                boolean z3 = Math.abs(motionEvent.getRawX() - this.u) > f2 || Math.abs(motionEvent.getRawY() - this.v) > f2;
                if (z3) {
                    setTranslationX((motionEvent.getRawX() + this.w) - this.u);
                    setTranslationY((motionEvent.getRawY() + this.x) - this.v);
                }
                if (!this.t && z3) {
                    this.t = true;
                    g();
                }
                i(2, this.t);
            } else if (action == 3) {
                if (!this.t && !this.s) {
                    z2 = false;
                }
                i(3, z2);
                this.s = false;
                this.t = false;
            }
        } else {
            this.f2414i = System.currentTimeMillis();
            this.j = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            this.q = m96.c(motionEvent.getRawY());
            this.r = m96.c(motionEvent.getRawX());
            handler.removeCallbacks(de0Var);
            animate().cancel();
            this.u = motionEvent.getRawX();
            this.v = motionEvent.getRawY();
            this.w = getTranslationX();
            this.x = getTranslationY();
            boolean z4 = this.n;
            this.f2413h = !z4;
            if (z4) {
                if (getX() == 0.0f) {
                    setAlpha(1.0f);
                    this.n = false;
                } else {
                    if (getX() > getScreenWidth() / 2) {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).alpha(1.0f).x((getScreenWidth() - getViewWidth()) - e(d())).start();
                    } else {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).alpha(1.0f).x(e(c()) + 0.0f).start();
                    }
                    this.n = false;
                }
            }
            i(0, false);
        }
        return getIsCanDrag();
    }

    public final void setDragDistance(double distance) {
        this.f = distance;
    }

    public final void setMBottomAvoidHeight(int i2) {
        this.mBottomAvoidHeight = i2;
    }

    public final void setMOnFloatClickListener(@Nullable ee0 ee0Var) {
        this.mOnFloatClickListener = ee0Var;
    }

    public final void setMTopAvoidHeight(int i2) {
        this.mTopAvoidHeight = i2;
    }

    public final void setMViewHeight(int i2) {
        this.mViewHeight = i2;
    }

    public final void setMViewWidth(int i2) {
        this.mViewWidth = i2;
    }

    public final void setOnFloatClickListener(@NotNull ee0 listener) {
        listener.getClass();
        this.mOnFloatClickListener = listener;
    }

    public void g() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    public void i(int i2, boolean z2) {
    }
}
