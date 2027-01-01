package defpackage;

import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.facebook.LoggingBehavior;
import com.facebook.g;
import com.facebook.internal.g1;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.facebook.q0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.ae;
import defpackage.aw;
import defpackage.bw;
import defpackage.l8c;
import defpackage.nd3;
import defpackage.pv;
import defpackage.qub;
import defpackage.vv;
import defpackage.wv;
import defpackage.xla;
import defpackage.yv;
import defpackage.zv;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bw {
    public static final HashSet a = cg9.b(200, 202);
    public static final HashSet b = cg9.b(503, 504, Integer.valueOf(CommonGatewayClient.CODE_TOO_MANY_REQUESTS));
    public static aw c;
    public static List d;
    public static int e;

    public static final void a(String str, String str2, String str3) {
        g gVar = t0.d;
        g.p(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        c = new aw(str, str2, str3);
        d = new ArrayList();
    }

    public static List b() {
        List list = d;
        if (list != null) {
            return list;
        }
        Intrinsics.h("transformedEvents");
        throw null;
    }

    public static final void c(final q0 q0Var) {
        try {
            j0.d().execute(new Runnable() { // from class: com.facebook.appevents.cloudbridge.a
                /* JADX WARN: Code duplicated, block: B:176:0x043f  */
                /* JADX WARN: Code duplicated, block: B:178:0x045b  */
                /* JADX WARN: Code duplicated, block: B:181:0x04b3  */
                /* JADX WARN: Code duplicated, block: B:189:0x0512 A[Catch: IOException -> 0x0522, UnknownHostException -> 0x0525, LOOP:2: B:187:0x050c->B:189:0x0512, LOOP_END, TryCatch #9 {UnknownHostException -> 0x0525, IOException -> 0x0522, blocks: (B:182:0x04eb, B:184:0x0500, B:186:0x0506, B:187:0x050c, B:189:0x0512, B:194:0x0528, B:196:0x0532, B:200:0x0540, B:202:0x057d, B:209:0x059a, B:213:0x05a0, B:214:0x05a3, B:215:0x05a4, B:203:0x058b, B:205:0x0591, B:208:0x0598, B:211:0x059e), top: B:247:0x04eb, inners: #0, #8 }] */
                /* JADX WARN: Code duplicated, block: B:202:0x057d A[Catch: IOException -> 0x0522, UnknownHostException -> 0x0525, TRY_LEAVE, TryCatch #9 {UnknownHostException -> 0x0525, IOException -> 0x0522, blocks: (B:182:0x04eb, B:184:0x0500, B:186:0x0506, B:187:0x050c, B:189:0x0512, B:194:0x0528, B:196:0x0532, B:200:0x0540, B:202:0x057d, B:209:0x059a, B:213:0x05a0, B:214:0x05a3, B:215:0x05a4, B:203:0x058b, B:205:0x0591, B:208:0x0598, B:211:0x059e), top: B:247:0x04eb, inners: #0, #8 }] */
                /* JADX WARN: Code duplicated, block: B:205:0x0591 A[Catch: all -> 0x0595, LOOP:3: B:234:0x058b->B:205:0x0591, LOOP_END, TryCatch #0 {all -> 0x0595, blocks: (B:203:0x058b, B:205:0x0591, B:208:0x0598), top: B:234:0x058b, outer: #9 }] */
                /* JADX WARN: Code duplicated, block: B:219:0x05f7  */
                /* JADX WARN: Code duplicated, block: B:251:0x0598 A[EDGE_INSN: B:251:0x0598->B:208:0x0598 BREAK  A[LOOP:3: B:234:0x058b->B:205:0x0591], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:279:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v129, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r0v131, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v16 */
                /* JADX WARN: Type inference failed for: r0v17 */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    String str2;
                    q0 q0Var2;
                    String str3;
                    String str4;
                    ?? B;
                    int iMax;
                    boolean z;
                    final List listG0;
                    LinkedHashMap linkedHashMap;
                    aw awVar;
                    String str5;
                    Map mapN;
                    Function2<String, Integer, Unit> function2;
                    HttpURLConnection httpURLConnection;
                    String str6;
                    StringBuilder sb;
                    BufferedReader bufferedReader;
                    String line;
                    Set<String> setKeySet;
                    AppEventUserAndAppDataField appEventUserAndAppDataField;
                    String str7;
                    String str8;
                    AppEventsConversionsAPITransformer$DataProcessingParameterName appEventsConversionsAPITransformer$DataProcessingParameterName;
                    ArrayList arrayList;
                    CustomEventField customEventField;
                    q0 q0Var3;
                    ConversionsAPIEventName conversionsAPIEventName;
                    ConversionsAPISection conversionsAPISection;
                    ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField;
                    String rawValue;
                    ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField2;
                    String rawValue2;
                    String str9 = "POST";
                    HashSet hashSet = bw.a;
                    q0 q0Var4 = q0Var;
                    String str10 = q0Var4.b;
                    List listSplit$default = str10 != null ? StringsKt__StringsKt.split$default(str10, new String[]{"/"}, false, 0, 6, null) : null;
                    String str11 = "CAPITransformerWebRequests";
                    if (listSplit$default == null || listSplit$default.size() != 2) {
                        g gVar = t0.d;
                        g.p(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", q0Var4);
                        return;
                    }
                    try {
                        aw awVar2 = bw.c;
                        str = "credentials";
                        try {
                            if (awVar2 == null) {
                                Intrinsics.h("credentials");
                                throw null;
                            }
                            String str12 = awVar2.b;
                            if (awVar2 == null) {
                                Intrinsics.h("credentials");
                                throw null;
                            }
                            String str13 = str12 + "/capi/" + awVar2.a + "/events";
                            JSONObject jSONObject = q0Var4.c;
                            if (jSONObject != null) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(g1.h(jSONObject));
                                String str14 = q0Var4.e;
                                str14.getClass();
                                linkedHashMap2.put("custom_events", str14);
                                StringBuilder sb2 = new StringBuilder();
                                for (String str15 : linkedHashMap2.keySet()) {
                                    sb2.append(str15);
                                    sb2.append(" : ");
                                    sb2.append(linkedHashMap2.get(str15));
                                    sb2.append(System.getProperty("line.separator"));
                                }
                                g gVar2 = t0.d;
                                g.p(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
                                Map map = zv.a;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                ArrayList arrayList2 = new ArrayList();
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                Object obj = linkedHashMap2.get(OtherEventConstants.EVENT.getRawValue());
                                pv pvVar = AppEventType.Companion;
                                obj.getClass();
                                String str16 = (String) obj;
                                pvVar.getClass();
                                AppEventType appEventType = str16.equals("MOBILE_APP_INSTALL") ? AppEventType.MOBILE_APP_INSTALL : str16.equals("CUSTOM_APP_EVENTS") ? AppEventType.CUSTOM : AppEventType.OTHER;
                                if (appEventType != AppEventType.OTHER) {
                                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                        String str17 = (String) entry.getKey();
                                        Object value = entry.getValue();
                                        AppEventUserAndAppDataField.Companion.getClass();
                                        str17.getClass();
                                        AppEventUserAndAppDataField[] appEventUserAndAppDataFieldArrValues = AppEventUserAndAppDataField.values();
                                        int length = appEventUserAndAppDataFieldArrValues.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= length) {
                                                appEventUserAndAppDataField = null;
                                                break;
                                            }
                                            AppEventUserAndAppDataField appEventUserAndAppDataField2 = appEventUserAndAppDataFieldArrValues[i2];
                                            AppEventUserAndAppDataField[] appEventUserAndAppDataFieldArr = appEventUserAndAppDataFieldArrValues;
                                            if (Intrinsics.b(appEventUserAndAppDataField2.getRawValue(), str17)) {
                                                appEventUserAndAppDataField = appEventUserAndAppDataField2;
                                                break;
                                            } else {
                                                i2++;
                                                appEventUserAndAppDataFieldArrValues = appEventUserAndAppDataFieldArr;
                                            }
                                        }
                                        if (appEventUserAndAppDataField != null) {
                                            value.getClass();
                                            Map map2 = zv.a;
                                            str8 = str;
                                            wv wvVar = (wv) map2.get(appEventUserAndAppDataField);
                                            if (wvVar == null || (conversionsAPISection = wvVar.a) == null) {
                                                str7 = str9;
                                            } else {
                                                int i3 = yv.$EnumSwitchMapping$1[conversionsAPISection.ordinal()];
                                                str7 = str9;
                                                if (i3 == 1) {
                                                    wv wvVar2 = (wv) map2.get(appEventUserAndAppDataField);
                                                    if (wvVar2 != null && (conversionsAPIUserAndAppDataField = wvVar2.b) != null && (rawValue = conversionsAPIUserAndAppDataField.getRawValue()) != null) {
                                                        linkedHashMap4.put(rawValue, value);
                                                    }
                                                } else if (i3 == 2) {
                                                    if (appEventUserAndAppDataField == AppEventUserAndAppDataField.USER_DATA) {
                                                        try {
                                                            linkedHashMap3.putAll(g1.h(new JSONObject((String) value)));
                                                        } catch (JSONException e2) {
                                                            g gVar3 = t0.d;
                                                            g.p(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e2);
                                                        }
                                                    } else {
                                                        wv wvVar3 = (wv) map2.get(appEventUserAndAppDataField);
                                                        if (wvVar3 != null && (conversionsAPIUserAndAppDataField2 = wvVar3.b) != null && (rawValue2 = conversionsAPIUserAndAppDataField2.getRawValue()) != null) {
                                                            linkedHashMap3.put(rawValue2, value);
                                                        }
                                                    }
                                                }
                                            }
                                            q0Var4 = q0Var4;
                                            str11 = str11;
                                        } else {
                                            str7 = str9;
                                            str8 = str;
                                            boolean zEquals = str17.equals(ConversionsAPISection.CUSTOM_EVENTS.getRawValue());
                                            boolean z2 = value instanceof String;
                                            if (appEventType == AppEventType.CUSTOM && zEquals && z2) {
                                                String str18 = (String) value;
                                                ArrayList arrayList3 = new ArrayList();
                                                try {
                                                    ArrayList arrayListG = g1.g(new JSONArray(str18));
                                                    int size = arrayListG.size();
                                                    int i4 = 0;
                                                    while (i4 < size) {
                                                        Object obj2 = arrayListG.get(i4);
                                                        i4++;
                                                        ArrayList arrayList4 = arrayListG;
                                                        String str19 = (String) obj2;
                                                        int i5 = size;
                                                        arrayList3.add(g1.h(new JSONObject(str19)));
                                                        size = i5;
                                                        arrayListG = arrayList4;
                                                    }
                                                    if (arrayList3.isEmpty()) {
                                                        arrayList = null;
                                                    } else {
                                                        arrayList = new ArrayList();
                                                        int size2 = arrayList3.size();
                                                        int i6 = 0;
                                                        while (i6 < size2) {
                                                            int i7 = i6 + 1;
                                                            Map map3 = (Map) arrayList3.get(i6);
                                                            ArrayList arrayList5 = arrayList3;
                                                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                                            int i8 = size2;
                                                            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                                            for (String str20 : map3.keySet()) {
                                                                CustomEventField.Companion.getClass();
                                                                str20.getClass();
                                                                int i9 = i7;
                                                                CustomEventField[] customEventFieldArrValues = CustomEventField.values();
                                                                String str21 = str11;
                                                                int length2 = customEventFieldArrValues.length;
                                                                int i10 = 0;
                                                                while (true) {
                                                                    if (i10 >= length2) {
                                                                        customEventField = null;
                                                                        break;
                                                                    }
                                                                    CustomEventField customEventField2 = customEventFieldArrValues[i10];
                                                                    int i11 = length2;
                                                                    if (Intrinsics.b(customEventField2.getRawValue(), str20)) {
                                                                        customEventField = customEventField2;
                                                                        break;
                                                                    } else {
                                                                        i10++;
                                                                        length2 = i11;
                                                                    }
                                                                }
                                                                vv vvVar = (vv) zv.b.get(customEventField);
                                                                if (customEventField == null || vvVar == null) {
                                                                    q0Var3 = q0Var4;
                                                                } else {
                                                                    q0Var3 = q0Var4;
                                                                    ConversionsAPICustomEventField conversionsAPICustomEventField = vvVar.b;
                                                                    ConversionsAPISection conversionsAPISection2 = vvVar.a;
                                                                    if (conversionsAPISection2 == null) {
                                                                        try {
                                                                            String rawValue3 = conversionsAPICustomEventField.getRawValue();
                                                                            if (customEventField == CustomEventField.EVENT_NAME && ((String) map3.get(str20)) != null) {
                                                                                Object obj3 = map3.get(str20);
                                                                                obj3.getClass();
                                                                                String rawValue4 = (String) obj3;
                                                                                Map map4 = zv.c;
                                                                                if (map4.containsKey(rawValue4) && ((conversionsAPIEventName = (ConversionsAPIEventName) map4.get(rawValue4)) == null || (rawValue4 = conversionsAPIEventName.getRawValue()) == null)) {
                                                                                    rawValue4 = "";
                                                                                }
                                                                                linkedHashMap7.put(rawValue3, rawValue4);
                                                                            } else if (customEventField == CustomEventField.EVENT_TIME && ((Integer) map3.get(str20)) != null) {
                                                                                Object obj4 = map3.get(str20);
                                                                                obj4.getClass();
                                                                                Object objA = zv.a(obj4, str20);
                                                                                objA.getClass();
                                                                                linkedHashMap7.put(rawValue3, objA);
                                                                            }
                                                                        } catch (ClassCastException e3) {
                                                                            g gVar4 = t0.d;
                                                                            g.p(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", nd3.b(e3));
                                                                        }
                                                                    } else if (conversionsAPISection2 == ConversionsAPISection.CUSTOM_DATA) {
                                                                        String rawValue5 = conversionsAPICustomEventField.getRawValue();
                                                                        Object obj5 = map3.get(str20);
                                                                        obj5.getClass();
                                                                        Object objA2 = zv.a(obj5, str20);
                                                                        objA2.getClass();
                                                                        linkedHashMap6.put(rawValue5, objA2);
                                                                    }
                                                                }
                                                                i7 = i9;
                                                                str11 = str21;
                                                                q0Var4 = q0Var3;
                                                            }
                                                            q0 q0Var5 = q0Var4;
                                                            String str22 = str11;
                                                            int i12 = i7;
                                                            if (!linkedHashMap6.isEmpty()) {
                                                                linkedHashMap7.put(ConversionsAPISection.CUSTOM_DATA.getRawValue(), linkedHashMap6);
                                                            }
                                                            arrayList.add(linkedHashMap7);
                                                            arrayList3 = arrayList5;
                                                            size2 = i8;
                                                            i6 = i12;
                                                            str11 = str22;
                                                            q0Var4 = q0Var5;
                                                        }
                                                        q0Var4 = q0Var4;
                                                        str11 = str11;
                                                    }
                                                } catch (JSONException e4) {
                                                    g gVar5 = t0.d;
                                                    g.p(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str18, e4);
                                                }
                                                if (arrayList != null) {
                                                    arrayList2.addAll(arrayList);
                                                }
                                            } else {
                                                q0Var4 = q0Var4;
                                                str11 = str11;
                                                AppEventsConversionsAPITransformer$DataProcessingParameterName.Companion.getClass();
                                                AppEventsConversionsAPITransformer$DataProcessingParameterName[] appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues = AppEventsConversionsAPITransformer$DataProcessingParameterName.values();
                                                int length3 = appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues.length;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 >= length3) {
                                                        appEventsConversionsAPITransformer$DataProcessingParameterName = null;
                                                        break;
                                                    }
                                                    appEventsConversionsAPITransformer$DataProcessingParameterName = appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues[i13];
                                                    if (Intrinsics.b(appEventsConversionsAPITransformer$DataProcessingParameterName.getRawValue(), str17)) {
                                                        break;
                                                    } else {
                                                        i13++;
                                                    }
                                                }
                                                if (appEventsConversionsAPITransformer$DataProcessingParameterName != null) {
                                                    linkedHashMap5.put(str17, value);
                                                }
                                            }
                                        }
                                        str9 = str7;
                                        str = str8;
                                        str11 = str11;
                                        q0Var4 = q0Var4;
                                    }
                                }
                                str2 = str9;
                                q0Var2 = q0Var4;
                                str3 = str11;
                                str4 = str;
                                if (appEventType != AppEventType.OTHER) {
                                    Object obj6 = linkedHashMap2.get(OtherEventConstants.INSTALL_EVENT_TIME.getRawValue());
                                    appEventType.getClass();
                                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                    linkedHashMap8.put(OtherEventConstants.ACTION_SOURCE.getRawValue(), OtherEventConstants.APP.getRawValue());
                                    linkedHashMap8.put(ConversionsAPISection.USER_DATA.getRawValue(), linkedHashMap3);
                                    linkedHashMap8.put(ConversionsAPISection.APP_DATA.getRawValue(), linkedHashMap4);
                                    linkedHashMap8.putAll(linkedHashMap5);
                                    int i14 = yv.$EnumSwitchMapping$2[appEventType.ordinal()];
                                    if (i14 != 1) {
                                        if (i14 == 2 && !arrayList2.isEmpty()) {
                                            B = new ArrayList();
                                            int size3 = arrayList2.size();
                                            int i15 = 0;
                                            while (i15 < size3) {
                                                Object obj7 = arrayList2.get(i15);
                                                i15++;
                                                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                                linkedHashMap9.putAll(linkedHashMap8);
                                                linkedHashMap9.putAll((Map) obj7);
                                                B.add(linkedHashMap9);
                                            }
                                        }
                                    } else if (obj6 != null) {
                                        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                                        linkedHashMap10.putAll(linkedHashMap8);
                                        linkedHashMap10.put(ConversionsAPICustomEventField.EVENT_NAME.getRawValue(), OtherEventConstants.MOBILE_APP_INSTALL.getRawValue());
                                        linkedHashMap10.put(ConversionsAPICustomEventField.EVENT_TIME.getRawValue(), obj6);
                                        B = kotlin.collections.a.b(linkedHashMap10);
                                    }
                                }
                                if (B == 0) {
                                    return;
                                }
                                bw.b().addAll((Collection) B);
                                iMax = Math.max(0, bw.b().size() - 1000);
                                if (iMax > 0) {
                                    List listJ = CollectionsKt.J(bw.b(), iMax);
                                    listJ.getClass();
                                    List listB = xla.b(listJ);
                                    listB.getClass();
                                    bw.d = listB;
                                }
                                int iMin = Math.min(bw.b().size(), 10);
                                z = true;
                                listG0 = CollectionsKt.g0(bw.b(), new IntRange(0, iMin - 1, 1));
                                bw.b().subList(0, iMin).clear();
                                JSONArray jSONArray = new JSONArray((Collection) listG0);
                                linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("data", jSONArray);
                                awVar = bw.c;
                                if (awVar != null) {
                                    Intrinsics.h(str4);
                                    throw null;
                                }
                                linkedHashMap.put("accessKey", awVar.c);
                                JSONObject jSONObject2 = new JSONObject(linkedHashMap);
                                g gVar6 = t0.d;
                                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                                String string = jSONObject2.toString(2);
                                string.getClass();
                                str5 = str3;
                                g.p(loggingBehavior, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str13, q0Var2, string);
                                String string2 = jSONObject2.toString();
                                mapN = qub.n("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                                function2 = new Function2<String, Integer, Unit>() { // from class: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public final void invoke(@Nullable String str23, @Nullable Integer num) {
                                        try {
                                            j0.d().execute(new ae(13, num, listG0));
                                        } catch (Exception unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                                        invoke((String) obj8, (Integer) obj9);
                                        return Unit.a;
                                    }
                                };
                                try {
                                    URLConnection uRLConnectionOpenConnection = new URL(str13).openConnection();
                                    uRLConnectionOpenConnection.getClass();
                                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    str6 = str2;
                                    httpURLConnection.setRequestMethod(str6);
                                    if (mapN != null && (setKeySet = mapN.keySet()) != null) {
                                        for (String str23 : setKeySet) {
                                            httpURLConnection.setRequestProperty(str23, (String) mapN.get(str23));
                                        }
                                    }
                                    if (!httpURLConnection.getRequestMethod().equals(str6) && !httpURLConnection.getRequestMethod().equals("PUT")) {
                                        z = false;
                                    }
                                    httpURLConnection.setDoOutput(z);
                                    httpURLConnection.setConnectTimeout(60000);
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, C.UTF8_NAME));
                                    bufferedWriter.write(string2);
                                    bufferedWriter.flush();
                                    bufferedWriter.close();
                                    bufferedOutputStream.close();
                                    sb = new StringBuilder();
                                    if (bw.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                        bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), C.UTF8_NAME));
                                        while (true) {
                                            try {
                                                line = bufferedReader.readLine();
                                                if (line != null) {
                                                    break;
                                                } else {
                                                    sb.append(line);
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    l8c.b(bufferedReader, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        Unit unit = Unit.a;
                                        bufferedReader.close();
                                    }
                                    String string3 = sb.toString();
                                    g gVar7 = t0.d;
                                    g.p(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    function2.invoke(string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    return;
                                } catch (UnknownHostException e5) {
                                    g gVar8 = t0.d;
                                    g.p(LoggingBehavior.APP_EVENTS, str5, "Connection failed, retrying: \n%s", e5.toString());
                                    function2.invoke(null, 503);
                                    return;
                                } catch (IOException e6) {
                                    g gVar9 = t0.d;
                                    g.p(LoggingBehavior.DEVELOPER_ERRORS, str5, "Send to server failed: \n%s", e6.toString());
                                    return;
                                }
                            }
                            str2 = "POST";
                            q0Var2 = q0Var4;
                            str3 = "CAPITransformerWebRequests";
                            str4 = "credentials";
                            B = 0;
                            if (B == 0) {
                                return;
                            }
                            bw.b().addAll((Collection) B);
                            iMax = Math.max(0, bw.b().size() - 1000);
                            if (iMax > 0) {
                                List listJ2 = CollectionsKt.J(bw.b(), iMax);
                                listJ2.getClass();
                                List listB2 = xla.b(listJ2);
                                listB2.getClass();
                                bw.d = listB2;
                            }
                            int iMin2 = Math.min(bw.b().size(), 10);
                            z = true;
                            listG0 = CollectionsKt.g0(bw.b(), new IntRange(0, iMin2 - 1, 1));
                            bw.b().subList(0, iMin2).clear();
                            JSONArray jSONArray2 = new JSONArray((Collection) listG0);
                            linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("data", jSONArray2);
                            awVar = bw.c;
                            if (awVar != null) {
                                Intrinsics.h(str4);
                                throw null;
                            }
                            linkedHashMap.put("accessKey", awVar.c);
                            JSONObject jSONObject3 = new JSONObject(linkedHashMap);
                            g gVar10 = t0.d;
                            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                            String string4 = jSONObject3.toString(2);
                            string4.getClass();
                            str5 = str3;
                            g.p(loggingBehavior2, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str13, q0Var2, string4);
                            String string5 = jSONObject3.toString();
                            mapN = qub.n("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                            function2 = new Function2<String, Integer, Unit>() { // from class: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public final void invoke(@Nullable String str24, @Nullable Integer num) {
                                    try {
                                        j0.d().execute(new ae(13, num, listG0));
                                    } catch (Exception unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                                    invoke((String) obj8, (Integer) obj9);
                                    return Unit.a;
                                }
                            };
                            URLConnection uRLConnectionOpenConnection2 = new URL(str13).openConnection();
                            uRLConnectionOpenConnection2.getClass();
                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
                            str6 = str2;
                            httpURLConnection.setRequestMethod(str6);
                            if (mapN != null) {
                                while (r9.hasNext()) {
                                    httpURLConnection.setRequestProperty(str23, (String) mapN.get(str23));
                                }
                            }
                            if (!httpURLConnection.getRequestMethod().equals(str6)) {
                                z = false;
                            }
                            httpURLConnection.setDoOutput(z);
                            httpURLConnection.setConnectTimeout(60000);
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, C.UTF8_NAME));
                            bufferedWriter2.write(string5);
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                            bufferedOutputStream2.close();
                            sb = new StringBuilder();
                            if (bw.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), C.UTF8_NAME));
                                while (true) {
                                    line = bufferedReader.readLine();
                                    if (line != null) {
                                        break;
                                        break;
                                    }
                                    sb.append(line);
                                    g gVar11 = t0.d;
                                    g.p(LoggingBehavior.APP_EVENTS, str5, "Connection failed, retrying: \n%s", e5.toString());
                                    function2.invoke(null, 503);
                                    return;
                                }
                                Unit unit2 = Unit.a;
                                bufferedReader.close();
                            }
                            String string6 = sb.toString();
                            g gVar12 = t0.d;
                            g.p(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string6, Integer.valueOf(httpURLConnection.getResponseCode()));
                            function2.invoke(string6, Integer.valueOf(httpURLConnection.getResponseCode()));
                            return;
                        } catch (UninitializedPropertyAccessException e7) {
                            e = e7;
                        }
                    } catch (UninitializedPropertyAccessException e8) {
                        e = e8;
                        str = "CAPITransformerWebRequests";
                    }
                    g gVar13 = t0.d;
                    g.p(LoggingBehavior.DEVELOPER_ERRORS, str, "\n Credentials not initialized Error when logging: \n%s", e);
                }
            });
        } catch (Exception unused) {
        }
    }
}
