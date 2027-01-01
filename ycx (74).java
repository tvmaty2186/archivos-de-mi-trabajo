package com.bytedance.sdk.openadsdk.pmi.sya;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.sdk.component.utils.thx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private final SharedPreferences ycx;

    public ycx(Context context) {
        if (thx.ycx(context)) {
            this.ycx = context.getSharedPreferences("pag_monitor_record", 0);
            return;
        }
        this.ycx = context.getSharedPreferences("pag_monitor_record_" + thx.sya(context), 0);
    }

    public void ycx(long j) {
        SharedPreferences.Editor editorEdit = this.ycx.edit();
        editorEdit.putLong("last_upload_time", j);
        editorEdit.apply();
    }

    public long ycx() {
        return this.ycx.getLong("last_upload_time", 0L);
    }
}
