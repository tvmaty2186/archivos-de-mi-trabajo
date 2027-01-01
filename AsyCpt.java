package com.mbridge.msdk.config.component.asy;

import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import defpackage.z4;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class AsyCpt extends com.mbridge.msdk.config.component.base.a {
    private String g = "";

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        b(a("923002", (Map<String, Object>) new HashMap()));
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        Object obj = map.get(c.c("207"));
        if (obj != null) {
            this.g = String.valueOf(obj);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        b bVarB = b("923001", new HashMap());
        a.a(this.g, new z4(this, 15));
        return a(bVarB, b("923003", new HashMap()));
    }
}
