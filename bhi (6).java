package com.bytedance.adsdk.zb.lud;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class bhi implements dc<PointF> {
    public static final bhi ycx = new bhi();

    private bhi() {
    }

    @Override // com.bytedance.adsdk.zb.lud.dc
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public PointF zb(JsonReader jsonReader, float f) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
            return uh.zb(jsonReader, f);
        }
        if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            return uh.zb(jsonReader, f);
        }
        if (jsonTokenPeek != JsonToken.NUMBER) {
            zg0.p("Cannot convert json to point. Next token is ".concat(String.valueOf(jsonTokenPeek)));
            return null;
        }
        PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        return pointF;
    }
}
