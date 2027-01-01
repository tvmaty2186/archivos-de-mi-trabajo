package io.bidmachine.analytics.internal.p010i;

import io.bidmachine.analytics.internal.p002a.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements io.bidmachine.analytics.internal.p010i.a.InterfaceC0429a {
    public static final a f = new a(null);
    private final f a;
    private final f b;
    private final f c;
    private final f d;
    private final Map e;

    public b(f fVar, f fVar2, f fVar3, f fVar4, Map map) {
        this.a = fVar;
        this.b = fVar2;
        this.c = fVar3;
        this.d = fVar4;
        this.e = map;
    }

    private final boolean a(f fVar, f fVar2, f fVar3) {
        return (fVar == null || fVar2 == null || fVar3 == null || fVar.compareTo(fVar2) < 0 || fVar.compareTo(fVar3) > 0) ? false : true;
    }

    public final boolean b(f fVar) {
        return a(fVar, this.a, this.b);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String str) {
            Iterator<String> itKeys;
            try {
                if (StringsKt.V(str)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("afpath");
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        f fVarA = f.d.a(next);
                        if (fVarA != null) {
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = new JSONArray();
                            }
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                arrayList.add(jSONArrayOptJSONArray.optString(i2));
                            }
                            linkedHashMap.put(fVarA, arrayList);
                        }
                    }
                }
                f.a aVar = f.d;
                return new b(aVar.a(jSONObject.optString("afmin")), aVar.a(jSONObject.optString("afmax")), aVar.a(jSONObject.optString("adjmin")), aVar.a(jSONObject.optString("adjmax")), linkedHashMap);
            } catch (Throwable unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public final boolean a(f fVar) {
        return a(fVar, this.c, this.d);
    }

    public final Map a() {
        return this.e;
    }
}
