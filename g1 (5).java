package com.tapjoy.internal;

import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.TJStatus;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g1 {
    public final Boolean a;
    public final Boolean b;
    public final String c;
    public final String d;

    public g1() {
        Boolean bool;
        String uSPrivacy = null;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        TJPrivacyPolicy tJPrivacyPolicy = TJPrivacyPolicy.getInstance();
        TJStatus belowConsentAge = tJPrivacyPolicy.getBelowConsentAge();
        this.a = belowConsentAge != null ? belowConsentAge.getBoolean() : null;
        TJStatus subjectToGDPR = tJPrivacyPolicy.getSubjectToGDPR();
        this.b = subjectToGDPR != null ? subjectToGDPR.getBoolean() : null;
        TJStatus userConsent = tJPrivacyPolicy.getUserConsent();
        this.c = (userConsent == null || (bool = userConsent.getBoolean()) == null) ? null : bool.booleanValue() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
        String uSPrivacy2 = tJPrivacyPolicy.getUSPrivacy();
        if (uSPrivacy2 != null && uSPrivacy2.length() != 0) {
            uSPrivacy = tJPrivacyPolicy.getUSPrivacy();
        }
        this.d = uSPrivacy;
    }
}
