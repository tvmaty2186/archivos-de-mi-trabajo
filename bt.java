package defpackage;

import android.util.Base64;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.eventtracking.apm.ErrorReportResponse;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bt {
    public static Pair a(byte[] bArr, boolean z) throws InvalidProtocolBufferException {
        bArr.getClass();
        if (!z) {
            ErrorReportResponse from = ErrorReportResponse.parseFrom(bArr);
            return new Pair(from.getData().getCode(), Long.valueOf(from.getServerTime()));
        }
        JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("code") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        return new Pair(strOptString, Long.valueOf(jSONObject.optLong("server_time")));
    }

    public static JSONObject b(EventEnvelope eventEnvelope) throws JSONException {
        eventEnvelope.getClass();
        JSONObject jSONObjectPut = new JSONObject().put(TrackingParamKeys.UNIQUE_EVENT_ID, eventEnvelope.getEventId()).put(TrackingParamKeys.SCHEMA_VERSION, eventEnvelope.getSchemaVersion()).put(TrackingParamKeys.APP_ID, eventEnvelope.getAppId()).put(TrackingParamKeys.OS_TIMESTAMP, String.valueOf(eventEnvelope.getEventTimeUnixMs())).put(TrackingParamKeys.EVENT_TYPE, eventEnvelope.getEventType().name()).put(TrackingParamKeys.APP_INSTALL_ID, eventEnvelope.getAppInstallId()).put("_event_name", eventEnvelope.getEventName()).put(TrackingParamKeys.SUB_EVENT_NAME, eventEnvelope.getSubEventName()).put(TrackingParamKeys.PROPERTIES_JSON, eventEnvelope.getPropertiesJson()).put(TrackingParamKeys.APP_VERSION, eventEnvelope.getAppVersion()).put(TrackingParamKeys.APP_CHANNEL_ID, eventEnvelope.getAppChannelId()).put(TrackingParamKeys.APP_USER_ID, eventEnvelope.getAppUserId()).put(TrackingParamKeys.APP_ACTIVATE_ID, eventEnvelope.getAppActivateId()).put(TrackingParamKeys.AD_ID, eventEnvelope.getAdId()).put(TrackingParamKeys.IDENTIFIER, String.valueOf(eventEnvelope.getIdentifier())).put(TrackingParamKeys.IDFV, eventEnvelope.getIdfv()).put(TrackingParamKeys.PAYLOAD, eventEnvelope.getPayload().isEmpty() ? "" : Base64.encodeToString(eventEnvelope.getPayload().toByteArray(), 2)).put(TrackingParamKeys.DEVICE_ID, eventEnvelope.getDeviceId()).put(TrackingParamKeys.DEVICE_BRAND, eventEnvelope.getDeviceBrand()).put(TrackingParamKeys.DEVICE_MODEL, eventEnvelope.getDeviceModel()).put(TrackingParamKeys.DEVICE_NETWORK_TYPE, eventEnvelope.getDeviceNetworkType()).put(TrackingParamKeys.OS_TYPE, eventEnvelope.getOsType()).put(TrackingParamKeys.OS_VERSION, eventEnvelope.getOsVersion()).put(TrackingParamKeys.PACKAGE_NAME, eventEnvelope.getPackageName()).put(TrackingParamKeys.APP_LANG, eventEnvelope.getAppLang()).put(TrackingParamKeys.OS_TIMEZONE_OFFSET, eventEnvelope.getOsTimezoneOffset());
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public static void c(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            List listD0 = StringsKt.d0(str, new char[]{'_'}, 6);
            ArrayList arrayList = new ArrayList(dd1.o(listD0, 10));
            int i2 = 0;
            for (Object obj : listD0) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                String str2 = (String) obj;
                if (i2 != 0 && str2.length() > 0) {
                    str2 = Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
                }
                arrayList.add(str2);
                i2 = i3;
            }
            String strU = CollectionsKt.U(arrayList, "", null, null, null, 62);
            if (jSONObject.has(str) && jSONObject.has(strU)) {
                gha.i("Duplicate protocol field: ".concat(str));
                return;
            }
            if (jSONObject.has(str)) {
                jSONObject.put(strU, jSONObject.remove(str));
            }
            if (jSONObject.isNull(strU)) {
                jSONObject.remove(strU);
            }
        }
    }
}
