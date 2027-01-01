package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeInitialisationListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i9 implements PlaytimeInitialisationListener {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ Function1 b;

    public i9(Function0 function0, Function1 function1) {
        this.a = function0;
        this.b = function1;
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        this.b.invoke(exc);
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        this.a.invoke();
    }
}
