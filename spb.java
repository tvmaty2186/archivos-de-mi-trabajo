package defpackage;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class spb {
    public static void a(WebSettings webSettings) {
        du4 tpbVar;
        if (!pqb.m.b()) {
            throw pqb.a();
        }
        try {
            tpbVar = new du4((WebSettingsBoundaryInterface) jr0.e(WebSettingsBoundaryInterface.class, sqb.a.a.convertSettings(webSettings)));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            tpbVar = new tpb(null);
        }
        tpbVar.u();
    }
}
