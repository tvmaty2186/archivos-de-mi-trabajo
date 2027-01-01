package com.crazymaple.eventtracking.internal;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.TrackingEvent;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.eventtracking.apm.BatchUploadRequest;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.crazymaple.eventtracking.apm.EventType;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.do3;
import defpackage.oz;
import defpackage.zg0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0017¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/crazymaple/eventtracking/internal/ApmJsonCodec;", "Lcom/crazymaple/eventtracking/internal/StoredEventCodec;", "Lcom/google/gson/Gson;", "gson", "Lkotlin/Function0;", "", "eventIdGenerator", "<init>", "(Lcom/google/gson/Gson;Lkotlin/jvm/functions/Function0;)V", "Lcom/crazymaple/eventtracking/TrackingEvent;", NotificationCompat.CATEGORY_EVENT, "", "", "commonProperties", "encode", "(Lcom/crazymaple/eventtracking/TrackingEvent;Ljava/util/Map;)Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "", "isValidObject", "(Ljava/lang/String;)Z", "currentUserId", "repairUserId", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;", "Lcom/google/gson/JsonObject;", "parsePayload", "(Ljava/lang/String;)Lcom/google/gson/JsonObject;", "", "payloads", "", "buildRequestBody", "(Ljava/util/List;)[B", "buildProtoRequestBody", "appIdOf", "(Lcom/google/gson/JsonObject;)Ljava/lang/String;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApmJsonCodec implements StoredEventCodec {
    public static final Set c = oz.Q(new String[]{TrackingParamKeys.UNIQUE_EVENT_ID, TrackingParamKeys.SCHEMA_VERSION, TrackingParamKeys.APP_ID, TrackingParamKeys.PACKAGE_NAME, TrackingParamKeys.APP_CHANNEL_ID, TrackingParamKeys.APP_VERSION, TrackingParamKeys.APP_INSTALL_ID, TrackingParamKeys.APP_ACTIVATE_ID, TrackingParamKeys.DEVICE_ID, TrackingParamKeys.AD_ID, TrackingParamKeys.OS_TYPE, TrackingParamKeys.OS_VERSION, TrackingParamKeys.OS_TIMEZONE_OFFSET, TrackingParamKeys.OS_TIMESTAMP, TrackingParamKeys.APP_USER_ID, TrackingParamKeys.APP_LANG, TrackingParamKeys.DEVICE_NETWORK_TYPE, TrackingParamKeys.DEVICE_BRAND, TrackingParamKeys.DEVICE_MODEL, TrackingParamKeys.IDFV, TrackingParamKeys.IDENTIFIER, TrackingParamKeys.EVENT_TYPE, TrackingParamKeys.PAYLOAD, "_event_name", TrackingParamKeys.SUB_EVENT_NAME, TrackingParamKeys.PROPERTIES_JSON});
    public final Gson a;
    public final Function0 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ApmJsonCodec(Gson gson, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            gson = new GsonBuilder().disableHtmlEscaping().create();
            gson.getClass();
        }
        this(gson, (i2 & 2) != 0 ? new Function0<String>() { // from class: com.crazymaple.eventtracking.internal.ApmJsonCodec.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return do3.d();
            }
        } : function0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:138:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:84:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v4 int, still in use, count: 6, list:
      (r3v4 int) from 0x008c: IF  (r3v4 int) != (-1513052138 int)  -> B:37:0x008e A[HIDDEN] (LINE:141)
      (r3v4 int) from 0x008e: IF  (r3v4 int) != (0 int)  -> B:38:0x0090 A[HIDDEN] (LINE:143)
      (r3v4 int) from 0x0093: IF  (r3v4 int) != (519366839 int)  -> B:40:0x0095 A[HIDDEN] (LINE:148)
      (r3v4 int) from 0x0098: IF  (r3v4 int) != (665152944 int)  -> B:42:0x009a A[HIDDEN] (LINE:153)
      (r3v4 int) from 0x009d: IF  (r3v4 int) != (1646587175 int)  -> B:44:0x009f A[HIDDEN] (LINE:158)
      (r3v4 int) from 0x00a2: IF  (r3v4 int) != (1648450440 int)  -> B:46:0x00a4 A[HIDDEN] (LINE:163)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public static EventEnvelope a(JsonObject jsonObject) {
        Integer numValueOf;
        Long lValueOf;
        EventType eventType;
        Integer numValueOf2;
        EventEnvelope.Builder builderNewBuilder = EventEnvelope.newBuilder();
        String strB = b(jsonObject, TrackingParamKeys.UNIQUE_EVENT_ID);
        if (strB != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setEventId(strB);
        }
        JsonElement jsonElement = jsonObject.get(TrackingParamKeys.SCHEMA_VERSION);
        Long lValueOf2 = null;
        if (jsonElement == null) {
            numValueOf = null;
        } else {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                numValueOf = Integer.valueOf(jsonElement.getAsInt());
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setSchemaVersion(numValueOf.intValue());
        }
        String strB2 = b(jsonObject, TrackingParamKeys.APP_ID);
        if (strB2 != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setAppId(strB2);
        }
        JsonElement jsonElement2 = jsonObject.get(TrackingParamKeys.OS_TIMESTAMP);
        if (jsonElement2 == null) {
            lValueOf = null;
        } else {
            if (jsonElement2.isJsonNull()) {
                jsonElement2 = null;
            }
            if (jsonElement2 != null) {
                lValueOf = Long.valueOf(jsonElement2.getAsLong());
            } else {
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setEventTimeUnixMs(lValueOf.longValue());
        }
        String strB3 = b(jsonObject, TrackingParamKeys.EVENT_TYPE);
        String string = strB3 != null ? StringsKt.x0(strB3).toString() : null;
        if (string == null) {
            eventType = EventType.EVENT_TYPE_UNSPECIFIED;
        } else {
            if (iHashCode != -1513052138) {
                if (iHashCode != 0) {
                    if (iHashCode != 519366839) {
                        if (iHashCode != 665152944) {
                            if (iHashCode != 1646587175) {
                                if (iHashCode != 1648450440) {
                                    switch (string) {
                                        case "0":
                                            eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                                            break;
                                        case "1":
                                            eventType = EventType.EVENT_TYPE_CRASH;
                                            break;
                                        case "2":
                                            eventType = EventType.EVENT_TYPE_ERROR;
                                            break;
                                        case "3":
                                            eventType = EventType.EVENT_TYPE_SESSION;
                                            break;
                                        case "4":
                                            eventType = EventType.EVENT_TYPE_PERFORMANCE;
                                            break;
                                        default:
                                            eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                                            break;
                                    }
                                } else if (string.equals("EVENT_TYPE_ERROR")) {
                                    eventType = EventType.EVENT_TYPE_ERROR;
                                } else {
                                    eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                                }
                            } else if (string.equals("EVENT_TYPE_CRASH")) {
                                eventType = EventType.EVENT_TYPE_CRASH;
                            } else {
                                eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                            }
                        } else if (string.equals("EVENT_TYPE_PERFORMANCE")) {
                            eventType = EventType.EVENT_TYPE_PERFORMANCE;
                        } else {
                            eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                        }
                    } else if (string.equals("EVENT_TYPE_UNSPECIFIED")) {
                        eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                    } else {
                        eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                    }
                } else if (string.equals("")) {
                    eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                } else {
                    eventType = EventType.EVENT_TYPE_UNSPECIFIED;
                }
            } else if (string.equals("EVENT_TYPE_SESSION")) {
                eventType = EventType.EVENT_TYPE_SESSION;
            } else {
                eventType = EventType.EVENT_TYPE_UNSPECIFIED;
            }
        }
        builderNewBuilder.setEventType(eventType);
        String strB4 = b(jsonObject, TrackingParamKeys.PAYLOAD);
        if (strB4 != null) {
            if (StringsKt.V(strB4)) {
                strB4 = null;
            }
            if (strB4 != null) {
                builderNewBuilder.setPayload(ByteString.copyFrom(Base64.decode(strB4, 0)));
            }
        }
        String strB5 = b(jsonObject, TrackingParamKeys.APP_INSTALL_ID);
        if (strB5 != null) {
            builderNewBuilder.setAppInstallId(strB5);
        }
        String strB6 = b(jsonObject, "_event_name");
        if (strB6 != null) {
            builderNewBuilder.setEventName(strB6);
        }
        String strB7 = b(jsonObject, TrackingParamKeys.SUB_EVENT_NAME);
        if (strB7 != null) {
            builderNewBuilder.setSubEventName(strB7);
        }
        String strB8 = b(jsonObject, TrackingParamKeys.AD_ID);
        if (strB8 != null) {
            builderNewBuilder.setAdId(strB8);
        }
        String strB9 = b(jsonObject, TrackingParamKeys.APP_ACTIVATE_ID);
        if (strB9 != null) {
            builderNewBuilder.setAppActivateId(strB9);
        }
        String strB10 = b(jsonObject, TrackingParamKeys.APP_CHANNEL_ID);
        if (strB10 != null) {
            builderNewBuilder.setAppChannelId(strB10);
        }
        String strB11 = b(jsonObject, TrackingParamKeys.APP_LANG);
        if (strB11 != null) {
            builderNewBuilder.setAppLang(strB11);
        }
        String strB12 = b(jsonObject, TrackingParamKeys.APP_USER_ID);
        if (strB12 != null) {
            builderNewBuilder.setAppUserId(strB12);
        }
        String strB13 = b(jsonObject, TrackingParamKeys.APP_VERSION);
        if (strB13 != null) {
            builderNewBuilder.setAppVersion(strB13);
        }
        String strB14 = b(jsonObject, TrackingParamKeys.DEVICE_BRAND);
        if (strB14 != null) {
            builderNewBuilder.setDeviceBrand(strB14);
        }
        String strB15 = b(jsonObject, TrackingParamKeys.DEVICE_ID);
        if (strB15 != null) {
            builderNewBuilder.setDeviceId(strB15);
        }
        String strB16 = b(jsonObject, TrackingParamKeys.DEVICE_MODEL);
        if (strB16 != null) {
            builderNewBuilder.setDeviceModel(strB16);
        }
        JsonElement jsonElement3 = jsonObject.get(TrackingParamKeys.DEVICE_NETWORK_TYPE);
        if (jsonElement3 == null) {
            numValueOf2 = null;
        } else {
            if (jsonElement3.isJsonNull()) {
                jsonElement3 = null;
            }
            if (jsonElement3 != null) {
                numValueOf2 = Integer.valueOf(jsonElement3.getAsInt());
            } else {
                numValueOf2 = null;
            }
        }
        if (numValueOf2 != null) {
            builderNewBuilder.setDeviceNetworkType(numValueOf2.intValue());
        }
        String strB17 = b(jsonObject, TrackingParamKeys.IDFV);
        if (strB17 != null) {
            builderNewBuilder.setIdfv(strB17);
        }
        JsonElement jsonElement4 = jsonObject.get(TrackingParamKeys.IDENTIFIER);
        if (jsonElement4 != null) {
            if (jsonElement4.isJsonNull()) {
                jsonElement4 = null;
            }
            if (jsonElement4 != null) {
                lValueOf2 = Long.valueOf(jsonElement4.getAsLong());
            }
        }
        if (lValueOf2 != null) {
            builderNewBuilder.setIdentifier(lValueOf2.longValue());
        }
        String strB18 = b(jsonObject, TrackingParamKeys.OS_TIMEZONE_OFFSET);
        if (strB18 != null) {
            builderNewBuilder.setOsTimezoneOffset(strB18);
        }
        String strB19 = b(jsonObject, TrackingParamKeys.OS_TYPE);
        if (strB19 != null) {
            builderNewBuilder.setOsType(strB19);
        }
        String strB20 = b(jsonObject, TrackingParamKeys.OS_VERSION);
        if (strB20 != null) {
            builderNewBuilder.setOsVersion(strB20);
        }
        String strB21 = b(jsonObject, TrackingParamKeys.PACKAGE_NAME);
        if (strB21 != null) {
            builderNewBuilder.setPackageName(strB21);
        }
        String strB22 = b(jsonObject, TrackingParamKeys.PROPERTIES_JSON);
        if (strB22 != null) {
            builderNewBuilder.setPropertiesJson(strB22);
        }
        EventEnvelope eventEnvelopeBuild = builderNewBuilder.build();
        eventEnvelopeBuild.getClass();
        return eventEnvelopeBuild;
    }

    public static String b(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                return jsonElement.getAsString();
            }
        }
        return null;
    }

    @Nullable
    public final String appIdOf(@NotNull JsonObject payload) {
        payload.getClass();
        JsonElement jsonElement = payload.get(TrackingParamKeys.APP_ID);
        if (jsonElement != null) {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                return jsonElement.getAsString();
            }
        }
        return null;
    }

    @NotNull
    public final byte[] buildProtoRequestBody(@NotNull List<JsonObject> payloads) {
        payloads.getClass();
        if (payloads.isEmpty()) {
            zg0.p("events must not be empty");
            return null;
        }
        if (payloads.size() == 1) {
            byte[] byteArray = a((JsonObject) CollectionsKt.e0(payloads)).toByteArray();
            byteArray.getClass();
            return byteArray;
        }
        BatchUploadRequest.Builder builderNewBuilder = BatchUploadRequest.newBuilder();
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addEvents(a((JsonObject) it.next()));
        }
        byte[] byteArray2 = builderNewBuilder.build().toByteArray();
        byteArray2.getClass();
        return byteArray2;
    }

    @NotNull
    public final byte[] buildRequestBody(@NotNull List<JsonObject> payloads) {
        String string;
        payloads.getClass();
        if (payloads.isEmpty()) {
            zg0.p("events must not be empty");
            return null;
        }
        if (payloads.size() == 1) {
            string = ((JsonObject) CollectionsKt.e0(payloads)).toString();
        } else {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            Iterator<T> it = payloads.iterator();
            while (it.hasNext()) {
                jsonArray.add((JsonElement) it.next());
            }
            Unit unit = Unit.a;
            jsonObject.add("events", jsonArray);
            string = jsonObject.toString();
        }
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    @Override // com.crazymaple.eventtracking.internal.StoredEventCodec
    @NotNull
    public String encode(@NotNull TrackingEvent event, @NotNull Map<String, ? extends Object> commonProperties) {
        Set set;
        event.getClass();
        commonProperties.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<Map.Entry<String, ? extends Object>> it = commonProperties.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            set = c;
            if (!zHasNext) {
                break;
            }
            Map.Entry<String, ? extends Object> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            if (set.contains(key)) {
                linkedHashMap.put(key, value);
            } else if (!Intrinsics.b(key, TrackingParamKeys.PROPERTIES) && value != null) {
                linkedHashMap2.put(key, value);
            }
        }
        for (Map.Entry<String, Object> entry : event.getProperties().entrySet()) {
            String key2 = entry.getKey();
            Object value2 = entry.getValue();
            if (set.contains(key2)) {
                linkedHashMap.put(key2, value2);
            } else if (!Intrinsics.b(key2, TrackingParamKeys.PROPERTIES) && value2 != null) {
                linkedHashMap2.put(key2, value2);
            }
        }
        linkedHashMap.putIfAbsent(TrackingParamKeys.UNIQUE_EVENT_ID, this.b.invoke());
        linkedHashMap.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(event.getEventTimeMillis()));
        linkedHashMap.put("_event_name", event.getName());
        String subEventName = event.getSubEventName();
        if (subEventName != null) {
            if (subEventName.length() <= 0) {
                subEventName = null;
            }
            if (subEventName != null) {
                linkedHashMap.put(TrackingParamKeys.SUB_EVENT_NAME, subEventName);
            }
        }
        boolean zContainsKey = linkedHashMap.containsKey(TrackingParamKeys.PROPERTIES_JSON);
        Gson gson = this.a;
        if (!zContainsKey && !linkedHashMap2.isEmpty()) {
            linkedHashMap.put(TrackingParamKeys.PROPERTIES_JSON, gson.toJson(linkedHashMap2));
        }
        String json = gson.toJson(linkedHashMap);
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

    @NotNull
    public final JsonObject parsePayload(@NotNull String payload) {
        payload.getClass();
        JsonElement string = JsonParser.parseString(payload);
        if (!string.isJsonObject()) {
            zg0.p("Stored event JSON must be an object");
            return null;
        }
        JsonObject asJsonObject = string.getAsJsonObject();
        asJsonObject.getClass();
        return asJsonObject;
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
                JsonObject payload2 = parsePayload(payload);
                JsonElement jsonElement = payload2.get(TrackingParamKeys.APP_USER_ID);
                if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString() && !Intrinsics.b(jsonElement.getAsString(), MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    return payload;
                }
                payload2.addProperty(TrackingParamKeys.APP_USER_ID, str);
                String string = payload2.toString();
                string.getClass();
                return string;
            }
        }
        return payload;
    }

    public ApmJsonCodec(@NotNull Gson gson, @NotNull Function0<String> function0) {
        gson.getClass();
        function0.getClass();
        this.a = gson;
        this.b = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApmJsonCodec() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
