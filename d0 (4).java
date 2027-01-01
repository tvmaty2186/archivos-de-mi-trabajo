package kotlinx.coroutines.flow;

import defpackage.ek9;
import defpackage.f1a;
import defpackage.gr3;
import defpackage.x39;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d0 implements ek9 {
    @Override // defpackage.ek9
    public final gr3 i(f1a f1aVar) {
        return new x39(new StartedLazily$command$1(f1aVar, null));
    }

    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
