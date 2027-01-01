package io.adjoe.core.net;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sc extends Lambda implements Function1 {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(io.adjoe.sdk.internal.j jVar) {
        super(1);
        this.a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        list.getClass();
        return ((l7) this.a.f3100h.getValue()).a(list);
    }
}
