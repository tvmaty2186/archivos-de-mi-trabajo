package com.bytedance.sdk.openadsdk.core.xkz;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class fby {
    private static List<VerificationScriptResource> ycx(Set<jc> set) {
        ArrayList arrayList = new ArrayList();
        for (jc jcVar : set) {
            try {
                if (TextUtils.isEmpty(jcVar.ycx()) || TextUtils.isEmpty(jcVar.zb())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(jcVar.sya()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(jcVar.ycx(), jcVar.sya(), jcVar.zb()));
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5pnhCjI178C5QAqGbVmQ==", "WPwolBe5X8KSQ9FUjxC0IVTgH5AQs3zVg0/E", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
            }
        }
        return arrayList;
    }

    public static ul ycx(WebView webView) {
        Partner partnerYcx = lud.ycx();
        if (partnerYcx != null) {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerYcx, webView, "", ""));
            return new ul(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
        }
        zg0.p("Parameter 'partner' may not be null.");
        return null;
    }

    private static AdSession ycx(CreativeType creativeType, Set<jc> set, Owner owner) {
        List<VerificationScriptResource> listYcx = ycx(set);
        listYcx.isEmpty();
        Partner partnerYcx = lud.ycx();
        if (partnerYcx == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerYcx, lud.zb(), listYcx, "", ""));
    }

    @NonNull
    public static ul ycx(@NonNull View view, @NonNull Set<jc> set) {
        AdSession adSessionYcx = ycx(CreativeType.VIDEO, set, Owner.NATIVE);
        return new jw(adSessionYcx, AdEvents.createAdEvents(adSessionYcx), view, MediaEvents.createMediaEvents(adSessionYcx));
    }
}
