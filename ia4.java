package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ia4 extends zx1 {
    public final String c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ia4(String str, String str2, String str3, String str4, String str5, Uri uri, String str6) {
        Bundle bundleC = yz0.c("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str, "com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str2);
        bundleC.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str3);
        bundleC.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str4);
        bundleC.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
        bundleC.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str6);
        bundleC.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
        super("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundleC);
        this.c = str2;
        if (str.length() <= 0) {
            zg0.p("id should not be empty");
            throw null;
        }
        if (str2.length() > 0) {
            return;
        }
        zg0.p("idToken should not be empty");
        throw null;
    }
}
