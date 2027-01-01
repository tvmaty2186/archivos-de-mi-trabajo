package io.reactivex.internal.operators.maybe;

import defpackage.ea6;
import defpackage.fa6;
import defpackage.fc8;
import defpackage.j2b;
import defpackage.t44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum MaybeToPublisher implements t44 {
    INSTANCE;

    public static <T> t44 instance() {
        return INSTANCE;
    }

    @Override // defpackage.t44
    public /* synthetic */ Object apply(Object obj) throws Exception {
        if (obj == null) {
            return apply((ea6) null);
        }
        j2b.c();
        return null;
    }

    public fc8 apply(ea6 ea6Var) throws Exception {
        return new fa6();
    }
}
