package defpackage;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sl4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ sl4(boolean z, PrivacySettingsDetailActivity privacySettingsDetailActivity) {
        this.a = 1;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(z);
            case 1:
                String str = z ? "turn_on" : "turn_off";
                int i3 = PrivacySettingsDetailActivity.F;
                LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
                linkedHashMapN.put("_page_name", "privacy_setting_detail");
                lt8.a.I("m_custom_event", "browsing_history_setting", linkedHashMapN);
                return Unit.a;
            case 2:
                return WebViewAdPlayer.sendFocusChange$lambda$18(z);
            case 3:
                return WebViewAdPlayer.sendVisibilityChange$lambda$17(z);
            case 4:
                return WebViewAdPlayer.sendMuteChange$lambda$16(z);
            default:
                if (!z) {
                    r.c();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ sl4(boolean z, int i2) {
        this.a = i2;
        this.b = z;
    }
}
