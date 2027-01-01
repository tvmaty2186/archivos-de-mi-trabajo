package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.passkey.api.LoginStartRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3052x extends Lambda implements Function1 {
    public final /* synthetic */ LoginStartRequest a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3052x(LoginStartRequest loginStartRequest) {
        super(1);
        this.a = loginStartRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.BodyBuilder bodyBuilder = (Request.BodyBuilder) obj;
        bodyBuilder.getClass();
        bodyBuilder.json(this.a, LoginStartRequest.class);
        return Unit.a;
    }
}
