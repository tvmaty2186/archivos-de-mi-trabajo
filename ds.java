package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ds implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public /* synthetic */ ds(String str, int i2, int i3) {
        this.a = i3;
        this.b = str;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        int i2 = this.a;
        boolean z = false;
        int i3 = this.c;
        String str = this.b;
        switch (i2) {
            case 0:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put(str, i3);
                return Unit.a;
            case 1:
                jt7 jt7Var = (jt7) obj;
                jt7Var.getClass();
                ss7 ss7Var = jt7Var.d;
                if (ss7Var.a.equals(str) && ss7Var.b < i3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                jt7 jt7Var2 = (jt7) obj;
                jt7Var2.getClass();
                ss7 ss7Var2 = jt7Var2.d;
                if (ss7Var2.a.equals(str) && ss7Var2.b < i3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return VictorRoomDao_Impl.lambda$deleteOldPlayStatisticsWatch$82(str, i3, (g29) obj);
        }
    }
}
