package com.crazymaple.apm.runtime;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.t68;
import defpackage.us;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmComposition$Companion$create$collector$3 extends FunctionReferenceImpl implements Function2<Long, JSONObject, String> {
    public ApmComposition$Companion$create$collector$3(Object obj) {
        super(2, obj, t68.class, "resolve", "resolve(JLorg/json/JSONObject;)Ljava/lang/String;", 0);
    }

    public final String invoke(long j, JSONObject jSONObject) {
        Long lValueOf;
        jSONObject.getClass();
        t68 t68Var = (t68) this.receiver;
        t68Var.getClass();
        jSONObject.getClass();
        List list = t68Var.c;
        long j2 = t68Var.a;
        list.getClass();
        long j3 = 0;
        if (j > 0 && j < j2) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("version") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                JSONObject jSONObject2 = (JSONObject) obj;
                long jOptLong = jSONObject2.optLong("start_wall_ms");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    long j4 = j3;
                    if (((JSONObject) obj2).optLong("start_wall_ms") > jOptLong) {
                        arrayList2.add(obj2);
                    }
                    j3 = j4;
                }
                long j5 = j3;
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((JSONObject) it.next()).optLong("start_wall_ms"));
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((JSONObject) it.next()).optLong("start_wall_ms"));
                        if (lValueOf.compareTo(lValueOf2) > 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                long jLongValue = lValueOf != null ? lValueOf.longValue() : j2;
                if (jOptLong > j5 && j >= jOptLong && j < Math.min(jLongValue, j2) && ((StringsKt.V(strOptString) || Intrinsics.b(jSONObject2.optString("app_version"), strOptString)) && !Intrinsics.b(jSONObject2.optString("launch_id"), us.f4315i))) {
                    arrayList.add(obj);
                }
                j3 = j5;
            }
            JSONObject jSONObject3 = (JSONObject) CollectionsKt.f0(arrayList);
            if (jSONObject3 != null) {
                return jSONObject3.optString("launch_id");
            }
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), (JSONObject) obj2);
    }
}
