package io.adjoe.core.net;

import defpackage.lz;
import defpackage.zg0;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class w4 {
    public static final v4 a(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length && (bArr[i2] & 255) <= 31) {
            i2++;
        }
        while (length > i2 && (bArr[length - 1] & 255) <= 31) {
            length--;
        }
        String str = new String(lz.j(i2, length, bArr), Charsets.UTF_8);
        int iS = StringsKt.S(str, '{', 0, 6);
        if (iS == -1) {
            zg0.p("No JSON object found");
            return null;
        }
        int iX = StringsKt.X(str, '}', 0, 6);
        if (iX == -1 || iX < iS) {
            zg0.p("Malformed JSON payload");
            return null;
        }
        String strOptString = new JSONObject(str.substring(iS, iX + 1)).optString("error", "Unknown error");
        strOptString.getClass();
        return new v4(strOptString);
    }
}
