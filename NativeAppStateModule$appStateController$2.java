package com.newleaf.app.android.victor.cmsrn.bridge.appstate;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class NativeAppStateModule$appStateController$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public NativeAppStateModule$appStateController$2(Object obj) {
        super(1, obj, NativeAppStateModule.class, "emitBackgroundEvent", "emitBackgroundEvent(Ljava/lang/String;)V", 0);
    }

    public final void invoke(String str) {
        str.getClass();
        ((NativeAppStateModule) this.receiver).emitBackgroundEvent(str);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.a;
    }
}
