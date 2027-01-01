package defpackage;

import android.content.Intent;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.google.android.ump.UserMessagingPlatform;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;
import com.newleaf.app.android.victor.report.kissreport.c;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hg9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingGroupActivityV2 b;

    public /* synthetic */ hg9(SettingGroupActivityV2 settingGroupActivityV2, int i2) {
        this.a = i2;
        this.b = settingGroupActivityV2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SettingGroupActivityV2 settingGroupActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = SettingGroupActivityV2.H;
                c.i0(lt8.a, "confirm", "bound_change", "main_scene", settingGroupActivityV2.H(), null, 48);
                Intent intent = new Intent(settingGroupActivityV2, (Class<?>) BindEmailActivityV3.class);
                intent.putExtra("fromPage", "from_change_bind_email");
                intent.putExtra("scene", "setting");
                settingGroupActivityV2.startActivity(intent.putExtra("_pre_page_name", settingGroupActivityV2.H()));
                break;
            case 1:
                SettingGroupActivityV2.I("terms_service_click");
                WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                webPageConfig.setPageTitle(settingGroupActivityV2.getString(R.string.terms_of_service));
                webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                Unit unit = Unit.a;
                Intent intent2 = new Intent(settingGroupActivityV2, (Class<?>) WebActivity.class);
                intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                settingGroupActivityV2.startActivity(intent2);
                break;
            case 2:
                SettingGroupActivityV2.I("privacy_policy_click");
                WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                webPageConfig2.setPageTitle(settingGroupActivityV2.getString(R.string.privacy_policy));
                webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                Unit unit2 = Unit.a;
                Intent intent3 = new Intent(settingGroupActivityV2, (Class<?>) WebActivity.class);
                intent3.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                settingGroupActivityV2.startActivity(intent3);
                break;
            case 3:
                int i4 = SettingGroupActivityV2.H;
                settingGroupActivityV2.finish();
                break;
            case 4:
                SettingGroupActivityV2.I("privacy_setting_click");
                settingGroupActivityV2.startActivity(new Intent(settingGroupActivityV2, (Class<?>) PrivacySettingsDetailActivity.class).putExtra("_pre_page_name", settingGroupActivityV2.H()));
                break;
            default:
                SettingGroupActivityV2.I("ad_setting_click");
                AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                    CmsAdSdk.INSTANCE.showUmpPrivacyOptionsForm(settingGroupActivityV2);
                } else {
                    wg.c.h();
                    UserMessagingPlatform.showPrivacyOptionsForm(settingGroupActivityV2, new ig9(0));
                }
                break;
        }
        return Unit.a;
    }
}
