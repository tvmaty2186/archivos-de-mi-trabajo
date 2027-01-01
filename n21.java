package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;
import java.net.URL;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n21 {
    public int a;
    public long b;
    public Object c;

    public n21(int i2, URL url, long j) {
        this.a = i2;
        this.c = url;
        this.b = j;
    }

    public void a(long j, long j2, boolean z) {
        long jNanoTime = System.nanoTime();
        if (!z) {
            c17 c17Var = NetworkingModule.Companion;
            long j3 = this.b;
            c17Var.getClass();
            if (j3 + 100000000 >= jNanoTime) {
                return;
            }
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.c;
        int i2 = this.a;
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add((int) j);
            readableArrayBuilder.add((int) j2);
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
        this.b = jNanoTime;
    }
}
