package androidx.compose.ui.graphics.colorspace;

import defpackage.c94;
import defpackage.iia;
import defpackage.rd7;
import defpackage.wm5;
import defpackage.xd1;
import defpackage.xrb;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final float[] a;
    public static final float[] b;
    public static final b c;
    public static final b d;
    public static final b e;
    public static final b f;
    public static final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f132i;
    public static final b j;
    public static final b k;
    public static final b l;
    public static final b m;
    public static final b n;
    public static final b o;
    public static final b p;
    public static final wm5 q;
    public static final wm5 r;
    public static final b s;
    public static final xd1[] t;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        iia iiaVar = new iia(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        iia iiaVar2 = new iia(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        xrb xrbVar = c94.g;
        b bVar = new b("sRGB IEC61966-2.1", fArr, xrbVar, iiaVar, 0);
        c = bVar;
        b bVar2 = new b("sRGB IEC61966-2.1 (Linear)", fArr, xrbVar, 1.0d, 0.0f, 1.0f, 1);
        d = bVar2;
        b bVar3 = new b("scRGB-nl IEC 61966-2-2:2003", fArr, xrbVar, null, new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.ColorSpaces$ExtendedSrgb$1
            @NotNull
            public final Double invoke(double d2) {
                double d3;
                double dPow = d2 < 0.0d ? -d2 : d2;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d3 = 0.9478672985781991d;
                } else {
                    d3 = 0.07739938080495357d;
                }
                return Double.valueOf(Math.copySign(dPow / d3, d2));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        }, new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.ColorSpaces$ExtendedSrgb$2
            @NotNull
            public final Double invoke(double d2) {
                double d3 = d2 < 0.0d ? -d2 : d2;
                return Double.valueOf(Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d2));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        }, -0.799f, 2.399f, iiaVar, 2);
        e = bVar3;
        b bVar4 = new b("scRGB IEC 61966-2-2:2003", fArr, xrbVar, 1.0d, -0.5f, 7.499f, 3);
        f = bVar4;
        b bVar5 = new b("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, xrbVar, new iia(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        g = bVar5;
        b bVar6 = new b("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, xrbVar, new iia(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f131h = bVar6;
        b bVar7 = new b("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new xrb(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f132i = bVar7;
        b bVar8 = new b("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, xrbVar, iiaVar, 7);
        j = bVar8;
        b bVar9 = new b("NTSC (1953)", fArr2, c94.d, new iia(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        k = bVar9;
        b bVar10 = new b("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, xrbVar, new iia(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        l = bVar10;
        b bVar11 = new b("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, xrbVar, 2.2d, 0.0f, 1.0f, 10);
        m = bVar11;
        b bVar12 = new b("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, c94.e, new iia(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        n = bVar12;
        xrb xrbVar2 = c94.f;
        b bVar13 = new b("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, xrbVar2, 1.0d, -65504.0f, 65504.0f, 12);
        o = bVar13;
        b bVar14 = new b("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, xrbVar2, 1.0d, -65504.0f, 65504.0f, 13);
        p = bVar14;
        wm5 wm5Var = new wm5(14, 1, "Generic XYZ", 12884901889L);
        q = wm5Var;
        wm5 wm5Var2 = new wm5(15, 0, "Generic L*a*b*", 12884901890L);
        r = wm5Var2;
        b bVar15 = new b("None", fArr, xrbVar, iiaVar2, 16);
        s = bVar15;
        t = new xd1[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, wm5Var, wm5Var2, bVar15, new rd7("Oklab", 12884901890L, 17)};
    }
}
