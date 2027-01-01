package com.google.accompanist.drawablepainter;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bxb;
import defpackage.ck6;
import defpackage.d01;
import defpackage.h03;
import defpackage.jg8;
import defpackage.l2c;
import defpackage.m96;
import defpackage.mm9;
import defpackage.od1;
import defpackage.q03;
import defpackage.qk;
import defpackage.r03;
import defpackage.rk;
import defpackage.sr8;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends androidx.compose.ui.graphics.painter.a implements sr8 {
    public final Drawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f967i;
    public final Lazy j;

    public a(Drawable drawable) {
        drawable.getClass();
        this.g = drawable;
        ck6 ck6Var = ck6.e;
        this.f966h = e.f(0, ck6Var);
        Lazy lazy = b.a;
        this.f967i = e.f(new mm9((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? mm9.c : bxb.b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), ck6Var);
        this.j = kotlin.a.b(new Function0<r03>() { // from class: com.google.accompanist.drawablepainter.DrawablePainter$callback$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final r03 invoke() {
                return new r03(this.this$0);
            }
        });
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sr8
    public final void a() {
        Drawable.Callback callback = (Drawable.Callback) this.j.getValue();
        Drawable drawable = this.g;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean b(float f) {
        this.g.setAlpha(jg8.d(m96.c(f * 255.0f), 0, 255));
        return true;
    }

    @Override // defpackage.sr8
    public final void c() {
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sr8
    public final void d() {
        Drawable drawable = this.g;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean e(od1 od1Var) {
        this.g.setColorFilter(od1Var != null ? od1Var.a : null);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void f(LayoutDirection layoutDirection) {
        layoutDirection.getClass();
        int i2 = q03.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 0;
        } else if (i2 != 2) {
            l2c.g();
            return;
        }
        this.g.setLayoutDirection(i3);
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final long h() {
        return ((mm9) this.f967i.getValue()).a;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void i(h03 h03Var) {
        h03Var.getClass();
        d01 d01VarY = h03Var.o().Y();
        ((Number) this.f966h.getValue()).intValue();
        int iC = m96.c(mm9.d(h03Var.c()));
        int iC2 = m96.c(mm9.b(h03Var.c()));
        Drawable drawable = this.g;
        drawable.setBounds(0, 0, iC, iC2);
        try {
            d01VarY.o();
            Canvas canvas = rk.a;
            drawable.draw(((qk) d01VarY).a);
        } finally {
            d01VarY.m();
        }
    }
}
