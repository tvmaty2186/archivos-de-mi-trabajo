package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.w;
import com.newleaf.app.android.victor.R;
import defpackage.ay;
import defpackage.dv9;
import defpackage.gj7;
import defpackage.gx8;
import defpackage.ho;
import defpackage.j2b;
import defpackage.l01;
import defpackage.lm5;
import defpackage.m01;
import defpackage.mm5;
import defpackage.n01;
import defpackage.nm5;
import defpackage.o01;
import defpackage.om5;
import defpackage.p01;
import defpackage.pe8;
import defpackage.pz;
import defpackage.q01;
import defpackage.r01;
import defpackage.s01;
import defpackage.sp6;
import defpackage.vp8;
import defpackage.w34;
import defpackage.wp8;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CarouselLayoutManager extends v implements l01, vp8 {
    public int a;
    public int b;
    public int c;
    public final o01 d;
    public final sp6 e;
    public om5 f;
    public nm5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f1018i;
    public r01 j;
    public final View.OnLayoutChangeListener k;
    public int l;
    public int m;
    public final int n;

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.d = new o01();
        this.f1017h = 0;
        this.k = new m01(this, 0);
        this.m = -1;
        this.n = 0;
        this.e = new sp6();
        F();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.f3879i);
            this.n = typedArrayObtainStyledAttributes.getInt(0, 0);
            F();
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static pz y(List list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i6 = 0; i6 < list.size(); i6++) {
            mm5 mm5Var = (mm5) list.get(i6);
            float f6 = z ? mm5Var.b : mm5Var.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i2 = i6;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i4 = i6;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                i3 = i6;
                f5 = f6;
            }
            if (f6 > f3) {
                i5 = i6;
                f3 = f6;
            }
        }
        if (i2 == -1) {
            i2 = i3;
        }
        if (i4 == -1) {
            i4 = i5;
        }
        mm5 mm5Var2 = (mm5) list.get(i2);
        mm5 mm5Var3 = (mm5) list.get(i4);
        pz pzVar = new pz();
        if (mm5Var2.a > mm5Var3.a) {
            gx8.c();
            throw null;
        }
        pzVar.a = mm5Var2;
        pzVar.b = mm5Var3;
        return pzVar;
    }

    public final boolean A() {
        return z() && getLayoutDirection() == 1;
    }

    public final boolean B(float f, pz pzVar) {
        mm5 mm5Var = (mm5) pzVar.a;
        float f2 = mm5Var.d;
        mm5 mm5Var2 = (mm5) pzVar.b;
        float fB = ho.b(f2, mm5Var2.d, mm5Var.b, mm5Var2.b, f) / 2.0f;
        float f3 = A() ? f + fB : f - fB;
        if (A()) {
            return f3 < 0.0f;
        }
        return f3 > ((float) u());
    }

    public final boolean C(float f, pz pzVar) {
        mm5 mm5Var = (mm5) pzVar.a;
        float f2 = mm5Var.d;
        mm5 mm5Var2 = (mm5) pzVar.b;
        float fO = o(f, ho.b(f2, mm5Var2.d, mm5Var.b, mm5Var2.b, f) / 2.0f);
        if (A()) {
            return fO > ((float) u());
        }
        return fO < 0.0f;
    }

    public final n01 D(w wVar, float f, int i2) {
        View viewE = wVar.e(i2);
        measureChildWithMargins(viewE, 0, 0);
        float fO = o(f, this.g.a / 2.0f);
        pz pzVarY = y(this.g.b, fO, false);
        return new n01(viewE, fO, r(viewE, fO, pzVarY), pzVarY);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0478  */
    /* JADX WARN: Code duplicated, block: B:136:0x047b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0483  */
    /* JADX WARN: Code duplicated, block: B:142:0x048d  */
    /* JADX WARN: Code duplicated, block: B:147:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:149:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:151:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:154:0x050b  */
    /* JADX WARN: Code duplicated, block: B:157:0x051a A[LOOP:14: B:152:0x0505->B:157:0x051a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x0528  */
    /* JADX WARN: Code duplicated, block: B:164:0x0544  */
    /* JADX WARN: Code duplicated, block: B:193:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:194:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:199:0x05de  */
    /* JADX WARN: Code duplicated, block: B:200:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:205:0x061e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0624  */
    /* JADX WARN: Code duplicated, block: B:209:0x064a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0658  */
    /* JADX WARN: Code duplicated, block: B:214:0x066b A[LOOP:12: B:210:0x0656->B:214:0x066b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0679  */
    /* JADX WARN: Code duplicated, block: B:220:0x0699  */
    /* JADX WARN: Code duplicated, block: B:223:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:255:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0668 A[EDGE_INSN: B:256:0x0668->B:213:0x0668 BREAK  A[LOOP:12: B:210:0x0656->B:214:0x066b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x054e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x051d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0517 A[SYNTHETIC] */
    public final void E(w wVar) {
        nm5 nm5VarD;
        int i2;
        int paddingTop;
        int paddingBottom;
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        int i6;
        float f3;
        nm5 nm5Var;
        int size;
        int i7;
        boolean z;
        float f4;
        List list;
        int i8;
        int size2;
        int i9;
        float f5;
        float f6;
        int i10;
        float f7;
        nm5 nm5Var2;
        int i11;
        int i12;
        List list2;
        int i13;
        float f8;
        int i14;
        mm5 mm5Var;
        mm5 mm5Var2;
        int i15;
        int i16;
        View viewE = wVar.e(0);
        measureChildWithMargins(viewE, 0, 0);
        sp6 sp6Var = this.e;
        sp6Var.getClass();
        float height = getHeight();
        if (z()) {
            height = getWidth();
        }
        float f9 = height;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewE.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = viewE.getMeasuredHeight();
        if (z()) {
            f10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = viewE.getMeasuredWidth();
        }
        float f11 = f10;
        float f12 = sp6Var.a + f11;
        float fMax = Math.max(sp6Var.b + f11, f12);
        float fMin = Math.min(measuredHeight + f11, f9);
        float fN = w34.n((measuredHeight / 3.0f) + f11, f12 + f11, fMax + f11);
        float f13 = (fMin + fN) / 2.0f;
        int[] iArr = f9 < f12 * 2.0f ? new int[]{0} : sp6.d;
        int i17 = this.n;
        int[] iArr2 = sp6.e;
        if (i17 == 1) {
            int length = iArr.length;
            int[] iArr3 = new int[length];
            for (int i18 = 0; i18 < length; i18++) {
                iArr3[i18] = iArr[i18] * 2;
            }
            int[] iArr4 = new int[2];
            for (int i19 = 0; i19 < 2; i19++) {
                iArr4[i19] = iArr2[i19] * 2;
            }
            iArr2 = iArr4;
            iArr = iArr3;
        }
        int length2 = iArr2.length;
        int i20 = Integer.MIN_VALUE;
        int i21 = 0;
        while (i21 < length2) {
            int i22 = length2;
            int i23 = iArr2[i21];
            if (i23 > i20) {
                i20 = i23;
            }
            i21++;
            length2 = i22;
        }
        float f14 = f9 - (i20 * f13);
        int length3 = iArr.length;
        int i24 = 0;
        int i25 = Integer.MIN_VALUE;
        while (i24 < length3) {
            int i26 = i24;
            int i27 = iArr[i26];
            if (i27 > i25) {
                i25 = i27;
            }
            i24 = i26 + 1;
        }
        int iMax = (int) Math.max(1.0d, Math.floor((f14 - (i25 * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f9 / fMin);
        int i28 = (iCeil - iMax) + 1;
        int[] iArr5 = iArr2;
        int[] iArr6 = new int[i28];
        for (int i29 = 0; i29 < i28; i29++) {
            iArr6[i29] = iCeil - i29;
        }
        ay ayVarA = ay.a(f9, fN, f12, fMax, iArr, f13, iArr5, fMin, iArr6);
        int i30 = ayVarA.c;
        int i31 = ayVarA.g;
        sp6Var.c = i30 + ayVarA.d + i31;
        int itemCount = getItemCount();
        int i32 = ayVarA.c;
        int i33 = ayVarA.d;
        int i34 = ((i32 + i33) + i31) - itemCount;
        boolean z2 = i34 > 0 && (i32 > 0 || i33 > 1);
        while (i34 > 0) {
            int i35 = ayVarA.c;
            if (i35 > 0) {
                ayVarA.c = i35 - 1;
            } else {
                int i36 = ayVarA.d;
                if (i36 > 1) {
                    ayVarA.d = i36 - 1;
                }
            }
            i34--;
        }
        if (z2) {
            ayVarA = ay.a(f9, fN, f12, fMax, new int[]{ayVarA.c}, f13, new int[]{ayVarA.d}, fMin, new int[]{i31});
        }
        Context context = viewE.getContext();
        if (i17 == 1) {
            float fMin2 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f11, ayVarA.f);
            float f15 = fMin2 / 2.0f;
            float f16 = 0.0f - f15;
            float f17 = w34.f(ayVarA.c, 0.0f, ayVarA.b);
            float fC0 = w34.c0(ayVarA.c, 0.0f, w34.e((int) Math.floor(ayVarA.c / 2.0f), f17, ayVarA.b), ayVarA.b);
            float f18 = w34.f(ayVarA.d, fC0, ayVarA.e);
            float fC1 = w34.c0(ayVarA.d, fC0, w34.e((int) Math.floor(ayVarA.d / 2.0f), f18, ayVarA.e), ayVarA.e);
            float f19 = ayVarA.f;
            int i37 = ayVarA.g;
            float f20 = w34.f(i37, fC1, f19);
            float fC2 = w34.c0(i37, fC1, w34.e(i37, f20, ayVarA.f), ayVarA.f);
            float f21 = w34.f(ayVarA.d, fC2, ayVarA.e);
            float f22 = w34.f(ayVarA.c, w34.c0(ayVarA.d, fC2, w34.e((int) Math.ceil(ayVarA.d / 2.0f), f21, ayVarA.e), ayVarA.e), ayVarA.b);
            float f23 = f15 + f9;
            float fA = s01.a(fMin2, ayVarA.f, f11);
            float fA2 = s01.a(ayVarA.b, ayVarA.f, f11);
            float fA3 = s01.a(ayVarA.e, ayVarA.f, f11);
            lm5 lm5Var = new lm5(ayVarA.f, f9);
            lm5Var.a(f16, fA, fMin2, false, true);
            int i38 = ayVarA.c;
            if (i38 > 0) {
                lm5Var.c(f17, fA2, (int) Math.floor(i38 / 2.0f), false, ayVarA.b);
            }
            int i39 = ayVarA.d;
            if (i39 > 0) {
                lm5Var.c(f18, fA3, (int) Math.floor(i39 / 2.0f), false, ayVarA.e);
            }
            lm5Var.c(f20, 0.0f, ayVarA.g, true, ayVarA.f);
            int i40 = ayVarA.d;
            if (i40 > 0) {
                lm5Var.c(f21, fA3, (int) Math.ceil(i40 / 2.0f), false, ayVarA.e);
            }
            int i41 = ayVarA.c;
            if (i41 > 0) {
                lm5Var.c(f22, fA2, (int) Math.ceil(i41 / 2.0f), false, ayVarA.b);
            }
            lm5Var.a(f23, fA, fMin2, false, true);
            nm5VarD = lm5Var.d();
        } else {
            float fMin3 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f11, ayVarA.f);
            float f24 = fMin3 / 2.0f;
            float f25 = 0.0f - f24;
            float f26 = ayVarA.f;
            int i42 = ayVarA.g;
            float f27 = w34.f(i42, 0.0f, f26);
            float fC3 = w34.c0(i42, 0.0f, w34.e(i42, f27, ayVarA.f), ayVarA.f);
            float f28 = w34.f(ayVarA.d, fC3, ayVarA.e);
            float f29 = w34.f(ayVarA.c, w34.c0(ayVarA.d, fC3, f28, ayVarA.e), ayVarA.b);
            float f30 = f24 + f9;
            float fA4 = s01.a(fMin3, ayVarA.f, f11);
            float fA5 = s01.a(ayVarA.b, ayVarA.f, f11);
            float fA6 = s01.a(ayVarA.e, ayVarA.f, f11);
            lm5 lm5Var2 = new lm5(ayVarA.f, f9);
            lm5Var2.a(f25, fA4, fMin3, false, true);
            lm5Var2.c(f27, 0.0f, ayVarA.g, true, ayVarA.f);
            if (ayVarA.d > 0) {
                lm5Var2.a(f28, fA6, ayVarA.e, false, false);
            }
            int i43 = ayVarA.c;
            if (i43 > 0) {
                lm5Var2.c(f29, fA5, i43, false, ayVarA.b);
            }
            lm5Var2.a(f30, fA4, fMin3, false, true);
            nm5VarD = lm5Var2.d();
        }
        if (A()) {
            float fU = u();
            lm5 lm5Var3 = new lm5(nm5VarD.a, fU);
            float f31 = (fU - nm5VarD.d().b) - (nm5VarD.d().d / 2.0f);
            List list3 = nm5VarD.b;
            int size3 = list3.size() - 1;
            while (size3 >= 0) {
                mm5 mm5Var3 = (mm5) list3.get(size3);
                float f32 = mm5Var3.d;
                lm5Var3.a((f32 / 2.0f) + f31, mm5Var3.c, f32, size3 >= nm5VarD.c && size3 <= nm5VarD.d, mm5Var3.e);
                f31 += mm5Var3.d;
                size3--;
            }
            nm5VarD = lm5Var3.d();
        }
        nm5 nm5Var3 = nm5VarD;
        List list4 = nm5Var3.b;
        if (getChildCount() > 0) {
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) getChildAt(0).getLayoutParams();
            if (this.j.a == 0) {
                i15 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                i16 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            } else {
                i15 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i16 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            }
            i2 = i16 + i15;
        } else {
            i2 = 0;
        }
        float f33 = i2;
        if (getClipToPadding()) {
            paddingTop = 0;
        } else {
            sp6Var.getClass();
            paddingTop = this.j.a == 1 ? getPaddingTop() : getPaddingLeft();
        }
        float f34 = paddingTop;
        if (getClipToPadding()) {
            paddingBottom = 0;
        } else {
            sp6Var.getClass();
            paddingBottom = this.j.a == 1 ? getPaddingBottom() : getPaddingRight();
        }
        float f35 = paddingBottom;
        ArrayList arrayList = new ArrayList();
        arrayList.add(nm5Var3);
        int i44 = 0;
        while (true) {
            i3 = nm5Var3.d;
            i4 = nm5Var3.c;
            if (i44 >= list4.size()) {
                i44 = -1;
                break;
            } else if (!((mm5) list4.get(i44)).e) {
                break;
            } else {
                i44++;
            }
        }
        float width = z() ? getWidth() : getHeight();
        if (nm5Var3.a().b - (nm5Var3.a().d / 2.0f) >= 0.0f) {
            mm5 mm5VarA = nm5Var3.a();
            int i45 = 0;
            while (true) {
                if (i45 >= list4.size()) {
                    mm5Var2 = null;
                    break;
                }
                mm5Var2 = (mm5) list4.get(i45);
                if (!mm5Var2.e) {
                    break;
                } else {
                    i45++;
                }
            }
            if (mm5VarA == mm5Var2) {
                if (f34 > 0.0f) {
                    arrayList.add(om5.f(nm5Var3, f34, width, true, f33));
                }
            } else if (i44 == -1) {
                i5 = i4 - i44;
                f = nm5Var3.b().b - (nm5Var3.b().d / 2.0f);
                if (i5 <= 0 || nm5Var3.a().f <= 0.0f) {
                    f2 = width;
                    i6 = 0;
                    f3 = 0.0f;
                    while (i6 < i5) {
                        nm5Var = (nm5) yz0.e(1, arrayList);
                        int i46 = i44;
                        int i47 = i46 + i6;
                        size = list4.size() - 1;
                        f3 += ((mm5) list4.get(i47)).f;
                        i7 = i47 - 1;
                        if (i7 >= 0) {
                            f4 = ((mm5) list4.get(i7)).c;
                            int i48 = nm5Var.d;
                            list = nm5Var.b;
                            i8 = i48;
                            while (true) {
                                if (i8 >= list.size()) {
                                    z = true;
                                    size2 = list.size() - 1;
                                    break;
                                } else {
                                    if (f4 == ((mm5) list.get(i8)).c) {
                                        size2 = i8;
                                        z = true;
                                        break;
                                    }
                                    i8++;
                                }
                            }
                            size = size2 - 1;
                        } else {
                            z = true;
                        }
                        nm5 nm5VarE = om5.e(nm5Var, i46, size, f + f3, (i4 - i6) - 1, (i3 - i6) - 1, f2);
                        float f36 = f2;
                        if (i6 != i5 - 1 && f34 > 0.0f) {
                            nm5VarE = om5.f(nm5VarE, f34, f36, z, f33);
                        }
                        arrayList.add(nm5VarE);
                        i6++;
                        f2 = f36;
                        i5 = i5;
                        f = f;
                        i44 = i46;
                    }
                } else {
                    arrayList.add(om5.e(nm5Var3, 0, 0, f + nm5Var3.a().f, nm5Var3.c, nm5Var3.d, width));
                }
            } else if (f34 > 0.0f) {
                arrayList.add(om5.f(nm5Var3, f34, width, true, f33));
            }
        } else if (i44 == -1) {
            i5 = i4 - i44;
            f = nm5Var3.b().b - (nm5Var3.b().d / 2.0f);
            if (i5 <= 0) {
                f2 = width;
                i6 = 0;
                f3 = 0.0f;
                while (i6 < i5) {
                    nm5Var = (nm5) yz0.e(1, arrayList);
                    int i49 = i44;
                    int i410 = i49 + i6;
                    size = list4.size() - 1;
                    f3 += ((mm5) list4.get(i410)).f;
                    i7 = i410 - 1;
                    if (i7 >= 0) {
                        f4 = ((mm5) list4.get(i7)).c;
                        int i411 = nm5Var.d;
                        list = nm5Var.b;
                        i8 = i411;
                        while (true) {
                            if (i8 >= list.size()) {
                                z = true;
                                size2 = list.size() - 1;
                                break;
                            } else {
                                if (f4 == ((mm5) list.get(i8)).c) {
                                    size2 = i8;
                                    z = true;
                                    break;
                                }
                                i8++;
                            }
                        }
                        size = size2 - 1;
                    } else {
                        z = true;
                    }
                    nm5 nm5VarE2 = om5.e(nm5Var, i49, size, f + f3, (i4 - i6) - 1, (i3 - i6) - 1, f2);
                    float f37 = f2;
                    if (i6 != i5 - 1) {
                    }
                    arrayList.add(nm5VarE2);
                    i6++;
                    f2 = f37;
                    i5 = i5;
                    f = f;
                    i44 = i49;
                }
            } else {
                f2 = width;
                i6 = 0;
                f3 = 0.0f;
                while (i6 < i5) {
                    nm5Var = (nm5) yz0.e(1, arrayList);
                    int i412 = i44;
                    int i413 = i412 + i6;
                    size = list4.size() - 1;
                    f3 += ((mm5) list4.get(i413)).f;
                    i7 = i413 - 1;
                    if (i7 >= 0) {
                        f4 = ((mm5) list4.get(i7)).c;
                        int i414 = nm5Var.d;
                        list = nm5Var.b;
                        i8 = i414;
                        while (true) {
                            if (i8 >= list.size()) {
                                z = true;
                                size2 = list.size() - 1;
                                break;
                            } else {
                                if (f4 == ((mm5) list.get(i8)).c) {
                                    size2 = i8;
                                    z = true;
                                    break;
                                }
                                i8++;
                            }
                        }
                        size = size2 - 1;
                    } else {
                        z = true;
                    }
                    nm5 nm5VarE3 = om5.e(nm5Var, i412, size, f + f3, (i4 - i6) - 1, (i3 - i6) - 1, f2);
                    float f38 = f2;
                    if (i6 != i5 - 1) {
                    }
                    arrayList.add(nm5VarE3);
                    i6++;
                    f2 = f38;
                    i5 = i5;
                    f = f;
                    i44 = i412;
                }
            }
        } else if (f34 > 0.0f) {
            arrayList.add(om5.f(nm5Var3, f34, width, true, f33));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(nm5Var3);
        int size4 = list4.size() - 1;
        while (true) {
            if (size4 < 0) {
                size4 = -1;
                break;
            } else if (!((mm5) list4.get(size4)).e) {
                break;
            } else {
                size4--;
            }
        }
        float width2 = z() ? getWidth() : getHeight();
        int height2 = getHeight();
        if (z()) {
            height2 = getWidth();
        }
        if ((nm5Var3.c().d / 2.0f) + nm5Var3.c().b <= height2) {
            mm5 mm5VarC = nm5Var3.c();
            int size5 = list4.size() - 1;
            while (true) {
                if (size5 < 0) {
                    mm5Var = null;
                    break;
                }
                mm5Var = (mm5) list4.get(size5);
                if (!mm5Var.e) {
                    break;
                } else {
                    size5--;
                }
            }
            if (mm5VarC == mm5Var) {
                if (f35 > 0.0f) {
                    arrayList2.add(om5.f(nm5Var3, f35, width2, false, f33));
                }
            } else if (size4 == -1) {
                i9 = size4 - i3;
                f5 = nm5Var3.b().b - (nm5Var3.b().d / 2.0f);
                if (i9 <= 0 || nm5Var3.c().f <= 0.0f) {
                    f6 = width2;
                    i10 = 0;
                    f7 = 0.0f;
                    while (i10 < i9) {
                        nm5Var2 = (nm5) yz0.e(1, arrayList2);
                        i11 = i9;
                        int i50 = size4 - i10;
                        f7 += ((mm5) list4.get(i50)).f;
                        i12 = i50 + 1;
                        float f39 = f5;
                        if (i12 < list4.size()) {
                            f8 = ((mm5) list4.get(i12)).c;
                            i14 = nm5Var2.c - 1;
                            while (true) {
                                if (i14 < 0) {
                                    list2 = list4;
                                    i14 = 0;
                                    break;
                                } else {
                                    list2 = list4;
                                    if (f8 == ((mm5) nm5Var2.b.get(i14)).c) {
                                        break;
                                    }
                                    i14--;
                                    list4 = list2;
                                }
                            }
                            i13 = i14 + 1;
                        } else {
                            list2 = list4;
                            i13 = 0;
                        }
                        int i51 = size4;
                        nm5 nm5VarE4 = om5.e(nm5Var2, i51, i13, f39 - f7, i4 + i10 + 1, i3 + i10 + 1, f6);
                        float f40 = f6;
                        if (i10 != i11 - 1 && f35 > 0.0f) {
                            nm5VarE4 = om5.f(nm5VarE4, f35, f40, false, f33);
                        }
                        arrayList2.add(nm5VarE4);
                        i10++;
                        i9 = i11;
                        f6 = f40;
                        f5 = f39;
                        list4 = list2;
                        size4 = i51;
                    }
                } else {
                    arrayList2.add(om5.e(nm5Var3, 0, 0, f5 - nm5Var3.c().f, nm5Var3.c, nm5Var3.d, width2));
                }
            } else if (f35 > 0.0f) {
                arrayList2.add(om5.f(nm5Var3, f35, width2, false, f33));
            }
        } else if (size4 == -1) {
            i9 = size4 - i3;
            f5 = nm5Var3.b().b - (nm5Var3.b().d / 2.0f);
            if (i9 <= 0) {
                f6 = width2;
                i10 = 0;
                f7 = 0.0f;
                while (i10 < i9) {
                    nm5Var2 = (nm5) yz0.e(1, arrayList2);
                    i11 = i9;
                    int i52 = size4 - i10;
                    f7 += ((mm5) list4.get(i52)).f;
                    i12 = i52 + 1;
                    float f310 = f5;
                    if (i12 < list4.size()) {
                        f8 = ((mm5) list4.get(i12)).c;
                        i14 = nm5Var2.c - 1;
                        while (true) {
                            if (i14 < 0) {
                                list2 = list4;
                                i14 = 0;
                                break;
                            }
                            list2 = list4;
                            if (f8 == ((mm5) nm5Var2.b.get(i14)).c) {
                                break;
                                break;
                            } else {
                                i14--;
                                list4 = list2;
                            }
                        }
                        i13 = i14 + 1;
                    } else {
                        list2 = list4;
                        i13 = 0;
                    }
                    int i53 = size4;
                    nm5 nm5VarE5 = om5.e(nm5Var2, i53, i13, f310 - f7, i4 + i10 + 1, i3 + i10 + 1, f6);
                    float f41 = f6;
                    if (i10 != i11 - 1) {
                    }
                    arrayList2.add(nm5VarE5);
                    i10++;
                    i9 = i11;
                    f6 = f41;
                    f5 = f310;
                    list4 = list2;
                    size4 = i53;
                }
            } else {
                f6 = width2;
                i10 = 0;
                f7 = 0.0f;
                while (i10 < i9) {
                    nm5Var2 = (nm5) yz0.e(1, arrayList2);
                    i11 = i9;
                    int i54 = size4 - i10;
                    f7 += ((mm5) list4.get(i54)).f;
                    i12 = i54 + 1;
                    float f311 = f5;
                    if (i12 < list4.size()) {
                        f8 = ((mm5) list4.get(i12)).c;
                        i14 = nm5Var2.c - 1;
                        while (true) {
                            if (i14 < 0) {
                                list2 = list4;
                                i14 = 0;
                                break;
                            }
                            list2 = list4;
                            if (f8 == ((mm5) nm5Var2.b.get(i14)).c) {
                                break;
                                break;
                            } else {
                                i14--;
                                list4 = list2;
                            }
                        }
                        i13 = i14 + 1;
                    } else {
                        list2 = list4;
                        i13 = 0;
                    }
                    int i55 = size4;
                    nm5 nm5VarE6 = om5.e(nm5Var2, i55, i13, f311 - f7, i4 + i10 + 1, i3 + i10 + 1, f6);
                    float f42 = f6;
                    if (i10 != i11 - 1) {
                    }
                    arrayList2.add(nm5VarE6);
                    i10++;
                    i9 = i11;
                    f6 = f42;
                    f5 = f311;
                    list4 = list2;
                    size4 = i55;
                }
            }
        } else if (f35 > 0.0f) {
            arrayList2.add(om5.f(nm5Var3, f35, width2, false, f33));
        }
        this.f = new om5(nm5Var3, arrayList, arrayList2);
    }

    public final void F() {
        this.f = null;
        requestLayout();
    }

    public final int G(int i2, w wVar, wp8 wp8Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        if (this.f == null) {
            E(wVar);
        }
        int i3 = this.a;
        int i4 = this.b;
        int i5 = this.c;
        int i6 = i3 + i2;
        if (i6 < i4) {
            i2 = i4 - i3;
        } else if (i6 > i5) {
            i2 = i5 - i3;
        }
        this.a = i3 + i2;
        I(this.f);
        float f = this.g.a / 2.0f;
        float fS = s(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        boolean zA = A();
        nm5 nm5Var = this.g;
        float f2 = zA ? nm5Var.c().b : nm5Var.a().b;
        float f3 = Float.MAX_VALUE;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            float fO = o(fS, f);
            pz pzVarY = y(this.g.b, fO, false);
            float fR = r(childAt, fO, pzVarY);
            super.getDecoratedBoundsWithMargins(childAt, rect);
            H(childAt, fO, pzVarY);
            this.j.l(childAt, rect, f, fR);
            float fAbs = Math.abs(f2 - fR);
            if (fAbs < f3) {
                this.m = getPosition(childAt);
                f3 = fAbs;
            }
            fS = o(fS, this.g.a);
        }
        t(wVar, wp8Var);
        return i2;
    }

    public final void H(View view, float f, pz pzVar) {
        if (view instanceof MaskableFrameLayout) {
            mm5 mm5Var = (mm5) pzVar.a;
            float f2 = mm5Var.c;
            mm5 mm5Var2 = (mm5) pzVar.b;
            float fB = ho.b(f2, mm5Var2.c, mm5Var.a, mm5Var2.a, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFC = this.j.c(height, width, ho.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), ho.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fR = r(view, f, pzVar);
            RectF rectF = new RectF(fR - (rectFC.width() / 2.0f), fR - (rectFC.height() / 2.0f), (rectFC.width() / 2.0f) + fR, (rectFC.height() / 2.0f) + fR);
            RectF rectF2 = new RectF(this.j.f(), this.j.i(), this.j.g(), this.j.d());
            this.e.getClass();
            this.j.a(rectFC, rectF, rectF2);
            this.j.k(rectFC, rectF, rectF2);
            ((MaskableFrameLayout) view).setMaskRectF(rectFC);
        }
    }

    public final void I(om5 om5Var) {
        int i2 = this.c;
        int i3 = this.b;
        if (i2 <= i3) {
            this.g = A() ? om5Var.a() : om5Var.c();
        } else {
            this.g = om5Var.b(this.a, i3, i2);
        }
        List list = this.g.b;
        o01 o01Var = this.d;
        o01Var.getClass();
        o01Var.b = Collections.unmodifiableList(list);
    }

    public final void J() {
        int itemCount = getItemCount();
        int i2 = this.l;
        if (itemCount == i2 || this.f == null) {
            return;
        }
        sp6 sp6Var = this.e;
        if ((i2 < sp6Var.c && getItemCount() >= sp6Var.c) || (i2 >= sp6Var.c && getItemCount() < sp6Var.c)) {
            F();
        }
        this.l = itemCount;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollHorizontally() {
        return z();
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return !z();
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0 || this.f == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.f.a.a / computeHorizontalScrollRange(wp8Var)));
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollOffset(wp8 wp8Var) {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollRange(wp8 wp8Var) {
        return this.c - this.b;
    }

    @Override // defpackage.vp8
    public final PointF computeScrollVectorForPosition(int i2) {
        if (this.f == null) {
            return null;
        }
        int iW = w(i2, v(i2)) - this.a;
        return z() ? new PointF(iW, 0.0f) : new PointF(0.0f, iW);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0 || this.f == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.f.a.a / computeVerticalScrollRange(wp8Var)));
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollOffset(wp8 wp8Var) {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollRange(wp8 wp8Var) {
        return this.c - this.b;
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (z()) {
            fCenterY = rect.centerX();
        }
        pz pzVarY = y(this.g.b, fCenterY, true);
        mm5 mm5Var = (mm5) pzVarY.a;
        float f = mm5Var.d;
        mm5 mm5Var2 = (mm5) pzVarY.b;
        float fB = ho.b(f, mm5Var2.d, mm5Var.b, mm5Var2.b, fCenterY);
        float fWidth = z() ? (rect.width() - fB) / 2.0f : 0.0f;
        float fHeight = z() ? 0.0f : (rect.height() - fB) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.v
    public final void measureChildWithMargins(View view, int i2, int i3) {
        if (!(view instanceof MaskableFrameLayout)) {
            j2b.h("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i4 = rect.left + rect.right + i2;
        int i5 = rect.top + rect.bottom + i3;
        om5 om5Var = this.f;
        view.measure(v.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i4, (int) ((om5Var == null || this.j.a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : om5Var.a.a), z()), v.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i5, (int) ((om5Var == null || this.j.a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : om5Var.a.a), canScrollVertically()));
    }

    public final void n(View view, int i2, n01 n01Var) {
        float f = this.g.a / 2.0f;
        addView(view, i2);
        float f2 = n01Var.c;
        this.j.j(view, (int) (f2 - f), (int) (f2 + f));
        H(view, n01Var.b, n01Var.d);
    }

    public final float o(float f, float f2) {
        return A() ? f - f2 : f + f2;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        Context context = recyclerView.getContext();
        sp6 sp6Var = this.e;
        float dimension = sp6Var.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        sp6Var.a = dimension;
        float dimension2 = sp6Var.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        sp6Var.b = dimension2;
        F();
        recyclerView.addOnLayoutChangeListener(this.k);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        onDetachedFromWindow(recyclerView);
        recyclerView.removeOnLayoutChangeListener(this.k);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    @Override // androidx.recyclerview.widget.v
    public final View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        byte b;
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = this.j.a;
        if (i2 == 1) {
            b = -1;
        } else if (i2 == 2) {
            b = 1;
        } else if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 == 130 && i3 == 1) {
                        b = 1;
                    } else {
                        b = -2147483648;
                    }
                } else if (i3 != 0) {
                    b = -2147483648;
                } else if (A()) {
                    b = -1;
                } else {
                    b = 1;
                }
            } else if (i3 == 1) {
                b = -1;
            } else {
                b = -2147483648;
            }
        } else if (i3 != 0) {
            b = -2147483648;
        } else if (A()) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == -2147483648) {
            return null;
        }
        if (b == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            int position = getPosition(getChildAt(0)) - 1;
            if (position >= 0 && position < getItemCount()) {
                n01 n01VarD = D(wVar, s(position), position);
                n(n01VarD.a, 0, n01VarD);
            }
            return getChildAt(A() ? getChildCount() - 1 : 0);
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        int position2 = getPosition(getChildAt(getChildCount() - 1)) + 1;
        if (position2 >= 0 && position2 < getItemCount()) {
            n01 n01VarD2 = D(wVar, s(position2), position2);
            n(n01VarD2.a, -1, n01VarD2);
        }
        return getChildAt(A() ? 0 : getChildCount() - 1);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        J();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        J();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        if (wp8Var.b() <= 0 || u() <= 0.0f) {
            removeAndRecycleAllViews(wVar);
            this.f1017h = 0;
            return;
        }
        boolean zA = A();
        int i2 = 1;
        boolean z = this.f == null;
        if (z) {
            E(wVar);
        }
        om5 om5Var = this.f;
        boolean zA2 = A();
        nm5 nm5VarA = zA2 ? om5Var.a() : om5Var.c();
        float f = (zA2 ? nm5VarA.c() : nm5VarA.a()).a;
        float f2 = nm5VarA.a / 2.0f;
        int iH = (int) (this.j.h() - (A() ? f + f2 : f - f2));
        om5 om5Var2 = this.f;
        boolean zA3 = A();
        nm5 nm5VarC = zA3 ? om5Var2.c() : om5Var2.a();
        mm5 mm5VarA = zA3 ? nm5VarC.a() : nm5VarC.c();
        int iB = (int) (((((wp8Var.b() - 1) * nm5VarC.a) * (zA3 ? -1.0f : 1.0f)) - (mm5VarA.a - this.j.h())) + (this.j.e() - mm5VarA.a) + (zA3 ? -mm5VarA.g : mm5VarA.f3652h));
        int iMin = zA3 ? Math.min(0, iB) : Math.max(0, iB);
        this.b = zA ? iMin : iH;
        if (zA) {
            iMin = iH;
        }
        this.c = iMin;
        if (z) {
            this.a = iH;
            om5 om5Var3 = this.f;
            int itemCount = getItemCount();
            int i3 = this.b;
            int i4 = this.c;
            boolean zA4 = A();
            List list = om5Var3.b;
            List list2 = om5Var3.c;
            float f3 = om5Var3.a.a;
            HashMap map = new HashMap();
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= itemCount) {
                    break;
                }
                int i7 = zA4 ? (itemCount - i5) - i2 : i5;
                int i8 = i2;
                if (i7 * f3 * (zA4 ? -1 : i8) > i4 - om5Var3.g || i5 >= itemCount - list2.size()) {
                    map.put(Integer.valueOf(i7), (nm5) list2.get(w34.o(i6, 0, list2.size() - 1)));
                    i6++;
                }
                i5++;
                i2 = i8;
            }
            int i9 = i2;
            int i10 = 0;
            for (int i11 = itemCount - 1; i11 >= 0; i11--) {
                int i12 = zA4 ? (itemCount - i11) - 1 : i11;
                if (i12 * f3 * (zA4 ? -1 : i9) < i3 + om5Var3.f || i11 < list.size()) {
                    map.put(Integer.valueOf(i12), (nm5) list.get(w34.o(i10, 0, list.size() - 1)));
                    i10++;
                }
            }
            this.f1018i = map;
            int i13 = this.m;
            if (i13 != -1) {
                this.a = w(i13, v(i13));
            }
        }
        int i14 = this.a;
        int i15 = this.b;
        int i16 = this.c;
        this.a = (i14 < i15 ? i15 - i14 : i14 > i16 ? i16 - i14 : 0) + i14;
        this.f1017h = w34.o(this.f1017h, 0, wp8Var.b());
        I(this.f);
        detachAndScrapAttachedViews(wVar);
        t(wVar, wp8Var);
        this.l = getItemCount();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        if (getChildCount() == 0) {
            this.f1017h = 0;
        } else {
            this.f1017h = getPosition(getChildAt(0));
        }
    }

    public final void p(int i2, w wVar, wp8 wp8Var) {
        float fS = s(i2);
        while (i2 < wp8Var.b()) {
            n01 n01VarD = D(wVar, fS, i2);
            pz pzVar = n01VarD.d;
            float f = n01VarD.c;
            if (B(f, pzVar)) {
                return;
            }
            fS = o(fS, this.g.a);
            if (!C(f, pzVar)) {
                n(n01VarD.a, -1, n01VarD);
            }
            i2++;
        }
    }

    public final void q(int i2, w wVar) {
        float fS = s(i2);
        while (i2 >= 0) {
            n01 n01VarD = D(wVar, fS, i2);
            pz pzVar = n01VarD.d;
            float f = n01VarD.c;
            if (C(f, pzVar)) {
                return;
            }
            float f2 = this.g.a;
            fS = A() ? fS + f2 : fS - f2;
            if (!B(f, pzVar)) {
                n(n01VarD.a, 0, n01VarD);
            }
            i2--;
        }
    }

    public final float r(View view, float f, pz pzVar) {
        mm5 mm5Var = (mm5) pzVar.a;
        float f2 = mm5Var.b;
        mm5 mm5Var2 = (mm5) pzVar.b;
        float f3 = mm5Var2.b;
        float f4 = mm5Var.a;
        float f5 = mm5Var2.a;
        float fB = ho.b(f2, f3, f4, f5, f);
        if (mm5Var2 != this.g.b() && mm5Var != this.g.d()) {
            return fB;
        }
        return (((1.0f - mm5Var2.c) + (this.j.b((RecyclerView.LayoutParams) view.getLayoutParams()) / this.g.a)) * (f - f5)) + fB;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iX;
        if (this.f == null || (iX = x(getPosition(view), v(getPosition(view)))) == 0) {
            return false;
        }
        int i2 = this.a;
        int i3 = this.b;
        int i4 = this.c;
        int i5 = i2 + iX;
        if (i5 < i3) {
            iX = i3 - i2;
        } else if (i5 > i4) {
            iX = i4 - i2;
        }
        int iX2 = x(getPosition(view), this.f.b(i2 + iX, i3, i4));
        if (z()) {
            recyclerView.scrollBy(iX2, 0);
            return true;
        }
        recyclerView.scrollBy(0, iX2);
        return true;
    }

    public final float s(int i2) {
        return o(this.j.h() - this.a, this.g.a * i2);
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (z()) {
            return G(i2, wVar, wp8Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        this.m = i2;
        if (this.f == null) {
            return;
        }
        this.a = w(i2, v(i2));
        this.f1017h = w34.o(i2, 0, Math.max(0, getItemCount() - 1));
        I(this.f);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (canScrollVertically()) {
            return G(i2, wVar, wp8Var);
        }
        return 0;
    }

    public final void setOrientation(int i2) {
        r01 q01Var;
        if (i2 != 0 && i2 != 1) {
            zg0.p(dv9.h("invalid orientation:", i2));
            return;
        }
        assertNotInLayoutOrScroll(null);
        r01 r01Var = this.j;
        if (r01Var == null || i2 != r01Var.a) {
            if (i2 == 0) {
                q01Var = new q01(this);
            } else {
                if (i2 != 1) {
                    zg0.p("invalid orientation");
                    return;
                }
                q01Var = new p01(this);
            }
            this.j = q01Var;
            F();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        gj7 gj7Var = new gj7(2, recyclerView.getContext(), this);
        gj7Var.setTargetPosition(i2);
        startSmoothScroll(gj7Var);
    }

    public final void t(w wVar, wp8 wp8Var) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            Rect rect = new Rect();
            super.getDecoratedBoundsWithMargins(childAt, rect);
            float fCenterX = z() ? rect.centerX() : rect.centerY();
            if (!C(fCenterX, y(this.g.b, fCenterX, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, wVar);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            Rect rect2 = new Rect();
            super.getDecoratedBoundsWithMargins(childAt2, rect2);
            float fCenterX2 = z() ? rect2.centerX() : rect2.centerY();
            if (!B(fCenterX2, y(this.g.b, fCenterX2, true))) {
                break;
            } else {
                removeAndRecycleView(childAt2, wVar);
            }
        }
        if (getChildCount() == 0) {
            q(this.f1017h - 1, wVar);
            p(this.f1017h, wVar, wp8Var);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            q(position - 1, wVar);
            p(position2 + 1, wVar, wp8Var);
        }
    }

    public final int u() {
        return z() ? getWidth() : getHeight();
    }

    public final nm5 v(int i2) {
        nm5 nm5Var;
        HashMap map = this.f1018i;
        return (map == null || (nm5Var = (nm5) map.get(Integer.valueOf(w34.o(i2, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.f.a : nm5Var;
    }

    public final int w(int i2, nm5 nm5Var) {
        if (!A()) {
            return (int) ((nm5Var.a / 2.0f) + ((i2 * nm5Var.a) - nm5Var.a().a));
        }
        float fU = u() - nm5Var.c().a;
        float f = nm5Var.a;
        return (int) ((fU - (i2 * f)) - (f / 2.0f));
    }

    public final int x(int i2, nm5 nm5Var) {
        int i3 = Integer.MAX_VALUE;
        for (mm5 mm5Var : nm5Var.b.subList(nm5Var.c, nm5Var.d + 1)) {
            float f = nm5Var.a;
            float f2 = (f / 2.0f) + (i2 * f);
            int iU = (A() ? (int) ((u() - mm5Var.a) - f2) : (int) (f2 - mm5Var.a)) - this.a;
            if (Math.abs(i3) > Math.abs(iU)) {
                i3 = iU;
            }
        }
        return i3;
    }

    public final boolean z() {
        return this.j.a == 0;
    }

    public CarouselLayoutManager() {
        sp6 sp6Var = new sp6();
        this.d = new o01();
        this.f1017h = 0;
        this.k = new m01(this, 0);
        this.m = -1;
        this.n = 0;
        this.e = sp6Var;
        F();
        setOrientation(0);
    }
}
