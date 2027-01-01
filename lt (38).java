package com.bytedance.sdk.openadsdk.core.xkz;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    final Set<Pair<View, FriendlyObstructionPurpose>> ycx = new HashSet();
    private ul zb;

    private lt() {
        lud.ycx(pmi.ycx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fby() {
        ul ulVar = this.zb;
        if (ulVar != null) {
            try {
                ulVar.sya();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "XuAppgaves6PRP5TghSy", 241);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() {
        if (this.zb != null) {
            try {
                ycx((View) null, (FriendlyObstructionPurpose) null);
                this.zb.zb();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "SPoshxePbNSTQ9hTpR+uLUk=", 159);
            }
        }
    }

    private Handler lud() {
        return com.bytedance.sdk.component.utils.jw.zb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ul() {
        ul ulVar = this.zb;
        if (ulVar != null) {
            try {
                ulVar.dj();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "T/wslgiVZNeST8ROhR6uAVXgKIc=", 212);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(View view, Set<jc> set, tn tnVar) {
        try {
            if (this.zb == null) {
                this.zb = fby.ycx(view, set);
                if (tnVar.wnd()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, tnVar.lud(), "track_create", (JSONObject) null);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "WPwolBe5X86ET9huiQKzIVTgBJsNuXs=", 128);
            htf.sya("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put("message", th.getMessage());
            lud.ycx(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(WebView webView) {
        try {
            if (this.zb == null) {
                this.zb = fby.ycx(webView);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "WPwolBe5XsKCfN5YmyKlO0jnIpsqsmfCkg==", 80);
            htf.sya("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put("message", th.getMessage());
            lud.ycx(map);
        }
    }

    public void dj() {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            fby();
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.7
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.fby();
                }
            });
        }
    }

    public void sya() {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            ul();
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.6
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.ul();
                }
            });
        }
    }

    public void zb() {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            lt();
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.4
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.lt();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(boolean z, float f) {
        if (this.zb != null) {
            try {
                ycx((View) null, (FriendlyObstructionPurpose) null);
                this.zb.ycx(z, f);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "SPoshxeKYMOFReRYnwKpJ1XHI5sGrg==", 186);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        ul ulVar = this.zb;
        try {
            if (ulVar == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.ycx.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                ulVar.ycx(view, friendlyObstructionPurpose);
            }
            if (this.ycx.size() > 0) {
                ulVar.ycx(this.ycx);
                this.ycx.clear();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "SesqnBCobNWmWN5YghWsMXTsPoERqWrTiUXZdIIfpTo=", 284);
        }
    }

    public void zb(long j, boolean z) {
        ul ulVar = this.zb;
        if (ulVar != null) {
            try {
                ulVar.ycx(j / 1000.0f, z);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "VOAbnAe5ZveST8dcnhSkAVXgKIc=", Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(boolean z) {
        ul ulVar = this.zb;
        if (ulVar != null) {
            try {
                ulVar.ycx(z);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "SOs5uBaobO6ORNJP", 336);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(int i2) {
        ul ulVar = this.zb;
        if (ulVar != null) {
            try {
                ulVar.zb(i2);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5uiQKzIVTgAJQNvW7Ckg==", "U+8jkQ+5X86ET9h4mhSuPHLgI5AR", 362);
            }
        }
    }

    public static lt ycx() {
        return new lt();
    }

    public void ycx(final WebView webView) {
        if (webView == null || this.zb != null) {
            return;
        }
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(webView);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.1
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(webView);
                }
            });
        }
    }

    public void ycx(final View view, final tn tnVar) {
        if (this.zb != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = tnVar.qye();
        final Set<jc> setZb = djVarQye != null ? djVarQye.zb() : null;
        if (view == null || setZb == null) {
            return;
        }
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            ycx(view, setZb, tnVar);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.3
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.ycx(view, (Set<jc>) setZb, tnVar);
                }
            });
        }
    }

    public void ycx(final boolean z, final float f) {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(z, f);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.5
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(z, f);
                }
            });
        }
    }

    public void ycx(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(view, friendlyObstructionPurpose);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.8
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    public void ycx(final long j, final boolean z) {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(j, z);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.9
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(j, z);
                }
            });
        }
    }

    public void ycx(final boolean z) {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(z);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.10
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(z);
                }
            });
        }
    }

    public void ycx(final int i2) {
        if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            zb(i2);
        } else {
            lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.lt.2
                @Override // java.lang.Runnable
                public void run() {
                    lt.this.zb(i2);
                }
            });
        }
    }
}
