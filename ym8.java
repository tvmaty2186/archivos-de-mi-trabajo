package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ym8 extends l55 implements nl7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ym8 f4646i = new ym8(4);

    @Override // defpackage.l55, defpackage.mz4, defpackage.nl7
    public final r61 a(Object obj, DateTimeZone dateTimeZone) {
        return b(obj, null).withZone(dateTimeZone);
    }

    @Override // defpackage.l55, defpackage.mz4, defpackage.nl7
    public final r61 b(Object obj, r61 r61Var) {
        if (r61Var != null) {
            return r61Var;
        }
        r61 chronology = ((xm8) obj).getChronology();
        AtomicReference atomicReference = j32.a;
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    @Override // defpackage.l55, defpackage.nl7
    public final int[] d(h2 h2Var, Object obj, r61 r61Var) {
        xm8 xm8Var = (xm8) obj;
        int size = h2Var.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = xm8Var.get(h2Var.getFieldType(i2));
        }
        r61Var.validate(h2Var, iArr);
        return iArr;
    }

    @Override // defpackage.sr1
    public final Class f() {
        return xm8.class;
    }
}
