package com.bytedance.sdk.component.adexpress.lt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class uh extends pmi {
    private TextView ycx;

    public uh(@NonNull Context context, View view, int i2, int i3, int i4, JSONObject jSONObject) {
        super(context, view, i2, i3, i4, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.lt.pmi
    public void setShakeText(String str) {
        if (this.ycx == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.ycx;
        if (!zIsEmpty) {
            textView.setText(str);
            return;
        }
        try {
            this.ycx.setText(com.bytedance.sdk.component.utils.wwx.zb(textView.getContext(), "tt_splash_default_click_shake"));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "aOYsngafZc6DQeFUiQY=", "SOs5pgu9YsK0T89J", 42);
            e.getMessage();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lt.pmi
    public void ycx(Context context, View view) {
        addView(view);
        this.ycx = (TextView) findViewById(2097610747);
    }
}
