package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kq implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicBoolean b;

    public /* synthetic */ kq(AtomicBoolean atomicBoolean, int i2) {
        this.a = i2;
        this.b = atomicBoolean;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AtomicBoolean atomicBoolean = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(atomicBoolean.get());
            case 1:
                return Boolean.valueOf(atomicBoolean.get());
            default:
                atomicBoolean.set(true);
                return Unit.a;
        }
    }
}
