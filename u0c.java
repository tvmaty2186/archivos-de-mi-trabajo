package defpackage;

import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u0c {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mmZ", Locale.US);
    public static final String[] b = {"SU", "MO", "TU", "WE", "TH", "FR", "SA"};

    public static bp6 a(String str) throws JSONException, ParseException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
        Objects.requireNonNull(string);
        String string2 = jSONObject.getString("start");
        SimpleDateFormat simpleDateFormat = a;
        Date date = simpleDateFormat.parse(string2);
        Objects.requireNonNull(date);
        bp6 bp6Var = new bp6(string, date);
        if (jSONObject.has(RequestParameters.SUBRESOURCE_LOCATION)) {
            bp6Var.c = jSONObject.getString(RequestParameters.SUBRESOURCE_LOCATION);
        }
        if (jSONObject.has("summary")) {
            bp6Var.d = jSONObject.getString("summary");
        }
        if (jSONObject.has(TtmlNode.END)) {
            bp6Var.e = simpleDateFormat.parse(jSONObject.getString(TtmlNode.END));
        }
        if (jSONObject.has(NotificationCompat.CATEGORY_STATUS)) {
            bp6Var.f = jSONObject.getString(NotificationCompat.CATEGORY_STATUS);
        }
        if (jSONObject.has("transparency")) {
            bp6Var.g = jSONObject.getString("transparency");
        }
        if (jSONObject.has("recurrence")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("recurrence");
            StringBuilder sb = new StringBuilder();
            if (!jSONObject2.isNull("frequency")) {
                try {
                    sb.append("FREQ=");
                    sb.append(jSONObject2.getString("frequency"));
                    sb.append(";");
                } catch (Exception unused) {
                }
            }
            if (!jSONObject2.isNull("interval")) {
                try {
                    sb.append("INTERVAL=");
                    sb.append(jSONObject2.getInt("interval"));
                    sb.append(";");
                } catch (Exception unused2) {
                }
            }
            if (!jSONObject2.isNull("expires")) {
                try {
                    Date date2 = simpleDateFormat.parse(jSONObject2.getString("expires"));
                    sb.append("UNTIL=");
                    sb.append(date2);
                    sb.append(";");
                } catch (Exception unused3) {
                }
            }
            try {
                if (!jSONObject2.isNull("frequency") && "weekly".equalsIgnoreCase(jSONObject2.getString("frequency")) && !jSONObject2.isNull("daysInWeek")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("daysInWeek");
                    if (jSONArray.length() > 0) {
                        sb.append("BYDAY=");
                        StringBuilder sb2 = new StringBuilder();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            if (i2 > 0) {
                                sb2.append(",");
                            }
                            int i3 = jSONArray.getInt(i2);
                            if (i3 >= 0 && i3 <= 6) {
                                sb2.append(b[i3]);
                            }
                        }
                        sb.append(sb2.toString());
                        sb.append(";");
                    }
                }
            } catch (Exception unused4) {
            }
            try {
                if (!jSONObject2.isNull("frequency") && "monthly".equalsIgnoreCase(jSONObject2.getString("frequency"))) {
                    if (!jSONObject2.isNull("daysInMonth")) {
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("daysInMonth");
                        if (jSONArray2.length() > 0) {
                            sb.append("BYMONTHDAY=");
                            sb.append(b(jSONArray2));
                            sb.append(";");
                        }
                    }
                    if (!jSONObject2.isNull("weeksInMonth")) {
                        JSONArray jSONArray3 = jSONObject2.getJSONArray("weeksInMonth");
                        if (jSONArray3.length() > 0) {
                            sb.append("BYWEEKNO=");
                            sb.append(b(jSONArray3));
                            sb.append(";");
                        }
                    }
                }
            } catch (Exception unused5) {
            }
            try {
                if (!jSONObject2.isNull("frequency") && "yearly".equalsIgnoreCase(jSONObject2.getString("frequency"))) {
                    if (!jSONObject2.isNull("monthsInYear")) {
                        JSONArray jSONArray4 = jSONObject2.getJSONArray("monthsInYear");
                        if (jSONArray4.length() > 0) {
                            sb.append("BYMONTH=");
                            sb.append(b(jSONArray4));
                            sb.append(";");
                        }
                    }
                    if (!jSONObject2.isNull("daysInYear")) {
                        JSONArray jSONArray5 = jSONObject2.getJSONArray("daysInYear");
                        if (jSONArray5.length() > 0) {
                            sb.append("BYYEARDAY=");
                            sb.append(b(jSONArray5));
                            sb.append(";");
                        }
                    }
                }
            } catch (Exception unused6) {
            }
            bp6Var.f375h = sb.length() > 0 ? sb.toString() : null;
        }
        return bp6Var;
    }

    public static String b(JSONArray jSONArray) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append(jSONArray.get(i2).toString());
        }
        return sb.toString();
    }
}
