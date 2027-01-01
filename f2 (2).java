package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f2 extends Lambda implements Function0 {
    public static final f2 a = new f2();

    public f2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cf cfVar;
        bf bfVar = cf.b;
        Storage storage = (Storage) z3.f3070i.getValue();
        storage.getClass();
        cf cfVar2 = cf.c;
        if (cfVar2 != null) {
            return cfVar2;
        }
        synchronized (bfVar) {
            cfVar = cf.c;
            if (cfVar == null) {
                cfVar = new cf(storage);
                cf.c = cfVar;
            }
        }
        return cfVar;
    }
}
