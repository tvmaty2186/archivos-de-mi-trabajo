package com.newleaf.app.android.victor.login.phone.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.dv9;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.wd0;
import defpackage.xxa;
import defpackage.yt9;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public static final /* synthetic */ int q = 0;
    public yt9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2135i;
    public final mr6 j;
    public final mr6 k;
    public final mr6 l;
    public String m;
    public String n;
    public String o;
    public OtpPhoneLoginConfig p;

    static {
        new Regex("[0-9]{11}");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public a() {
        int iIntValue;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null) {
            int sms_send_count_down = userInfoB.getSms_send_count_down();
            Integer numValueOf = sms_send_count_down <= 0 ? null : Integer.valueOf(sms_send_count_down);
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 60;
            }
        } else {
            iIntValue = 60;
        }
        this.f2134h = iIntValue;
        this.f2135i = new mr6();
        this.j = new mr6();
        this.k = new mr6();
        this.l = new mr6();
        this.m = "";
        this.n = "";
        this.o = "other";
    }

    public static boolean l(String str) {
        if (str.length() == 6) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (Character.isDigit(str.charAt(i2))) {
                }
            }
            return true;
        }
        return false;
    }

    public static void n(String str, String str2, String str3, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_action", str);
        linkedHashMapP.put("_scene_name", str2);
        linkedHashMapP.put("_page_name", "phone_setting");
        linkedHashMapP.put("sub_page", str3);
        linkedHashMapP.put("phone", str4);
        linkedHashMapP.put("_err_code", str5);
        linkedHashMapP.put("_err_info", str6);
        lt8.a.I("m_custom_event", "phone_setting_page", linkedHashMapP);
    }

    public static /* synthetic */ void o(a aVar, String str, String str2, String str3, String str4, int i2) {
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        aVar.getClass();
        n(str, str2, str3, str4, null, null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        yt9 yt9Var = this.g;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.g = null;
    }

    public abstract int j();

    public final void k(String str, String str2, String str3) {
        str3.getClass();
        this.l.postValue(UIStatus.STATE_SHOW_LOADING);
        h("api/video/user/sendSmsCode", new wd0(this, 1, str3, str2), new BasePhoneLoginViewModel$getSmsCode$2(str, str2, this, str3, null));
    }

    public final boolean m(String str, String str2) {
        Regex numberRegex;
        str2.getClass();
        OtpPhoneLoginConfig otpPhoneLoginConfig = this.p;
        if (otpPhoneLoginConfig != null && str != null && !StringsKt.V(str)) {
            String phone_dial_code = otpPhoneLoginConfig.getPhone_dial_code();
            if (Intrinsics.b(str, phone_dial_code != null ? StringsKt.x0(phone_dial_code).toString() : null) && (numberRegex = otpPhoneLoginConfig.getNumberRegex()) != null && numberRegex.matches(str2)) {
                return true;
            }
        }
        return false;
    }
}
