package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class oty implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene ycx;

    public oty(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.ycx = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i2) {
        hf.ycx(1, this.ycx, i2);
        return com.bytedance.sdk.component.utils.ycx.ycx(jSONObject);
    }
}
