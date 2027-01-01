package com.scwang.smart.refresh.layout.simple;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import defpackage.ar8;
import defpackage.br8;
import defpackage.er8;
import defpackage.fr8;
import defpackage.or9;
import defpackage.si5;
import defpackage.yq8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SimpleComponent extends RelativeLayout implements yq8 {
    public final View a;
    public or9 b;
    public final yq8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimpleComponent(View view) {
        super(view.getContext(), null, 0);
        yq8 yq8Var = view instanceof yq8 ? (yq8) view : null;
        this.a = view;
        this.c = yq8Var;
        boolean z = this instanceof ar8;
        or9 or9Var = or9.f;
        if (z && (yq8Var instanceof br8) && yq8Var.getSpinnerStyle() == or9Var) {
            yq8Var.getView().setScaleY(-1.0f);
        } else if ((this instanceof br8) && (yq8Var instanceof ar8) && yq8Var.getSpinnerStyle() == or9Var) {
            yq8Var.getView().setScaleY(-1.0f);
        }
    }

    public final boolean a() {
        yq8 yq8Var = this.c;
        return (yq8Var == null || yq8Var == this || !((SimpleComponent) yq8Var).a()) ? false : true;
    }

    public void b(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        if ((this instanceof ar8) && (yq8Var instanceof br8)) {
            if (refreshState.isFooter) {
                refreshState = refreshState.toHeader();
            }
            if (refreshState2.isFooter) {
                refreshState2 = refreshState2.toHeader();
            }
        } else if ((this instanceof br8) && (yq8Var instanceof ar8)) {
            if (refreshState.isHeader) {
                refreshState = refreshState.toFooter();
            }
            if (refreshState2.isHeader) {
                refreshState2 = refreshState2.toFooter();
            }
        }
        yq8Var.b(smartRefreshLayout, refreshState, refreshState2);
    }

    public final void c(float f, int i2, int i3) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        ((SimpleComponent) yq8Var).c(f, i2, i3);
    }

    public final void d(boolean z, float f, int i2, int i3, int i4) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        ((SimpleComponent) yq8Var).d(z, f, i2, i3, i4);
    }

    public void e(er8 er8Var, int i2, int i3) {
        yq8 yq8Var = this.c;
        if (yq8Var != null && yq8Var != this) {
            yq8Var.e(er8Var, i2, i3);
            return;
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                int i4 = ((SmartRefreshLayout.LayoutParams) layoutParams).a;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ((si5) er8Var).b;
                if (smartRefreshLayout.w0 == null && i4 != 0) {
                    smartRefreshLayout.w0 = new Paint();
                }
                if (equals(smartRefreshLayout.t0)) {
                    smartRefreshLayout.C0 = i4;
                } else if (equals(smartRefreshLayout.u0)) {
                    smartRefreshLayout.D0 = i4;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yq8) && getView() == ((yq8) obj).getView();
        }
        return true;
    }

    public final void f(SmartRefreshLayout smartRefreshLayout, int i2, int i3) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        ((SimpleComponent) yq8Var).f(smartRefreshLayout, i2, i3);
    }

    public void g(fr8 fr8Var, int i2, int i3) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        yq8Var.g(fr8Var, i2, i3);
    }

    @Override // defpackage.yq8
    @NonNull
    public or9 getSpinnerStyle() {
        int i2;
        or9 or9Var = this.b;
        if (or9Var != null) {
            return or9Var;
        }
        yq8 yq8Var = this.c;
        if (yq8Var != null && yq8Var != this) {
            return yq8Var.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                or9 or9Var2 = ((SmartRefreshLayout.LayoutParams) layoutParams).b;
                this.b = or9Var2;
                if (or9Var2 != null) {
                    return or9Var2;
                }
            }
            if (layoutParams != null && ((i2 = layoutParams.height) == 0 || i2 == -1)) {
                for (int i3 = 0; i3 < 5; i3++) {
                    or9 or9Var3 = or9.g[i3];
                    if (or9Var3.b) {
                        this.b = or9Var3;
                        return or9Var3;
                    }
                }
            }
        }
        or9 or9Var4 = or9.c;
        this.b = or9Var4;
        return or9Var4;
    }

    @Override // defpackage.yq8
    @NonNull
    public View getView() {
        View view = this.a;
        return view == null ? this : view;
    }

    public int h(fr8 fr8Var, boolean z) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return 0;
        }
        return yq8Var.h(fr8Var, z);
    }

    public final boolean i(boolean z) {
        yq8 yq8Var = this.c;
        return (yq8Var instanceof ar8) && ((SimpleComponent) ((ar8) yq8Var)).i(z);
    }

    @Override // defpackage.yq8
    public void setPrimaryColors(int... iArr) {
        yq8 yq8Var = this.c;
        if (yq8Var == null || yq8Var == this) {
            return;
        }
        yq8Var.setPrimaryColors(iArr);
    }
}
