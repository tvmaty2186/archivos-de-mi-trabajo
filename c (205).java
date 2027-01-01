package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import defpackage.dv9;
import defpackage.k63;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.n7;
import defpackage.qo2;
import defpackage.t7;
import defpackage.v10;
import defpackage.y02;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseVMActivity b;

    public /* synthetic */ c(BaseVMActivity baseVMActivity, int i2) {
        this.a = i2;
        this.b = baseVMActivity;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x012b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseVMActivity baseVMActivity = this.b;
        switch (i2) {
            case 0:
                EmailCodeActivity emailCodeActivity = (EmailCodeActivity) baseVMActivity;
                if (!emailCodeActivity.F) {
                    ((n7) emailCodeActivity.C()).s.performClick();
                    ((n7) emailCodeActivity.C()).s.post(new qo2(emailCodeActivity, 8));
                }
                ki1.C(androidx.lifecycle.b.a(emailCodeActivity), null, null, new EmailCodeActivity$initView$2$4$1(emailCodeActivity, null), 3);
                ((k63) emailCodeActivity.D()).j("send_again_click");
                break;
            case 1:
                EmailLoginActivityV2 emailLoginActivityV2 = (EmailLoginActivityV2) baseVMActivity;
                int i3 = EmailLoginActivityV2.F;
                ki1.C(androidx.lifecycle.b.a(emailLoginActivityV2), null, null, new EmailLoginActivityV2$initView$2$3$1(emailLoginActivityV2, null), 3);
                String str = ((com.newleaf.app.android.victor.login.email.e) emailLoginActivityV2.D()).l;
                String str2 = ((com.newleaf.app.android.victor.login.email.e) emailLoginActivityV2.D()).k;
                LinkedHashMap linkedHashMapP = dv9.p(str, str2, "_scene_name", "main_scene");
                linkedHashMapP.put("_page_name", str);
                linkedHashMapP.put("_action", "forget_pwd_click");
                linkedHashMapP.put("sub_page", "enter_pwd");
                linkedHashMapP.put("email", str2);
                lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP);
                break;
            default:
                EmailPasswordSettingActivity emailPasswordSettingActivity = (EmailPasswordSettingActivity) baseVMActivity;
                int i4 = EmailPasswordSettingActivity.F;
                String str3 = ((f) emailPasswordSettingActivity.D()).f2131i;
                if (Intrinsics.b(str3, "from_register")) {
                    String str4 = ((f) emailPasswordSettingActivity.D()).l;
                    String str5 = ((f) emailPasswordSettingActivity.D()).g;
                    LinkedHashMap linkedHashMapP2 = dv9.p(str4, str5, "_scene_name", "main_scene");
                    linkedHashMapP2.put("_page_name", str4);
                    linkedHashMapP2.put("_action", "continue_click");
                    linkedHashMapP2.put("sub_page", "create_account");
                    linkedHashMapP2.put("email", str5);
                    lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP2);
                } else if (Intrinsics.b(str3, "from_forget_password")) {
                    String str6 = ((f) emailPasswordSettingActivity.D()).l;
                    String str7 = ((f) emailPasswordSettingActivity.D()).g;
                    LinkedHashMap linkedHashMapP3 = dv9.p(str6, str7, "_scene_name", "main_scene");
                    linkedHashMapP3.put("_page_name", str6);
                    linkedHashMapP3.put("_action", "continue_click");
                    linkedHashMapP3.put("sub_page", "reset_pwd");
                    linkedHashMapP3.put("email", str7);
                    lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP3);
                } else {
                    String str8 = ((f) emailPasswordSettingActivity.D()).l;
                    String str9 = ((f) emailPasswordSettingActivity.D()).g;
                    String strL = emailPasswordSettingActivity.L();
                    str8.getClass();
                    str9.getClass();
                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", str8);
                    linkedHashMapN.put("_action", "continue_click");
                    linkedHashMapN.put("sub_page", "create_account");
                    linkedHashMapN.put("email", str9);
                    linkedHashMapN.put("entry", strL);
                    lt8.a.I("m_custom_event", "email_bind_page_click", linkedHashMapN);
                }
                boolean zO = emailPasswordSettingActivity.O();
                boolean zN = emailPasswordSettingActivity.N();
                if (zO && zN) {
                    if (emailPasswordSettingActivity.N()) {
                        String strJ = y02.j(((t7) emailPasswordSettingActivity.C()).u);
                        String str10 = ((f) emailPasswordSettingActivity.D()).f2131i;
                        switch (str10.hashCode()) {
                            case -1656774449:
                                if (str10.equals("from_bind_email")) {
                                    ki1.C(androidx.lifecycle.b.a(emailPasswordSettingActivity), null, null, new EmailPasswordSettingActivity$initView$2$3$3(emailPasswordSettingActivity, strJ, null), 3);
                                }
                                break;
                            case -1609748556:
                                if (str10.equals("from_change_bind_email")) {
                                    ki1.C(androidx.lifecycle.b.a(emailPasswordSettingActivity), null, null, new EmailPasswordSettingActivity$initView$2$3$3(emailPasswordSettingActivity, strJ, null), 3);
                                }
                                break;
                            case -469743720:
                                if (str10.equals("from_register")) {
                                    ki1.C(androidx.lifecycle.b.a(emailPasswordSettingActivity), null, null, new EmailPasswordSettingActivity$initView$2$3$1(emailPasswordSettingActivity, strJ, null), 3);
                                }
                                break;
                            case -236274152:
                                if (str10.equals("from_forget_password")) {
                                    ki1.C(androidx.lifecycle.b.a(emailPasswordSettingActivity), null, null, new EmailPasswordSettingActivity$initView$2$3$2(emailPasswordSettingActivity, strJ, null), 3);
                                }
                                break;
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
