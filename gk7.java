package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gk7 implements PAGSdk.PAGInitCallback {
    public static gk7 f;
    public boolean a = false;
    public boolean b = false;
    public final ArrayList c = new ArrayList();
    public final pk7 d = new pk7();
    public final ek7 e = new ek7();

    public final void a(Context context, String str, fk7 fk7Var) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorO = gf8.o(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            adErrorO.toString();
            fk7Var.b(adErrorO);
            return;
        }
        boolean z = this.a;
        ArrayList arrayList = this.c;
        if (z) {
            arrayList.add(fk7Var);
            return;
        }
        if (this.b) {
            fk7Var.a();
            return;
        }
        this.a = true;
        arrayList.add(fk7Var);
        this.e.getClass();
        PAGConfig pAGConfigBuild = new PAGConfig.Builder().appId(str).setAdxId("207").setUserData("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"8.2.0.4.0\"}]").build();
        this.d.getClass();
        PAGSdk.init(context, pAGConfigBuild, this);
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void fail(int i2, String str) {
        int i3 = 0;
        this.a = false;
        this.b = false;
        AdError adErrorQ = gf8.q(i2, str);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((fk7) obj).b(adErrorQ);
        }
        arrayList.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void success() {
        int i2 = 0;
        this.a = false;
        this.b = true;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((fk7) obj).a();
        }
        arrayList.clear();
    }
}
