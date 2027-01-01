package defpackage;

import android.content.Context;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMHtmlMeasurer;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMVideoMeasurer;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yc implements gl4 {
    public final String a;
    public final Map b;

    public yc(String str, Map map) {
        str.getClass();
        this.a = str;
        this.b = map;
    }

    @Override // defpackage.gl4
    public final HtmlMeasurer a(Context context) {
        context.getClass();
        if (d.q(this.a, "om", true) && t6c.b.get()) {
            return new OMHtmlMeasurer();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final OMVideoMeasurer b(Context context) {
        Map map;
        ArrayList arrayList;
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        context.getClass();
        Float fValueOf = null;
        if (d.q(this.a, "om", true) && t6c.b.get() && (map = this.b) != null && !map.isEmpty()) {
            String str = (String) map.get("verifications");
            if (str == null || str.length() == 0) {
                arrayList = null;
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() == 0) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("java_script_resource_url");
                                strOptString.getClass();
                                String strOptString2 = jSONObjectOptJSONObject.optString("vendor");
                                String strOptString3 = jSONObjectOptJSONObject.optString("verification_parameters");
                                try {
                                    URL url = new URL(strOptString);
                                    if (strOptString2 == null || strOptString2.length() == 0 || strOptString3 == null || strOptString3.length() == 0) {
                                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters.getClass();
                                    } else {
                                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(strOptString2, url, strOptString3);
                                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters.getClass();
                                    }
                                    arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                                } catch (Throwable th) {
                                    az5.i(th);
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                String str2 = (String) map.get("skip_offset");
                if (str2 != null && str2.length() != 0) {
                    try {
                        fValueOf = Float.valueOf(Long.parseLong(str2) / 1000.0f);
                    } catch (Throwable unused2) {
                    }
                }
                return new OMVideoMeasurer(arrayList, fValueOf);
            }
        }
        return null;
    }
}
