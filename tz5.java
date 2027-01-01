package defpackage;

import android.content.Intent;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.tiktok.open.sdk.auth.AuthApi;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tz5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoginNewActivity b;

    public /* synthetic */ tz5(LoginNewActivity loginNewActivity, int i2) {
        this.a = i2;
        this.b = loginNewActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        LoginNewActivity loginNewActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = LoginNewActivity.L;
                loginNewActivity.R();
                return Unit.a;
            case 1:
                int i4 = LoginNewActivity.L;
                WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                webPageConfig.setPageTitle(loginNewActivity.getString(R.string.terms_of_service));
                webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                Unit unit = Unit.a;
                Intent intent = new Intent(loginNewActivity, (Class<?>) WebActivity.class);
                intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                loginNewActivity.startActivity(intent);
                return Unit.a;
            case 2:
                int i5 = LoginNewActivity.L;
                WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                webPageConfig2.setPageTitle(loginNewActivity.getString(R.string.privacy_policy));
                webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                Unit unit2 = Unit.a;
                Intent intent2 = new Intent(loginNewActivity, (Class<?>) WebActivity.class);
                intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                loginNewActivity.startActivity(intent2);
                return Unit.a;
            case 3:
                int i6 = LoginNewActivity.L;
                return new xw5(loginNewActivity);
            case 4:
                int i7 = LoginNewActivity.L;
                return new AuthApi(loginNewActivity);
            case 5:
                int i8 = LoginNewActivity.L;
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_CANCEL).post("");
                loginNewActivity.finish();
                return Unit.a;
            case 6:
                int i9 = LoginNewActivity.L;
                loginNewActivity.Q();
                return Unit.a;
            case 7:
                int i10 = LoginNewActivity.L;
                loginNewActivity.P();
                return Unit.a;
            case 8:
                int i11 = LoginNewActivity.L;
                loginNewActivity.S();
                return Unit.a;
            default:
                int i12 = LoginNewActivity.L;
                loginNewActivity.O();
                return Unit.a;
        }
    }
}
