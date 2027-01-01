package com.crazymaple.apm.transport;

import defpackage.fr;
import defpackage.pr;
import defpackage.vp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmConnectionConfig$Companion$forAndroid$5 extends FunctionReferenceImpl implements Function0<fr> {
    public ApmConnectionConfig$Companion$forAndroid$5(Object obj) {
        super(0, obj, vp.class, "session", "session()Lcom/crazymaple/apm/transport/ApmEventMetadata;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final fr invoke() {
        vp vpVar = (vp) this.receiver;
        return vpVar.c((pr) vpVar.a.invoke(), 0);
    }
}
