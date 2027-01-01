package io.bidmachine.internal;

import defpackage.az5;
import defpackage.bxb;
import defpackage.l1b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public final Function0 a;

    public e() {
        Q$a q$a = new Function0() { // from class: io.bidmachine.internal.Q$a
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final l1b invoke() {
                l1b l1bVarI = bxb.I("3.8.0");
                if (l1bVarI != null) {
                    return l1bVarI;
                }
                az5.d.p("Unexpected version parsing error: 3.8.0");
                return new l1b(0, 0, 0);
            }
        };
        q$a.getClass();
        this.a = q$a;
    }
}
