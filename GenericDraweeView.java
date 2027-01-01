package com.facebook.drawee.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import com.facebook.drawee.a;
import com.facebook.drawee.generic.RoundingParams$RoundingMethod;
import defpackage.d74;
import defpackage.e74;
import defpackage.f60;
import defpackage.g19;
import defpackage.gf8;
import defpackage.iw6;
import defpackage.w34;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GenericDraweeView extends DraweeView<d74> {
    public GenericDraweeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x032b A[PHI: r1 r2 r3
      0x032b: PHI (r1v21 boolean) = (r1v16 boolean), (r1v23 boolean) binds: [B:191:0x034b, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]
      0x032b: PHI (r2v14 boolean) = (r2v10 boolean), (r2v16 boolean) binds: [B:191:0x034b, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]
      0x032b: PHI (r3v13 boolean) = (r3v8 boolean), (r3v15 boolean) binds: [B:191:0x034b, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:176:0x032d A[PHI: r1 r2 r3
      0x032d: PHI (r1v18 boolean) = (r1v16 boolean), (r1v16 boolean), (r1v23 boolean), (r1v23 boolean) binds: [B:190:0x0349, B:191:0x034b, B:173:0x0327, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]
      0x032d: PHI (r2v12 boolean) = (r2v10 boolean), (r2v10 boolean), (r2v16 boolean), (r2v16 boolean) binds: [B:190:0x0349, B:191:0x034b, B:173:0x0327, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]
      0x032d: PHI (r3v10 boolean) = (r3v8 boolean), (r3v8 boolean), (r3v15 boolean), (r3v15 boolean) binds: [B:190:0x0349, B:191:0x034b, B:173:0x0327, B:174:0x0329] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public final void c(Context context, AttributeSet attributeSet) throws Throwable {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        boolean z;
        boolean z2;
        int i7;
        boolean z3;
        int i8;
        boolean z4;
        boolean z5;
        boolean z6;
        int i9;
        int i10;
        int i11;
        int i12;
        float f2;
        int i13;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        Context context2 = context;
        w34.y();
        w34.y();
        e74 e74Var = new e74(context2.getResources());
        int i16 = 4;
        int i17 = 3;
        int i18 = 7;
        int i19 = 2;
        int i20 = 8;
        int i21 = 6;
        float f3 = 0.0f;
        ?? r12 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a.a);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                int integer = 0;
                int i22 = 0;
                int dimensionPixelSize = 0;
                boolean z15 = true;
                boolean z16 = true;
                boolean z17 = true;
                boolean z18 = true;
                boolean z19 = true;
                boolean z20 = true;
                boolean z21 = true;
                boolean z22 = true;
                while (i22 < indexCount) {
                    try {
                        int index = typedArrayObtainStyledAttributes.getIndex(i22);
                        if (index == 0) {
                            try {
                                e74Var.l = iw6.D(typedArrayObtainStyledAttributes, index);
                                i9 = i21;
                                z8 = z15;
                                z13 = z22;
                                i14 = dimensionPixelSize;
                                i15 = integer;
                                i13 = i16;
                                z14 = z17;
                                i12 = i17;
                                z11 = z21;
                                i10 = i18;
                                z10 = z19;
                                i11 = i19;
                                z9 = z16;
                                f2 = f3;
                                z7 = z18;
                                integer = i15;
                                z12 = z14;
                                dimensionPixelSize = i14;
                                z22 = z13;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } else if (index == i21) {
                            e74Var.d = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                            i9 = i21;
                            z8 = z15;
                            z13 = z22;
                            i14 = dimensionPixelSize;
                            i15 = integer;
                            i13 = i16;
                            z14 = z17;
                            i12 = i17;
                            z11 = z21;
                            i10 = i18;
                            z10 = z19;
                            i11 = i19;
                            z9 = z16;
                            f2 = f3;
                            z7 = z18;
                            integer = i15;
                            z12 = z14;
                            dimensionPixelSize = i14;
                            z22 = z13;
                        } else {
                            i9 = i21;
                            if (index == i20) {
                                Drawable drawableA = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                                if (drawableA == null) {
                                    e74Var.o = null;
                                } else {
                                    StateListDrawable stateListDrawable = new StateListDrawable();
                                    stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableA);
                                    e74Var.o = stateListDrawable;
                                }
                            } else if (index == 10) {
                                e74Var.j = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == i19) {
                                e74Var.b = typedArrayObtainStyledAttributes.getInt(index, r12);
                            } else if (index == 28) {
                                e74Var.c = typedArrayObtainStyledAttributes.getFloat(index, f3);
                            } else if (index == i18) {
                                e74Var.e = iw6.D(typedArrayObtainStyledAttributes, index);
                            } else if (index == 12) {
                                e74Var.f = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == 13) {
                                e74Var.g = iw6.D(typedArrayObtainStyledAttributes, index);
                            } else if (index == i17) {
                                e74Var.f2663h = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == i16) {
                                e74Var.f2664i = iw6.D(typedArrayObtainStyledAttributes, index);
                            } else if (index == 11) {
                                e74Var.k = iw6.D(typedArrayObtainStyledAttributes, index);
                            } else {
                                if (index == 9) {
                                    integer = typedArrayObtainStyledAttributes.getInteger(index, integer);
                                } else if (index == 1) {
                                    e74Var.m = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                                } else if (index == 5) {
                                    Drawable drawableA2 = iw6.A(context2, typedArrayObtainStyledAttributes, index);
                                    if (drawableA2 == null) {
                                        e74Var.n = null;
                                    } else {
                                        e74Var.n = Arrays.asList(drawableA2);
                                    }
                                } else if (index == 14) {
                                    iw6.C(e74Var).b = typedArrayObtainStyledAttributes.getBoolean(index, r12);
                                } else {
                                    if (index != 24) {
                                        i14 = dimensionPixelSize;
                                        if (index == 20) {
                                            z8 = z15;
                                            try {
                                                z15 = typedArrayObtainStyledAttributes.getBoolean(index, z8);
                                                dimensionPixelSize = i14;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } else {
                                            z8 = z15;
                                            i13 = i16;
                                            if (index == 21) {
                                                try {
                                                    z17 = typedArrayObtainStyledAttributes.getBoolean(index, z17);
                                                    dimensionPixelSize = i14;
                                                    z12 = z17;
                                                    i12 = i17;
                                                    z11 = z21;
                                                    i10 = i18;
                                                    z10 = z19;
                                                    i11 = i19;
                                                    z9 = z16;
                                                    f2 = f3;
                                                    z7 = z18;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            } else {
                                                z12 = z17;
                                                i12 = i17;
                                                if (index == 16) {
                                                    try {
                                                        z21 = typedArrayObtainStyledAttributes.getBoolean(index, z21);
                                                        dimensionPixelSize = i14;
                                                        z11 = z21;
                                                        i10 = i18;
                                                        z10 = z19;
                                                        i11 = i19;
                                                        z9 = z16;
                                                        f2 = f3;
                                                        z7 = z18;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } else {
                                                    z11 = z21;
                                                    i10 = i18;
                                                    if (index == 17) {
                                                        try {
                                                            z19 = typedArrayObtainStyledAttributes.getBoolean(index, z19);
                                                            dimensionPixelSize = i14;
                                                            z10 = z19;
                                                            i11 = i19;
                                                            z9 = z16;
                                                            f2 = f3;
                                                            z7 = z18;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                    } else {
                                                        z10 = z19;
                                                        i11 = i19;
                                                        if (index != 22) {
                                                            z9 = z16;
                                                            f2 = f3;
                                                            if (index == 19) {
                                                                try {
                                                                    z18 = typedArrayObtainStyledAttributes.getBoolean(index, z18);
                                                                    dimensionPixelSize = i14;
                                                                    z7 = z18;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                }
                                                            } else {
                                                                z7 = z18;
                                                                if (index == 18) {
                                                                    z13 = z22;
                                                                    try {
                                                                        z22 = typedArrayObtainStyledAttributes.getBoolean(index, z13);
                                                                        dimensionPixelSize = i14;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                    }
                                                                } else {
                                                                    z13 = z22;
                                                                    if (index == 15) {
                                                                        try {
                                                                            z20 = typedArrayObtainStyledAttributes.getBoolean(index, z20);
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                        }
                                                                    } else {
                                                                        if (index == 23) {
                                                                            g19 g19VarC = iw6.C(e74Var);
                                                                            i15 = integer;
                                                                            g19VarC.d = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                                            g19VarC.a = RoundingParams$RoundingMethod.OVERLAY_COLOR;
                                                                            z14 = z12;
                                                                        } else {
                                                                            i15 = integer;
                                                                            if (index == 27) {
                                                                                try {
                                                                                    g19 g19VarC2 = iw6.C(e74Var);
                                                                                    float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                    g19VarC2.getClass();
                                                                                    z14 = z12;
                                                                                    try {
                                                                                        gf8.i("the border width cannot be < 0", dimensionPixelSize2 >= f2);
                                                                                        g19VarC2.e = dimensionPixelSize2;
                                                                                    } catch (Throwable th9) {
                                                                                        th = th9;
                                                                                        typedArrayObtainStyledAttributes.recycle();
                                                                                        context.getResources().getConfiguration().getLayoutDirection();
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    z14 = z12;
                                                                                }
                                                                            } else {
                                                                                z14 = z12;
                                                                                if (index == 25) {
                                                                                    iw6.C(e74Var).f = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                                                } else if (index == 26) {
                                                                                    g19 g19VarC3 = iw6.C(e74Var);
                                                                                    float dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                    g19VarC3.getClass();
                                                                                    gf8.i("the padding cannot be < 0", dimensionPixelSize3 >= f2);
                                                                                    g19VarC3.g = dimensionPixelSize3;
                                                                                }
                                                                            }
                                                                        }
                                                                        integer = i15;
                                                                        z12 = z14;
                                                                    }
                                                                    dimensionPixelSize = i14;
                                                                    z22 = z13;
                                                                }
                                                            }
                                                            typedArrayObtainStyledAttributes.recycle();
                                                            context.getResources().getConfiguration().getLayoutDirection();
                                                            throw th;
                                                        }
                                                        try {
                                                            z16 = typedArrayObtainStyledAttributes.getBoolean(index, z16);
                                                            dimensionPixelSize = i14;
                                                            z9 = z16;
                                                            f2 = f3;
                                                            z7 = z18;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        typedArrayObtainStyledAttributes.recycle();
                                        context.getResources().getConfiguration().getLayoutDirection();
                                        throw th;
                                    }
                                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                                }
                                z8 = z15;
                                i13 = i16;
                                z12 = z17;
                                i12 = i17;
                                z11 = z21;
                                i10 = i18;
                                z10 = z19;
                                i11 = i19;
                                z9 = z16;
                                f2 = f3;
                                z7 = z18;
                            }
                            z8 = z15;
                            z13 = z22;
                            i14 = dimensionPixelSize;
                            i15 = integer;
                            i13 = i16;
                            z14 = z17;
                            i12 = i17;
                            z11 = z21;
                            i10 = i18;
                            z10 = z19;
                            i11 = i19;
                            z9 = z16;
                            f2 = f3;
                            z7 = z18;
                            integer = i15;
                            z12 = z14;
                            dimensionPixelSize = i14;
                            z22 = z13;
                        }
                        i22++;
                        context2 = context;
                        z18 = z7;
                        f3 = f2;
                        i20 = 8;
                        r12 = 0;
                        z16 = z9;
                        i19 = i11;
                        z19 = z10;
                        i18 = i10;
                        z21 = z11;
                        i17 = i12;
                        z17 = z12;
                        i16 = i13;
                        z15 = z8;
                        i21 = i9;
                    } catch (Throwable th12) {
                        th = th12;
                    }
                }
                i6 = i21;
                boolean z23 = z15;
                boolean z24 = z22;
                int i23 = dimensionPixelSize;
                int i24 = integer;
                i2 = i16;
                boolean z25 = z17;
                i3 = i17;
                boolean z26 = z21;
                i4 = i18;
                boolean z27 = z19;
                i5 = i19;
                boolean z28 = z16;
                f = f3;
                boolean z29 = z18;
                typedArrayObtainStyledAttributes.recycle();
                if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                    z5 = z23 && z29;
                    z2 = z25 && z28;
                    z6 = z27 && z24;
                    if (z26 && z20) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z5 = z23 && z28;
                    z2 = z25 && z29;
                    z6 = z27 && z20;
                    if (z26 && z24) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                i8 = i23;
                z4 = z5;
                z = z6;
                i7 = i24;
            } catch (Throwable th13) {
                th = th13;
            }
        } else {
            i2 = 4;
            i3 = 3;
            i4 = 7;
            i5 = 2;
            i6 = 6;
            f = 0.0f;
            z = true;
            z2 = true;
            i7 = 0;
            z3 = true;
            i8 = 0;
            z4 = true;
        }
        if (e74Var.j != null && i7 > 0) {
            e74Var.j = new f60(e74Var.j, i7);
        }
        if (i8 > 0) {
            g19 g19VarC4 = iw6.C(e74Var);
            float f4 = z4 ? i8 : f;
            float f5 = z2 ? i8 : f;
            float f6 = z ? i8 : f;
            float f7 = z3 ? i8 : f;
            if (g19VarC4.c == null) {
                g19VarC4.c = new float[8];
            }
            float[] fArr = g19VarC4.c;
            fArr[1] = f4;
            fArr[0] = f4;
            fArr[i3] = f5;
            fArr[i5] = f5;
            fArr[5] = f6;
            fArr[i2] = f6;
            fArr[i4] = f7;
            fArr[i6] = f7;
        }
        w34.y();
        setAspectRatio(e74Var.c);
        setHierarchy(e74Var.a());
        w34.y();
    }

    public GenericDraweeView(Context context, AttributeSet attributeSet, int i2) throws Throwable {
        super(context, attributeSet, i2);
        c(context, attributeSet);
    }
}
