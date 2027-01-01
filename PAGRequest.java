package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class PAGRequest {
    private Bundle sya = null;
    private String ycx;
    private Map<String, Object> zb;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.sya == null) {
            this.sya = new Bundle();
        }
        this.sya.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.ycx;
    }

    public Map<String, Object> getExtraInfo() {
        return this.zb;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.sya;
    }

    public void setAdString(String str) {
        this.ycx = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.zb = map;
    }
}
