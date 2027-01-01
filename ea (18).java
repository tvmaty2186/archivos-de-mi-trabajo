package com.bytedance.sdk.openadsdk.core.jc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.xz;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.qub;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpHost;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea extends com.bytedance.sdk.openadsdk.core.widget.ycx.lud {
    private static final byte[] xkz = {-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 1, 0, 0, 0, 1, 8, 6, 0, 0, 0, 31, 21, -60, -119, 0, 0, 0, 10, 73, 68, 65, 84, 120, -100, 99, 96, 96, 96, 96, 0, 0, 0, 3, 0, 1, -2, 60, -79, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private boolean ea;
    private com.bytedance.sdk.component.adexpress.zb.ry jc;
    private JSONObject ok;
    private String ry;
    public ArrayList<Integer> ycx;
    private final com.bytedance.sdk.openadsdk.core.model.tn zb;

    public ea(Context context, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar, com.bytedance.sdk.openadsdk.dj.ry ryVar, com.bytedance.sdk.component.adexpress.zb.ry ryVar2) {
        super(context, kgyVar, tnVar.m336if(), ryVar, false);
        this.ea = false;
        this.ycx = new ArrayList<>();
        this.zb = tnVar;
        this.jc = ryVar2;
        this.ea = com.bytedance.sdk.openadsdk.dv.lud.ycx("inject_data_normal_open", 0) == 1;
        if (ryVar2 == null || ryVar2.sya() == null || !lt()) {
            return;
        }
        try {
            this.ry = ryVar2.sya().toString();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "B+cjnBfi", 87);
            th.getMessage();
        }
    }

    private String dj() {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.zb;
        if (tnVar == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVarJp = tnVar.jp();
        com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.zb;
        if (ycxVarJp != null) {
            return tnVar2.jp().ea();
        }
        if (tnVar2.nc() != null) {
            return "v3";
        }
        return null;
    }

    private boolean lt() {
        com.bytedance.sdk.component.adexpress.zb.ry ryVar = this.jc;
        return ryVar != null && ryVar.tn() && this.ea;
    }

    private WebResourceResponse lud() {
        InputStream inputStreamOpenRawResource;
        int iJw = com.bytedance.sdk.openadsdk.core.jc.zb().jw();
        if (iJw == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources();
        if (resources != null) {
            try {
                TypedValue typedValue = new TypedValue();
                resources.getValueForDensity(iJw, 0, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null || !charSequence.toString().endsWith(".xml")) {
                    inputStreamOpenRawResource = resources.openRawResource(iJw);
                } else {
                    inputStreamOpenRawResource = com.bytedance.sdk.openadsdk.core.jc.zb().ea();
                    if (inputStreamOpenRawResource == null) {
                        inputStreamOpenRawResource = new ByteArrayInputStream(xkz);
                    }
                }
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "WPwolBe5QMSPROVYnwGvJkjr", 537);
                com.bytedance.sdk.component.utils.htf.sya("ExpressClient", e.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(com.bytedance.sdk.component.adexpress.dj.jw.ycx.IMAGE.ycx(), C.UTF8_NAME, inputStreamOpenRawResource);
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx sya(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar) {
        xz.ycx ycxVarLt;
        JSONArray jSONArraySya;
        xz xzVarNc = this.zb.nc();
        if (xzVarNc == null || (ycxVarLt = xzVarNc.lt()) == null || (jSONArraySya = ycxVarLt.sya()) == null || jSONArraySya.length() <= 0) {
            return null;
        }
        return ycx(jSONArraySya, str, ycxVar);
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycx(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("local://pag_open_icon_id") || str.equals(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx)) {
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
            ycxVar.ycx(5);
            ycxVar.ycx(lud());
            return ycxVar;
        }
        com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVarJp = this.zb.jp();
        if (ycxVarJp != null && !TextUtils.isEmpty(str) && str.equals(ycxVarJp.zb())) {
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar2 = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
            ycxVar2.ycx(5);
            WebResourceResponse webResourceResponseLud = lud(str);
            ycxVar2.ycx(webResourceResponseLud);
            com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(webResourceResponseLud != null);
            return ycxVar2;
        }
        com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVarYcx = com.bytedance.sdk.component.adexpress.dj.jw.ycx(str);
        if (syc.ycx(this.zb)) {
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVarYcx2 = ycx(str, ycxVarYcx);
            if (ycxVarYcx2 != null) {
                return ycxVarYcx2;
            }
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVarZb = zb(str, ycxVarYcx);
            if (ycxVarZb != null) {
                return ycxVarZb;
            }
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVarSya = sya(str, ycxVarYcx);
            if (ycxVarSya != null) {
                return ycxVarSya;
            }
        }
        if (ycxVarYcx != com.bytedance.sdk.component.adexpress.dj.jw.ycx.IMAGE) {
            for (com.bytedance.sdk.openadsdk.core.model.pmi pmiVar2 : this.zb.cu()) {
                if (!TextUtils.isEmpty(pmiVar2.ycx()) && !TextUtils.isEmpty(str)) {
                    String strYcx = pmiVar2.ycx();
                    if (strYcx.startsWith("https")) {
                        strYcx = strYcx.replaceFirst("https", HttpHost.DEFAULT_SCHEME_NAME);
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", HttpHost.DEFAULT_SCHEME_NAME) : str).equals(strYcx)) {
                        pmiVar = pmiVar2;
                        break;
                    }
                }
            }
        }
        if (ycxVarYcx != com.bytedance.sdk.component.adexpress.dj.jw.ycx.IMAGE && pmiVar == null) {
            return com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx(str, ycxVarYcx, "", dj());
        }
        com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar3 = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
        ycxVar3.ycx(5);
        ycxVar3.ycx(ycx(str, com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(this.zb, str)));
        return ycxVar3;
    }

    private WebResourceResponse zb(File file, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar, Map<String, String> map) {
        long j;
        long j2;
        long[] jArrYcx;
        long length = file.length();
        long j3 = length - 1;
        if (map == null || map.isEmpty() || (jArrYcx = com.bytedance.sdk.openadsdk.core.jc.zb.zb.ycx(map.get("Range"), length)) == null || jArrYcx.length != 2) {
            j = j3;
            j2 = 0;
        } else {
            j2 = jArrYcx[0];
            j = jArrYcx[1];
        }
        HashMap mapL = qub.l("Accept-Ranges", "bytes");
        mapL.put("Content-Range", String.format("bytes %d-%d/%d", Long.valueOf(j2), Long.valueOf(j), Long.valueOf(length)));
        mapL.toString();
        WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
        if (webResourceResponse.getResponseHeaders() != null) {
            webResourceResponse.getResponseHeaders().clear();
        }
        webResourceResponse.setResponseHeaders(mapL);
        webResourceResponse.setStatusCodeAndReasonPhrase(206, "Partial Content");
        webResourceResponse.setMimeType(ycxVar.ycx());
        webResourceResponse.setEncoding(C.UTF8_NAME);
        try {
            webResourceResponse.setData(new FileInputStream(file));
            return webResourceResponse;
        } catch (IOException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "U+8jkQ+5W8aOTdJrhRWlJ2nrPoUMsnrC", TTAdConstant.MATE_IS_NULL_CODE);
            e.getMessage();
            return webResourceResponse;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.ul = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.fby = false;
        super.onPageStarted(webView, str, bitmap);
        try {
            if (!lt() || TextUtils.isEmpty(this.ry)) {
                return;
            }
            com.bytedance.sdk.component.utils.xkz.ycx(webView, "javascript:window.SDK_INJECT_DATA=" + this.ry);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "VOAdlAS5WtOBWMNYiA==", PsExtractor.PRIVATE_STREAM_1);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ea eaVar;
        String str2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVarYcx = ycx(webView, str);
            str2 = str;
            eaVar = this;
            try {
                eaVar.ycx(jCurrentTimeMillis, System.currentTimeMillis(), str2, (ycxVarYcx == null || ycxVarYcx.ycx() == null) ? 2 : 1);
                if (ycxVarYcx != null && ycxVarYcx.zb() != 5) {
                    ycxVarYcx.zb();
                    eaVar.ycx.add(Integer.valueOf(ycxVarYcx.zb()));
                }
                if (ycxVarYcx != null && ycxVarYcx.ycx() != null) {
                    return ycxVarYcx.ycx();
                }
                if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(eaVar.zb)) {
                    String strOk = av.ok(eaVar.zb);
                    com.bytedance.sdk.openadsdk.core.model.tn tnVar = eaVar.zb;
                    if (tnVar != null && tnVar.ci() != null) {
                        WebResourceResponse webResourceResponseYcx = com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(eaVar.zb.ci().ry(), strOk, str2);
                        if (webResourceResponseYcx != null) {
                            return webResourceResponseYcx;
                        }
                    }
                }
                return super.shouldInterceptRequest(webView, str2);
            } catch (Throwable th) {
                th = th;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 165);
                com.bytedance.sdk.component.utils.htf.ycx("ExpressClient", "shouldInterceptRequest error2", th);
            }
        } catch (Throwable th2) {
            th = th2;
            eaVar = this;
            str2 = str;
        }
    }

    private WebResourceResponse dj(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar) {
        InputStream inputStreamZb;
        if (TextUtils.isEmpty(str) || (inputStreamZb = syc.zb(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(ycxVar.ycx(), C.UTF8_NAME, inputStreamZb);
        ycx(webResourceResponse);
        return webResourceResponse;
    }

    private WebResourceResponse lud(String str) {
        InputStream inputStreamYcx;
        if (TextUtils.isEmpty(str) || (inputStreamYcx = com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", C.UTF8_NAME, inputStreamYcx);
        ycx(webResourceResponse);
        return webResourceResponse;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVarYcx;
        try {
            String string = webResourceRequest.getUrl().toString();
            com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVarYcx2 = com.bytedance.sdk.component.adexpress.dj.jw.ycx(string);
            if (ycxVarYcx2 == com.bytedance.sdk.component.adexpress.dj.jw.ycx.VIDEO && com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.zb) && com.bytedance.sdk.openadsdk.component.reward.sya.fby.lt() && (ycxVarYcx = ycx(string, ycxVarYcx2, webResourceRequest.getRequestHeaders())) != null && ycxVarYcx.ycx() != null) {
                return ycxVarYcx.ycx();
            }
            webResourceRequest.getUrl().toString();
            webResourceRequest.getRequestHeaders().get("Range");
            return shouldInterceptRequest(webView, string);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 108);
            com.bytedance.sdk.component.utils.htf.ycx("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    private boolean zb(Map<String, String> map) {
        String str;
        return (map == null || map.isEmpty() || (str = map.get("Range")) == null || !str.startsWith("bytes=")) ? false : true;
    }

    private WebResourceResponse zb(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar, Map<String, String> map) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.zb;
        if (tnVar != null && tnVar.ci() != null) {
            File file = new File(CacheDirFactory.getICacheDir().ycx(), str);
            if (file.exists() && file.length() > 0) {
                try {
                    return ycx(file, ycxVar, map);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "WPwolBe5X86ET9hviQKvPUntKA==", Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE);
                    th.getMessage();
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx zb(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar) {
        xz.ycx ycxVarLt;
        JSONArray jSONArrayZb;
        xz xzVarNc = this.zb.nc();
        if (xzVarNc == null || (ycxVarLt = xzVarNc.lt()) == null || (jSONArrayZb = ycxVarLt.zb()) == null || jSONArrayZb.length() <= 0) {
            return null;
        }
        return ycx(jSONArrayZb, str, ycxVar);
    }

    public int ycx() {
        ArrayList<Integer> arrayList = this.ycx;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Integer num = arrayList.get(i2);
            i2++;
            Integer num2 = num;
            if (num2.intValue() == 3 || num2.intValue() == 2 || num2.intValue() == -1) {
                return num2.intValue();
            }
        }
        return TextUtils.isEmpty(dj()) ? -1 : 1;
    }

    public void ycx(JSONObject jSONObject) {
        this.ok = jSONObject;
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycx(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar, Map<String, String> map) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.zb;
        if (tnVar == null || tnVar.ci() == null || !TextUtils.equals(this.zb.ci().ea(), str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar2 = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
        ycxVar2.ycx(5);
        WebResourceResponse webResourceResponseZb = zb(this.zb.ci().xkz(), ycxVar, map);
        if (webResourceResponseZb == null) {
            com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(0, str, this.zb, map);
            return null;
        }
        ycxVar2.ycx(webResourceResponseZb);
        com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(1, str, this.zb, map);
        return ycxVar2;
    }

    private WebResourceResponse ycx(File file, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar, Map<String, String> map) {
        if (zb(map)) {
            return zb(file, ycxVar, map);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            HashMap map2 = new HashMap();
            long length = file.length();
            map2.put("Accept-Ranges", "bytes");
            map2.put("Content-Range", String.format("bytes 0-%d/%d", Long.valueOf(length - 1), Long.valueOf(length)));
            WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
            webResourceResponse.setResponseHeaders(map);
            webResourceResponse.setEncoding("utf-8");
            webResourceResponse.setData(fileInputStream);
            webResourceResponse.setStatusCodeAndReasonPhrase(200, "OK");
            return webResourceResponse;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "U+8jkQ+5X86ET9hviQKwJ1X9KA==", 353);
            th.getMessage();
            return null;
        }
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycx(String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar) {
        xz.ycx ycxVarLt;
        JSONArray jSONArrayYcx;
        xz xzVarNc = this.zb.nc();
        if (xzVarNc != null && (ycxVarLt = xzVarNc.lt()) != null && (jSONArrayYcx = ycxVarLt.ycx()) != null && jSONArrayYcx.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayYcx.length(); i2++) {
                String strYcx = com.bytedance.sdk.openadsdk.core.ry.lud.ycx(com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh(), com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONArrayYcx.optString(i2), this.ok));
                if (TextUtils.equals(strYcx, str) && ycxVar == com.bytedance.sdk.component.adexpress.dj.jw.ycx.IMAGE) {
                    com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar2 = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
                    ycxVar2.ycx(5);
                    ycxVar2.ycx(ycx(strYcx, com.bytedance.sdk.component.utils.lud.ycx(strYcx)));
                    return ycxVar2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycx(JSONArray jSONArray, String str, com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVar) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.ry.lud.ycx(com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh(), com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONArray.optString(i2), this.ok)), str)) {
                    com.bytedance.sdk.component.adexpress.ycx.zb.ycx ycxVar2 = new com.bytedance.sdk.component.adexpress.ycx.zb.ycx();
                    ycxVar2.ycx(5);
                    ycxVar2.ycx(dj(str, ycxVar));
                    return ycxVar2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse ycx(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamYcx = com.bytedance.sdk.openadsdk.jc.dj.ycx(str, str2);
            if (inputStreamYcx == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(com.bytedance.sdk.component.adexpress.dj.jw.ycx.IMAGE.ycx(), "utf-8", inputStreamYcx);
            try {
                ycx(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuSMQ9JTmA==", "WPwolBe5QMqBTdJviQKvPUntKA==", 574);
        com.bytedance.sdk.component.utils.htf.ycx("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void ycx(long j, long j2, String str, int i2) {
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.lt;
        if (ryVar == null || ryVar.zb() == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.dj.jw.ycx ycxVarYcx = com.bytedance.sdk.component.adexpress.dj.jw.ycx(str);
        if (ycxVarYcx == com.bytedance.sdk.component.adexpress.dj.jw.ycx.HTML) {
            this.lt.zb().ycx(str, j, j2, i2);
        } else if (ycxVarYcx == com.bytedance.sdk.component.adexpress.dj.jw.ycx.JS) {
            this.lt.zb().zb(str, j, j2, i2);
        }
    }

    private void ycx(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER);
        webResourceResponse.setResponseHeaders(map);
    }
}
