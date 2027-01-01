package io.adjoe.core.net;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s1 extends Lambda implements Function0 {
    public final /* synthetic */ id a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(id idVar) {
        super(0);
        this.a = idVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        v1.a.add(this.a);
        return Unit.a;
    }
}
