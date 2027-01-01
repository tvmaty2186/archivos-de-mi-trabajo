package io.adjoe.protection;

import android.content.Intent;
import android.os.BatteryManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g {
    private final int a;
    private final int b;
    private final String c;
    private final double d;
    private final String e;
    private final double f;
    private final String g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class b {
        private final BatteryManager a;
        private final Intent b;
        private final int c;
        private int d;
        private int e;
        private String f;
        private double g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f3085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double f3086i;
        private String j;

        private b(@NonNull BatteryManager batteryManager, @Nullable Intent intent) {
            Objects.requireNonNull(batteryManager);
            this.a = batteryManager;
            this.b = intent;
            if (Build.VERSION.SDK_INT >= 26) {
                this.c = batteryManager.getIntProperty(6);
            } else if (intent != null) {
                this.c = intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
            } else {
                this.c = -1;
            }
        }

        public static b a(b bVar) {
            bVar.e = Math.max(bVar.a.getIntProperty(4), 0);
            return bVar;
        }

        public static b b(b bVar) {
            int i2 = bVar.c;
            if (i2 == 2) {
                bVar.f = "charging";
                return bVar;
            }
            if (i2 == 3) {
                bVar.f = "discharging";
                return bVar;
            }
            if (i2 == 4) {
                bVar.f = "not_charging";
                return bVar;
            }
            if (i2 != 5) {
                bVar.f = "unknown";
                return bVar;
            }
            bVar.f = "full";
            return bVar;
        }

        public static b c(b bVar) {
            Intent intent = bVar.b;
            if (intent == null) {
                bVar.d = -1;
                return bVar;
            }
            bVar.d = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            return bVar;
        }

        public static b d(b bVar) {
            Intent intent = bVar.b;
            if (intent == null) {
                bVar.g = -1.0d;
                return bVar;
            }
            bVar.g = ((double) (bVar.d * 100)) / ((double) intent.getIntExtra("scale", -1));
            return bVar;
        }

        public static b e(b bVar) {
            Intent intent = bVar.b;
            if (intent == null) {
                bVar.f3086i = -1.0d;
                return bVar;
            }
            bVar.f3086i = ((double) intent.getIntExtra("temperature", -1)) / 10.0d;
            return bVar;
        }

        public static b f(b bVar) {
            Intent intent = bVar.b;
            if (intent == null) {
                bVar.f3085h = "unknown";
                return bVar;
            }
            switch (intent.getIntExtra("health", -1)) {
                case 2:
                    bVar.f3085h = "good";
                    break;
                case 3:
                    bVar.f3085h = "overheat";
                    break;
                case 4:
                    bVar.f3085h = "dead";
                    break;
                case 5:
                    bVar.f3085h = "over_voltage";
                    break;
                case 6:
                    bVar.f3085h = "unspecified_failure";
                    break;
                case 7:
                    bVar.f3085h = "cold";
                    break;
                default:
                    bVar.f3085h = "unknown";
                    break;
            }
            return bVar;
        }

        public static b g(b bVar) {
            int i2 = bVar.c;
            if (i2 != 2 && i2 != 5) {
                bVar.j = "not_charging";
                return bVar;
            }
            Intent intent = bVar.b;
            if (intent == null) {
                bVar.j = "unknown";
                return bVar;
            }
            int intExtra = intent.getIntExtra("plugged", -1);
            if (intExtra == 1) {
                bVar.j = "AC";
                return bVar;
            }
            if (intExtra == 2) {
                bVar.j = "USB";
                return bVar;
            }
            if (intExtra == 4) {
                bVar.j = "wireless";
                return bVar;
            }
            if (intExtra != 8) {
                bVar.j = "unknown";
                return bVar;
            }
            bVar.j = "dock";
            return bVar;
        }

        public static g h(b bVar) {
            return new g(bVar.d, bVar.e, bVar.f, bVar.g, bVar.f3085h, bVar.f3086i, bVar.j);
        }
    }

    public g(int i2, int i3, String str, double d, String str2, double d2, String str3) {
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = d;
        this.e = str2;
        this.f = d2;
        this.g = str3;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i2 = this.a;
        if (i2 > -1) {
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, i2);
        }
        int i3 = this.b;
        if (i3 > 0) {
            jSONObject.put("capacity", i3);
        }
        if (!"unknown".equals(this.c)) {
            jSONObject.put("chargeState", this.c);
        }
        double d = this.d;
        if (d > -1.0d) {
            jSONObject.put("percentage", d);
        }
        if (!"unknown".equals(this.e)) {
            jSONObject.put("health", this.e);
        }
        double d2 = this.f;
        if (d2 > -1.0d) {
            jSONObject.put("temperature", d2);
        }
        if (!"unknown".equals(this.g)) {
            jSONObject.put("plugType", this.g);
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }
}
