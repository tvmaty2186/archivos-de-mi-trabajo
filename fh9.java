package defpackage;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fh9 implements nza {
    public static final fh9 a = new fh9();
    public static final j72 b = j72.v("c", "v", "i", "o");

    @Override // defpackage.nza
    public final Object k(a aVar, float f) {
        if (aVar.Z() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.d();
        }
        aVar.h();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zR = false;
        while (aVar.p()) {
            int iG0 = aVar.g0(b);
            if (iG0 == 0) {
                zR = aVar.r();
            } else if (iG0 == 1) {
                arrayListC = uk5.c(aVar, f);
            } else if (iG0 == 2) {
                arrayListC2 = uk5.c(aVar, f);
            } else if (iG0 != 3) {
                aVar.h0();
                aVar.m0();
            } else {
                arrayListC3 = uk5.c(aVar, f);
            }
        }
        aVar.m();
        if (aVar.Z() == JsonReader$Token.END_ARRAY) {
            aVar.k();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            zg0.p("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new eh9(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 1; i2 < size; i2++) {
            PointF pointF2 = (PointF) arrayListC.get(i2);
            int i3 = i2 - 1;
            arrayList.add(new xw1(fl6.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), fl6.a(pointF2, (PointF) arrayListC2.get(i2)), pointF2));
        }
        if (zR) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i4 = size - 1;
            arrayList.add(new xw1(fl6.a((PointF) arrayListC.get(i4), (PointF) arrayListC3.get(i4)), fl6.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new eh9(pointF, zR, arrayList);
    }
}
