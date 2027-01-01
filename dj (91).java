package com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx;

import android.content.Context;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends ycx {
    public dj(Context context, com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        super(context, ycxVar);
    }

    public static String sya(String str) {
        return yz0.h("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx
    public byte dj() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public long lt() {
        return com.bytedance.sdk.component.lt.ycx.ul.ycx.zb();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx, com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public String zb() {
        com.bytedance.sdk.component.lt.ycx.ycx.lud ludVarSya = com.bytedance.sdk.component.lt.ycx.ul.lt().sya();
        if (ludVarSya != null) {
            return ludVarSya.ycx();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx
    public byte sya() {
        return (byte) 1;
    }
}
