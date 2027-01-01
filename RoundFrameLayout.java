package com.newleaf.app.android.victor.view.roundview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.lb0;
import defpackage.m09;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class RoundFrameLayout extends FrameLayout {
    public final m09 a;

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m09 m09Var = new m09();
        this.a = m09Var;
        m09Var.b(context, attributeSet, this);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        m09 m09Var = this.a;
        canvas.saveLayer(m09Var.d, null, 31);
        super.draw(canvas);
        m09Var.a(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.a.c(i2, i3);
    }

    public void setRadius(float f) {
        this.a.d(f);
    }

    public void setRadiusBottom(float f) {
        this.a.f(f);
    }

    public void setRadiusBottomLeft(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        m09Var.r = lb0.o(context, f);
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusBottomRight(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        m09Var.s = lb0.o(context, f);
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusLeft(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, f);
        m09Var.p = fO;
        m09Var.r = fO;
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusRight(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, f);
        m09Var.q = fO;
        m09Var.s = fO;
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusTop(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, f);
        m09Var.p = fO;
        m09Var.q = fO;
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusTopLeft(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        m09Var.p = lb0.o(context, f);
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setRadiusTopRight(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        m09Var.q = lb0.o(context, f);
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setStrokeColor(int i2) {
        m09 m09Var = this.a;
        m09Var.n = i2;
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public void setStrokeWidth(float f) {
        m09 m09Var = this.a;
        Context context = m09Var.a;
        if (context == null) {
            return;
        }
        m09Var.o = lb0.o(context, f);
        if (m09Var.b != null) {
            m09Var.c(m09Var.l, m09Var.m);
            m09Var.b.invalidate();
        }
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public RoundFrameLayout(Context context) {
        this(context, null);
    }
}
