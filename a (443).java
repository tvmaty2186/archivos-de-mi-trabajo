package com.newleaf.app.android.victor.profile.setting.v2;

import android.text.TextUtils;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.bean.UgcCreatorPermanentConfig;
import com.newleaf.app.android.victor.manager.k;
import defpackage.ki1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingActivityV2 b;

    public /* synthetic */ a(SettingActivityV2 settingActivityV2, int i2) {
        this.a = i2;
        this.b = settingActivityV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String h5Url;
        int i2 = this.a;
        SettingActivityV2 settingActivityV2 = this.b;
        switch (i2) {
            case 0:
                if (!TextUtils.equals(settingActivityV2.H, "0M") && !TextUtils.equals(settingActivityV2.H, "0.00M")) {
                    ki1.C(b.a(settingActivityV2), null, null, new SettingActivityV2$showClearCacheDialog$1$1$1(settingActivityV2, null), 3);
                }
                break;
            default:
                int i3 = SettingActivityV2.J;
                UgcCreatorPermanentConfig ugcCreatorPermanentCfg = k.k.r().getUgcCreatorPermanentCfg();
                if (ugcCreatorPermanentCfg != null && (h5Url = ugcCreatorPermanentCfg.getH5Url()) != null && !StringsKt.V(h5Url)) {
                    SettingActivityV2.I("creator_center_click");
                    ki1.C(b.a(settingActivityV2), null, null, new SettingActivityV2$openCreatorCenter$1(ugcCreatorPermanentCfg, settingActivityV2, null), 3);
                }
                break;
        }
        return Unit.a;
    }
}
