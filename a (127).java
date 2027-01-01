package io.bidmachine.iab.vast;

import android.os.Bundle;
import android.text.TextUtils;
import defpackage.fb3;
import defpackage.uza;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final List a = new ArrayList() { // from class: io.bidmachine.iab.vast.VastUrlProcessorRegistry$a
        {
            add(new fb3());
        }
    };

    public static String a(Bundle bundle, String str) {
        int i2;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((fb3) obj).getClass();
            if (!TextUtils.isEmpty(str) && bundle.containsKey("params_error_code") && (i2 = bundle.getInt("params_error_code", -1)) > -1) {
                uza.a("VastAdUrlProcessor", "Before prepare url: %s", str);
                if (str.contains("[ERRORCODE]")) {
                    str = str.replace("[ERRORCODE]", String.valueOf(i2));
                }
                if (str.contains("%5BERRORCODE%5D")) {
                    str = str.replace("%5BERRORCODE%5D", String.valueOf(i2));
                }
                uza.a("VastAdUrlProcessor", "After prepare url: %s", str);
            }
        }
        return str;
    }
}
