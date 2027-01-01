package com.crazymaple.apm.runtime;

import defpackage.kw4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmComposition$Companion$create$uploader$2 extends FunctionReferenceImpl implements Function1<JSONObject, Boolean> {
    public ApmComposition$Companion$create$uploader$2(Object obj) {
        super(1, obj, kw4.class, "queueReportEvent", "queueReportEvent(Lorg/json/JSONObject;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(JSONObject jSONObject) {
        jSONObject.getClass();
        return Boolean.valueOf(((kw4) this.receiver).b(jSONObject));
    }
}
