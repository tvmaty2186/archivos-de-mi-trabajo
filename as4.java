package defpackage;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class as4 extends lw4 {
    public static final as4 b = new as4("identity_session");

    public static EventEnvelope c(gq gqVar, String str, String str2, JSONObject jSONObject, long j, fr frVar) {
        gqVar.getClass();
        str.getClass();
        jSONObject.getClass();
        String string = jSONObject.toString();
        string.getClass();
        return gq.h(gqVar, str, str2, string, j, frVar, 16);
    }

    public static EventEnvelope d(JSONObject jSONObject) {
        jSONObject.getClass();
        String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT);
        strOptString.getClass();
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        if (strOptString != null) {
            return EventEnvelope.parseFrom(Base64.decode(strOptString, 2));
        }
        return null;
    }

    public static void e(JSONObject jSONObject, JSONObject jSONObject2) {
        jSONObject.getClass();
        jSONObject2.getClass();
        EventEnvelope eventEnvelopeD = d(jSONObject);
        if (eventEnvelopeD == null) {
            return;
        }
        EventEnvelope eventEnvelopeBuild = eventEnvelopeD.toBuilder().setPropertiesJson(jSONObject2.toString()).build();
        eventEnvelopeBuild.getClass();
        String strEncodeToString = Base64.encodeToString(eventEnvelopeBuild.toByteArray(), 2);
        strEncodeToString.getClass();
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, strEncodeToString);
    }

    @Override // defpackage.lw4
    public final void b(gw4 gw4Var) throws JSONException {
        gw4Var.e().remove("enrichment_stages");
        gw4Var.e().remove("attachment_policy");
        if (StringsKt.V(gw4Var.b()) || StringsKt.V(gw4Var.c())) {
            zg0.p("Failed requirement.");
            return;
        }
        EventEnvelope eventEnvelopeD = d(gw4Var.e());
        if (eventEnvelopeD != null && !Intrinsics.b(eventEnvelopeD.getEventId(), gw4Var.b())) {
            zg0.p("Incident event identity changed");
            return;
        }
        gw4Var.e().put("id", gw4Var.b()).put("launch_id", gw4Var.c());
        if (gw4Var.e().has("occurred_at_ms")) {
            return;
        }
        gw4Var.e().put("occurred_at_ms", gw4Var.d());
    }
}
