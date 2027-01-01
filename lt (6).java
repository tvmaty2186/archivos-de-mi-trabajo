package com.bytedance.sdk.openadsdk.dv;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface lt {
    Handler dj();

    boolean fby();

    JSONObject lt();

    String lud();

    String sya();

    Map<String, String> ul();

    HandlerThread ycx(String str, int i2);

    ExecutorService ycx();

    JSONObject ycx(JSONObject jSONObject);

    Context zb();
}
