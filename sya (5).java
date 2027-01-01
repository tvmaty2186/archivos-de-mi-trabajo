package com.bytedance.sdk.openadsdk.sya;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.rmf;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements rmf {
    private boolean dj;
    private rmf.ycx lud;
    private dj sya;
    public ok ycx;
    private final Context zb;

    public sya(Context context, String str, List<FilterWord> list, tn tnVar) {
        this.zb = context;
        ycx(str, list, tnVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        Context context = this.zb;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.ycx.isShowing()) {
            return;
        }
        this.ycx.show();
    }

    private void ycx(String str, List<FilterWord> list, tn tnVar) {
        this.sya = new dj(this.zb, str, list);
        ok okVar = new ok(this.zb, this.sya.getDislikeManager());
        this.ycx = okVar;
        okVar.ycx(tnVar);
        this.ycx.ycx(new ok.ycx() { // from class: com.bytedance.sdk.openadsdk.sya.sya.1
            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void sya() {
                sya.this.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void ycx(int i2, FilterWord filterWord, String str2) {
                sya.this.sya.onSuggestionSubmit(str2);
                sya.this.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void zb() {
                sya.this.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void ycx() {
            }
        });
        this.sya.ycx(new dj.ycx() { // from class: com.bytedance.sdk.openadsdk.sya.sya.2
            @Override // com.bytedance.sdk.openadsdk.sya.dj.ycx
            public void ycx(int i2, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && sya.this.lud != null) {
                        sya.this.lud.ycx(i2, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyRS5Sg=", "b9oMkSe1esuJQdJ0gQGsbAk=", "VOAJnBCwYMyFedJRiRK0LV8=", 108);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.sya.dj.ycx
            public void zb() {
                try {
                    if (sya.this.lud != null) {
                        sya.this.lud.ycx();
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyRS5Sg=", "b9oMkSe1esuJQdJ0gQGsbAk=", "VOAJnBCwYMyFbt5OgRizOw==", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
                    htf.ycx("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.sya.dj.ycx
            public void ycx() {
                sya.this.ycx(true);
                if (sya.this.sya != null && sya.this.sya.isShowing()) {
                    sya.this.sya.hide();
                }
                sya.this.dj();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.rmf
    public void zb() {
        dj djVar = this.sya;
        if (djVar != null) {
            djVar.destroy();
        }
    }

    public boolean sya() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rmf
    public void ycx() {
        Context context = this.zb;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.sya.isShowing()) {
            return;
        }
        this.sya.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rmf
    public void ycx(rmf.ycx ycxVar) {
        this.lud = ycxVar;
    }

    public void ycx(boolean z) {
        this.dj = z;
    }
}
