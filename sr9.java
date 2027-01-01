package defpackage;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.Choreographer;
import android.widget.ImageView;
import com.newleaf.app.android.victor.splash.SplashLogoFrameImageView;
import com.newleaf.app.android.victor.splash.a;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class sr9 extends Animatable2.AnimationCallback {
    public final /* synthetic */ SplashLogoFrameImageView a;

    public sr9(SplashLogoFrameImageView splashLogoFrameImageView) {
        this.a = splashLogoFrameImageView;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        int i2 = SplashLogoFrameImageView.m;
        SplashLogoFrameImageView splashLogoFrameImageView = this.a;
        if (!splashLogoFrameImageView.e() || SplashLogoFrameImageView.d(splashLogoFrameImageView)) {
            return;
        }
        splashLogoFrameImageView.g();
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        Object objH;
        Unit unit;
        int i2 = SplashLogoFrameImageView.m;
        SplashLogoFrameImageView splashLogoFrameImageView = this.a;
        if (!splashLogoFrameImageView.e() || splashLogoFrameImageView.e) {
            return;
        }
        splashLogoFrameImageView.e = true;
        yz7 yz7Var = splashLogoFrameImageView.k;
        splashLogoFrameImageView.removeCallbacks(yz7Var);
        splashLogoFrameImageView.postDelayed(yz7Var, 3000L);
        if (splashLogoFrameImageView.j > 0 && !splashLogoFrameImageView.f2327h) {
            splashLogoFrameImageView.f2327h = true;
            splashLogoFrameImageView.f2328i = SystemClock.elapsedRealtimeNanos();
            Choreographer.getInstance().postFrameCallback(splashLogoFrameImageView.l);
        }
        try {
            px8 px8Var = Result.Companion;
            ir irVar = splashLogoFrameImageView.a;
            if (irVar != null) {
                lt8.a.C();
                a.b((a) irVar.b, (ImageView) irVar.c, irVar.a);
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
            splashLogoFrameImageView.h(thM809exceptionOrNullimpl);
        }
    }
}
