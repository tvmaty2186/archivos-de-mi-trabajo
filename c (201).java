package com.newleaf.app.android.victor.cmsrn.engine;

import android.os.SystemClock;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import defpackage.abc;
import defpackage.au0;
import defpackage.ds5;
import defpackage.e92;
import defpackage.ki1;
import defpackage.yzb;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements e92 {
    public final f0 a;
    public volatile long c;
    public volatile long d;
    public volatile String f;
    public final f0 b = abc.d(null);
    public final f0 e = abc.d(Boolean.FALSE);

    public c(CMSReactActivity cMSReactActivity, f0 f0Var) {
        this.a = f0Var;
        cMSReactActivity.getLifecycle().a(this);
        ki1.C(androidx.lifecycle.b.a(cMSReactActivity), null, null, new EnginePageMetricsTracker$1(this, null), 3);
        ki1.C(androidx.lifecycle.b.a(cMSReactActivity), null, null, new EnginePageMetricsTracker$2(this, null), 3);
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        au0 au0Var;
        ds5Var.getClass();
        if (((Boolean) this.e.getValue()).booleanValue() && (au0Var = (au0) this.b.getValue()) != null) {
            boolean zBooleanValue = ((Boolean) this.a.getValue()).booleanValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)));
            linkedHashMap.put("success", Integer.valueOf(zBooleanValue ? 1 : 0));
            if (!zBooleanValue) {
                String str = this.f;
                if (str == null) {
                    str = "RENDER_INCOMPLETE";
                }
                linkedHashMap.put(ErrorResponseData.JSON_ERROR_CODE, str);
                linkedHashMap.put("waitMs", Long.valueOf(SystemClock.elapsedRealtime() - this.c));
            }
            yzb.F("rn_first_screen_render", linkedHashMap);
        }
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        Boolean bool = Boolean.TRUE;
        f0 f0Var = this.e;
        f0Var.getClass();
        f0Var.k(null, bool);
    }
}
