package com.cicada.player.utils.webVtt;

import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttRegion {
    public int lineMaxScroll;
    public int lines;
    public float regionAnchorX;
    public float regionAnchorY;
    public String regionId;
    public String scroll;
    public float viewportAnchorX;
    public float viewportAnchorY;
    public float width = 0.0f;

    public String toString() {
        StringBuilder sb = new StringBuilder("VttRegion{regionId='");
        sb.append(this.regionId);
        sb.append("', width=");
        sb.append(this.width);
        sb.append(", lines=");
        sb.append(this.lines);
        sb.append(", lineMaxScroll=");
        sb.append(this.lineMaxScroll);
        sb.append(", regionAnchorX=");
        sb.append(this.regionAnchorX);
        sb.append(", regionAnchorY=");
        sb.append(this.regionAnchorY);
        sb.append(", viewportAnchorX=");
        sb.append(this.viewportAnchorX);
        sb.append(", viewportAnchorY=");
        sb.append(this.viewportAnchorY);
        sb.append(", scroll='");
        return dv9.l(sb, this.scroll, "'}");
    }
}
