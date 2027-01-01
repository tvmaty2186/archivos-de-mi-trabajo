package io.bidmachine.iab.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import defpackage.ab1;
import defpackage.bb1;
import defpackage.c6;
import defpackage.g5;
import defpackage.vq4;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public class CloseableLayout extends FrameLayout {
    public final bb1 a;
    public vq4 b;
    public vq4 c;
    public c6 d;
    public ab1 e;
    public IabElementStyle f;
    public IabElementStyle g;

    public CloseableLayout(Context context) {
        super(context);
        bb1 bb1Var = new bb1();
        bb1Var.a = false;
        bb1Var.b = 0.0f;
        bb1Var.c = 0L;
        bb1Var.d = 0L;
        bb1Var.e = 0L;
        bb1Var.f = 0L;
        this.a = bb1Var;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        View view2;
        View view3;
        super.addView(view, i2, layoutParams);
        vq4 vq4Var = this.b;
        if (vq4Var != null && (view3 = vq4Var.b) != null) {
            view3.bringToFront();
        }
        vq4 vq4Var2 = this.c;
        if (vq4Var2 == null || (view2 = vq4Var2.b) == null) {
            return;
        }
        view2.bringToFront();
    }

    public final void d() {
        bb1 bb1Var = this.a;
        long j = bb1Var.c;
        if (j == 0 || bb1Var.d >= j) {
            Runnable runnable = this.d;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.d = null;
            }
            if (this.b == null) {
                this.b = new vq4(0, new g5(this, 3));
            }
            this.b.b(getContext(), this, this.f);
            vq4 vq4Var = this.c;
            if (vq4Var != null) {
                vq4Var.f();
                return;
            }
            return;
        }
        vq4 vq4Var2 = this.b;
        if (vq4Var2 != null) {
            vq4Var2.f();
        }
        if (this.c == null) {
            this.c = new vq4(1, null);
        }
        this.c.b(getContext(), this, this.g);
        if (isShown()) {
            Runnable runnable2 = this.d;
            if (runnable2 != null) {
                removeCallbacks(runnable2);
                this.d = null;
            }
            c6 c6Var = new c6(this, 12);
            this.d = c6Var;
            postDelayed(c6Var, 50L);
        }
    }

    public boolean f() {
        bb1 bb1Var = this.a;
        long j = bb1Var.c;
        return j == 0 || bb1Var.d >= j;
    }

    public final void g(float f, boolean z) {
        bb1 bb1Var = this.a;
        if (bb1Var.a == z && bb1Var.b == f) {
            return;
        }
        bb1Var.a = z;
        bb1Var.b = f;
        bb1Var.c = (long) (f * 1000.0f);
        bb1Var.d = 0L;
        if (z) {
            d();
            return;
        }
        vq4 vq4Var = this.b;
        if (vq4Var != null) {
            vq4Var.f();
        }
        vq4 vq4Var2 = this.c;
        if (vq4Var2 != null) {
            vq4Var2.f();
        }
        c6 c6Var = this.d;
        if (c6Var != null) {
            removeCallbacks(c6Var);
            this.d = null;
        }
    }

    public long getOnScreenTimeMs() {
        bb1 bb1Var = this.a;
        return bb1Var.e > 0 ? System.currentTimeMillis() - bb1Var.e : bb1Var.f;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        bb1 bb1Var = this.a;
        if (i2 != 0) {
            Runnable runnable = this.d;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.d = null;
            }
        } else {
            long j = bb1Var.c;
            if (j != 0 && bb1Var.d < j && bb1Var.a && isShown()) {
                Runnable runnable2 = this.d;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.d = null;
                }
                c6 c6Var = new c6(this, 12);
                this.d = c6Var;
                postDelayed(c6Var, 50L);
            }
        }
        boolean z = i2 == 0;
        if (bb1Var.e > 0) {
            bb1Var.f = (System.currentTimeMillis() - bb1Var.e) + bb1Var.f;
        }
        if (z) {
            bb1Var.e = System.currentTimeMillis();
        } else {
            bb1Var.e = 0L;
        }
    }

    public void setCloseClickListener(@Nullable ab1 ab1Var) {
        this.e = ab1Var;
    }

    public void setCloseStyle(@Nullable IabElementStyle iabElementStyle) {
        this.f = iabElementStyle;
        vq4 vq4Var = this.b;
        if (vq4Var == null || vq4Var.b == null) {
            return;
        }
        vq4Var.b(getContext(), this, iabElementStyle);
    }

    public void setCountDownStyle(@Nullable IabElementStyle iabElementStyle) {
        this.g = iabElementStyle;
        vq4 vq4Var = this.c;
        if (vq4Var == null || vq4Var.b == null) {
            return;
        }
        vq4Var.b(getContext(), this, iabElementStyle);
    }
}
