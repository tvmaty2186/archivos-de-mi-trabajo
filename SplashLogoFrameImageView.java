package com.newleaf.app.android.victor.splash;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.SplashFragment;
import defpackage.ir;
import defpackage.js1;
import defpackage.l2c;
import defpackage.px8;
import defpackage.q88;
import defpackage.qv7;
import defpackage.rz7;
import defpackage.sr9;
import defpackage.y02;
import defpackage.yz7;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/newleaf/app/android/victor/splash/SplashLogoFrameImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getTargetDurationPlayedNanos", "()J", "ir", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SplashLogoFrameImageView extends AppCompatImageView {
    public static final /* synthetic */ int m = 0;
    public ir a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public Drawable f;
    public sr9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2328i;
    public long j;
    public final yz7 k;
    public final q88 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashLogoFrameImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.d = true;
        this.k = new yz7(this, 25);
        this.l = new q88(this, 2);
    }

    public static void c(SplashLogoFrameImageView splashLogoFrameImageView) {
        if (splashLogoFrameImageView.f2327h && splashLogoFrameImageView.e()) {
            if (splashLogoFrameImageView.j <= 0 || splashLogoFrameImageView.getTargetDurationPlayedNanos() < splashLogoFrameImageView.j) {
                Choreographer.getInstance().postFrameCallback(splashLogoFrameImageView.l);
            } else {
                splashLogoFrameImageView.g();
            }
        }
    }

    public static final boolean d(SplashLogoFrameImageView splashLogoFrameImageView) {
        return splashLogoFrameImageView.f2327h && splashLogoFrameImageView.j > 0 && splashLogoFrameImageView.getTargetDurationPlayedNanos() < splashLogoFrameImageView.j;
    }

    private final long getTargetDurationPlayedNanos() {
        if (this.f2328i <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtimeNanos() - this.f2328i;
    }

    public final boolean e() {
        return (!this.b || this.c || this.d) ? false : true;
    }

    public final void f(boolean z) {
        Unit unit;
        removeCallbacks(this.k);
        if (this.f2327h) {
            this.f2327h = false;
            this.f2328i = 0L;
            Choreographer.getInstance().removeFrameCallback(this.l);
        }
        this.a = null;
        this.b = false;
        this.c = false;
        this.d = true;
        this.e = false;
        this.f2328i = 0L;
        this.j = 0L;
        if (Build.VERSION.SDK_INT < 28) {
            this.f = null;
            this.g = null;
        } else {
            Drawable drawable = this.f;
            AnimatedImageDrawable animatedImageDrawableD = drawable != null ? l2c.d(drawable) : null;
            try {
                px8 px8Var = Result.Companion;
                if (animatedImageDrawableD != null) {
                    animatedImageDrawableD.stop();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            this.f = null;
            this.g = null;
        }
        if (z) {
            setImageDrawable(null);
        }
    }

    public final void g() {
        Object objH;
        Unit unit;
        if (this.d) {
            return;
        }
        ir irVar = this.a;
        f(false);
        Unit unit2 = null;
        try {
            px8 px8Var = Result.Companion;
            if (irVar != null) {
                a.d(irVar.a, (SplashFragment) irVar.d, (qv7) irVar.e, (rz7) irVar.f);
                unit = Unit.a;
            } else {
                unit = null;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            if (irVar != null) {
                try {
                    irVar.i(thM809exceptionOrNullimpl);
                    unit2 = Unit.a;
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    js1.u(th2);
                    return;
                }
            }
            Result.m806constructorimpl(unit2);
        }
    }

    public final void h(Throwable th) {
        Unit unit;
        if (this.d) {
            return;
        }
        ir irVar = this.a;
        f(true);
        try {
            px8 px8Var = Result.Companion;
            if (irVar != null) {
                irVar.i(th);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th2) {
            px8 px8Var2 = Result.Companion;
            js1.u(th2);
        }
    }

    public final void i() {
        if (!this.b || this.c || this.d) {
            return;
        }
        this.c = true;
        removeCallbacks(this.k);
        if (this.f2327h) {
            this.f2327h = false;
            this.f2328i = 0L;
            Choreographer.getInstance().removeFrameCallback(this.l);
        }
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        Drawable drawable = this.f;
        AnimatedImageDrawable animatedImageDrawableD = drawable != null ? l2c.d(drawable) : null;
        if (animatedImageDrawableD == null) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            if (animatedImageDrawableD.isRunning()) {
                animatedImageDrawableD.stop();
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void j() {
        Object objH;
        Object objH2;
        if (this.b && this.c && !this.d) {
            this.c = false;
            yz7 yz7Var = this.k;
            removeCallbacks(yz7Var);
            postDelayed(yz7Var, 3000L);
            if (this.j > 0 && !this.f2327h) {
                this.f2327h = true;
                this.f2328i = SystemClock.elapsedRealtimeNanos();
                Choreographer.getInstance().postFrameCallback(this.l);
            }
            Unit unit = null;
            if (Build.VERSION.SDK_INT >= 28) {
                Drawable drawable = this.f;
                AnimatedImageDrawable animatedImageDrawableD = drawable != null ? l2c.d(drawable) : null;
                if (animatedImageDrawableD != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        if (!animatedImageDrawableD.isRunning()) {
                            animatedImageDrawableD.start();
                        }
                        objH2 = Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH2 = y02.h(th);
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH2);
                    if (thM809exceptionOrNullimpl != null) {
                        h(thM809exceptionOrNullimpl);
                    }
                }
            }
            if (e()) {
                try {
                    px8 px8Var3 = Result.Companion;
                    ir irVar = this.a;
                    if (irVar != null) {
                        a.b((a) irVar.b, (ImageView) irVar.c, irVar.a);
                        unit = Unit.a;
                    }
                    objH = Result.m806constructorimpl(unit);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH = y02.h(th2);
                }
                Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl2 != null) {
                    h(thM809exceptionOrNullimpl2);
                }
            }
        }
    }

    public final boolean k(ir irVar, Long l) {
        Object objH;
        Object objH2;
        Object objH3;
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        f(true);
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(ImageDecoder.decodeDrawable(ImageDecoder.createSource(getResources(), R.drawable.splash_logo_anim)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl == null) {
            objH.getClass();
            Drawable drawable = (Drawable) objH;
            if (drawable instanceof AnimatedImageDrawable) {
                try {
                    this.a = irVar;
                    this.b = true;
                    this.c = false;
                    this.d = false;
                    this.e = false;
                    long jLongValue = 0;
                    this.f2328i = 0L;
                    if (l != null) {
                        if (l.longValue() <= 0) {
                            l = null;
                        }
                        if (l != null) {
                            jLongValue = l.longValue() * 1000000;
                        }
                    }
                    this.j = jLongValue;
                    this.f = drawable;
                    this.g = new sr9(this);
                    ((AnimatedImageDrawable) drawable).setRepeatCount(0);
                    sr9 sr9Var = this.g;
                    if (sr9Var != null) {
                        ((AnimatedImageDrawable) drawable).registerAnimationCallback(sr9Var);
                    }
                    setImageDrawable(drawable);
                    yz7 yz7Var = this.k;
                    removeCallbacks(yz7Var);
                    postDelayed(yz7Var, 3000L);
                    ((AnimatedImageDrawable) drawable).start();
                    objH2 = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
                if (thM809exceptionOrNullimpl2 != null) {
                    f(true);
                    try {
                        irVar.i(thM809exceptionOrNullimpl2);
                        objH3 = Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        objH3 = y02.h(th3);
                    }
                    Result.m805boximpl(objH3);
                }
            } else {
                try {
                    irVar.i(new IllegalArgumentException("Splash logo animated drawable is invalid"));
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th4) {
                    th = th4;
                    px8 px8Var5 = Result.Companion;
                    js1.u(th);
                }
            }
        } else {
            try {
                irVar.i(thM809exceptionOrNullimpl);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th5) {
                th = th5;
                px8 px8Var6 = Result.Companion;
                js1.u(th);
            }
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        f(true);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplashLogoFrameImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplashLogoFrameImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SplashLogoFrameImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
