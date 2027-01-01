package defpackage;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cp8 implements TypeEvaluator {
    public final /* synthetic */ int a;
    public Rect b;

    public cp8(Rect rect) {
        this.a = 0;
        this.b = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i2 = rect.left;
                int i3 = i2 + ((int) ((rect2.left - i2) * f));
                int i4 = rect.top;
                int i5 = i4 + ((int) ((rect2.top - i4) * f));
                int i6 = rect.right;
                int i7 = i6 + ((int) ((rect2.right - i6) * f));
                int i8 = rect.bottom;
                int i9 = i8 + ((int) ((rect2.bottom - i8) * f));
                Rect rect3 = this.b;
                rect3.set(i3, i5, i7, i9);
                return rect3;
            case 1:
                Rect rect4 = (Rect) obj;
                Rect rect5 = (Rect) obj2;
                int i10 = rect4.left;
                int i11 = i10 + ((int) ((rect5.left - i10) * f));
                int i12 = rect4.top;
                int i13 = i12 + ((int) ((rect5.top - i12) * f));
                int i14 = rect4.right;
                int i15 = i14 + ((int) ((rect5.right - i14) * f));
                int i16 = rect4.bottom;
                int i17 = i16 + ((int) ((rect5.bottom - i16) * f));
                Rect rect6 = this.b;
                if (rect6 == null) {
                    return new Rect(i11, i13, i15, i17);
                }
                rect6.set(i11, i13, i15, i17);
                return rect6;
            default:
                Rect rect7 = (Rect) obj;
                Rect rect8 = (Rect) obj2;
                rect7.getClass();
                rect8.getClass();
                int i18 = rect7.left;
                float f2 = ((rect8.left - i18) * f) + i18;
                int i19 = rect7.top;
                float f3 = ((rect8.top - i19) * f) + i19;
                int i20 = rect7.right;
                float f4 = ((rect8.right - i20) * f) + i20;
                int i21 = rect7.bottom;
                float f5 = (f * (rect8.bottom - i21)) + i21;
                Rect rect9 = this.b;
                if (rect9 == null) {
                    this.b = new Rect(m96.c(f2), m96.c(f3), m96.c(f4), m96.c(f5));
                } else {
                    rect9.set(m96.c(f2), m96.c(f3), m96.c(f4), m96.c(f5));
                }
                Rect rect10 = this.b;
                rect10.getClass();
                return rect10;
        }
    }
}
