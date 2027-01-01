package com.tapjoy;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h0 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final float e;

    public h0(JSONObject jSONObject) {
        this.a = jSONObject.optDouble(TJAdUnitConstants.String.WIDTH, 0.0d);
        this.b = jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT, 0.0d);
        this.c = jSONObject.optDouble(TtmlNode.LEFT, 0.0d);
        this.d = jSONObject.optDouble("top", 0.0d);
        this.e = (float) jSONObject.optDouble("cornerRadius", 0.0d);
    }
}
