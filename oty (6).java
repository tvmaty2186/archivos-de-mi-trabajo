package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.k5c;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class oty extends lt {
    public oty(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        super(context, dynamicRootView, fbyVar);
        this.fby += 6;
        if (this.ok.dwi()) {
            com.bytedance.sdk.component.adexpress.lt.ycx ycxVar = new com.bytedance.sdk.component.adexpress.lt.ycx(context, this.ok.ul(), this.ok.lud(), 1, this.ok.fby());
            this.syc = ycxVar;
            ycxVar.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.syc = textView;
            textView.setIncludeFontPadding(false);
        }
        this.syc.setTag(Integer.valueOf(getClickArea()));
        addView(this.syc, getWidgetLayoutParams());
    }

    private void ea() {
        if (this.syc instanceof com.bytedance.sdk.component.adexpress.lt.ycx) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(jSONArray.optString(i2));
                }
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avOFUsNrhRS3", "S/wilgaveuaOQ9pcmBivJm/rNYE=", 282);
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setTextColor(this.ok.ul());
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setTextSize(this.ok.lud());
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setAnimationType(this.ok.nji());
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).setAnimationDuration(this.ok.oby() * 1000);
            ((com.bytedance.sdk.component.adexpress.lt.ycx) this.syc).ycx();
        }
    }

    private void jc() {
        int iYcx;
        if (k5c.w(this.ry, "source") || k5c.w(this.ry, "title") || k5c.w(this.ry, "text_star")) {
            int[] iArrZb = com.bytedance.sdk.component.adexpress.dynamic.lud.ea.zb(this.ok.lt(), this.ok.lud(), true);
            int iYcx2 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ok.zb());
            int iYcx3 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ok.sya());
            int iYcx4 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ok.dj());
            int iYcx5 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ok.ycx());
            int iMin = Math.min(iYcx2, iYcx5);
            if (k5c.w(this.ry, "source") && (iYcx = ((this.fby - ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ok.lud()))) - iYcx2) - iYcx5) > 1 && iYcx <= iMin * 2) {
                int i2 = iYcx / 2;
                this.syc.setPadding(iYcx3, iYcx2 - i2, iYcx4, iYcx5 - (iYcx - i2));
                return;
            }
            int i3 = (((iArrZb[1] + iYcx2) + iYcx5) - this.fby) - 2;
            if (i3 <= 1) {
                return;
            }
            if (i3 <= iMin * 2) {
                int i4 = i3 / 2;
                this.syc.setPadding(iYcx3, iYcx2 - i4, iYcx4, iYcx5 - (i3 - i4));
            } else if (i3 <= iYcx2 + iYcx5) {
                View view = this.syc;
                if (iYcx2 > iYcx5) {
                    view.setPadding(iYcx3, iYcx2 - (i3 - iMin), iYcx4, iYcx5 - iMin);
                } else {
                    view.setPadding(iYcx3, iYcx2 - iMin, iYcx4, iYcx5 - (i3 - iMin));
                }
            } else {
                final int i5 = (i3 - iYcx2) - iYcx5;
                this.syc.setPadding(iYcx3, 0, iYcx4, 0);
                if (i5 <= ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), 1.0f)) + 1) {
                    ((TextView) this.syc).setTextSize(this.ok.lud() - 1.0f);
                } else if (i5 <= (((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.syc).setTextSize(this.ok.lud() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oty.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = oty.this.syc.getLayoutParams();
                                oty otyVar = oty.this;
                                layoutParams.height = otyVar.fby + i5;
                                otyVar.syc.setLayoutParams(layoutParams);
                                oty.this.syc.setTranslationY(-i5);
                                ((ViewGroup) oty.this.syc.getParent()).setClipChildren(false);
                                ((ViewGroup) oty.this.syc.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avOFUsNrhRS3bAo=", "Sfsj", 229);
                            }
                        }
                    });
                }
            }
        }
        if (k5c.w(this.ry, "fillButton")) {
            this.syc.setTextAlignment(2);
            ((TextView) this.syc).setGravity(17);
        }
    }

    public String getText() {
        String strLt = this.ok.lt();
        if (TextUtils.isEmpty(strLt)) {
            if (!com.bytedance.sdk.component.adexpress.dj.zb() && k5c.w(this.ry, "text_star")) {
                strLt = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.dj.zb() && k5c.w(this.ry, "score-count")) {
                strLt = "6870";
            }
        }
        return (k5c.w(this.ry, "title") || k5c.w(this.ry, "subtitle")) ? strLt.replace("\n", "") : strLt;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmy
    public boolean jw() {
        int i2;
        double d;
        super.jw();
        if (TextUtils.isEmpty(getText())) {
            this.syc.setVisibility(4);
            return true;
        }
        if (this.ok.dwi()) {
            ea();
            return true;
        }
        ((TextView) this.syc).setText(this.ok.lt());
        ((TextView) this.syc).setTextDirection(5);
        this.syc.setTextAlignment(this.ok.fby());
        ((TextView) this.syc).setTextColor(this.ok.ul());
        ((TextView) this.syc).setTextSize(this.ok.lud());
        if (this.ok.wwx()) {
            int iTn = this.ok.tn();
            if (iTn > 0) {
                ((TextView) this.syc).setLines(iTn);
                ((TextView) this.syc).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.syc).setMaxLines(1);
            ((TextView) this.syc).setGravity(17);
            ((TextView) this.syc).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar = this.ry;
        if (fbyVar != null && fbyVar.jc() != null) {
            if (com.bytedance.sdk.component.adexpress.dj.zb() && ycx() && (k5c.w(this.ry, "text_star") || k5c.w(this.ry, "score-count") || k5c.w(this.ry, "score-count-type-1") || k5c.w(this.ry, "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (k5c.w(this.ry, "score-count") || k5c.w(this.ry, "score-count-type-2")) {
                try {
                    try {
                        i2 = Integer.parseInt(getText());
                    } catch (NumberFormatException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avOFUsNrhRS3", "Wv49mRqSaNOJXNJumAisLQ==", 100);
                        i2 = -1;
                    }
                    if (i2 < 0) {
                        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                            setVisibility(8);
                            return true;
                        }
                        this.syc.setVisibility(0);
                    }
                    if (TextUtils.equals(this.ry.jc().zb(), "score-count-type-2")) {
                        ((TextView) this.syc).setText(String.format(new DecimalFormat("(###,###,###)").format(i2), Integer.valueOf(i2)));
                        ((TextView) this.syc).setGravity(17);
                        return true;
                    }
                    ycx((TextView) this.syc, i2, getContext(), "tt_comment_num");
                } catch (Exception e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avOFUsNrhRS3", "Wv49mRqSaNOJXNJumAisLQ==", Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
                }
            } else if (k5c.w(this.ry, "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception e3) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avOFUsNrhRS3", "Wv49mRqSaNOJXNJumAisLQ==", 129);
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                        setVisibility(8);
                        return true;
                    }
                    this.syc.setVisibility(0);
                }
                ((TextView) this.syc).setIncludeFontPadding(false);
                ((TextView) this.syc).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.ry.jc().zb())) {
                ((TextView) this.syc).setText("Permission list | Privacy policy");
            } else if (k5c.w(this.ry, "development-name")) {
                ((TextView) this.syc).setText(com.bytedance.sdk.component.utils.wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_text_privacy_development") + getText());
            } else {
                boolean zW = k5c.w(this.ry, "app-version");
                View view = this.syc;
                if (zW) {
                    ((TextView) view).setText(com.bytedance.sdk.component.utils.wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_text_privacy_app_version") + getText());
                } else {
                    ((TextView) view).setText(getText());
                }
            }
            this.syc.setTextAlignment(this.ok.fby());
            ((TextView) this.syc).setGravity(this.ok.jw());
            if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                jc();
            }
        }
        return true;
    }

    public void ycx(TextView textView, int i2, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.wwx.ycx(context, str), Integer.valueOf(i2)) + ")");
        if (i2 == -1) {
            textView.setVisibility(8);
        }
    }

    private boolean ycx() {
        DynamicRootView dynamicRootView = this.xkz;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.xkz.getRenderRequest().jc() == 4) ? false : true;
    }
}
