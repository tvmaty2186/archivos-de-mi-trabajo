package com.bytedance.sdk.openadsdk.activity.single;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.rmf;
import com.bytedance.sdk.openadsdk.core.syc;
import defpackage.do3;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, com.bytedance.sdk.openadsdk.core.dj.ul.ycx> dj = do3.o();
    private rmf sya;
    tn ycx = null;
    private Intent zb;

    private void lud() {
        int intExtra = this.zb.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            if (this.ycx == null) {
                this.ycx = av.ycx().ycx(av.ycx(this.zb));
            }
            tn tnVar = this.ycx;
            if (tnVar == null) {
                finish();
            } else {
                ycx(tnVar.pks(), com.bytedance.sdk.openadsdk.tool.ycx.ycx(this.ycx.hti()), this.zb.getStringExtra("closed_listener_key"), this.ycx);
            }
        }
    }

    private void sya() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public static void ycx(tn tnVar, String str, com.bytedance.sdk.openadsdk.core.dj.ul.ycx ycxVar) {
        if (tnVar == null) {
            return;
        }
        Intent intent = new Intent(pmi.ycx(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("closed_listener_key", str);
        intent.putExtra("meta_index", av.ycx().ycx(tnVar));
        if (ycxVar != null) {
            dj.put(str, ycxVar);
        }
        com.bytedance.sdk.component.utils.zb.ycx(pmi.ycx(), intent, null);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!syc.lud()) {
            finish();
            return;
        }
        sya();
        this.zb = getIntent();
        if (pmi.ycx() == null) {
            pmi.zb(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rmf rmfVar = this.sya;
        if (rmfVar != null) {
            rmfVar.zb();
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (pmi.ycx() == null) {
            pmi.zb(this);
        }
        setIntent(intent);
        this.zb = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rmf rmfVar = this.sya;
        if ((rmfVar == null || ((com.bytedance.sdk.openadsdk.sya.sya) rmfVar).ycx == null || !((com.bytedance.sdk.openadsdk.sya.sya) rmfVar).ycx.isShowing()) && this.zb != null) {
            lud();
        }
    }

    public static void ycx(tn tnVar, String str) {
        ycx(tnVar, str, null);
    }

    private void ycx(String str, String str2, final String str3, tn tnVar) {
        if (str2 != null && str != null && this.sya == null) {
            com.bytedance.sdk.openadsdk.sya.sya syaVar = new com.bytedance.sdk.openadsdk.sya.sya(this, str, com.bytedance.sdk.openadsdk.tool.ycx.ycx(str2), tnVar);
            this.sya = syaVar;
            syaVar.ycx(new rmf.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.rmf.ycx
                public void ycx(int i2, String str4) {
                    com.bytedance.sdk.openadsdk.core.dj.ul.ycx ycxVarLud;
                    if (TTDelegateActivity.dj != null && TTDelegateActivity.dj.size() > 0 && !TextUtils.isEmpty(str3)) {
                        com.bytedance.sdk.openadsdk.core.dj.ul.ycx ycxVar = (com.bytedance.sdk.openadsdk.core.dj.ul.ycx) TTDelegateActivity.dj.get(str3);
                        if (ycxVar != null) {
                            ycxVar.ycx();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (ycxVarLud = jc.zb().lud(str3)) != null) {
                        ycxVarLud.ycx();
                        jc.zb().lt(str3);
                    }
                    TTDelegateActivity.this.ycx(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.rmf.ycx
                public void ycx() {
                    if (!((com.bytedance.sdk.openadsdk.sya.sya) TTDelegateActivity.this.sya).sya()) {
                        TTDelegateActivity.this.ycx(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.sya.sya) TTDelegateActivity.this.sya).ycx(false);
                }
            });
        }
        rmf rmfVar = this.sya;
        if (rmfVar != null) {
            rmfVar.ycx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str) {
        Map<String, com.bytedance.sdk.openadsdk.core.dj.ul.ycx> map = dj;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (com.bytedance.sdk.component.utils.syc.sya()) {
            map.size();
        }
    }
}
