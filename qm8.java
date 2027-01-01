package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.MutablePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class qm8 extends l55 implements e33, co7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final qm8 f3977i = new qm8(4);

    @Override // defpackage.co7
    public final void e(MutablePeriod mutablePeriod, Object obj, r61 r61Var) {
        pm8 pm8Var = (pm8) obj;
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        int[] iArr = r61Var.get(mutablePeriod, pm8Var.getMillis());
        for (int i2 = 0; i2 < iArr.length; i2++) {
            mutablePeriod.setValue(i2, iArr[i2]);
        }
    }

    @Override // defpackage.sr1
    public final Class f() {
        return pm8.class;
    }

    @Override // defpackage.e33
    public final long h(Object obj) {
        return ((pm8) obj).getMillis();
    }
}
