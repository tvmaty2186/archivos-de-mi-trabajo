package defpackage;

import android.text.TextUtils;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ezb {
    public static AdManagerAdRequest a(a64 a64Var, d64 d64Var) {
        AdManagerAdRequest.Builder builder = new AdManagerAdRequest.Builder();
        String str = a64Var.f;
        if (!TextUtils.isEmpty(str)) {
            builder.setRequestAgent(str);
        }
        for (Map.Entry entry : d64Var.d.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                builder.addCustomTargeting(str2, str3);
            }
        }
        return builder.build();
    }
}
