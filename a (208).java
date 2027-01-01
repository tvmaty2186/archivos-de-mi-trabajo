package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import defpackage.cba;
import defpackage.dba;
import defpackage.i9a;
import defpackage.in7;
import defpackage.j9a;
import defpackage.jr0;
import defpackage.kd1;
import defpackage.m96;
import defpackage.mv3;
import defpackage.ov3;
import defpackage.oz;
import defpackage.pv3;
import defpackage.qx5;
import defpackage.ro;
import defpackage.to;
import defpackage.u44;
import defpackage.ug9;
import defpackage.uu3;
import defpackage.ux5;
import defpackage.vc7;
import defpackage.vh0;
import defpackage.vq9;
import defpackage.w44;
import defpackage.wh0;
import defpackage.wq5;
import defpackage.wq9;
import defpackage.wu3;
import defpackage.xaa;
import defpackage.xe2;
import defpackage.xg9;
import defpackage.xq5;
import defpackage.z9a;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(SpannableString spannableString, long j, int i2, int i3) {
        if (j != kd1.f3479i) {
            spannableString.setSpan(new ForegroundColorSpan(in7.I0(j)), i2, i3, 33);
        }
    }

    public static final void b(SpannableString spannableString, long j, xe2 xe2Var, int i2, int i3) {
        xe2Var.getClass();
        long jB = cba.b(j);
        if (dba.a(jB, 4294967296L)) {
            spannableString.setSpan(new AbsoluteSizeSpan(m96.c(xe2Var.C(j)), false), i2, i3, 33);
        } else if (dba.a(jB, 8589934592L)) {
            spannableString.setSpan(new RelativeSizeSpan(cba.c(j)), i2, i3, 33);
        }
    }

    public static final void c(Spannable spannable, Object obj, int i2, int i3) {
        spannable.getClass();
        obj.getClass();
        spannable.setSpan(obj, i2, i3, 33);
    }

    public static final void d(final SpannableString spannableString, xaa xaaVar, ArrayList arrayList, xe2 xe2Var, final w44 w44Var) {
        ArrayList arrayList2;
        boolean z;
        xe2Var.getClass();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            ro roVar = (ro) obj;
            if (jr0.A((wq9) roVar.a) || ((wq9) roVar.a).e != null) {
                arrayList3.add(obj);
            }
        }
        wq9 wq9Var = xaaVar.a;
        wq9 wq9Var2 = (jr0.A(wq9Var) || wq9Var.e != null) ? new wq9(0L, 0L, wq9Var.c, wq9Var.d, wq9Var.e, wq9Var.f, null, 0L, null, null, null, 0L, null, null, 16323) : null;
        u44 u44Var = new u44() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt$setFontAttributes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public final void invoke(@NotNull wq9 wq9Var3, int i4, int i5) {
                wq9Var3.getClass();
                Spannable spannable = spannableString;
                w44 w44Var2 = w44Var;
                uu3 uu3Var = wq9Var3.f;
                pv3 pv3Var = wq9Var3.c;
                if (pv3Var == null) {
                    pv3Var = pv3.d;
                }
                mv3 mv3Var = wq9Var3.d;
                mv3 mv3Var2 = new mv3(mv3Var != null ? mv3Var.a : 0);
                ov3 ov3Var = wq9Var3.e;
                spannable.setSpan(new wu3((Typeface) w44Var2.invoke(uu3Var, pv3Var, mv3Var2, new ov3(ov3Var != null ? ov3Var.a : 1))), i4, i5, 33);
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                invoke((wq9) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue());
                return Unit.a;
            }
        };
        if (arrayList3.size() > 1) {
            int size2 = arrayList3.size();
            int i4 = size2 * 2;
            Integer[] numArr = new Integer[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                numArr[i5] = 0;
            }
            int size3 = arrayList3.size();
            for (int i6 = 0; i6 < size3; i6++) {
                ro roVar2 = (ro) arrayList3.get(i6);
                numArr[i6] = Integer.valueOf(roVar2.b);
                numArr[i6 + size2] = Integer.valueOf(roVar2.c);
            }
            Integer[] numArr2 = numArr;
            if (numArr2.length > 1) {
                Arrays.sort(numArr2);
            }
            int iIntValue = ((Number) oz.x(numArr)).intValue();
            int i7 = 0;
            while (i7 < i4) {
                Integer num = numArr[i7];
                int iIntValue2 = num.intValue();
                if (iIntValue2 == iIntValue) {
                    arrayList2 = arrayList3;
                } else {
                    int size4 = arrayList3.size();
                    int i8 = i2;
                    wq9 wq9Var3 = wq9Var2;
                    while (i8 < size4) {
                        ro roVar3 = (ro) arrayList3.get(i8);
                        int i9 = roVar3.b;
                        ArrayList arrayList4 = arrayList3;
                        int i10 = roVar3.c;
                        if (i9 != i10 && to.b(iIntValue, iIntValue2, i9, i10)) {
                            wq9 wq9VarB = (wq9) roVar3.a;
                            if (wq9Var3 != null) {
                                wq9VarB = wq9Var3.b(wq9VarB);
                            }
                            wq9Var3 = wq9VarB;
                        }
                        i8++;
                        arrayList3 = arrayList4;
                    }
                    arrayList2 = arrayList3;
                    if (wq9Var3 != null) {
                        u44Var.invoke(wq9Var3, Integer.valueOf(iIntValue), num);
                    }
                    iIntValue = iIntValue2;
                }
                i7++;
                arrayList3 = arrayList2;
                i2 = 0;
            }
        } else if (!arrayList3.isEmpty()) {
            wq9 wq9VarB2 = (wq9) ((ro) arrayList3.get(0)).a;
            if (wq9Var2 != null) {
                wq9VarB2 = wq9Var2.b(wq9VarB2);
            }
            u44Var.invoke(wq9VarB2, Integer.valueOf(((ro) arrayList3.get(0)).b), Integer.valueOf(((ro) arrayList3.get(0)).c));
        }
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList.size();
        for (int i11 = 0; i11 < size5; i11++) {
            ro roVar4 = (ro) arrayList.get(i11);
            int i12 = roVar4.b;
            int i13 = roVar4.c;
            if (i12 >= 0 && i12 < spannableString.length() && i13 > i12 && i13 <= spannableString.length()) {
                int i14 = roVar4.b;
                int i15 = roVar4.c;
                wq9 wq9Var4 = (wq9) roVar4.a;
                vh0 vh0Var = wq9Var4.f4515i;
                androidx.compose.ui.text.style.a aVar = wq9Var4.a;
                if (vh0Var != null) {
                    z = false;
                    spannableString.setSpan(new wh0(vh0Var.a, 0), i14, i15, 33);
                } else {
                    z = false;
                }
                a(spannableString, aVar.a(), i14, i15);
                i9a i9aVar = wq9Var4.m;
                if (i9aVar != null) {
                    int i16 = i9aVar.a;
                    spannableString.setSpan(new j9a((i16 | 1) == i16 ? true : z, (i16 | 2) == i16 ? true : z), i14, i15, 33);
                }
                b(spannableString, wq9Var4.b, xe2Var, i14, i15);
                String str = wq9Var4.g;
                if (str != null) {
                    spannableString.setSpan(new wu3(str), i14, i15, 33);
                }
                z9a z9aVar = wq9Var4.j;
                if (z9aVar != null) {
                    spannableString.setSpan(new ScaleXSpan(z9aVar.a), i14, i15, 33);
                    spannableString.setSpan(new wh0(z9aVar.b, 1), i14, i15, 33);
                }
                qx5 qx5Var = wq9Var4.k;
                if (qx5Var != null) {
                    c(spannableString, ux5.a.a(qx5Var), i14, i15);
                }
                long j = wq9Var4.l;
                if (j != kd1.f3479i) {
                    spannableString.setSpan(new BackgroundColorSpan(in7.I0(j)), i14, i15, 33);
                }
                ug9 ug9Var = wq9Var4.n;
                if (ug9Var != null) {
                    long j2 = ug9Var.b;
                    spannableString.setSpan(new xg9(in7.I0(ug9Var.a), vc7.b(j2), vc7.c(j2), ug9Var.c), i14, i15, 33);
                }
                long j3 = wq9Var4.f4514h;
                long jB = cba.b(j3);
                MetricAffectingSpan xq5Var = dba.a(jB, 4294967296L) ? new xq5(xe2Var.C(j3)) : dba.a(jB, 8589934592L) ? new wq5(cba.c(j3)) : null;
                if (xq5Var != null) {
                    arrayList5.add(new vq9(xq5Var, i14, i15));
                }
            }
        }
        int size6 = arrayList5.size();
        for (int i17 = 0; i17 < size6; i17++) {
            vq9 vq9Var = (vq9) arrayList5.get(i17);
            spannableString.setSpan(vq9Var.a, vq9Var.b, vq9Var.c, 33);
        }
    }
}
