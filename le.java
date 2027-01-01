package defpackage;

import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.core.AdSdkCore;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class le implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ le(long j, e16 e16Var) {
        this.a = 2;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        int i2 = this.a;
        long j = this.b;
        switch (i2) {
            case 0:
                return AdSdkCore.initAdStrategy$lambda$1(j, (AdError) obj);
            case 1:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("retry_delay_ms", j);
                jSONObject.remove("next_attempt_at_ms");
                return Unit.a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (e16.j == j) {
                    e16.d(zBooleanValue);
                }
                return Unit.a;
            case 3:
                return VictorRoomDao_Impl.lambda$findInteractWatchById$43(j, (g29) obj);
            default:
                return VictorRoomDao_Impl.lambda$deletePerformance$97(j, (g29) obj);
        }
    }

    public /* synthetic */ le(long j, int i2) {
        this.a = i2;
        this.b = j;
    }
}
