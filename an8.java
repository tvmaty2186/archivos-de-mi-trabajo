package defpackage;

import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class an8 extends l55 implements co7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final an8 f78i = new an8(4);

    @Override // defpackage.co7
    public final void e(MutablePeriod mutablePeriod, Object obj, r61 r61Var) {
        mutablePeriod.setPeriod((zm8) obj);
    }

    @Override // defpackage.sr1
    public final Class f() {
        return zm8.class;
    }

    @Override // defpackage.l55, defpackage.co7
    public final PeriodType i(Object obj) {
        return ((zm8) obj).getPeriodType();
    }
}
