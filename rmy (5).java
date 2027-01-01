package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class rmy implements dc<com.bytedance.adsdk.zb.ul.sya> {
    public static final rmy ycx = new rmy();

    private rmy() {
    }

    @Override // com.bytedance.adsdk.zb.lud.dc
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.zb.ul.sya zb(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new com.bytedance.adsdk.zb.ul.sya((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
