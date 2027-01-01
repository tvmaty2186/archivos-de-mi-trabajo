package com.aliyun.sls.android.core.configuration;

import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class UserInfo {
    public String channel;
    public final Map<String, String> ext = new LinkedHashMap();
    public String uid;

    public void addExt(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ext.put(str, str2);
    }
}
