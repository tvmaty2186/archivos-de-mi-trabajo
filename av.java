package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class av {
    public final TextView a;
    public zda b;
    public zda c;
    public zda d;
    public zda e;
    public zda f;
    public zda g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zda f299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final iv f300i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public av(TextView textView) {
        this.a = textView;
        this.f300i = new iv(textView);
    }

    public static zda c(Context context, gu guVar, int i2) {
        ColorStateList colorStateListF;
        synchronized (guVar) {
            colorStateListF = guVar.a.f(i2, context);
        }
        if (colorStateListF == null) {
            return null;
        }
        zda zdaVar = new zda();
        zdaVar.b = true;
        zdaVar.c = colorStateListF;
        return zdaVar;
    }

    public final void a(Drawable drawable, zda zdaVar) {
        if (drawable == null || zdaVar == null) {
            return;
        }
        gu.e(drawable, zdaVar, this.a.getDrawableState());
    }

    public final void b() {
        zda zdaVar = this.b;
        TextView textView = this.a;
        if (zdaVar != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        zda zdaVar = this.f299h;
        if (zdaVar != null) {
            return (ColorStateList) zdaVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        zda zdaVar = this.f299h;
        if (zdaVar != null) {
            return (PorterDuff.Mode) zdaVar.d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x039f  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:234:0x03ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:241:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:244:? A[RETURN, SYNTHETIC] */
    public final void f(AttributeSet attributeSet, int i2) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        int i3;
        float dimensionPixelSize;
        int i4;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        TextView textView = this.a;
        Context context = textView.getContext();
        gu guVarA = gu.a();
        int[] iArr = ef8.f2680i;
        jw jwVarQ = jw.q(context, attributeSet, iArr, i2);
        d7b.n(textView, textView.getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.b = c(context, guVarA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = c(context, guVarA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = c(context, guVarA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = c(context, guVarA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f = c(context, guVarA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, guVarA, typedArray.getResourceId(6, 0));
        }
        jwVarQ.r();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = ef8.z;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            jw jwVar = new jw(context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            m(context, jwVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (Build.VERSION.SDK_INT < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            jwVar.r();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
        jw jwVar2 = new jw(context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i5 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, jwVar2);
        jwVar2.r();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            yu.d(textView, string);
        }
        if (string2 != null) {
            xu.b(textView, xu.a(string2));
        }
        iv ivVar = this.f300i;
        Context context2 = ivVar.j;
        int[] iArr3 = ef8.j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i2, 0);
        TextView textView2 = ivVar.f3330i;
        d7b.n(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i2, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            ivVar.a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i6 = 0; i6 < length; i6++) {
                    iArr4[i6] = typedArrayObtainTypedArray.getDimensionPixelSize(i6, -1);
                }
                ivVar.f = iv.b(iArr4);
                ivVar.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!ivVar.i()) {
            ivVar.a = 0;
        } else if (ivVar.a == 1) {
            if (!ivVar.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                float f = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                ivVar.j(dimension2, f, dimension);
            }
            ivVar.g();
        }
        if (cfb.c && ivVar.a != 0) {
            int[] iArr5 = ivVar.f;
            if (iArr5.length > 0) {
                if (yu.a(textView) != -1.0f) {
                    yu.b(textView, Math.round(ivVar.d), Math.round(ivVar.e), Math.round(ivVar.c), 0);
                } else {
                    yu.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? guVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? guVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? guVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? guVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? guVarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? guVarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = pq1.getColorStateList(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            eba.f(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            eba.g(textView, a13.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i3 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i7 = typedValuePeekValue.data;
                int i8 = i7 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i7);
                i4 = i8;
                i3 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i3) {
                r34.J(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i3) {
                r34.K(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != -1.0f) {
                if (i4 == i3) {
                    r34.L(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    iba.a(textView, i4, dimensionPixelSize);
                } else {
                    r34.L(textView, Math.round(TypedValue.applyDimension(i4, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i3 = -1;
        dimensionPixelSize = -1.0f;
        i4 = i3;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i3) {
            r34.J(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i3) {
            r34.K(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i4 == i3) {
                r34.L(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                iba.a(textView, i4, dimensionPixelSize);
            } else {
                r34.L(textView, Math.round(TypedValue.applyDimension(i4, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(int i2, Context context) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, ef8.z);
        jw jwVar = new jw(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, jwVar);
        if (Build.VERSION.SDK_INT >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            yu.d(textView, string);
        }
        jwVar.r();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(int i2, int i3, int i4, int i5) {
        iv ivVar = this.f300i;
        if (ivVar.i()) {
            DisplayMetrics displayMetrics = ivVar.j.getResources().getDisplayMetrics();
            ivVar.j(TypedValue.applyDimension(i5, i2, displayMetrics), TypedValue.applyDimension(i5, i3, displayMetrics), TypedValue.applyDimension(i5, i4, displayMetrics));
            if (ivVar.g()) {
                ivVar.a();
            }
        }
    }

    public final void i(int[] iArr, int i2) {
        iv ivVar = this.f300i;
        if (ivVar.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i2 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = ivVar.j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArrCopyOf[i3] = Math.round(TypedValue.applyDimension(i2, iArr[i3], displayMetrics));
                    }
                }
                ivVar.f = iv.b(iArrCopyOf);
                if (!ivVar.h()) {
                    l2c.h(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                ivVar.g = false;
            }
            if (ivVar.g()) {
                ivVar.a();
            }
        }
    }

    public final void j(int i2) {
        iv ivVar = this.f300i;
        if (ivVar.i()) {
            if (i2 == 0) {
                ivVar.a = 0;
                ivVar.d = -1.0f;
                ivVar.e = -1.0f;
                ivVar.c = -1.0f;
                ivVar.f = new int[0];
                ivVar.b = false;
                return;
            }
            if (i2 != 1) {
                zg0.p(dv9.h("Unknown auto-size text type: ", i2));
                return;
            }
            DisplayMetrics displayMetrics = ivVar.j.getResources().getDisplayMetrics();
            ivVar.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (ivVar.g()) {
                ivVar.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f299h == null) {
            this.f299h = new zda();
        }
        zda zdaVar = this.f299h;
        zdaVar.c = colorStateList;
        zdaVar.b = colorStateList != null;
        this.b = zdaVar;
        this.c = zdaVar;
        this.d = zdaVar;
        this.e = zdaVar;
        this.f = zdaVar;
        this.g = zdaVar;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.f299h == null) {
            this.f299h = new zda();
        }
        zda zdaVar = this.f299h;
        zdaVar.d = mode;
        zdaVar.a = mode != null;
        this.b = zdaVar;
        this.c = zdaVar;
        this.d = zdaVar;
        this.e = zdaVar;
        this.f = zdaVar;
        this.g = zdaVar;
    }

    public final void m(Context context, jw jwVar) {
        String string;
        int i2 = this.j;
        TypedArray typedArray = (TypedArray) jwVar.b;
        this.j = typedArray.getInt(2, i2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.k = i4;
            if (i4 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i5 = typedArray.getInt(1, 1);
                if (i5 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i5 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i6 = typedArray.hasValue(12) ? 12 : 10;
        int i7 = this.k;
        int i8 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = jwVar.j(i6, this.j, new vu(this, i7, i8, new WeakReference(this.a)));
                if (typefaceJ != null) {
                    if (i3 < 28 || this.k == -1) {
                        this.l = typefaceJ;
                    } else {
                        this.l = zu.a(Typeface.create(typefaceJ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i6)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = zu.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
