package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q0b extends t0b {
    public wj1 d;
    public float e;
    public wj1 f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3926i;
    public float j;
    public float k;
    public Paint.Cap l;
    public Paint.Join m;
    public float n;

    @Override // defpackage.s0b
    public final boolean a() {
        return this.f.k() || this.d.k();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // defpackage.s0b
    public final boolean b(int[] iArr) {
        boolean z;
        wj1 wj1Var = this.f;
        boolean z2 = true;
        if (wj1Var.k()) {
            ColorStateList colorStateList = (ColorStateList) wj1Var.d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != wj1Var.b) {
                wj1Var.b = colorForState;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        wj1 wj1Var2 = this.d;
        if (wj1Var2.k()) {
            ColorStateList colorStateList2 = (ColorStateList) wj1Var2.d;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != wj1Var2.b) {
                wj1Var2.b = colorForState2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return z | z2;
    }

    public float getFillAlpha() {
        return this.f3925h;
    }

    public int getFillColor() {
        return this.f.b;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.d.b;
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.f3926i;
    }

    public void setFillAlpha(float f) {
        this.f3925h = f;
    }

    public void setFillColor(int i2) {
        this.f.b = i2;
    }

    public void setStrokeAlpha(float f) {
        this.g = f;
    }

    public void setStrokeColor(int i2) {
        this.d.b = i2;
    }

    public void setStrokeWidth(float f) {
        this.e = f;
    }

    public void setTrimPathEnd(float f) {
        this.j = f;
    }

    public void setTrimPathOffset(float f) {
        this.k = f;
    }

    public void setTrimPathStart(float f) {
        this.f3926i = f;
    }
}
