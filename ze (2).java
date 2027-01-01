package io.adjoe.core.net;

import java.util.ArrayDeque;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ze implements m6 {
    public final ArrayDeque a;

    public ze(Throwable th) {
        th.getClass();
        this.a = new ArrayDeque();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            ArrayDeque arrayDeque = this.a;
            stackTraceElement.getClass();
            arrayDeque.push(new ye(stackTraceElement));
        }
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_FRAME_ADS, kg.a(this.a));
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
