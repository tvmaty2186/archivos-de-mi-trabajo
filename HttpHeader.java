package com.aliyun.sls.android.producer.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpHeader {
    private static final String DEFAULT_UA = "sls-android-sdk/2.7.13";

    private HttpHeader() {
    }

    public static String[] getHeadersWithUA(String[] strArr, String... strArr2) {
        String[] strArr3 = (String[]) Arrays.copyOf(strArr, strArr.length + 2);
        strArr3[strArr.length] = "User-agent";
        if (strArr2 == null || strArr2.length == 0) {
            strArr3[strArr.length + 1] = DEFAULT_UA;
            return strArr3;
        }
        StringBuilder sb = new StringBuilder(DEFAULT_UA);
        for (String str : strArr2) {
            sb.append(";");
            sb.append(str);
        }
        strArr3[strArr.length + 1] = sb.substring(0, sb.length());
        return strArr3;
    }
}
