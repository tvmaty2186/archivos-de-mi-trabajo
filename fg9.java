package defpackage;

import android.content.Intent;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.profile.about.AboutUsActivity;
import com.newleaf.app.android.victor.profile.language.LanguageActivity;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;
import com.newleaf.app.android.victor.profile.setting.v2.a;
import com.newleaf.app.android.victor.subscribeManage.SubscribeManageActivityV2;
import com.newleaf.app.android.victor.util.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class fg9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingActivityV2 b;

    public /* synthetic */ fg9(SettingActivityV2 settingActivityV2, int i2) {
        this.a = i2;
        this.b = settingActivityV2;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [gg9] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        final int i3 = 0;
        final int i4 = 2;
        final int i5 = 1;
        final SettingActivityV2 settingActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i6 = SettingActivityV2.J;
                ScoringDialog scoringDialog = new ScoringDialog();
                scoringDialog.o = "main_scene";
                scoringDialog.p = "setting";
                scoringDialog.q = "rate_us";
                scoringDialog.r = false;
                w supportFragmentManager = settingActivityV2.getSupportFragmentManager();
                supportFragmentManager.getClass();
                scoringDialog.x(supportFragmentManager);
                return Unit.a;
            case 1:
                SettingActivityV2.I("legal_policies_click");
                settingActivityV2.startActivity(new Intent(settingActivityV2, (Class<?>) SettingGroupActivityV2.class).putExtra("setting_group_type", 3));
                return Unit.a;
            case 2:
                int i7 = SettingActivityV2.J;
                return new xw5(settingActivityV2);
            case 3:
                int i8 = SettingActivityV2.J;
                settingActivityV2.finish();
                return Unit.a;
            case 4:
                int i9 = SettingActivityV2.J;
                ((xw5) settingActivityV2.E.getValue()).show();
                b.n(new Function1() { // from class: gg9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = i4;
                        SettingActivityV2 settingActivityV3 = settingActivityV2;
                        switch (i10) {
                            case 0:
                                v17 v17Var = (v17) obj;
                                int i11 = SettingActivityV2.J;
                                v17Var.getClass();
                                v17Var.a = settingActivityV3.getString(R.string.sign_out);
                                v17Var.b = settingActivityV3.getString(R.string.sign_out_affirm_des);
                                v17Var.c = settingActivityV3.getString(R.string.cancel);
                                v17Var.d = settingActivityV3.getString(R.string.ok);
                                v17Var.f4335h = new ue9(6);
                                v17Var.f = new ue9(7);
                                v17Var.g = new fg9(settingActivityV3, 4);
                                break;
                            case 1:
                                v17 v17Var2 = (v17) obj;
                                int i12 = SettingActivityV2.J;
                                v17Var2.getClass();
                                v17Var2.b = settingActivityV3.getString(R.string.clear_cache_description);
                                v17Var2.c = settingActivityV3.getString(R.string.cancel);
                                v17Var2.d = settingActivityV3.getString(R.string.clear);
                                v17Var2.g = new a(settingActivityV3, 0);
                                break;
                            default:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                int i13 = SettingActivityV2.J;
                                ((xw5) settingActivityV3.E.getValue()).dismiss();
                                if (zBooleanValue) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGOUT_SUCCESS).post(Boolean.TRUE);
                                    settingActivityV3.finish();
                                } else {
                                    rea.g(R.string.no_network_check_network);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                lt8.a.o0("OK_click");
                return Unit.a;
            case 5:
                SettingActivityV2.I("language_click");
                ca caVar = settingActivityV2.I;
                Intent intentPutExtra = new Intent(settingActivityV2, (Class<?>) LanguageActivity.class).putExtra("_pre_page_name", "setting");
                intentPutExtra.getClass();
                caVar.b(intentPutExtra);
                return Unit.a;
            case 6:
                SettingActivityV2.I("sign_out_click");
                new w17(settingActivityV2, new Function1() { // from class: gg9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = i3;
                        SettingActivityV2 settingActivityV3 = settingActivityV2;
                        switch (i10) {
                            case 0:
                                v17 v17Var = (v17) obj;
                                int i11 = SettingActivityV2.J;
                                v17Var.getClass();
                                v17Var.a = settingActivityV3.getString(R.string.sign_out);
                                v17Var.b = settingActivityV3.getString(R.string.sign_out_affirm_des);
                                v17Var.c = settingActivityV3.getString(R.string.cancel);
                                v17Var.d = settingActivityV3.getString(R.string.ok);
                                v17Var.f4335h = new ue9(6);
                                v17Var.f = new ue9(7);
                                v17Var.g = new fg9(settingActivityV3, 4);
                                break;
                            case 1:
                                v17 v17Var2 = (v17) obj;
                                int i12 = SettingActivityV2.J;
                                v17Var2.getClass();
                                v17Var2.b = settingActivityV3.getString(R.string.clear_cache_description);
                                v17Var2.c = settingActivityV3.getString(R.string.cancel);
                                v17Var2.d = settingActivityV3.getString(R.string.clear);
                                v17Var2.g = new a(settingActivityV3, 0);
                                break;
                            default:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                int i13 = SettingActivityV2.J;
                                ((xw5) settingActivityV3.E.getValue()).dismiss();
                                if (zBooleanValue) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGOUT_SUCCESS).post(Boolean.TRUE);
                                    settingActivityV3.finish();
                                } else {
                                    rea.g(R.string.no_network_check_network);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }).show();
                return Unit.a;
            case 7:
                SettingActivityV2.I("drama_preference_click");
                Intent intent = new Intent(settingActivityV2, (Class<?>) PreferencesActivity.class);
                intent.putExtra("_pre_page_name", "setting");
                settingActivityV2.startActivity(intent);
                return Unit.a;
            case 8:
                SettingActivityV2.I("account_manage_click");
                settingActivityV2.startActivity(new Intent(settingActivityV2, (Class<?>) SettingGroupActivityV2.class).putExtra("setting_group_type", 1));
                return Unit.a;
            case 9:
                SettingActivityV2.I("all_sub_management_click");
                Intent intent2 = new Intent(settingActivityV2, (Class<?>) SubscribeManageActivityV2.class);
                intent2.putExtra("_pre_page_name", "setting");
                settingActivityV2.startActivity(intent2);
                return Unit.a;
            case 10:
                SettingActivityV2.I("privacy_ad_settings_click");
                settingActivityV2.startActivity(new Intent(settingActivityV2, (Class<?>) SettingGroupActivityV2.class).putExtra("setting_group_type", 2));
                return Unit.a;
            case 11:
                SettingActivityV2.I("clear_cahce_click");
                new w17(settingActivityV2, new Function1() { // from class: gg9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = i5;
                        SettingActivityV2 settingActivityV3 = settingActivityV2;
                        switch (i10) {
                            case 0:
                                v17 v17Var = (v17) obj;
                                int i11 = SettingActivityV2.J;
                                v17Var.getClass();
                                v17Var.a = settingActivityV3.getString(R.string.sign_out);
                                v17Var.b = settingActivityV3.getString(R.string.sign_out_affirm_des);
                                v17Var.c = settingActivityV3.getString(R.string.cancel);
                                v17Var.d = settingActivityV3.getString(R.string.ok);
                                v17Var.f4335h = new ue9(6);
                                v17Var.f = new ue9(7);
                                v17Var.g = new fg9(settingActivityV3, 4);
                                break;
                            case 1:
                                v17 v17Var2 = (v17) obj;
                                int i12 = SettingActivityV2.J;
                                v17Var2.getClass();
                                v17Var2.b = settingActivityV3.getString(R.string.clear_cache_description);
                                v17Var2.c = settingActivityV3.getString(R.string.cancel);
                                v17Var2.d = settingActivityV3.getString(R.string.clear);
                                v17Var2.g = new a(settingActivityV3, 0);
                                break;
                            default:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                int i13 = SettingActivityV2.J;
                                ((xw5) settingActivityV3.E.getValue()).dismiss();
                                if (zBooleanValue) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGOUT_SUCCESS).post(Boolean.TRUE);
                                    settingActivityV3.finish();
                                } else {
                                    rea.g(R.string.no_network_check_network);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }).show();
                return Unit.a;
            default:
                SettingActivityV2.I("about_us_click");
                Intent intent3 = new Intent(settingActivityV2, (Class<?>) AboutUsActivity.class);
                intent3.putExtra("_pre_page_name", "setting");
                settingActivityV2.startActivity(intent3);
                return Unit.a;
        }
    }
}
