package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j3 extends Lambda implements Function0 {
    public static final j3 a = new j3();

    public j3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new jd((Storage) z3.f3070i.getValue(), (j0) z3.o.getValue());
    }
}
