package defpackage;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class as implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ as(JSONObject jSONObject, int i2) {
        this.a = i2;
        this.b = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        JSONObject jSONObject = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                break;
        }
        return jSONObject.getString(str);
    }
}
