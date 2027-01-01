package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zt extends x3 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ du d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt(du duVar, Context context) {
        super(duVar);
        this.d = duVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    public final int A() {
        Location lastKnownLocation;
        boolean z;
        long j;
        int i2 = this.c;
        Object obj = this.e;
        switch (i2) {
            case 0:
                return vt.a((PowerManager) obj) ? 2 : 1;
            default:
                rl7 rl7Var = (rl7) obj;
                y1a y1aVar = (y1a) rl7Var.d;
                LocationManager locationManager = (LocationManager) rl7Var.c;
                if (y1aVar.b > System.currentTimeMillis()) {
                    z = y1aVar.a;
                } else {
                    Context context = (Context) rl7Var.b;
                    Location lastKnownLocation2 = null;
                    if (hya.r(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("network")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("network");
                            } else {
                                lastKnownLocation = null;
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    } else {
                        lastKnownLocation = null;
                    }
                    if (hya.r(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                    if (lastKnownLocation2 == null || lastKnownLocation == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > lastKnownLocation.getTime()) {
                        lastKnownLocation = lastKnownLocation2;
                    }
                    z = false;
                    if (lastKnownLocation != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (ml0.f == null) {
                            ml0.f = new ml0();
                        }
                        ml0 ml0Var = ml0.f;
                        ml0Var.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis - 86400000);
                        ml0Var.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis);
                        z = ml0Var.a == 1;
                        long j2 = ml0Var.c;
                        long j3 = ml0Var.b;
                        ml0Var.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j4 = ml0Var.c;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                        }
                        y1aVar.a = z;
                        y1aVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i3 = Calendar.getInstance().get(11);
                        if (i3 < 6 || i3 >= 22) {
                            z = true;
                        }
                    }
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.x3
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.x3
    public final void t() {
        int i2 = this.c;
        du duVar = this.d;
        switch (i2) {
            case 0:
                duVar.n(true, true);
                break;
            default:
                duVar.n(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt(du duVar, rl7 rl7Var) {
        super(duVar);
        this.d = duVar;
        this.e = rl7Var;
    }
}
