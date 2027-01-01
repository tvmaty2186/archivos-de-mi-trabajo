package io.adjoe.sdk.internal;

import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class PlaytimePromoEvent {
    public final double a;
    public final Date b;
    public final Date c;

    public PlaytimePromoEvent(JSONObject jSONObject) {
        this.a = jSONObject.optDouble("EventBoostFactor", 1.0d);
        this.b = o.g(jSONObject.optString("EventBoostStartDate", null));
        this.c = o.g(jSONObject.optString("EventBoostStopDate", null));
    }

    public final Date getEndDate() {
        return this.c;
    }

    public final double getFactor() {
        return this.a;
    }

    public final Date getStartDate() {
        return this.b;
    }

    public final boolean isRunningNow() {
        Date date = new Date();
        Date date2 = this.b;
        return date2 != null && this.c != null && this.a > 1.0d && date.after(date2) && date.before(this.c);
    }

    public PlaytimePromoEvent(double d, Date date, Date date2) {
        this.a = d;
        this.b = date;
        this.c = date2;
    }
}
