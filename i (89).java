package com.newleaf.app.android.victor.ad;

import android.os.Handler;
import android.util.SparseArray;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJPlacement;
import defpackage.a0b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.pc7;
import defpackage.qub;
import defpackage.rc7;
import defpackage.rea;
import defpackage.xw5;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public final a0b c;
    public boolean a = false;
    public boolean b = false;
    public pc7 d = null;
    public TJPlacement e = null;
    public xw5 f = null;

    public i(a0b a0bVar) {
        this.c = a0bVar;
    }

    public final void a() {
        SparseArray sparseArray = rc7.a;
        xw5 xw5Var = this.f;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        xw5 xw5Var2 = this.f;
        if (xw5Var2 != null) {
            xw5Var2.show();
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new OfferWallManager$requestTapjoyChange$2(this, null), new OfferWallManager$requestTapjoyChange$3(this, null));
    }

    public final void b(boolean z) {
        Handler mainHandler;
        pc7 pc7Var = this.d;
        if (pc7Var != null && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
            mainHandler.removeCallbacks(pc7Var);
        }
        Handler mainHandler2 = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler2 != null) {
            mainHandler2.post(new pc7(this, z));
        }
    }

    public final void c() {
        if (this.b) {
            xw5 xw5Var = this.f;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            String strO = ji1.w(AppConfig.INSTANCE.getApplication()) ? ji1.o(R.string.common_load_fail_data_error) : ji1.o(R.string.common_load_fail_network_error);
            rea.j(strO);
            lt8.a.c1("main_scene", (3 & 2) != 0 ? "earn_rewards" : "discover", strO + "###tapjoy_task");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.a == iVar.a && this.b == iVar.b && this.c == iVar.c && Intrinsics.b(this.d, iVar.d) && Intrinsics.b(this.e, iVar.e) && Intrinsics.b(this.f, iVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + qub.a(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31;
        pc7 pc7Var = this.d;
        int iHashCode2 = (iHashCode + (pc7Var == null ? 0 : pc7Var.hashCode())) * 31;
        TJPlacement tJPlacement = this.e;
        int iHashCode3 = (iHashCode2 + (tJPlacement == null ? 0 : tJPlacement.hashCode())) * 31;
        xw5 xw5Var = this.f;
        return iHashCode3 + (xw5Var != null ? xw5Var.hashCode() : 0);
    }

    public final String toString() {
        return "ListenerData(isDismiss=" + this.a + ", showContent=" + this.b + ", listener=" + this.c + ", runnable=" + this.d + ", placement=" + this.e + ", loadingDialog=" + this.f + ")";
    }
}
