package com.crazymaple.eventtracking.internal;

import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.TrackingEvent;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/eventtracking/internal/EventJsonCodec;", "Lcom/crazymaple/eventtracking/internal/StoredEventCodec;", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/google/gson/Gson;)V", "Lcom/crazymaple/eventtracking/TrackingEvent;", NotificationCompat.CATEGORY_EVENT, "", "", "", "commonProperties", "encode", "(Lcom/crazymaple/eventtracking/TrackingEvent;Ljava/util/Map;)Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "", "isValidObject", "(Ljava/lang/String;)Z", "currentUserId", "repairUserId", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventJsonCodec implements StoredEventCodec {
    public final Gson a;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EventJsonCodec(Gson gson, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            gson = new GsonBuilder().disableHtmlEscaping().create();
            gson.getClass();
        }
        this(gson);
    }

    @Override // com.crazymaple.eventtracking.internal.StoredEventCodec
    @NotNull
    public String encode(@NotNull TrackingEvent event, @NotNull Map<String, ? extends Object> commonProperties) {
        event.getClass();
        commonProperties.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(commonProperties);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(event.getProperties());
        if (!linkedHashMap2.containsKey(TrackingParamKeys.FRONT_BACK_TYPE) && linkedHashMap.containsKey(TrackingParamKeys.FRONT_BACK_TYPE)) {
            linkedHashMap2.put(TrackingParamKeys.FRONT_BACK_TYPE, linkedHashMap.get(TrackingParamKeys.FRONT_BACK_TYPE));
        }
        linkedHashMap.remove(TrackingParamKeys.FRONT_BACK_TYPE);
        if (!linkedHashMap2.containsKey(TrackingParamKeys.APP_PROCESS_ID) && linkedHashMap.containsKey(TrackingParamKeys.APP_PROCESS_ID)) {
            linkedHashMap2.put(TrackingParamKeys.APP_PROCESS_ID, linkedHashMap.get(TrackingParamKeys.APP_PROCESS_ID));
        }
        linkedHashMap.remove(TrackingParamKeys.APP_PROCESS_ID);
        linkedHashMap.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(event.getEventTimeMillis()));
        linkedHashMap.put("_event_name", event.getName());
        String subEventName = event.getSubEventName();
        if (subEventName == null) {
            subEventName = "";
        }
        linkedHashMap.put(TrackingParamKeys.SUB_EVENT_NAME, subEventName);
        linkedHashMap.put(TrackingParamKeys.PROPERTIES, linkedHashMap2);
        String json = this.a.toJson(linkedHashMap);
        json.getClass();
        return json;
    }

    @Override // com.crazymaple.eventtracking.internal.StoredEventCodec
    public boolean isValidObject(@NotNull String payload) {
        payload.getClass();
        try {
            return JsonParser.parseString(payload).isJsonObject();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.crazymaple.eventtracking.internal.StoredEventCodec
    @NotNull
    public String repairUserId(@NotNull String payload, @Nullable Object currentUserId) {
        payload.getClass();
        String str = null;
        String str2 = currentUserId instanceof String ? (String) currentUserId : null;
        if (str2 != null) {
            if (!StringsKt.V(str2) && !str2.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                str = str2;
            }
            if (str != null) {
                JsonObject asJsonObject = JsonParser.parseString(payload).getAsJsonObject();
                JsonElement jsonElement = asJsonObject.get(TrackingParamKeys.APP_USER_ID);
                if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString() && !Intrinsics.b(jsonElement.getAsString(), MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    return payload;
                }
                asJsonObject.addProperty(TrackingParamKeys.APP_USER_ID, str);
                String string = asJsonObject.toString();
                string.getClass();
                return string;
            }
        }
        return payload;
    }

    public EventJsonCodec(@NotNull Gson gson) {
        gson.getClass();
        this.a = gson;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventJsonCodec() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
