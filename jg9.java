package defpackage;

import android.content.Intent;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.profile.activateVip.AisChangePhoneNumberActivity;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jg9 implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ SettingGroupActivityV2 c;

    public /* synthetic */ jg9(SettingGroupActivityV2 settingGroupActivityV2, String str) {
        this.c = settingGroupActivityV2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SettingGroupActivityV2 settingGroupActivityV2 = this.c;
        String str = this.b;
        switch (i2) {
            case 0:
                SettingGroupActivityV2.I("phone_reset_click");
                if (str == null || str.length() == 0) {
                    String strH = settingGroupActivityV2.H();
                    Intent intent = new Intent(settingGroupActivityV2, (Class<?>) BindPhoneActivity.class);
                    intent.putExtra("_pre_page_name", strH);
                    intent.putExtra("sceneName", "main_scene");
                    intent.putExtra("page_type", (Serializable) 1);
                    settingGroupActivityV2.startActivity(intent);
                } else {
                    String strH2 = settingGroupActivityV2.H();
                    Intent intent2 = new Intent(settingGroupActivityV2, (Class<?>) AisChangePhoneNumberActivity.class);
                    intent2.putExtra("_pre_page_name", strH2);
                    settingGroupActivityV2.startActivity(intent2);
                }
                break;
            default:
                int i3 = SettingGroupActivityV2.H;
                if (str == null || str.length() == 0) {
                    SettingGroupActivityV2.I("bind_email");
                    Intent intent3 = new Intent(settingGroupActivityV2, (Class<?>) BindEmailActivityV3.class);
                    intent3.putExtra("fromPage", "from_bind_email");
                    intent3.putExtra("scene", "setting");
                    settingGroupActivityV2.startActivity(intent3.putExtra("_pre_page_name", settingGroupActivityV2.H()));
                } else {
                    SettingGroupActivityV2.I("change_bind_email");
                    int i4 = t31.m;
                    t31 t31Var = new t31(settingGroupActivityV2, str, settingGroupActivityV2.H());
                    t31Var.show();
                    t31Var.l = new hg9(settingGroupActivityV2, 0);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jg9(String str, SettingGroupActivityV2 settingGroupActivityV2) {
        this.b = str;
        this.c = settingGroupActivityV2;
    }
}
