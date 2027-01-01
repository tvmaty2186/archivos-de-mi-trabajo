package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.util.Pair;
import com.applovin.impl.h0;
import com.applovin.impl.sdk.p;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class rf6 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rf6(tf6 tf6Var, Pair pair, ew5 ew5Var, xd6 xd6Var, int i2) {
        this.c = tf6Var;
        this.d = pair;
        this.e = ew5Var;
        this.f = xd6Var;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                Pair pair = (Pair) obj3;
                ((q52) ((tf6) obj4).b.j).B(((Integer) pair.first).intValue(), (xe6) pair.second, (ew5) obj2, (xd6) obj, this.b);
                break;
            default:
                ((h0) obj4).a((SensorEventListener) obj3, (Sensor) obj2, this.b, (p) obj);
                break;
        }
    }

    public /* synthetic */ rf6(h0 h0Var, SensorEventListener sensorEventListener, Sensor sensor, int i2, p pVar) {
        this.c = h0Var;
        this.d = sensorEventListener;
        this.e = sensor;
        this.b = i2;
        this.f = pVar;
    }
}
