package defpackage;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.util.g;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ax0 implements r35 {
    public final /* synthetic */ int a;

    public /* synthetic */ ax0(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(Exception exc, String str, String str2) {
        String message = exc.getMessage();
        if (message != null) {
            switch (message.hashCode()) {
                case -235795243:
                    if (message.equals("Socket is closed")) {
                        return;
                    }
                    break;
                case -58529607:
                    if (message.equals("Canceled")) {
                        return;
                    }
                    break;
                case 915055257:
                    if (message.equals("Socket closed")) {
                        return;
                    }
                    break;
                case 2041706968:
                    if (message.equals("stream was reset: CANCEL")) {
                        return;
                    }
                    break;
            }
        }
        b(str, str2, exc.toString());
    }

    public static void b(String str, String str2, String str3) {
        c.s(lt8.a, str, str3, "image_loading", null, null, 0, 0, null, null, cd1.k(str2), 504);
    }

    /* JADX WARN: Code duplicated, block: B:168:0x044d  */
    /* JADX WARN: Code duplicated, block: B:171:0x045a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0467  */
    /* JADX WARN: Code duplicated, block: B:177:0x0474  */
    /* JADX WARN: Code duplicated, block: B:180:0x0481  */
    /* JADX WARN: Code duplicated, block: B:183:0x048e  */
    /* JADX WARN: Code duplicated, block: B:186:0x049b  */
    /* JADX WARN: Code duplicated, block: B:189:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:192:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:204:0x0500  */
    /* JADX WARN: Code duplicated, block: B:205:0x0502  */
    /* JADX WARN: Code duplicated, block: B:213:0x0546  */
    /* JADX WARN: Code duplicated, block: B:215:0x054e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0558  */
    /* JADX WARN: Code duplicated, block: B:223:0x056a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0572  */
    /* JADX WARN: Code duplicated, block: B:230:0x05be  */
    /* JADX WARN: Code duplicated, block: B:232:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:235:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:236:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:265:0x017f A[EDGE_INSN: B:265:0x017f->B:67:0x017f BREAK  A[LOOP:0: B:60:0x014b->B:66:0x017c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0508 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x05b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8 A[Catch: Exception -> 0x00d8, TRY_LEAVE, TryCatch #7 {Exception -> 0x00d8, blocks: (B:29:0x00be, B:31:0x00c8), top: B:261:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x017c A[LOOP:0: B:60:0x014b->B:66:0x017c, LOOP_END] */
    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) throws Exception {
        Object objH;
        JsonObject jsonObject;
        cg6 cg6VarContentType;
        mu8 mu8VarB;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        ArrayList arrayList;
        String upperCase;
        String str11;
        String strValueOf;
        LinkedHashMap linkedHashMapK;
        ArrayList arrayList2;
        String str12;
        String strI;
        String str13;
        String strI2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue;
        ou8 ou8VarRequest;
        fx8 fx8VarProceed;
        int i2 = this.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        n35Var.getClass();
        switch (i2) {
            case 0:
                Gson gson = bx0.a;
                ou8 ou8VarRequest2 = n35Var.request();
                long jCurrentTimeMillis = System.currentTimeMillis();
                l lVar = xxa.a;
                Pair pair = new Pair("uid", String.valueOf(lVar.z()));
                Pair pair2 = new Pair("channelId", AppConstants.CHANNEL_ID);
                Pair pair3 = new Pair(CampaignEx.JSON_KEY_ST_TS, String.valueOf(jCurrentTimeMillis / 1000));
                Pair pair4 = new Pair("apiVersion", AppConstants.API_VERSION);
                Pair pair5 = new Pair("session", lVar.v());
                Pair pair6 = new Pair(Keys.WebAuth.QUERY_LANGUAGE, r32.s());
                Pair pair7 = new Pair("devId", gx.g());
                Pair pair8 = new Pair("clientVer", gx.f());
                IntRange intRange = new IntRange(DefaultOggSeeker.MATCH_BYTE_RANGE, 999999, 1);
                Random.Default r9 = Random.Default;
                r9.getClass();
                try {
                    LinkedHashMap linkedHashMapG = b.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("clientTraceId", jCurrentTimeMillis + "_" + c94.t(r9, intRange)), new Pair("requestTime", SBUtil.getSystemLaunchTime(gx.b())));
                    String str14 = ou8VarRequest2.b;
                    tu8 tu8Var = ou8VarRequest2.d;
                    vm4 vm4Var = ou8VarRequest2.a;
                    String str15 = "";
                    try {
                        if (!d.q(str14, "GET", true)) {
                            if (d.q(ou8VarRequest2.b, "POST", true)) {
                                if ((tu8Var == null || (cg6VarContentType = tu8Var.contentType()) == null) ? false : d.q(cg6VarContentType.c, "json", true)) {
                                    try {
                                        px8 px8Var = Result.Companion;
                                        bt0 bt0Var = new bt0();
                                        if (tu8Var != null) {
                                            tu8Var.writeTo(bt0Var);
                                        }
                                        String utf8 = bt0Var.readUtf8();
                                        if (!StringsKt.V(utf8) && (jsonObject = (JsonObject) bx0.a.fromJson(utf8, JsonObject.class)) != null) {
                                            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
                                            setEntrySet.getClass();
                                            Iterator<T> it = setEntrySet.iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                entry.getClass();
                                                String str16 = (String) entry.getKey();
                                                JsonElement jsonElement = (JsonElement) entry.getValue();
                                                if (jsonElement != null && !jsonElement.isJsonNull()) {
                                                    linkedHashMapG.put(str16, jsonElement.isJsonPrimitive() ? jsonElement.getAsString() : bx0.a(jsonElement).toString());
                                                }
                                            }
                                            objH = Result.m806constructorimpl(Unit.a);
                                            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                                            if (thM809exceptionOrNullimpl != null) {
                                                jl5.t("appendJsonBodyParams error: ", thM809exceptionOrNullimpl.getMessage(), "CMSRN-ManifestHttp");
                                            }
                                        }
                                    } catch (Throwable th) {
                                        px8 px8Var2 = Result.Companion;
                                        objH = y02.h(th);
                                    }
                                }
                            }
                            mu8VarB = ou8VarRequest2.b();
                            str = (String) linkedHashMapG.get("requestTime");
                            if (str == null) {
                                str = str15;
                            }
                            mu8VarB.a("requestTime", str);
                            str2 = (String) linkedHashMapG.get("uid");
                            if (str2 == null) {
                                str2 = str15;
                            }
                            mu8VarB.a("uid", str2);
                            str3 = (String) linkedHashMapG.get("channelId");
                            if (str3 == null) {
                                str3 = str15;
                            }
                            mu8VarB.a("channelId", str3);
                            str4 = (String) linkedHashMapG.get(CampaignEx.JSON_KEY_ST_TS);
                            if (str4 == null) {
                                str4 = str15;
                            }
                            mu8VarB.a(CampaignEx.JSON_KEY_ST_TS, str4);
                            str5 = (String) linkedHashMapG.get("apiVersion");
                            if (str5 == null) {
                                str5 = str15;
                            }
                            mu8VarB.a("apiVersion", str5);
                            str6 = (String) linkedHashMapG.get("session");
                            if (str6 == null) {
                                str6 = str15;
                            }
                            mu8VarB.a("session", str6);
                            str7 = (String) linkedHashMapG.get(Keys.WebAuth.QUERY_LANGUAGE);
                            if (str7 == null) {
                                str7 = str15;
                            }
                            mu8VarB.a(Keys.WebAuth.QUERY_LANGUAGE, str7);
                            str8 = (String) linkedHashMapG.get("devId");
                            if (str8 == null) {
                                str8 = str15;
                            }
                            mu8VarB.a("devId", str8);
                            str9 = (String) linkedHashMapG.get("clientVer");
                            if (str9 == null) {
                                str9 = str15;
                            }
                            mu8VarB.a("clientVer", str9);
                            str10 = (String) linkedHashMapG.get("clientTraceId");
                            if (str10 == null) {
                                str10 = str15;
                            }
                            mu8VarB.a("clientTraceId", str10);
                            List<String> listH0 = CollectionsKt.h0(linkedHashMapG.keySet());
                            arrayList = new ArrayList();
                            for (String str17 : listH0) {
                                str13 = (String) linkedHashMapG.get(str17);
                                if (str13 == null) {
                                    str13 = str15;
                                }
                                if (str13.length() == 0) {
                                    strI2 = null;
                                } else {
                                    strI2 = js1.i(str17, "=", str13);
                                }
                                if (strI2 != null) {
                                    arrayList.add(strI2);
                                }
                            }
                            String strSha256Encrypt = SBUtil.sha256Encrypt(CollectionsKt.U(arrayList, "&", null, null, null, 62), SBUtil.normalSignKey);
                            strSha256Encrypt.getClass();
                            mu8VarB.a("sign", strSha256Encrypt);
                            String str18 = ou8VarRequest2.b;
                            Locale locale = Locale.ROOT;
                            locale.getClass();
                            upperCase = str18.toUpperCase(locale);
                            upperCase.getClass();
                            if (upperCase.equals("GET") || upperCase.equals("POST")) {
                                str11 = (String) linkedHashMapG.get("apiVersion");
                                if (str11 == null) {
                                    str11 = str15;
                                }
                                if (o1b.a.matches(str11) && o1b.a(str11, "1.4.26") >= 0) {
                                    strValueOf = (String) linkedHashMapG.get(CampaignEx.JSON_KEY_ST_TS);
                                    if (strValueOf == null) {
                                        strValueOf = str15;
                                    }
                                    if (strValueOf.length() == 0) {
                                        strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                                    }
                                    String strD = do3.d();
                                    linkedHashMapK = b.k(linkedHashMapG, b.h(new Pair("X-Request-Timestamp", strValueOf), new Pair("X-Request-Nonce", strD), new Pair("X-Request-Platform", "android")));
                                    List<String> listH1 = CollectionsKt.h0(linkedHashMapK.keySet());
                                    arrayList2 = new ArrayList();
                                    for (String str19 : listH1) {
                                        str12 = (String) linkedHashMapK.get(str19);
                                        if (str12 == null) {
                                            str12 = str15;
                                        }
                                        if (str12.length() == 0) {
                                            strI = null;
                                        } else {
                                            strI = js1.i(str19, "=", str12);
                                        }
                                        if (strI != null) {
                                            arrayList2.add(strI);
                                        }
                                    }
                                    String strU = CollectionsKt.U(arrayList2, "&", null, null, null, 62);
                                    StringBuilder sbO = dv9.o("Method=", upperCase, "&Path=", ou8VarRequest2.a.b(), "&");
                                    sbO.append(strU);
                                    String string = sbO.toString();
                                    mu8VarB.e("X-Request-Timestamp", strValueOf);
                                    mu8VarB.e("X-Request-Nonce", strD);
                                    mu8VarB.e("X-Request-Platform", "android");
                                    String strSha256Encrypt2 = SBUtil.sha256Encrypt(string, SBUtil.normalSignKey);
                                    strSha256Encrypt2.getClass();
                                    mu8VarB.e("sign-v2", strSha256Encrypt2);
                                }
                            }
                            return n35Var.proceed(mu8VarB.b());
                        }
                        Iterator it2 = vm4Var.h().iterator();
                        while (it2.hasNext()) {
                            String str20 = (String) it2.next();
                            String strG = vm4Var.g(str20);
                            Iterator it3 = it2;
                            linkedHashMapG.put(str20, strG == null ? "" : strG);
                            it2 = it3;
                        }
                        return n35Var.proceed(mu8VarB.b());
                    } catch (IOException e) {
                        throw e;
                    } catch (Exception e2) {
                        rv.C("CMSRN-ManifestHttp", "manifest request aborted by " + e2.getClass().getName() + ": " + e2.getMessage());
                        throw new IOException("manifest request aborted by ".concat(e2.getClass().getName()), e2);
                    }
                    str15 = "";
                    mu8VarB = ou8VarRequest2.b();
                    str = (String) linkedHashMapG.get("requestTime");
                    if (str == null) {
                        str = str15;
                    }
                    mu8VarB.a("requestTime", str);
                    str2 = (String) linkedHashMapG.get("uid");
                    if (str2 == null) {
                        str2 = str15;
                    }
                    mu8VarB.a("uid", str2);
                    str3 = (String) linkedHashMapG.get("channelId");
                    if (str3 == null) {
                        str3 = str15;
                    }
                    mu8VarB.a("channelId", str3);
                    str4 = (String) linkedHashMapG.get(CampaignEx.JSON_KEY_ST_TS);
                    if (str4 == null) {
                        str4 = str15;
                    }
                    mu8VarB.a(CampaignEx.JSON_KEY_ST_TS, str4);
                    str5 = (String) linkedHashMapG.get("apiVersion");
                    if (str5 == null) {
                        str5 = str15;
                    }
                    mu8VarB.a("apiVersion", str5);
                    str6 = (String) linkedHashMapG.get("session");
                    if (str6 == null) {
                        str6 = str15;
                    }
                    mu8VarB.a("session", str6);
                    str7 = (String) linkedHashMapG.get(Keys.WebAuth.QUERY_LANGUAGE);
                    if (str7 == null) {
                        str7 = str15;
                    }
                    mu8VarB.a(Keys.WebAuth.QUERY_LANGUAGE, str7);
                    str8 = (String) linkedHashMapG.get("devId");
                    if (str8 == null) {
                        str8 = str15;
                    }
                    mu8VarB.a("devId", str8);
                    str9 = (String) linkedHashMapG.get("clientVer");
                    if (str9 == null) {
                        str9 = str15;
                    }
                    mu8VarB.a("clientVer", str9);
                    str10 = (String) linkedHashMapG.get("clientTraceId");
                    if (str10 == null) {
                        str10 = str15;
                    }
                    mu8VarB.a("clientTraceId", str10);
                    List<String> listH2 = CollectionsKt.h0(linkedHashMapG.keySet());
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        str13 = (String) linkedHashMapG.get(str17);
                        if (str13 == null) {
                            str13 = str15;
                        }
                        if (str13.length() == 0) {
                            strI2 = null;
                        } else {
                            strI2 = js1.i(str17, "=", str13);
                        }
                        if (strI2 != null) {
                            arrayList.add(strI2);
                        }
                    }
                    String strSha256Encrypt3 = SBUtil.sha256Encrypt(CollectionsKt.U(arrayList, "&", null, null, null, 62), SBUtil.normalSignKey);
                    strSha256Encrypt3.getClass();
                    mu8VarB.a("sign", strSha256Encrypt3);
                    String str110 = ou8VarRequest2.b;
                    Locale locale2 = Locale.ROOT;
                    locale2.getClass();
                    upperCase = str110.toUpperCase(locale2);
                    upperCase.getClass();
                    if (upperCase.equals("GET")) {
                        str11 = (String) linkedHashMapG.get("apiVersion");
                        if (str11 == null) {
                            str11 = str15;
                        }
                        if (o1b.a.matches(str11)) {
                            strValueOf = (String) linkedHashMapG.get(CampaignEx.JSON_KEY_ST_TS);
                            if (strValueOf == null) {
                                strValueOf = str15;
                            }
                            if (strValueOf.length() == 0) {
                                strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                            }
                            String strD2 = do3.d();
                            linkedHashMapK = b.k(linkedHashMapG, b.h(new Pair("X-Request-Timestamp", strValueOf), new Pair("X-Request-Nonce", strD2), new Pair("X-Request-Platform", "android")));
                            List<String> listH3 = CollectionsKt.h0(linkedHashMapK.keySet());
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                str12 = (String) linkedHashMapK.get(str19);
                                if (str12 == null) {
                                    str12 = str15;
                                }
                                if (str12.length() == 0) {
                                    strI = null;
                                } else {
                                    strI = js1.i(str19, "=", str12);
                                }
                                if (strI != null) {
                                    arrayList2.add(strI);
                                }
                            }
                            String strU2 = CollectionsKt.U(arrayList2, "&", null, null, null, 62);
                            StringBuilder sbO2 = dv9.o("Method=", upperCase, "&Path=", ou8VarRequest2.a.b(), "&");
                            sbO2.append(strU2);
                            String string2 = sbO2.toString();
                            mu8VarB.e("X-Request-Timestamp", strValueOf);
                            mu8VarB.e("X-Request-Nonce", strD2);
                            mu8VarB.e("X-Request-Platform", "android");
                            String strSha256Encrypt4 = SBUtil.sha256Encrypt(string2, SBUtil.normalSignKey);
                            strSha256Encrypt4.getClass();
                            mu8VarB.e("sign-v2", strSha256Encrypt4);
                        }
                    } else {
                        str11 = (String) linkedHashMapG.get("apiVersion");
                        if (str11 == null) {
                            str11 = str15;
                        }
                        if (o1b.a.matches(str11)) {
                            strValueOf = (String) linkedHashMapG.get(CampaignEx.JSON_KEY_ST_TS);
                            if (strValueOf == null) {
                                strValueOf = str15;
                            }
                            if (strValueOf.length() == 0) {
                                strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                            }
                            String strD3 = do3.d();
                            linkedHashMapK = b.k(linkedHashMapG, b.h(new Pair("X-Request-Timestamp", strValueOf), new Pair("X-Request-Nonce", strD3), new Pair("X-Request-Platform", "android")));
                            List<String> listH4 = CollectionsKt.h0(linkedHashMapK.keySet());
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                str12 = (String) linkedHashMapK.get(str19);
                                if (str12 == null) {
                                    str12 = str15;
                                }
                                if (str12.length() == 0) {
                                    strI = null;
                                } else {
                                    strI = js1.i(str19, "=", str12);
                                }
                                if (strI != null) {
                                    arrayList2.add(strI);
                                }
                            }
                            String strU3 = CollectionsKt.U(arrayList2, "&", null, null, null, 62);
                            StringBuilder sbO3 = dv9.o("Method=", upperCase, "&Path=", ou8VarRequest2.a.b(), "&");
                            sbO3.append(strU3);
                            String string3 = sbO3.toString();
                            mu8VarB.e("X-Request-Timestamp", strValueOf);
                            mu8VarB.e("X-Request-Nonce", strD3);
                            mu8VarB.e("X-Request-Platform", "android");
                            String strSha256Encrypt5 = SBUtil.sha256Encrypt(string3, SBUtil.normalSignKey);
                            strSha256Encrypt5.getClass();
                            mu8VarB.e("sign-v2", strSha256Encrypt5);
                        }
                    }
                } catch (IllegalArgumentException e3) {
                    qh1.d(e3.getMessage());
                    return null;
                }
                break;
            case 1:
                uw8 uw8Var = (uw8) uw8.class.cast(n35Var.request().e.get(uw8.class));
                if (uw8Var == null) {
                    uw8Var = new uw8(0, 0, 0, 31);
                }
                return uw8Var.a ? qs0.b.intercept(n35Var) : n35Var.proceed(n35Var.request());
            case 2:
                ou8 ou8VarRequest3 = n35Var.request();
                boolean z = ou8VarRequest3.a.g(RequestParameters.X_OSS_PROCESS) != null;
                g gVar = g.a;
                if (g.T()) {
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    zBooleanValue = g58Var.a("img_compression_switch", false).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue && z) {
                    mu8 mu8VarB2 = ou8VarRequest3.b();
                    um4 um4VarF = ou8VarRequest3.a.f();
                    if (um4VarF.g != null) {
                        String strE = xj6.e(RequestParameters.X_OSS_PROCESS, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, 0, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, false);
                        ArrayList arrayList3 = um4VarF.g;
                        arrayList3.getClass();
                        int size = arrayList3.size() - 2;
                        int iT = ki1.t(size, 0, -2);
                        if (iT <= size) {
                            while (true) {
                                ArrayList arrayList4 = um4VarF.g;
                                arrayList4.getClass();
                                if (strE.equals(arrayList4.get(size))) {
                                    ArrayList arrayList5 = um4VarF.g;
                                    arrayList5.getClass();
                                    arrayList5.remove(size + 1);
                                    ArrayList arrayList6 = um4VarF.g;
                                    arrayList6.getClass();
                                    arrayList6.remove(size);
                                    ArrayList arrayList7 = um4VarF.g;
                                    arrayList7.getClass();
                                    if (arrayList7.isEmpty()) {
                                        um4VarF.g = null;
                                        break;
                                    }
                                    if (size != iT) {
                                        break;
                                    }
                                    size -= 2;
                                } else {
                                    if (size != iT) {
                                        break;
                                        break;
                                    }
                                    size -= 2;
                                }
                            }
                        }
                    }
                    mu8VarB2.a = um4VarF.b();
                    ou8VarRequest3 = mu8VarB2.b();
                }
                String str21 = ou8VarRequest3.a.f4393i;
                g gVar2 = g.a;
                if (g.T()) {
                    g58 g58Var2 = g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    zBooleanValue2 = g58Var2.a("img_monitor_switch", false).booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                if (zBooleanValue2) {
                    if (g.T()) {
                        g58 g58Var3 = g.b;
                        if (g58Var3 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        iIntValue = g58Var3.b(0, "personal_img_rate").intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (Random.Default.nextInt(100) <= jg8.d(iIntValue, 0, 100)) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        try {
                            fx8 fx8VarProceed2 = n35Var.withReadTimeout(30, timeUnit).proceed(ou8VarRequest3);
                            try {
                                kx8 kx8Var = fx8VarProceed2.g;
                                if (kx8Var == null) {
                                    return fx8VarProceed2;
                                }
                                ex8 ex8VarY = fx8VarProceed2.Y();
                                long jContentLength = kx8Var.getContentLength();
                                int i3 = fx8VarProceed2.d;
                                String strC = fx8VarProceed2.f.c("x-cdn-prov");
                                ex8VarY.g = new dt4(str21, kx8Var, jContentLength, jCurrentTimeMillis2, i3, strC == null ? null : strC);
                                return ex8VarY.c();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                return fx8VarProceed2;
                            }
                        } catch (SocketTimeoutException e5) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            String simpleName = e5.getClass().getSimpleName();
                            String message = e5.getMessage();
                            StringBuilder sb = new StringBuilder("image original request timeout: url=");
                            sb.append(str21);
                            sb.append(", durationMs=");
                            sb.append(jCurrentTimeMillis3);
                            rv.S("ImageOriginalDownloadStat", v10.j(sb, ", error=", simpleName, ", message=", message));
                            throw e5;
                        }
                    }
                }
                return n35Var.proceed(ou8VarRequest3);
            case 3:
                if (xxa.a.d0()) {
                    q21 q21Var = q21.a;
                    CdnInfo cdnInfo = (CdnInfo) CollectionsKt.firstOrNull(q21.c);
                    if (cdnInfo == null) {
                        ou8VarRequest = n35Var.request();
                        fx8VarProceed = n35Var.proceed(ou8VarRequest);
                        if (!fx8VarProceed.s()) {
                            b(String.valueOf(fx8VarProceed.d), ou8VarRequest.a.f4393i, fx8VarProceed.c);
                        }
                    } else {
                        ou8 ou8VarRequest4 = n35Var.request();
                        vm4 vm4Var2 = ou8VarRequest4.a;
                        String str22 = vm4Var2.d;
                        if (Intrinsics.b(str22, cdnInfo.getHost()) || !q21.b(str22)) {
                            ou8VarRequest = n35Var.request();
                            try {
                                fx8VarProceed = n35Var.proceed(ou8VarRequest);
                                if (!fx8VarProceed.s()) {
                                    b(String.valueOf(fx8VarProceed.d), ou8VarRequest.a.f4393i, fx8VarProceed.c);
                                }
                            } catch (Exception e6) {
                                a(e6, ji1.v() ? "-1" : "-2", ou8VarRequest.a.f4393i);
                                throw e6;
                            }
                        } else {
                            um4 um4VarF2 = vm4Var2.f();
                            String host = cdnInfo.getHost();
                            host.getClass();
                            um4VarF2.d(host);
                            vm4 vm4VarB = um4VarF2.b();
                            mu8 mu8VarB3 = ou8VarRequest4.b();
                            mu8VarB3.a = vm4VarB;
                            try {
                                fx8VarProceed = n35Var.proceed(mu8VarB3.b());
                                if (!fx8VarProceed.s()) {
                                    b(String.valueOf(fx8VarProceed.d), vm4VarB.f4393i, fx8VarProceed.c);
                                }
                            } catch (Exception e7) {
                                a(e7, ji1.v() ? "-1" : "-2", ou8VarRequest4.a.f4393i);
                                throw e7;
                            }
                        }
                    }
                    break;
                } else {
                    ou8VarRequest = n35Var.request();
                    fx8VarProceed = n35Var.proceed(ou8VarRequest);
                    if (!fx8VarProceed.s()) {
                        b(String.valueOf(fx8VarProceed.d), ou8VarRequest.a.f4393i, fx8VarProceed.c);
                    }
                    break;
                }
                return fx8VarProceed;
            default:
                uw8 uw8Var2 = (uw8) uw8.class.cast(n35Var.request().e.get(uw8.class));
                if (uw8Var2 == null) {
                    uw8Var2 = new uw8(0, 0, 0, 31);
                }
                return n35Var.withConnectTimeout(uw8Var2.b, timeUnit).withReadTimeout(uw8Var2.c, timeUnit).withWriteTimeout(uw8Var2.d, timeUnit).proceed(n35Var.request());
        }
    }
}
