package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.passkey.api.LoginFinishRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3031m extends Lambda implements Function1 {
    public final /* synthetic */ C3027k a;
    public final /* synthetic */ LoginFinishRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3031m(C3027k c3027k, LoginFinishRequest loginFinishRequest) {
        super(1);
        this.a = c3027k;
        this.b = loginFinishRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.PostBuilder postBuilder = (Request.PostBuilder) obj;
        postBuilder.getClass();
        postBuilder.body(new C3029l(this.b));
        this.a.getClass();
        return Unit.a;
    }
}
