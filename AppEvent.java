package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.t0;
import defpackage.bc3;
import defpackage.cc3;
import defpackage.fq8;
import defpackage.k05;
import defpackage.ox8;
import defpackage.st1;
import defpackage.t76;
import defpackage.xla;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 42\u00020\u0001:\u000256BS\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B)\b\u0012\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0016J=\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b%\u0010(J\u000f\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*R\u0017\u0010+\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010$R\u0017\u0010.\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010$R\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b\u0014\u0010\"R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0017\u00101\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010*¨\u00067"}, d2 = {"Lcom/facebook/appevents/AppEvent;", "Ljava/io/Serializable;", "", "contextName", "eventName", "", "valueToSum", "Landroid/os/Bundle;", "parameters", "", "isImplicitlyLogged", "isInBackground", "Ljava/util/UUID;", "currentSessionId", "Lcom/facebook/appevents/p;", "operationalParameters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;ZZLjava/util/UUID;Lcom/facebook/appevents/p;)V", "jsonString", "operationalJsonString", "isImplicit", "inBackground", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lorg/json/JSONObject;", "getJSONObjectForAppEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;Ljava/util/UUID;)Lorg/json/JSONObject;", "isOperational", "", "validateParameters", "(Landroid/os/Bundle;Z)Ljava/util/Map;", "", "writeReplace", "()Ljava/lang/Object;", "getIsImplicit", "()Z", "getJSONObject", "()Lorg/json/JSONObject;", "getOperationalJSONObject", "Lcom/facebook/appevents/OperationalDataEnum;", "type", "(Lcom/facebook/appevents/OperationalDataEnum;)Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "jsonObject", "Lorg/json/JSONObject;", "getJsonObject", "operationalJsonObject", "getOperationalJsonObject", "Z", "name", "Ljava/lang/String;", "getName", "Companion", "com/facebook/appevents/d", "SerializationProxyV2", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AppEvent implements Serializable {
    private static final int MAX_IDENTIFIER_LENGTH = 40;
    private static final long serialVersionUID = 1;
    private final boolean inBackground;
    private final boolean isImplicit;

    @NotNull
    private final JSONObject jsonObject;

    @NotNull
    private final String name;

    @NotNull
    private final JSONObject operationalJsonObject;

    @NotNull
    public static final d Companion = new d();

    @NotNull
    private static final HashSet<String> validatedIdentifiers = new HashSet<>();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/appevents/AppEvent$SerializationProxyV2;", "Ljava/io/Serializable;", "", "jsonString", "operationalJsonString", "", "isImplicit", "inBackground", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "readResolve", "()Ljava/lang/Object;", "Ljava/lang/String;", "Z", "Companion", "com/facebook/appevents/e", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SerializationProxyV2 implements Serializable {

        @NotNull
        public static final e Companion = new e();
        private static final long serialVersionUID = 20160803001L;
        private final boolean inBackground;
        private final boolean isImplicit;

        @NotNull
        private final String jsonString;

        @NotNull
        private final String operationalJsonString;

        public SerializationProxyV2(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
            str.getClass();
            str2.getClass();
            this.jsonString = str;
            this.operationalJsonString = str2;
            this.isImplicit = z;
            this.inBackground = z2;
        }

        private final Object readResolve() throws ObjectStreamException, JSONException {
            return new AppEvent(this.jsonString, this.operationalJsonString, this.isImplicit, this.inBackground, null);
        }
    }

    public AppEvent(@NotNull String str, @NotNull String str2, @Nullable Double d, @Nullable Bundle bundle, boolean z, boolean z2, @Nullable UUID uuid, @Nullable p pVar) throws JSONException, FacebookException {
        JSONObject jSONObject;
        str.getClass();
        str2.getClass();
        this.isImplicit = z;
        this.inBackground = z2;
        this.name = str2;
        if (pVar != null) {
            try {
                LinkedHashMap linkedHashMap = pVar.a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((OperationalDataEnum) ((Map.Entry) obj).getKey()).getValue(), ((Map.Entry) obj).getValue());
                }
                jSONObject = new JSONObject(kotlin.collections.b.p(linkedHashMap2));
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.operationalJsonObject = jSONObject;
        this.jsonObject = getJSONObjectForAppEvent(str, str2, d, bundle, uuid);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:26:0x0058, B:28:0x005c, B:40:0x0090, B:31:0x0066, B:32:0x0072, B:34:0x0078, B:36:0x0088), top: B:67:0x0058, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[EDGE_INSN: B:30:0x0064->B:42:0x0094 BREAK  A[LOOP:0: B:32:0x0072->B:75:0x0072]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0078 A[Catch: all -> 0x008f, TryCatch #3 {all -> 0x008f, blocks: (B:31:0x0066, B:32:0x0072, B:34:0x0078, B:36:0x0088), top: B:70:0x0066, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0 A[LOOP:1: B:52:0x00ca->B:54:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0064 A[SYNTHETIC] */
    private final JSONObject getJSONObjectForAppEvent(String contextName, String eventName, Double valueToSum, Bundle parameters, UUID currentSessionId) throws JSONException {
        String str;
        boolean zContains;
        Map mapValidateParameters$default;
        Set set;
        fq8 fq8Var;
        Iterator it;
        String str2;
        HashSet hashSet;
        Companion.getClass();
        d.a(eventName);
        JSONObject jSONObject = new JSONObject();
        ox8 ox8Var = ox8.a;
        Set set2 = st1.a;
        if (set2.contains(ox8.class)) {
            str = null;
        } else {
            try {
                if (ox8.b) {
                    ox8 ox8Var2 = ox8.a;
                    if (set2.contains(ox8Var2)) {
                        zContains = false;
                    } else {
                        try {
                            zContains = ox8.d.contains(eventName);
                        } catch (Throwable th) {
                            st1.a(ox8Var2, th);
                            zContains = false;
                            if (zContains) {
                                str = "_removed_";
                            } else {
                                str = eventName;
                            }
                            if (Intrinsics.b(str, eventName)) {
                                fq8 fq8Var2 = fq8.a;
                                set = st1.a;
                                if (set.contains(fq8.class)) {
                                    eventName = null;
                                } else {
                                    try {
                                        if (fq8.b) {
                                            fq8Var = fq8.a;
                                            if (set.contains(fq8Var)) {
                                                str2 = null;
                                                break;
                                            }
                                            try {
                                                it = fq8.c.keySet().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = (String) it.next();
                                                    hashSet = (HashSet) fq8.c.get(str2);
                                                    if (hashSet == null) {
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                st1.a(fq8Var, th2);
                                            }
                                            if (str2 != null) {
                                                eventName = str2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        st1.a(fq8.class, th3);
                                        eventName = null;
                                    }
                                }
                                str = eventName;
                            }
                            jSONObject.put("_eventName", str);
                            jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
                            jSONObject.put("_ui", contextName);
                            if (currentSessionId != null) {
                                jSONObject.put("_session_id", currentSessionId);
                            }
                            if (parameters != null) {
                                mapValidateParameters$default = validateParameters$default(this, parameters, false, 2, null);
                                for (String str3 : mapValidateParameters$default.keySet()) {
                                    jSONObject.put(str3, mapValidateParameters$default.get(str3));
                                }
                            }
                            if (valueToSum != null) {
                                jSONObject.put("_valueToSum", valueToSum.doubleValue());
                            }
                            if (this.inBackground) {
                                jSONObject.put("_inBackground", "1");
                            }
                            if (this.isImplicit) {
                                jSONObject.put("_implicitlyLogged", "1");
                            } else {
                                com.facebook.g gVar = t0.d;
                                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                                String string = jSONObject.toString();
                                string.getClass();
                                com.facebook.g.p(loggingBehavior, "AppEvents", "Created app event '%s'", string);
                            }
                            return jSONObject;
                        }
                    }
                    if (zContains) {
                        str = "_removed_";
                    } else {
                        str = eventName;
                    }
                } else {
                    str = eventName;
                }
            } catch (Throwable th4) {
                st1.a(ox8.class, th4);
                str = null;
            }
        }
        if (Intrinsics.b(str, eventName)) {
            fq8 fq8Var3 = fq8.a;
            set = st1.a;
            if (set.contains(fq8.class)) {
                eventName = null;
            } else if (fq8.b) {
                fq8Var = fq8.a;
                if (set.contains(fq8Var)) {
                    str2 = null;
                    break;
                }
                it = fq8.c.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        str2 = null;
                        break;
                    }
                    str2 = (String) it.next();
                    hashSet = (HashSet) fq8.c.get(str2);
                    if (hashSet == null && hashSet.contains(eventName)) {
                        break;
                    }
                }
                if (str2 != null) {
                    eventName = str2;
                }
            }
            str = eventName;
        }
        jSONObject.put("_eventName", str);
        jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject.put("_ui", contextName);
        if (currentSessionId != null) {
            jSONObject.put("_session_id", currentSessionId);
        }
        if (parameters != null) {
            mapValidateParameters$default = validateParameters$default(this, parameters, false, 2, null);
            while (r10.hasNext()) {
                jSONObject.put(str3, mapValidateParameters$default.get(str3));
            }
        }
        if (valueToSum != null) {
            jSONObject.put("_valueToSum", valueToSum.doubleValue());
        }
        if (this.inBackground) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.isImplicit) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            com.facebook.g gVar2 = t0.d;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
            String string2 = jSONObject.toString();
            string2.getClass();
            com.facebook.g.p(loggingBehavior2, "AppEvents", "Created app event '%s'", string2);
        }
        return jSONObject;
    }

    private final Map<String, String> validateParameters(Bundle parameters, boolean isOperational) {
        HashMap map = new HashMap();
        for (String str : parameters.keySet()) {
            d dVar = Companion;
            str.getClass();
            dVar.getClass();
            d.a(str);
            Object obj = parameters.get(str);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str}, 2)));
            }
            map.put(str, obj.toString());
        }
        if (!isOperational) {
            if (!st1.a.contains(k05.class)) {
                try {
                    if (k05.c && !map.isEmpty()) {
                        try {
                            List<String> listQ0 = CollectionsKt.q0(map.keySet());
                            JSONObject jSONObject = new JSONObject();
                            for (String str2 : listQ0) {
                                Object obj2 = map.get(str2);
                                if (obj2 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                String str3 = (String) obj2;
                                k05 k05Var = k05.b;
                                if (k05Var.h(str2) || k05Var.h(str3)) {
                                    map.remove(str2);
                                    if (!k05.d) {
                                        str3 = "";
                                    }
                                    jSONObject.put(str2, str3);
                                }
                            }
                            if (jSONObject.length() != 0) {
                                String string = jSONObject.toString();
                                string.getClass();
                                map.put("_onDeviceParams", string);
                            }
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    st1.a(k05.class, th);
                }
            }
            Map mapC = xla.c(map);
            String str4 = this.name;
            ox8 ox8Var = ox8.a;
            if (!st1.a.contains(ox8.class)) {
                try {
                    mapC.getClass();
                    str4.getClass();
                    if (ox8.b) {
                        HashMap map2 = new HashMap();
                        ArrayList arrayList = new ArrayList(mapC.keySet());
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            i2++;
                            String str5 = (String) obj3;
                            String strA = ox8.a.a(str4, str5);
                            if (strA != null) {
                                map2.put(str5, strA);
                                mapC.remove(str5);
                            }
                        }
                        if (!map2.isEmpty()) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                for (Map.Entry entry : map2.entrySet()) {
                                    jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                                }
                                mapC.put("_restrictedParams", jSONObject2.toString());
                            } catch (JSONException unused2) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    st1.a(ox8.class, th2);
                }
            }
            Map mapC2 = xla.c(map);
            String str6 = this.name;
            cc3 cc3Var = cc3.a;
            if (!st1.a.contains(cc3.class)) {
                try {
                    mapC2.getClass();
                    str6.getClass();
                    if (cc3.b) {
                        ArrayList arrayList2 = new ArrayList(mapC2.keySet());
                        ArrayList arrayList3 = new ArrayList(cc3.c);
                        int size2 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj4 = arrayList3.get(i3);
                            i3++;
                            bc3 bc3Var = (bc3) obj4;
                            if (Intrinsics.b(bc3Var.a, str6)) {
                                int size3 = arrayList2.size();
                                int i4 = 0;
                                while (i4 < size3) {
                                    Object obj5 = arrayList2.get(i4);
                                    i4++;
                                    String str7 = (String) obj5;
                                    if (bc3Var.b.contains(str7)) {
                                        mapC2.remove(str7);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    st1.a(cc3.class, th3);
                }
            }
        }
        return map;
    }

    public static /* synthetic */ Map validateParameters$default(AppEvent appEvent, Bundle bundle, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return appEvent.validateParameters(bundle, z);
    }

    private final Object writeReplace() throws ObjectStreamException {
        String string = this.jsonObject.toString();
        string.getClass();
        String string2 = this.operationalJsonObject.toString();
        string2.getClass();
        return new SerializationProxyV2(string, string2, this.isImplicit, this.inBackground);
    }

    public final boolean getIsImplicit() {
        return this.isImplicit;
    }

    @NotNull
    /* JADX INFO: renamed from: getJSONObject, reason: from getter */
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final JSONObject getOperationalJSONObject(@NotNull OperationalDataEnum type) {
        type.getClass();
        return this.operationalJsonObject.optJSONObject(type.getValue());
    }

    @NotNull
    public final JSONObject getOperationalJsonObject() {
        return this.operationalJsonObject;
    }

    public final boolean isImplicit() {
        return this.isImplicit;
    }

    @NotNull
    public String toString() {
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
    }

    @NotNull
    /* JADX INFO: renamed from: getOperationalJSONObject, reason: from getter */
    public final JSONObject getOperationalJsonObject() {
        return this.operationalJsonObject;
    }

    public /* synthetic */ AppEvent(String str, String str2, Double d, Bundle bundle, boolean z, boolean z2, UUID uuid, p pVar, int i2, DefaultConstructorMarker defaultConstructorMarker) throws JSONException, FacebookException {
        this(str, str2, d, bundle, z, z2, uuid, (i2 & 128) != 0 ? null : pVar);
    }

    public /* synthetic */ AppEvent(String str, String str2, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2);
    }

    private AppEvent(String str, String str2, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject(str);
        this.jsonObject = jSONObject;
        this.operationalJsonObject = new JSONObject(str2);
        this.isImplicit = z;
        String strOptString = jSONObject.optString("_eventName");
        strOptString.getClass();
        this.name = strOptString;
        this.inBackground = z2;
    }
}
