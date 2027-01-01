package com.bytedance.sdk.openadsdk.pmi;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.fby.ycx.lt;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface zb {
    Context getContext();

    lt getHandler();

    int getOnceLogCount();

    int getOnceLogInterval();

    HandlerThread getSafeHandlerThread(String str, int i2);

    int getUploadIntervalTime();

    boolean isMonitorOpen();

    void onMonitorUpload(List<com.bytedance.sdk.openadsdk.pmi.zb.ycx> list);
}
