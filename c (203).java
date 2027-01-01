package com.newleaf.app.android.victor.login.phone.viewmodel;

import android.os.Build;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.google.android.gms.common.Scopes;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.manager.l;
import defpackage.gx;
import defpackage.ji1;
import defpackage.js1;
import defpackage.mr6;
import defpackage.os6;
import defpackage.r32;
import defpackage.t97;
import defpackage.xxa;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends a {
    public static final /* synthetic */ int t = 0;
    public final String r = "PhoneLoginViewModel";
    public final mr6 s = new mr6();

    @Override // com.newleaf.app.android.victor.login.phone.viewmodel.a
    public final int j() {
        return 0;
    }

    public final void p(String str, String str2, String str3) {
        String strI = js1.i(str, "@", str2);
        HashMap map = new HashMap();
        l lVar = xxa.a;
        map.put("uname", "");
        map.put("sid", "7");
        map.put(Scopes.OPEN_ID, "");
        map.put("dev_model", gx.h());
        String strE = lVar.E();
        if (strE == null) {
            strE = "";
        }
        map.put("pic", strE);
        String strQ0 = lVar.q0();
        map.put("email", strQ0 != null ? strQ0 : "");
        map.put("network_operator", r32.u());
        map.put("login_mode", "2");
        map.put("time_zone", ji1.q());
        map.put("phone", strI);
        map.put("sms_code", str3);
        int[] iArrT = r32.t(os6.a.d());
        map.put("_cpu_hertz", String.valueOf(r32.m() / 1024));
        map.put("_device_rom", String.valueOf(((r32.x() / 1024) / 1024) / 1024));
        map.put("_device_ram", gx.d());
        map.put("_device_screen_h", String.valueOf(iArrT[1]));
        map.put("_device_screen_w", String.valueOf(iArrT[0]));
        map.put(TrackingParamKeys.OS_VERSION, Build.VERSION.RELEASE);
        this.l.postValue(UIStatus.STATE_SHOW_LOADING);
        h("api/video/user/userLogin", new t97(7, this, str2), new PhoneLoginViewModel$startLogin$2(map, this, str2, null));
    }
}
