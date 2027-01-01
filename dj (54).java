package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private static volatile int dj = 0;
    private static String sya = null;
    private static volatile String ycx = "";
    private static volatile String zb = "";

    public static String dj() {
        if (TextUtils.isEmpty(sya)) {
            sya = pmi.ycx().getPackageManager().getInstallerPackageName(oby.lt());
        }
        if (sya == null) {
            sya = "";
        }
        return sya;
    }

    public static String sya() {
        if (dj != 0) {
            return zb;
        }
        ycx();
        return zb;
    }

    public static void ycx() {
        try {
            AppSet.getClient(pmi.ycx()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = dj.ycx = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = dj.zb = appSetIdInfo.getId();
                    int unused3 = dj.dj = 1;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "ev49pgaoQMOhRNNujx6wLQ==", "XOs5vAedZ8OzSdhNiQ==", 48);
            dj = 2;
        }
    }

    public static String zb() {
        if (dj != 0) {
            return ycx;
        }
        ycx();
        return ycx;
    }
}
