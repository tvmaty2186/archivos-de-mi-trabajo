package com.bytedance.sdk.openadsdk.component.jw;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.dy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.openadsdk.core.jc.ycx {
    private thx ycx;

    public ycx(@NonNull Context context) {
        super(context);
    }

    public void ycx(thx thxVar) {
        this.ycx = thxVar;
        thxVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx(View view, int i2, dy dyVar) {
        thx thxVar = this.ycx;
        if (thxVar != null) {
            thxVar.ycx(view, i2, dyVar);
        }
    }
}
