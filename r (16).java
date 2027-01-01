package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.passkey.api.RegistrationFinishRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r extends Lambda implements Function1 {
    public final /* synthetic */ C3037p a;
    public final /* synthetic */ RegistrationFinishRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C3037p c3037p, RegistrationFinishRequest registrationFinishRequest) {
        super(1);
        this.a = c3037p;
        this.b = registrationFinishRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.PostBuilder postBuilder = (Request.PostBuilder) obj;
        postBuilder.getClass();
        postBuilder.body(new C3039q(this.b));
        this.a.getClass();
        return Unit.a;
    }
}
