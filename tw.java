package defpackage;

import android.content.Context;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class tw {
    public AppLovinSdk a(Context context) {
        return AppLovinSdk.getInstance(context);
    }

    public String b() {
        return AppLovinSdk.VERSION;
    }
}
