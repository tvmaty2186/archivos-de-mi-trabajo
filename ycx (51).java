package com.bytedance.sdk.openadsdk.xkz;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.lt.fby;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private Context ycx;
    private fby zb;

    public ycx(@NonNull Context context) {
        super(context);
        this.ycx = context;
        ycx();
    }

    private void ycx() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setId(wie.uu);
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        this.zb = new fby(this.ycx);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.zb.setLayoutParams(layoutParams);
        this.zb.setTextColor(Color.argb(166, 0, 0, 0));
        this.zb.setTextSize(16.0f);
        this.zb.setMaxLines(3);
        this.zb.setEllipsize(TextUtils.TruncateAt.END);
        addView(this.zb);
    }

    public void setPrivacyText(String str) {
        try {
            if (this.zb == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.zb.setText(Html.fromHtml(str, 63));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "cs8PtwyofciNZtZEgwS0", "SOs5pRG1f8aDU+NYlAU=", 66);
            e.getMessage();
            this.zb.setText("You agree to the Terms of Use and Privacy Policy.");
        }
    }
}
