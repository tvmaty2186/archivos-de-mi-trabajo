package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2082jn {
    public static InterfaceC1709df A00(Context context, InterfaceC2166lC interfaceC2166lC) {
        return A01(context, interfaceC2166lC, null);
    }

    public static InterfaceC1709df A01(Context context, InterfaceC2166lC interfaceC2166lC, String str) {
        C1026Hh sdkContext = A09(context);
        InterfaceC1713dj interfaceC1713djA8n = interfaceC2166lC.A8n(sdkContext);
        if (interfaceC1713djA8n != null) {
            return str != null ? interfaceC1713djA8n.ADD(str) : interfaceC1713djA8n.ADC();
        }
        return new C1166Mx();
    }

    public static C1027Hi A02(Activity activity) {
        return new C1027Hi(activity, (InterfaceC2166lC) A0A(), A00(activity, A0A()));
    }

    public static C1027Hi A03(Context context) {
        return new C1027Hi(context, A0A(), new C1166Mx());
    }

    public static C1027Hi A04(Context context) {
        if (C2272mv.A0v(context)) {
            return new C1027Hi(context, A0A(), A00(context, A0A()));
        }
        return A03(context);
    }

    public static C1027Hi A05(Context context, String str) {
        InterfaceC1709df interfaceC1709dfA01 = A01(context, A0A(), str);
        interfaceC1709dfA01.AKl(1000);
        return new C1027Hi(context, A0A(), interfaceC1709dfA01);
    }

    public static C1027Hi A06(Context context, String str) {
        return new C1027Hi(context, A0A(), A01(context, A0A(), str));
    }

    public static C1027Hi A07(Context context, String str) {
        return new C1027Hi(context, A0A(), A01(context, A0A(), str));
    }

    public static C7D A08(Context context) {
        return new C7D(context, A0A(), A0A().A8n(A09(context)));
    }

    public static C1026Hh A09(Context context) {
        return new C1026Hh(context, A0A());
    }

    public static synchronized HG A0A() {
        return HG.A02();
    }
}
