package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uk5 {
    public static final j72 a = j72.v("x", "y");

    public static int a(a aVar) {
        aVar.d();
        int iS = (int) (aVar.s() * 255.0d);
        int iS2 = (int) (aVar.s() * 255.0d);
        int iS3 = (int) (aVar.s() * 255.0d);
        while (aVar.p()) {
            aVar.m0();
        }
        aVar.k();
        return Color.argb(255, iS, iS2, iS3);
    }

    public static PointF b(a aVar, float f) {
        int i2 = tk5.a[aVar.Z().ordinal()];
        if (i2 == 1) {
            float fS = (float) aVar.s();
            float fS2 = (float) aVar.s();
            while (aVar.p()) {
                aVar.m0();
            }
            return new PointF(fS * f, fS2 * f);
        }
        if (i2 == 2) {
            aVar.d();
            float fS3 = (float) aVar.s();
            float fS4 = (float) aVar.s();
            while (aVar.Z() != JsonReader$Token.END_ARRAY) {
                aVar.m0();
            }
            aVar.k();
            return new PointF(fS3 * f, fS4 * f);
        }
        if (i2 != 3) {
            l2c.h(aVar.Z(), "Unknown point starts with ");
            return null;
        }
        aVar.h();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (aVar.p()) {
            int iG0 = aVar.g0(a);
            if (iG0 == 0) {
                fD = d(aVar);
            } else if (iG0 != 1) {
                aVar.h0();
                aVar.m0();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.m();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(a aVar, float f) {
        ArrayList arrayList = new ArrayList();
        aVar.d();
        while (aVar.Z() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.d();
            arrayList.add(b(aVar, f));
            aVar.k();
        }
        aVar.k();
        return arrayList;
    }

    public static float d(a aVar) {
        JsonReader$Token jsonReader$TokenZ = aVar.Z();
        int i2 = tk5.a[jsonReader$TokenZ.ordinal()];
        if (i2 == 1) {
            return (float) aVar.s();
        }
        if (i2 != 2) {
            ho3.g(jsonReader$TokenZ, "Unknown value for token of type ");
            return 0.0f;
        }
        aVar.d();
        float fS = (float) aVar.s();
        while (aVar.p()) {
            aVar.m0();
        }
        aVar.k();
        return fS;
    }
}
