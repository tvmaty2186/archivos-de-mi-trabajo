package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class s68 {
    public static final Map a;

    static {
        MapBuilder mapBuilder = new MapBuilder();
        c81 c81VarA = wq8.a(String.class);
        mq5.U(py9.a);
        mapBuilder.put(c81VarA, uy9.a);
        c81 c81VarA2 = wq8.a(Character.TYPE);
        d51.a.getClass();
        mapBuilder.put(c81VarA2, t51.a);
        mapBuilder.put(wq8.a(char[].class), b51.c);
        c81 c81VarA3 = wq8.a(Double.TYPE);
        ay2.a.getClass();
        mapBuilder.put(c81VarA3, dy2.a);
        mapBuilder.put(wq8.a(double[].class), yx2.c);
        c81 c81VarA4 = wq8.a(Float.TYPE);
        oq3.a.getClass();
        mapBuilder.put(c81VarA4, sq3.a);
        mapBuilder.put(wq8.a(float[].class), nq3.c);
        c81 c81VarA5 = wq8.a(Long.TYPE);
        l06.a.getClass();
        mapBuilder.put(c81VarA5, v06.a);
        mapBuilder.put(wq8.a(long[].class), k06.c);
        c81 c81VarA6 = wq8.a(jpa.class);
        jpa.b.getClass();
        mapBuilder.put(c81VarA6, npa.a);
        c81 c81VarA7 = wq8.a(Integer.TYPE);
        zz4.a.getClass();
        mapBuilder.put(c81VarA7, h05.a);
        mapBuilder.put(wq8.a(int[].class), xz4.c);
        c81 c81VarA8 = wq8.a(dpa.class);
        dpa.b.getClass();
        mapBuilder.put(c81VarA8, hpa.a);
        c81 c81VarA9 = wq8.a(Short.TYPE);
        hk9.a.getClass();
        mapBuilder.put(c81VarA9, ik9.a);
        mapBuilder.put(wq8.a(short[].class), gk9.c);
        c81 c81VarA10 = wq8.a(spa.class);
        spa.b.getClass();
        mapBuilder.put(c81VarA10, wpa.a);
        c81 c81VarA11 = wq8.a(Byte.TYPE);
        lv0.a.getClass();
        mapBuilder.put(c81VarA11, rv0.a);
        mapBuilder.put(wq8.a(byte[].class), zu0.c);
        c81 c81VarA12 = wq8.a(qna.class);
        qna.b.getClass();
        mapBuilder.put(c81VarA12, una.a);
        c81 c81VarA13 = wq8.a(Boolean.TYPE);
        gq0.a.getClass();
        mapBuilder.put(c81VarA13, hq0.a);
        mapBuilder.put(wq8.a(boolean[].class), fq0.c);
        c81 c81VarA14 = wq8.a(Unit.class);
        Unit.a.getClass();
        mapBuilder.put(c81VarA14, bsa.b);
        mapBuilder.put(wq8.a(Void.class), j67.a);
        try {
            c81 c81VarA15 = wq8.a(d33.class);
            d33.b.getClass();
            mapBuilder.put(c81VarA15, i33.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapBuilder.put(wq8.a(kpa.class), mpa.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapBuilder.put(wq8.a(epa.class), gpa.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapBuilder.put(wq8.a(tpa.class), vpa.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapBuilder.put(wq8.a(rna.class), tna.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            c81 c81VarA16 = wq8.a(Uuid.class);
            Uuid.Companion.getClass();
            mapBuilder.put(c81VarA16, zya.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        a = mapBuilder.build();
    }
}
