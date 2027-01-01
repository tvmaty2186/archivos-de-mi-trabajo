package com.crazymaple.apm.runtime;

import defpackage.v46;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmComposition$Companion$create$collector$2 extends FunctionReferenceImpl implements Function0<Map<String, ? extends Object>> {
    public ApmComposition$Companion$create$collector$2(Object obj) {
        super(0, obj, v46.class, "snapshot", "snapshot()Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, Object> invoke() {
        ((v46) this.receiver).getClass();
        return v46.a().n();
    }
}
