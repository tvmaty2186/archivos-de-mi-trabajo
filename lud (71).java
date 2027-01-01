package com.bytedance.sdk.component.lt.ycx.ycx.ycx;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud implements com.bytedance.sdk.component.lt.ycx.ycx.lud {
    public static final lud ycx = new lud();
    private volatile SQLiteDatabase zb;

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String dj() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String lt() {
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String lud() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String sya() {
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public SQLiteDatabase ycx(Context context) {
        if (this.zb == null) {
            synchronized (this) {
                try {
                    if (this.zb == null) {
                        this.zb = new dj(context).getWritableDatabase();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String zb() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.lud
    public String ycx() {
        return "loghighpriority";
    }
}
