package com.mbridge.msdk.config.component.inner;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class InnerCpt extends a {
    public final String g = "InnerCpt";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f1216h = "700001";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.mbridge.msdk.config.component.inner.model.a f1217i;

    private List<b> a(Context context, String str, String str2, Map<String, Object> map) {
        String message;
        Intent intent;
        boolean z = false;
        try {
            message = "";
            if (!TextUtils.isEmpty(str)) {
                Uri uri = Uri.parse(str);
                String scheme = uri.getScheme();
                if (!TextUtils.isEmpty(scheme) && scheme.equals("intent")) {
                    intent = Intent.parseUri(str, 1);
                } else if (TextUtils.isEmpty(scheme) || !scheme.equals("android-app")) {
                    intent = new Intent("android.intent.action.VIEW", uri);
                    intent.setData(uri);
                } else {
                    intent = Intent.parseUri(str, 2);
                }
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.f1217i.b().entrySet()) {
                        intent.putExtra(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
                if (intent != null) {
                    intent.setComponent(null);
                    intent.setSelector(null);
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setPackage(str2);
                    }
                    if (context instanceof Activity) {
                        context.startActivity(intent);
                    } else {
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    }
                    z = true;
                }
            }
        } catch (Throwable th) {
            q0.b("InnerCpt", th.getMessage(), th);
            message = th.getMessage();
        }
        return a(a(z, message));
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "901001";
        this.f1217i = new com.mbridge.msdk.config.component.inner.model.a(map);
        ViewGroup viewGroupE = e();
        com.mbridge.msdk.config.component.inner.model.a aVar = this.f1217i;
        if (viewGroupE != null) {
            aVar.a(e().getContext());
        } else {
            aVar.a(c.n().d());
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        if (!this.f1217i.f().equals(com.mbridge.msdk.config.component.common.util.c.c("336"))) {
            return arrayList;
        }
        String strC = this.f1217i.c();
        if (!TextUtils.isEmpty(strC) && strC.equals(com.mbridge.msdk.config.component.common.util.c.c("339"))) {
            arrayList.addAll(f());
        }
        arrayList.addAll(a(b("901006", null)));
        return arrayList;
    }

    public List<b> f() {
        com.mbridge.msdk.config.component.inner.model.a aVar = this.f1217i;
        return aVar != null ? a(aVar.a(), this.f1217i.d(), this.f1217i.e(), this.f1217i.b()) : new ArrayList();
    }

    private b a(boolean z, String str) {
        HashMap map = new HashMap();
        map.put(com.mbridge.msdk.config.component.common.util.c.c("500"), String.valueOf(z ? 1 : 0));
        if (!z) {
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), "700001");
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), str);
        }
        return b("901005", map);
    }
}
