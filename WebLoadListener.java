package com.mbridge.msdk.out;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface WebLoadListener {
    void onFailed(String str, int i2, int i3, int i4, String str2, String str3);

    void onProgress(String str, int i2, int i3, int i4, String str2, String str3);

    void onSucess(String str, int i2, int i3, int i4, String str2, String str3);
}
