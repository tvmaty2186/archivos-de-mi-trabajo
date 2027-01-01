package defpackage;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nw4 {
    public static final jm a = new jm(2);

    public static String a(long j) {
        Object obj = a.get();
        obj.getClass();
        String str = ((SimpleDateFormat[]) obj)[0].format(new Date(j));
        str.getClass();
        return str;
    }

    public static long b(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        if (jSONObject.has("occurred_at_ms")) {
            long j = jSONObject.getLong("occurred_at_ms");
            if (j > 0) {
                return j;
            }
            zg0.p("Failed requirement.");
            return 0L;
        }
        String string = jSONObject.getJSONObject("device").getString("time");
        Object obj = a.get();
        obj.getClass();
        for (SimpleDateFormat simpleDateFormat : (SimpleDateFormat[]) obj) {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = simpleDateFormat.parse(string, parsePosition);
            if (date != null && parsePosition.getIndex() == string.length()) {
                long time = date.getTime();
                if (time > 0) {
                    return time;
                }
                zg0.p("Failed requirement.");
                return 0L;
            }
        }
        zg0.p("Unsupported incident timestamp");
        return 0L;
    }
}
