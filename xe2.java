package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface xe2 {
    default int B(float f) {
        float fG = G(f);
        if (Float.isInfinite(fG)) {
            return Integer.MAX_VALUE;
        }
        return m96.c(fG);
    }

    default float C(long j) {
        if (!dba.a(cba.b(j), 4294967296L)) {
            j2b.h("Only Sp can convert to Px");
            return 0.0f;
        }
        return getDensity() * getFontScale() * cba.c(j);
    }

    default float G(float f) {
        return getDensity() * f;
    }

    float getDensity();

    float getFontScale();

    default long t(long j) {
        return j != b03.b ? bxb.b(G(b03.b(j)), G(b03.a(j))) : mm9.c;
    }
}
