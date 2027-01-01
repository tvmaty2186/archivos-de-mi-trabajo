package defpackage;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import io.bidmachine.util.gradient.GradientDrawable$Orientation;
import io.bidmachine.util.gradient.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fb4 extends Drawable.ConstantState {
    public int a;
    public int b;
    public final GradientDrawable$Orientation c;
    public ColorStateList d;
    public ColorStateList e;
    public ColorStateList[] f;
    public final float[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2753i;
    public float[] j;
    public final Rect k;
    public final int l;
    public final int m;
    public final float n;
    public final float o;
    public final int p;
    public final int q;
    public boolean r;
    public final float s;
    public final float t;
    public float u;
    public int v;
    public boolean w;
    public boolean x;
    public ColorStateList y;
    public BlendMode z;

    public fb4(fb4 fb4Var) {
        fb4Var.getClass();
        this.f2752h = -1;
        this.l = -1;
        this.m = -1;
        this.n = 3.0f;
        this.o = 9.0f;
        this.p = -1;
        this.q = -1;
        this.s = 0.5f;
        this.t = 0.5f;
        this.u = 0.5f;
        this.z = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
        this.a = fb4Var.a;
        this.b = fb4Var.b;
        this.c = fb4Var.c;
        this.d = fb4Var.d;
        this.e = fb4Var.e;
        ColorStateList[] colorStateListArr = fb4Var.f;
        if (colorStateListArr != null) {
            this.f = (ColorStateList[]) colorStateListArr.clone();
        }
        float[] fArr = fb4Var.g;
        if (fArr != null) {
            this.g = (float[]) fArr.clone();
        }
        this.f2752h = fb4Var.f2752h;
        this.f2753i = fb4Var.f2753i;
        float[] fArr2 = fb4Var.j;
        if (fArr2 != null) {
            this.j = (float[]) fArr2.clone();
        }
        Rect rect = fb4Var.k;
        if (rect != null) {
            this.k = new Rect(rect);
        }
        this.l = fb4Var.l;
        this.m = fb4Var.m;
        this.n = fb4Var.n;
        this.o = fb4Var.o;
        this.p = fb4Var.p;
        this.q = fb4Var.q;
        this.r = fb4Var.r;
        this.s = fb4Var.s;
        this.t = fb4Var.t;
        this.u = fb4Var.u;
        this.v = fb4Var.v;
        this.w = fb4Var.w;
        this.x = fb4Var.x;
        this.y = fb4Var.y;
        this.z = fb4Var.z;
    }

    public final void a() {
        Boolean boolValueOf;
        boolean z;
        boolean z2 = false;
        this.w = false;
        this.x = false;
        ColorStateList[] colorStateListArr = this.f;
        if (colorStateListArr == null && this.d == null) {
            return;
        }
        if (colorStateListArr != null) {
            int length = colorStateListArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ColorStateList colorStateList = colorStateListArr[i2];
                    if (colorStateList != null && ((colorStateList.getDefaultColor() >> 24) & 255) != 255) {
                        z = true;
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.b(boolValueOf, Boolean.TRUE)) {
            return;
        }
        this.x = true;
        if (this.f2753i <= 0.0f && this.j == null) {
            z2 = true;
        }
        this.w = z2;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i2 = this.a;
        ColorStateList colorStateList = this.e;
        int changingConfigurations = i2 | (colorStateList != null ? colorStateList.getChangingConfigurations() : 0);
        ColorStateList colorStateList2 = this.d;
        int changingConfigurations2 = changingConfigurations | (colorStateList2 != null ? colorStateList2.getChangingConfigurations() : 0);
        ColorStateList colorStateList3 = this.y;
        return changingConfigurations2 | (colorStateList3 != null ? colorStateList3.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new a(this);
    }

    public fb4(GradientDrawable$Orientation gradientDrawable$Orientation, int[] iArr) {
        ColorStateList[] colorStateListArr;
        gradientDrawable$Orientation.getClass();
        this.f2752h = -1;
        this.l = -1;
        this.m = -1;
        this.n = 3.0f;
        this.o = 9.0f;
        this.p = -1;
        this.q = -1;
        this.s = 0.5f;
        this.t = 0.5f;
        this.u = 0.5f;
        this.z = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
        this.c = gradientDrawable$Orientation;
        if (iArr != null) {
            colorStateListArr = this.f;
            colorStateListArr = (colorStateListArr == null || colorStateListArr.length != iArr.length) ? new ColorStateList[iArr.length] : colorStateListArr;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArr[i2]);
                colorStateListValueOf.getClass();
                colorStateListArr[i2] = colorStateListValueOf;
            }
        } else {
            colorStateListArr = null;
        }
        this.f = colorStateListArr;
        this.d = null;
        a();
    }
}
