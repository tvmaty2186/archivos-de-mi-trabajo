package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.component.reward.sya.ul;
import com.bytedance.sdk.openadsdk.core.lt.sya;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.lt.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTRewardWebActivity extends TTUnifyWebActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTUnifyWebActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void finish() {
        if (((TTUnifyWebActivity) this).dj != null) {
            zb.ycx().ycx("videoForceBreak", this.lud);
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar = ((TTUnifyWebActivity) this).dj;
        if (zbVar instanceof ul) {
            zbVar.wie();
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTUnifyWebActivity
    public com.bytedance.sdk.openadsdk.component.reward.sya.zb ycx(Activity activity, Context context, tn tnVar, String str, sya syaVar, String str2, boolean z) {
        return new ul(activity, context, tnVar, str, syaVar, str2, z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTUnifyWebActivity
    public void zb() {
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTUnifyWebActivity
    public boolean ycx() {
        return true;
    }
}
