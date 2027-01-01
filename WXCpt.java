package com.mbridge.msdk.config.component.wx;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class WXCpt extends a {
    final String g = "400001";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f1266h = "400002";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f1267i = "400003";
    private com.mbridge.msdk.config.component.wx.model.a j;

    private List<b> a(Context context, String str, String str2, String str3, String str4) {
        String message;
        int i2 = 0;
        boolean z = m0.G() == 1;
        boolean z2 = m0.E(context) == 1;
        if (!z || !z2) {
            return a(a(0, "400002", "Wechat environment error."));
        }
        if (TextUtils.isEmpty(str2)) {
            return new ArrayList();
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = str4;
            }
            Object objD = m0.d(str);
            Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
            Object objNewInstance = cls.newInstance();
            cls.getField("userName").set(objNewInstance, str2);
            cls.getField(MBridgeConstans.DYNAMIC_VIEW_WX_PATH).set(objNewInstance, str3);
            cls.getField("miniprogramType").set(objNewInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
            Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")).invoke(objD, objNewInstance);
            message = "";
            i2 = 1;
        } catch (Throwable th) {
            message = th.getMessage();
        }
        return a(a(i2, i2 != 0 ? "" : "400003", i2 == 0 ? message : ""));
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        super.b(map);
        this.f = "907001";
        Object obj = map.get(c.c("144"));
        if (obj instanceof Map) {
            this.j = new com.mbridge.msdk.config.component.wx.model.a((Map) obj);
            ViewGroup viewGroupE = e();
            com.mbridge.msdk.config.component.wx.model.a aVar = this.j;
            if (viewGroupE != null) {
                aVar.a(e().getContext());
            } else {
                aVar.a(com.mbridge.msdk.foundation.controller.c.n().d());
            }
        } else {
            b(0, "400001", "WXInfo is empty");
        }
        a("907003", (HashMap<String, Object>) null);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        com.mbridge.msdk.config.component.wx.model.a aVar = this.j;
        if (aVar != null) {
            arrayList.addAll(a(aVar.b(), this.j.e(), this.j.c(), this.j.d(), this.j.a()));
        }
        return arrayList;
    }

    private void b(int i2, String str, String str2) {
        a(a(a(i2, str, str2)));
    }

    private b a(int i2, String str, String str2) {
        HashMap map = new HashMap();
        map.put(c.c("500"), String.valueOf(i2));
        if (i2 == 0) {
            map.put(c.c("code"), str);
            map.put(c.c("reason"), str2);
        }
        return b("907002", map);
    }
}
