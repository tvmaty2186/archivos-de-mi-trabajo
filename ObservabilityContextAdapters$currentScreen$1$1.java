package com.crazymaple.apm.runtime.internal;

import defpackage.wb7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ObservabilityContextAdapters$currentScreen$1$1 extends FunctionReferenceImpl implements Function0<String> {
    public ObservabilityContextAdapters$currentScreen$1$1(Object obj) {
        super(0, obj, wb7.class, "currentScreen", "currentScreen()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((wb7) this.receiver).a();
    }
}
