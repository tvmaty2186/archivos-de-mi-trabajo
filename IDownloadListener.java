package com.mbridge.msdk.out;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface IDownloadListener {
    void onEnd(int i2, int i3, String str);

    void onProgressUpdate(int i2);

    void onStart();

    void onStatus(int i2);
}
