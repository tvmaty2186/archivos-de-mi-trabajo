package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lu extends pz {
    public final AppCompatSeekBar g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f3597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f3598i;
    public PorterDuff.Mode j;
    public boolean k;
    public boolean l;

    public lu(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f3598i = null;
        this.j = null;
        this.k = false;
        this.l = false;
        this.g = appCompatSeekBar;
    }

    @Override // defpackage.pz
    public final void d0(AttributeSet attributeSet, int i2) {
        super.d0(attributeSet, i2);
        AppCompatSeekBar appCompatSeekBar = this.g;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = ef8.f2679h;
        jw jwVarQ = jw.q(context, attributeSet, iArr, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        d7b.n(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        Drawable drawableI = jwVarQ.i(0);
        if (drawableI != null) {
            appCompatSeekBar.setThumb(drawableI);
        }
        Drawable drawableH = jwVarQ.h(1);
        Drawable drawable = this.f3597h;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f3597h = drawableH;
        if (drawableH != null) {
            drawableH.setCallback(appCompatSeekBar);
            o03.b(drawableH, appCompatSeekBar.getLayoutDirection());
            if (drawableH.isStateful()) {
                drawableH.setState(appCompatSeekBar.getDrawableState());
            }
            t0();
        }
        appCompatSeekBar.invalidate();
        if (typedArray.hasValue(3)) {
            this.j = a13.c(typedArray.getInt(3, -1), this.j);
            this.l = true;
        }
        if (typedArray.hasValue(2)) {
            this.f3598i = jwVarQ.g(2);
            this.k = true;
        }
        jwVarQ.r();
        t0();
    }

    public final void t0() {
        Drawable drawable = this.f3597h;
        if (drawable != null) {
            if (this.k || this.l) {
                Drawable drawableMutate = drawable.mutate();
                this.f3597h = drawableMutate;
                if (this.k) {
                    n03.h(drawableMutate, this.f3598i);
                }
                if (this.l) {
                    n03.i(this.f3597h, this.j);
                }
                if (this.f3597h.isStateful()) {
                    this.f3597h.setState(this.g.getDrawableState());
                }
            }
        }
    }

    public final void u0(Canvas canvas) {
        if (this.f3597h != null) {
            AppCompatSeekBar appCompatSeekBar = this.g;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f3597h.getIntrinsicWidth();
                int intrinsicHeight = this.f3597h.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i3 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f3597h.setBounds(-i2, -i3, i2, i3);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f3597h.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
