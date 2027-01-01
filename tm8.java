package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.MutableInterval;
import org.joda.time.MutablePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tm8 extends l55 implements h55, e33, co7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final tm8 f4213i = new tm8(4);

    @Override // defpackage.h55
    public final void c(MutableInterval mutableInterval, Object obj, r61 r61Var) {
        sm8 sm8Var = (sm8) obj;
        mutableInterval.setInterval(sm8Var);
        if (r61Var != null) {
            mutableInterval.setChronology(r61Var);
        } else {
            mutableInterval.setChronology(sm8Var.getChronology());
        }
    }

    @Override // defpackage.co7
    public final void e(MutablePeriod mutablePeriod, Object obj, r61 r61Var) {
        r61 chronology;
        sm8 sm8Var = (sm8) obj;
        if (r61Var == null) {
            AtomicReference atomicReference = j32.a;
            if (sm8Var == null || (chronology = sm8Var.getChronology()) == null) {
                chronology = ISOChronology.getInstance();
            }
            r61Var = chronology;
        }
        int[] iArr = r61Var.get(mutablePeriod, sm8Var.getStartMillis(), sm8Var.getEndMillis());
        for (int i2 = 0; i2 < iArr.length; i2++) {
            mutablePeriod.setValue(i2, iArr[i2]);
        }
    }

    @Override // defpackage.sr1
    public final Class f() {
        return sm8.class;
    }

    @Override // defpackage.e33
    public final long h(Object obj) {
        return ((sm8) obj).toDurationMillis();
    }
}
