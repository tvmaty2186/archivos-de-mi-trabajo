package io.adjoe.core.net;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import defpackage.cd1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class gf {
    public static final List a = cd1.i("android.", "androidx.", "com.android.", "com.asus.", "com.att.", "com.chrome.", "com.color.", "com.dsi.", "com.dsl.", "com.fingerprints.", "com.hicloud.", "com.huawei.", "com.knox.", "com.lenovo.", "com.lge.", "com.lguplus.", "com.mediatek.", "com.mi.", "com.monotype.", "com.motorola.", "com.oneplus.", "com.oppo.", "com.osp.", "com.qti.", "com.qualcomm.", "com.quicinc.", "com.realme.", "com.samsung.", "com.sec.", "com.skms.", "com.sonyericsson.", "com.sonymobile.", "com.swiftkey.", "com.tmobile.", "com.transsion.", "com.uplus.", "com.verizon.", "com.vivo.", "com.wapi.", "com.xiaomi.", "de.telekom.", "ohos.media.", "org.codeaurora.", "qualcomm.com.");

    public static final boolean a(PackageManager packageManager, String str, boolean z) {
        packageManager.getClass();
        str.getClass();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            applicationInfo.getClass();
            if ((applicationInfo.flags & 1) == 0) {
                if (z) {
                    String str2 = applicationInfo.packageName;
                    str2.getClass();
                    Iterator it = a.iterator();
                    while (it.hasNext()) {
                        if (kotlin.text.d.y(str2, (String) it.next(), false)) {
                        }
                    }
                }
                return false;
            }
            return true;
        } catch (Exception unused) {
        }
    }
}
