package com.bytedance.sdk.openadsdk.xkz;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.common.jw;
import com.bytedance.sdk.openadsdk.common.wwx;
import com.bytedance.sdk.openadsdk.core.lt.lt;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.thx;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private final Context dj;
    private ycx dy;
    private Bundle ea;
    private boolean fby;
    private lt jc;
    private int jw;
    private ImageView lt;
    private fby lud;
    private boolean ok;
    private boolean ry;
    private RelativeLayout sya;
    private String syc;
    private wwx ul;
    private boolean xkz;
    private final tn ycx;
    private View zb;

    public zb(Context context, tn tnVar, int i2, boolean z, boolean z2, String str) {
        fby fbyVar;
        this.fby = false;
        this.dj = context;
        this.ycx = tnVar;
        this.fby = i2 == 1;
        this.jw = i2;
        this.ry = z;
        this.xkz = z2;
        this.syc = str;
        if (context == null || tnVar == null) {
            return;
        }
        ok();
        if (!this.ok || (fbyVar = this.lud) == null) {
            return;
        }
        dc.ycx((View) fbyVar, 0);
    }

    private void ok() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVarYcx = ycx(this.dj, this.fby);
        this.zb = syaVarYcx;
        this.lud = (fby) syaVarYcx.findViewById(wie.rl);
        this.sya = (RelativeLayout) this.zb.findViewById(wie.nzi);
        wwx wwxVar = new wwx(this.dj, this.sya, this.ycx, this.lud, "iab_".concat(String.valueOf(ycx(this.jw))), this.fby);
        this.ul = wwxVar;
        this.lt = wwxVar.lud();
        this.jc = this.ul.dj();
        ycx ycxVar = this.dy;
        if (ycxVar != null) {
            ycxVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.xkz.zb.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zb.this.ul.dj("onSelectPrivacy");
                    IABLandingPageActivity.ycx(zb.this.dj, zb.this.ycx, zb.this.ycx.lud());
                }
            });
        }
    }

    private com.bytedance.sdk.openadsdk.core.lt.sya ycx(Context context, boolean z) {
        tn tnVar;
        com.bytedance.sdk.openadsdk.core.model.zb zbVarMnf;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar.setBackgroundColor(-1);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        syaVar.addView(relativeLayout, new FrameLayout.LayoutParams(-1, -2));
        jw jwVar = new jw(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        jwVar.setId(wie.nzi);
        relativeLayout.addView(jwVar, layoutParams);
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(this.dj.getApplicationContext());
        fby fbyVar = z ? new fby(mutableContextWrapper, fby.sya.PRIVACY) : ycx(mutableContextWrapper);
        fbyVar.setId(wie.rl);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = dc.zb(mutableContextWrapper, 44.0f);
        syaVar.addView(fbyVar, layoutParams2);
        if (!z && (tnVar = this.ycx) != null && (zbVarMnf = tnVar.mnf()) != null) {
            String strDj = zbVarMnf.dj();
            if (!TextUtils.isEmpty(strDj)) {
                ycx ycxVar = new ycx(mutableContextWrapper);
                this.dy = ycxVar;
                ycxVar.setId(wie.uu);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                this.dy.setPadding(dc.zb(this.dj, 16.0f), dc.zb(this.dj, 16.0f), dc.zb(this.dj, 16.0f), dc.zb(this.dj, 16.0f));
                this.dy.setPrivacyText(strDj);
                layoutParams3.gravity = 80;
                syaVar.addView(this.dy, layoutParams3);
            }
        }
        return syaVar;
    }

    public lt dj() {
        return this.jc;
    }

    public void ea() {
        fby fbyVar = this.lud;
        if (fbyVar != null) {
            if (this.ry && this.jw == 0 && this.ycx != null) {
                String strEa = TextUtils.isEmpty(this.syc) ? this.ycx.ea() : this.syc;
                if (TextUtils.isEmpty(strEa)) {
                    bhi.ycx(this.lud);
                } else {
                    String str = System.identityHashCode(this.ycx) + "_" + strEa;
                    wwx wwxVar = this.ul;
                    thx.ycx(str, this.lud, wwxVar != null ? wwxVar.ycx() : null);
                }
            } else {
                bhi.ycx(fbyVar);
            }
            this.lud = null;
        }
        this.ul = null;
    }

    public Bundle fby() {
        return this.ea;
    }

    public void jc() {
        fby fbyVar = this.lud;
        if (fbyVar != null) {
            fbyVar.ry();
        }
    }

    public boolean jw() {
        return this.ok;
    }

    public View lt() {
        if (this.zb == null) {
            ok();
        }
        return this.zb;
    }

    public ImageView lud() {
        return this.lt;
    }

    public void sya() {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.sya();
        }
    }

    public fby ul() {
        if (this.lud == null) {
            ok();
        }
        return this.lud;
    }

    public void zb() {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.zb();
        }
    }

    public void zb(String str) {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.zb(str);
        }
    }

    private fby ycx(Context context) {
        fby fbyVarYcx = null;
        if (this.xkz && this.jw == 0) {
            fby fbyVarZb = sya.ycx().zb(this.ycx);
            if (fbyVarZb != null) {
                fbyVarZb.setLpPreRender(true);
                ViewParent parent = fbyVarZb.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(fbyVarZb);
                }
                boolean zLud = fbyVarZb.lud();
                boolean zIsEmpty = TextUtils.isEmpty(fbyVarZb.getUrl());
                if (!zLud && !zIsEmpty) {
                    this.ok = true;
                    return fbyVarZb;
                }
                fbyVarZb.removeAllViews();
                fbyVarZb.dy();
            } else {
                fbyVarYcx = fbyVarZb;
            }
        } else if (this.ry) {
            String str = System.identityHashCode(this.ycx) + "_" + this.syc;
            Bundle bundleYcx = thx.ycx(str);
            this.ea = bundleYcx;
            if (bundleYcx != null && !bundleYcx.isEmpty()) {
                fbyVarYcx = thx.ycx(new MutableContextWrapper(this.dj.getApplicationContext()), str);
            }
            if (fbyVarYcx != null) {
                return fbyVarYcx;
            }
        }
        return fbyVarYcx == null ? new fby(context, fby.sya.LANDING_PAGE) : fbyVarYcx;
    }

    private String ycx(int i2) {
        if (i2 < 0 || i2 > 2) {
            return "null";
        }
        if (i2 == 0) {
            return "landing_page";
        }
        if (i2 == 1) {
            return "private_browser";
        }
        if (i2 != 2) {
            return "null";
        }
        return "history_landing_page";
    }

    public RelativeLayout ycx() {
        return this.sya;
    }

    public void ycx(WebView webView, com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ycxVar) {
        wwx wwxVar = this.ul;
        if (wwxVar == null || webView == null) {
            return;
        }
        wwxVar.ycx(webView, ycxVar);
    }

    public void ycx(String str) {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.ycx(str);
        }
    }

    public void ycx(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        boolean z = bundle.getBoolean("titleBarVisible", true);
        "restoreTitleBarState - visible: ".concat(String.valueOf(z));
        if (z) {
            zb();
        } else {
            sya();
        }
        if (this.ul != null) {
            String string = bundle.getString("mainTitle");
            String string2 = bundle.getString("subTitle");
            if (!TextUtils.isEmpty(string)) {
                ycx(string);
            }
            if (TextUtils.isEmpty(string2)) {
                return;
            }
            zb(string2);
        }
    }
}
