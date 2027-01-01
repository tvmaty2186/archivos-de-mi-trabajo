package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi implements dc<Integer> {
    public static final pmi ycx = new pmi();

    private pmi() {
    }

    @Override // com.bytedance.adsdk.zb.lud.dc
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public Integer zb(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(uh.zb(jsonReader) * f));
    }
}
