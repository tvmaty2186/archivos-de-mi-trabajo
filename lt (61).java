package com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx;

import android.content.Context;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt extends ul {
    public lt(Context context, com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        super(context, ycxVar);
    }

    public static String ycx(String str) {
        return yz0.h("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ul
    public byte sya() {
        return (byte) 3;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ul, com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public String zb() {
        return com.bytedance.sdk.component.lt.ycx.ul.lt().sya().lud();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ul
    public byte ycx() {
        return (byte) 1;
    }
}
