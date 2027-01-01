package razerdp.basepopup;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import defpackage.c6;
import defpackage.cf;
import defpackage.dg0;
import defpackage.eg0;
import defpackage.em5;
import defpackage.fm5;
import defpackage.hg0;
import defpackage.ig0;
import defpackage.qhc;
import defpackage.r38;
import defpackage.uz;
import defpackage.w38;
import defpackage.z38;
import defpackage.z6;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements fm5 {
    public int A;
    public r38 B;
    public int C;
    public ViewGroup.MarginLayoutParams D;
    public eg0 E;
    public em5 F;
    public Rect G;
    public Rect H;
    public int I;
    public int J;
    public boolean K;
    public c6 L;
    public b a;
    public WeakHashMap b;
    public uz c;
    public boolean d;
    public int e;
    public BasePopupWindow$Priority f;
    public BasePopupHelper$ShowMode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4029i;
    public Animation j;
    public Animation k;
    public boolean l;
    public boolean m;
    public AlphaAnimation n;
    public AlphaAnimation o;
    public boolean p;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public BasePopupWindow$GravityMode u;
    public BasePopupWindow$GravityMode v;
    public int w;
    public int x;
    public Rect y;
    public Drawable z;

    public final void a(boolean z) {
        b bVar = this.a;
        if (bVar == null || bVar.f4031i == null) {
            return;
        }
        if (!z || (this.f4029i & 8388608) == 0) {
            this.e = (this.e & (-2)) | 2;
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            if (z) {
                this.a.f4031i.getWidth();
                this.a.f4031i.getHeight();
                if (!this.m) {
                    if (this.k == null) {
                        AnimationSet animationSetE = this.a.e();
                        this.k = animationSetE;
                        long duration = animationSetE.getDuration();
                        if (duration < 0) {
                            duration = 0;
                        }
                        this.s = duration;
                    }
                    if (this.k == null) {
                        this.a.getClass();
                    }
                }
                this.m = true;
                Animation animation = this.k;
                if (animation != null) {
                    animation.cancel();
                    this.a.f4031i.startAnimation(this.k);
                    this.f4029i = 8388608 | this.f4029i;
                }
                messageObtain.arg1 = 1;
                this.a.f4031i.removeCallbacks(this.L);
                this.a.f4031i.postDelayed(this.L, Math.max(this.s, 0L));
            } else {
                messageObtain.arg1 = 0;
                this.a.k();
            }
            hg0.f = (hg0) ig0.a.remove(String.valueOf(this.a));
            i(messageObtain);
        }
    }

    public final int b() {
        Rect rect = this.H;
        if (rect != null) {
            if (Build.VERSION.SDK_INT < 28) {
                rect.setEmpty();
            } else {
                try {
                    DisplayCutout displayCutout = this.a.d.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                    if (displayCutout == null) {
                        rect.setEmpty();
                    } else {
                        rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                    }
                } catch (Exception e) {
                    razerdp.util.log.b.b("BasePopup", e);
                }
            }
        }
        if (rect.left > 0) {
            return 3;
        }
        if (rect.top > 0) {
            return 48;
        }
        if (rect.right > 0) {
            return 5;
        }
        return rect.bottom > 0 ? 80 : 0;
    }

    public final ViewGroup.MarginLayoutParams c() {
        if (this.D == null) {
            this.D = new ViewGroup.MarginLayoutParams(-1, -2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.D;
        int i2 = marginLayoutParams.width;
        int i3 = marginLayoutParams.height;
        return marginLayoutParams;
    }

    public final int d() {
        Rect rect = this.G;
        HashMap map = w38.a;
        if (rect == null || rect.isEmpty()) {
            return 0;
        }
        if (rect.left > 0) {
            return 5;
        }
        if (rect.top <= 0) {
            return rect.width() > rect.height() ? 48 : 3;
        }
        return 80;
    }

    public final boolean e() {
        return (this.f4029i & 512) != 0;
    }

    public final void f() {
        if ((this.f4029i & 1024) == 0 || !this.K) {
            return;
        }
        qhc.o(this.a.d);
    }

    public final void g() {
        em5 em5Var;
        this.e |= 1;
        int i2 = 3;
        if (this.F == null) {
            Activity activity = this.a.d;
            cf cfVar = new cf(this, i2);
            if (activity != null) {
                View decorView = activity.getWindow().getDecorView();
                em5Var = new em5(decorView, cfVar);
                HashMap map = w38.a;
                try {
                    decorView.getViewTreeObserver().removeOnGlobalLayoutListener(em5Var);
                    decorView.getViewTreeObserver().addOnGlobalLayoutListener(em5Var);
                } catch (Exception e) {
                    razerdp.util.log.b.b("BasePopup", e);
                }
            } else {
                em5Var = null;
            }
            this.F = em5Var;
        }
        View decorView2 = this.a.d.getWindow().getDecorView();
        em5 em5Var2 = this.F;
        HashMap map2 = w38.a;
        try {
            decorView2.getViewTreeObserver().removeOnGlobalLayoutListener(em5Var2);
            decorView2.getViewTreeObserver().addOnGlobalLayoutListener(em5Var2);
        } catch (Exception e2) {
            razerdp.util.log.b.b("BasePopup", e2);
        }
        if ((this.f4029i & 4194304) != 0) {
            return;
        }
        this.a.f4031i.getViewTreeObserver().addOnGlobalLayoutListener(new z6(this, i2));
    }

    public final void h(View view, boolean z) {
        z38 z38Var;
        eg0 eg0Var = this.E;
        if (eg0Var == null) {
            eg0 eg0Var2 = new eg0();
            eg0Var2.b = view;
            eg0Var2.a = z;
            this.E = eg0Var2;
        } else {
            eg0Var.b = view;
            eg0Var.a = z;
        }
        if (z) {
            this.g = BasePopupHelper$ShowMode.POSITION;
        } else {
            this.g = view == null ? BasePopupHelper$ShowMode.SCREEN : BasePopupHelper$ShowMode.RELATIVE_TO_ANCHOR;
        }
        Rect rect = this.y;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i2 = iArr[0];
            rect.set(i2, iArr[1], view.getWidth() + i2, view.getHeight() + iArr[1]);
        } else if (this.g != BasePopupHelper$ShowMode.POSITION) {
            rect.setEmpty();
        }
        b bVar = this.a;
        if (bVar == null || (z38Var = bVar.g) == null) {
            return;
        }
        z38Var.setSoftInputMode(this.C);
        this.a.g.setAnimationStyle(0);
        this.a.g.setTouchable((this.f4029i & 134217728) != 0);
        this.a.g.setFocusable((this.f4029i & 134217728) != 0);
    }

    public final void i(Message message) {
        if (message.what < 0) {
            return;
        }
        for (Map.Entry entry : this.b.entrySet()) {
            if (entry.getValue() != null) {
                ((dg0) entry.getValue()).a(message);
            }
        }
    }
}
