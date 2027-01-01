package defpackage;

import android.os.SystemClock;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wb3 {
    public static int g;
    public boolean a;
    public int b;
    public int c;
    public long d;
    public final int e;
    public ub3 f;

    public wb3(int i2, int i3) {
        int i4 = g;
        g = i4 + 1;
        this.e = i4;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.b = i2;
        this.c = i3;
        this.d = jUptimeMillis;
        this.a = true;
    }

    public boolean a() {
        return !(this instanceof no0);
    }

    public void b(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        rCTModernEventEmitter.receiveEvent(this.c, i(), h());
    }

    public void c(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        int i2 = this.b;
        if (i2 != -1) {
            rCTModernEventEmitter.receiveEvent(i2, this.c, i(), a(), e(), h(), g());
        } else {
            b(rCTModernEventEmitter);
        }
    }

    public boolean d() {
        return false;
    }

    public short e() {
        return (short) 0;
    }

    public tb3 f() {
        if (this.f == null) {
            this.f = new ub3(this);
        }
        return this.f;
    }

    public int g() {
        return 2;
    }

    public WritableMap h() {
        return null;
    }

    public abstract String i();

    public void j() {
    }

    public wb3() {
        int i2 = g;
        g = i2 + 1;
        this.e = i2;
    }
}
