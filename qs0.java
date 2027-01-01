package defpackage;

import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import okhttp3.internal.http.HttpHeaders;
import org.brotli.dec.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 implements r35 {
    public static final qs0 b = new qs0();
    public final /* synthetic */ int a = 0;

    public /* synthetic */ qs0() {
    }

    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) throws IOException {
        kx8 kx8VarD;
        String strP;
        in8 in8VarD;
        switch (this.a) {
            case 0:
                n35Var.getClass();
                ou8 ou8VarRequest = n35Var.request();
                ou8VarRequest.getClass();
                if (ou8VarRequest.c.c("Accept-Encoding") != null) {
                    return n35Var.proceed(n35Var.request());
                }
                mu8 mu8VarB = n35Var.request().b();
                mu8VarB.e("Accept-Encoding", "br,gzip");
                fx8 fx8VarProceed = n35Var.proceed(mu8VarB.b());
                fx8VarProceed.getClass();
                if (!HttpHeaders.promisesBody(fx8VarProceed) || (kx8VarD = fx8VarProceed.d()) == null || (strP = fx8.p(fx8VarProceed, com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING)) == null) {
                    return fx8VarProceed;
                }
                if (strP.equalsIgnoreCase(TtmlNode.TAG_BR)) {
                    in8VarD = sa2.d(sa2.T(new b(kx8VarD.getSource().inputStream())));
                } else {
                    if (!strP.equalsIgnoreCase("gzip")) {
                        return fx8VarProceed;
                    }
                    in8VarD = sa2.d(new wc4(kx8VarD.getSource()));
                }
                ex8 ex8VarY = fx8VarProceed.Y();
                ex8VarY.o(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING);
                ex8VarY.o(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH);
                jx8 jx8Var = kx8.Companion;
                cg6 cg6VarContentType = kx8VarD.contentType();
                jx8Var.getClass();
                ex8VarY.b(new ix8(cg6VarContentType, -1L, in8VarD));
                return ex8VarY.c();
            default:
                ou8 ou8VarRequest2 = n35Var.request();
                mu8 mu8VarB2 = ou8VarRequest2.b();
                if ("/v2/dt/api/event/log".equals(ou8VarRequest2.a.b())) {
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String strD = ji1.d();
                    String str = (String) String.class.cast(ou8VarRequest2.e.get(String.class));
                    mu8VarB2.a("X-API-Key", "rs-android-xzQJ6OF6AN3kZUfp");
                    mu8VarB2.a("X-Timestamp", strValueOf);
                    mu8VarB2.a("X-Nonce", strD);
                    mu8VarB2.a("Platform", "Android");
                    String strB = ou8VarRequest2.a.b();
                    StringBuilder sbO = dv9.o("api_key=rs-android-xzQJ6OF6AN3kZUfp&timestamp=", strValueOf, "&nonce=", strD, "&path=");
                    sbO.append(strB);
                    sbO.append("&body=");
                    sbO.append(str != null ? str : "");
                    mu8VarB2.a("X-Signature", SBUtil.sha256Encrypt(sbO.toString(), SBUtil.reportSignKey));
                    return n35Var.proceed(mu8VarB2.b());
                }
                HashMap map = new HashMap();
                l lVar = xxa.a;
                map.put("uid", String.valueOf(lVar.z()));
                map.put("channelId", AppConstants.CHANNEL_ID);
                map.put(CampaignEx.JSON_KEY_ST_TS, (System.currentTimeMillis() / 1000) + "");
                map.put("apiVersion", AppConstants.API_VERSION);
                map.put("session", lVar.v());
                map.put(Keys.WebAuth.QUERY_LANGUAGE, r32.s());
                map.put("devId", gx.g());
                map.put("clientVer", gx.f());
                map.put("clientTraceId", System.currentTimeMillis() + String.valueOf(new Random().nextInt(9000) + 1000));
                map.put("requestTime", SBUtil.getSystemLaunchTime(gx.b()));
                map.put("deviceVersion", String.valueOf(Build.VERSION.SDK_INT));
                if ("/api/ms/user/authorizeNewProduct".equals(ou8VarRequest2.a.b())) {
                    if (!TextUtils.equals(ou8VarRequest2.c.c("uid"), (CharSequence) map.get("uid")) || !TextUtils.equals(ou8VarRequest2.c.c("session"), (CharSequence) map.get("session"))) {
                        ho3.h("Authorization account changed");
                        return null;
                    }
                    mu8VarB2.c.g("uid");
                    mu8VarB2.c.g("session");
                }
                mu8VarB2.a("requestTime", (String) map.get("requestTime"));
                mu8VarB2.a("uid", (String) map.get("uid"));
                mu8VarB2.a("channelId", (String) map.get("channelId"));
                mu8VarB2.a(CampaignEx.JSON_KEY_ST_TS, (String) map.get(CampaignEx.JSON_KEY_ST_TS));
                mu8VarB2.a("apiVersion", (String) map.get("apiVersion"));
                mu8VarB2.a("session", (String) map.get("session"));
                mu8VarB2.a(Keys.WebAuth.QUERY_LANGUAGE, (String) map.get(Keys.WebAuth.QUERY_LANGUAGE));
                mu8VarB2.a("devId", (String) map.get("devId"));
                mu8VarB2.a("clientVer", (String) map.get("clientVer"));
                mu8VarB2.a("clientTraceId", (String) map.get("clientTraceId"));
                if (ou8VarRequest2.b.toUpperCase().equals("GET")) {
                    vm4 vm4Var = ou8VarRequest2.a;
                    Set setH = vm4Var.h();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(setH);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        map.put((String) arrayList.get(i2), vm4Var.i(i2));
                    }
                } else if (ou8VarRequest2.b.toUpperCase().equals("POST")) {
                    tu8 tu8Var = ou8VarRequest2.d;
                    if (tu8Var instanceof lx3) {
                        lx3 lx3Var = (lx3) tu8Var;
                        for (int i3 = 0; i3 < lx3Var.c.size(); i3++) {
                            map.put(lx3Var.a(i3), lx3Var.b(i3));
                        }
                    }
                }
                Set setKeySet = map.keySet();
                int size = setKeySet.size();
                String[] strArr = new String[size];
                setKeySet.toArray(strArr);
                Arrays.sort(strArr);
                StringBuffer stringBuffer = new StringBuffer();
                for (int i4 = 0; i4 < size; i4++) {
                    String str2 = strArr[i4];
                    String str3 = (String) map.get(str2);
                    if (!TextUtils.isEmpty(str3)) {
                        stringBuffer.append(str2);
                        stringBuffer.append("=");
                        stringBuffer.append(str3);
                        stringBuffer.append("&");
                    }
                }
                if (stringBuffer.length() > 0 && stringBuffer.charAt(stringBuffer.length() - 1) == '&') {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                mu8VarB2.a("sign", SBUtil.sha256Encrypt(stringBuffer.toString(), SBUtil.normalSignKey));
                mu8VarB2.a("deviceVersion", (String) map.get("deviceVersion"));
                if (!"/dt/api/event/log".equals(ou8VarRequest2.a.b())) {
                    HashMap mapL = qub.l("X-Request-Timestamp", (String) map.get(CampaignEx.JSON_KEY_ST_TS));
                    mapL.put("X-Request-Nonce", UUID.randomUUID().toString());
                    mapL.put("X-Request-Platform", "android");
                    fy8 fy8Var = fy8.j;
                    mu8VarB2.a("X-Request-Timestamp", (String) mapL.get("X-Request-Timestamp"));
                    mu8VarB2.a("X-Request-Nonce", (String) mapL.get("X-Request-Nonce"));
                    mu8VarB2.a("X-Request-Platform", (String) mapL.get("X-Request-Platform"));
                    StringBuffer stringBuffer2 = new StringBuffer();
                    String str4 = ou8VarRequest2.b;
                    vm4 vm4Var2 = ou8VarRequest2.a;
                    if (str4.toUpperCase().equals("GET")) {
                        stringBuffer2.append("Method=GET&");
                        Set setH2 = vm4Var2.h();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(setH2);
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            map.put((String) arrayList2.get(i5), vm4Var2.i(i5));
                        }
                    } else if (ou8VarRequest2.b.toUpperCase().equals("POST")) {
                        stringBuffer2.append("Method=POST&");
                        tu8 tu8Var2 = ou8VarRequest2.d;
                        if (tu8Var2 instanceof lx3) {
                            lx3 lx3Var2 = (lx3) tu8Var2;
                            for (int i6 = 0; i6 < lx3Var2.c.size(); i6++) {
                                map.put(lx3Var2.a(i6), lx3Var2.b(i6));
                            }
                        }
                    }
                    stringBuffer2.append("Path=");
                    stringBuffer2.append(vm4Var2.b());
                    stringBuffer2.append("&X-Request-Nonce=");
                    stringBuffer2.append((String) mapL.get("X-Request-Nonce"));
                    stringBuffer2.append("&X-Request-Platform=");
                    stringBuffer2.append((String) mapL.get("X-Request-Platform"));
                    stringBuffer2.append("&X-Request-Timestamp=");
                    stringBuffer2.append((String) mapL.get("X-Request-Timestamp"));
                    stringBuffer2.append("&");
                    Set setKeySet2 = map.keySet();
                    int size2 = setKeySet2.size();
                    String[] strArr2 = new String[size2];
                    setKeySet2.toArray(strArr2);
                    Arrays.sort(strArr2);
                    for (int i7 = 0; i7 < size2; i7++) {
                        String str5 = strArr2[i7];
                        String str6 = (String) map.get(str5);
                        if (!TextUtils.isEmpty(str6)) {
                            stringBuffer2.append(str5);
                            stringBuffer2.append("=");
                            stringBuffer2.append(str6);
                            stringBuffer2.append("&");
                        }
                    }
                    if (stringBuffer2.length() > 0 && stringBuffer2.charAt(stringBuffer2.length() - 1) == '&') {
                        stringBuffer2.deleteCharAt(stringBuffer2.length() - 1);
                    }
                    mu8VarB2.a("sign-v2", SBUtil.sha256Encrypt(stringBuffer2.toString(), SBUtil.normalSignKey));
                }
                return n35Var.proceed(mu8VarB2.b());
        }
    }

    public qs0(fy8 fy8Var) {
    }
}
