package com.tapjoy;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJAppSetId {
    public void fetch(Context context, TJTaskHandler<String> tJTaskHandler) {
        try {
            AppSet.getClient(context.getApplicationContext()).getAppSetIdInfo().addOnSuccessListener(new com.tapjoy.internal.q0(tJTaskHandler));
        } catch (Exception e) {
            Locale locale = Locale.ENGLISH;
            TapjoyLog.d("AppSetId class not found: " + e.getMessage());
            tJTaskHandler.onComplete("");
        }
    }
}
