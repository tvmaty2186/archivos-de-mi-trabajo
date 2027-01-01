package com.crazymaple.apm.crash;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmCrashCollectorImpl$prepare$1$7 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ApmCrashCollectorImpl$prepare$1$7(Object obj) {
        super(1, obj, a.class, "confirmed", "confirmed(Lorg/json/JSONObject;)V", 0);
    }

    public final void invoke(JSONObject jSONObject) {
        jSONObject.getClass();
        ((a) this.receiver).b(jSONObject);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((JSONObject) obj);
        return Unit.a;
    }
}
