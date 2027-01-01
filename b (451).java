package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static String a = "DomainReport";

    public static boolean a(com.mbridge.msdk.setting.g gVar, String str) {
        if (gVar != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    int iM = gVar.M();
                    JSONArray jSONArrayK = gVar.K();
                    JSONArray jSONArrayJ = gVar.J();
                    if (jSONArrayJ != null) {
                        for (int i2 = 0; i2 < jSONArrayJ.length(); i2++) {
                            if (str.contains(jSONArrayJ.getString(i2))) {
                                return false;
                            }
                        }
                    }
                    if (iM == 2) {
                        if (jSONArrayK != null) {
                            for (int i3 = 0; i3 < jSONArrayK.length(); i3++) {
                                if (str.contains(jSONArrayK.getString(i3))) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }
            } catch (Exception e) {
                q0.b(a, e.getMessage());
            }
        }
        return true;
    }
}
