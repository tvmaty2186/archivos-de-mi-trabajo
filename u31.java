package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class u31 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u31(String str, int i2, Class cls) {
        super(cls, str);
        this.a = i2;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return null;
            case 8:
                return Float.valueOf(((g71) obj).f2832h);
            case 9:
                return Float.valueOf(((g71) obj).f2833i);
            case 10:
                return Float.valueOf(((c13) obj).b());
            case 11:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 12:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 13:
                WeakHashMap weakHashMap = d7b.a;
                return Float.valueOf(((View) obj).getPaddingStart());
            case 14:
                WeakHashMap weakHashMap2 = d7b.a;
                return Float.valueOf(((View) obj).getPaddingEnd());
            case 15:
                return Float.valueOf(((zs5) obj).f4766h);
            case 16:
                return Float.valueOf(((bt5) obj).f377i);
            case 17:
                return Float.valueOf(((SwitchCompat) obj).z);
            case 18:
                return Float.valueOf(bfb.a.J((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                y31 y31Var = (y31) obj;
                PointF pointF = (PointF) obj2;
                y31Var.getClass();
                y31Var.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                y31Var.b = iRound;
                int i2 = y31Var.f + 1;
                y31Var.f = i2;
                if (i2 == y31Var.g) {
                    bfb.a(y31Var.e, y31Var.a, iRound, y31Var.c, y31Var.d);
                    y31Var.f = 0;
                    y31Var.g = 0;
                }
                break;
            case 1:
                y31 y31Var2 = (y31) obj;
                PointF pointF2 = (PointF) obj2;
                y31Var2.getClass();
                y31Var2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                y31Var2.d = iRound2;
                int i3 = y31Var2.g + 1;
                y31Var2.g = i3;
                if (y31Var2.f == i3) {
                    bfb.a(y31Var2.e, y31Var2.a, y31Var2.b, y31Var2.c, iRound2);
                    y31Var2.f = 0;
                    y31Var2.g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                bfb.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                bfb.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                bfb.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                hya.g((ImageView) obj, (Matrix) obj2);
                break;
            case 6:
                g41 g41Var = (g41) obj;
                float[] fArr = (float[]) obj2;
                System.arraycopy(fArr, 0, g41Var.c, 0, fArr.length);
                g41Var.a();
                break;
            case 7:
                g41 g41Var2 = (g41) obj;
                PointF pointF6 = (PointF) obj2;
                g41Var2.getClass();
                g41Var2.d = pointF6.x;
                g41Var2.e = pointF6.y;
                g41Var2.a();
                break;
            case 8:
                g71 g71Var = (g71) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                g71Var.f2832h = fFloatValue;
                int i4 = (int) (fFloatValue * 5400.0f);
                gk3 gk3Var = g71Var.e;
                ArrayList arrayList = (ArrayList) g71Var.b;
                q13 q13Var = (q13) arrayList.get(0);
                float f = g71Var.f2832h * 1520.0f;
                q13Var.a = (-20.0f) + f;
                q13Var.b = f;
                for (int i5 = 0; i5 < 4; i5++) {
                    q13Var.b = (gk3Var.getInterpolation(x3.h(i4, g71.k[i5], 667)) * 250.0f) + q13Var.b;
                    q13Var.a = (gk3Var.getInterpolation(x3.h(i4, g71.l[i5], 667)) * 250.0f) + q13Var.a;
                }
                float f2 = q13Var.a;
                float f3 = q13Var.b;
                q13Var.a = (((f3 - f2) * g71Var.f2833i) + f2) / 360.0f;
                q13Var.b = f3 / 360.0f;
                for (int i6 = 0; i6 < 4; i6++) {
                    float fH = x3.h(i4, g71.m[i6], 333);
                    if (fH >= 0.0f && fH <= 1.0f) {
                        int i7 = i6 + g71Var.g;
                        int[] iArr = g71Var.f.c;
                        int length = i7 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        int i8 = iArr[length];
                        int i9 = iArr[length2];
                        ((q13) arrayList.get(0)).c = ux.a(gk3Var.getInterpolation(fH), Integer.valueOf(i8), Integer.valueOf(i9)).intValue();
                        break;
                    }
                }
                ((ax4) g71Var.a).invalidateSelf();
                break;
            case 9:
                ((g71) obj).f2833i = ((Float) obj2).floatValue();
                break;
            case 10:
                c13 c13Var = (c13) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (c13Var.f393h != fFloatValue2) {
                    c13Var.f393h = fFloatValue2;
                    c13Var.invalidateSelf();
                }
                break;
            case 11:
                View view4 = (View) obj;
                view4.getLayoutParams().width = ((Float) obj2).intValue();
                view4.requestLayout();
                break;
            case 12:
                View view5 = (View) obj;
                view5.getLayoutParams().height = ((Float) obj2).intValue();
                view5.requestLayout();
                break;
            case 13:
                View view6 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view6.getPaddingTop();
                WeakHashMap weakHashMap = d7b.a;
                view6.setPaddingRelative(iIntValue, paddingTop, view6.getPaddingEnd(), view6.getPaddingBottom());
                break;
            case 14:
                View view7 = (View) obj;
                WeakHashMap weakHashMap2 = d7b.a;
                view7.setPaddingRelative(view7.getPaddingStart(), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                break;
            case 15:
                zs5 zs5Var = (zs5) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                zs5Var.f4766h = fFloatValue3;
                ArrayList arrayList2 = (ArrayList) zs5Var.b;
                ((q13) arrayList2.get(0)).a = 0.0f;
                float fH2 = x3.h((int) (fFloatValue3 * 333.0f), 0, 667);
                q13 q13Var2 = (q13) arrayList2.get(0);
                q13 q13Var3 = (q13) arrayList2.get(1);
                gk3 gk3Var2 = zs5Var.d;
                float interpolation = gk3Var2.getInterpolation(fH2);
                q13Var3.a = interpolation;
                q13Var2.b = interpolation;
                q13 q13Var4 = (q13) arrayList2.get(1);
                q13 q13Var5 = (q13) arrayList2.get(2);
                float interpolation2 = gk3Var2.getInterpolation(fH2 + 0.49925038f);
                q13Var5.a = interpolation2;
                q13Var4.b = interpolation2;
                ((q13) arrayList2.get(2)).b = 1.0f;
                if (zs5Var.g && ((q13) arrayList2.get(1)).b < 1.0f) {
                    ((q13) arrayList2.get(2)).c = ((q13) arrayList2.get(1)).c;
                    ((q13) arrayList2.get(1)).c = ((q13) arrayList2.get(0)).c;
                    ((q13) arrayList2.get(0)).c = zs5Var.e.c[zs5Var.f];
                    zs5Var.g = false;
                }
                ((ax4) zs5Var.a).invalidateSelf();
                break;
            case 16:
                bt5 bt5Var = (bt5) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                bt5Var.f377i = fFloatValue4;
                int i10 = (int) (fFloatValue4 * 1800.0f);
                Interpolator[] interpolatorArr = bt5Var.e;
                ArrayList arrayList3 = (ArrayList) bt5Var.b;
                for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                    q13 q13Var6 = (q13) arrayList3.get(i11);
                    int[] iArr2 = bt5.l;
                    int i12 = i11 * 2;
                    int i13 = iArr2[i12];
                    int[] iArr3 = bt5.k;
                    q13Var6.a = w34.n(interpolatorArr[i12].getInterpolation(x3.h(i10, i13, iArr3[i12])), 0.0f, 1.0f);
                    int i14 = i12 + 1;
                    q13Var6.b = w34.n(interpolatorArr[i14].getInterpolation(x3.h(i10, iArr2[i14], iArr3[i14])), 0.0f, 1.0f);
                }
                if (bt5Var.f376h) {
                    int size = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj3 = arrayList3.get(i15);
                        i15++;
                        ((q13) obj3).c = bt5Var.f.c[bt5Var.g];
                    }
                    bt5Var.f376h = false;
                }
                ((ax4) bt5Var.a).invalidateSelf();
                break;
            case 17:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 18:
                bfb.b((View) obj, ((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
