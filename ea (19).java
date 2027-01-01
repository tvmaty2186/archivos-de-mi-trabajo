package com.bytedance.sdk.openadsdk.core.model;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea {
    public boolean ycx = true;
    public boolean zb = true;
    public boolean sya = true;
    public boolean dj = true;
    public boolean lud = true;
    public boolean lt = true;

    public String toString() {
        StringBuilder sb = new StringBuilder("ClickArea{clickUpperContentArea=");
        sb.append(this.ycx);
        sb.append(", clickUpperNonContentArea=");
        sb.append(this.zb);
        sb.append(", clickLowerContentArea=");
        sb.append(this.sya);
        sb.append(", clickLowerNonContentArea=");
        sb.append(this.dj);
        sb.append(", clickButtonArea=");
        sb.append(this.lud);
        sb.append(", clickVideoArea=");
        return v10.k(sb, this.lt, '}');
    }
}
