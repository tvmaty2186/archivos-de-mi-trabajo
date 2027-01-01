package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zm0 extends my3 {
    public final /* synthetic */ int b = 0;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(fq9 fq9Var, o98 o98Var) {
        super(fq9Var);
        this.c = o98Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // defpackage.my3, defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws Exception {
        ReactApplicationContext reactApplicationContext;
        int i2;
        switch (this.b) {
            case 0:
                try {
                    return super.read(bt0Var, j);
                } catch (Exception e) {
                    this.c = e;
                    throw e;
                }
            default:
                bt0Var.getClass();
                long j2 = super.read(bt0Var, j);
                o98 o98Var = (o98) this.c;
                if (j2 != -1) {
                    o98Var.g += j2;
                }
                hv2 hv2Var = o98Var.e;
                long j3 = o98Var.g;
                long jContentLength = o98Var.d.contentLength();
                boolean z = j2 == -1;
                long jNanoTime = System.nanoTime();
                if (!z) {
                    c17 c17Var = NetworkingModule.Companion;
                    long j4 = hv2Var.a;
                    c17Var.getClass();
                    if (j4 + 100000000 < jNanoTime) {
                        if (!Intrinsics.b((String) hv2Var.c, "text")) {
                            reactApplicationContext = (ReactApplicationContext) hv2Var.d;
                            i2 = hv2Var.b;
                            if (reactApplicationContext != null) {
                                WritableArray writableArrayCreateArray = Arguments.createArray();
                                ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
                                readableArrayBuilder.add(i2);
                                readableArrayBuilder.add((int) j3);
                                readableArrayBuilder.add((int) jContentLength);
                                Unit unit = Unit.a;
                                reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
                            }
                            hv2Var.a = jNanoTime;
                        }
                    }
                } else if (!Intrinsics.b((String) hv2Var.c, "text")) {
                    reactApplicationContext = (ReactApplicationContext) hv2Var.d;
                    i2 = hv2Var.b;
                    if (reactApplicationContext != null) {
                        WritableArray writableArrayCreateArray2 = Arguments.createArray();
                        ReadableArrayBuilder readableArrayBuilder2 = new ReadableArrayBuilder(writableArrayCreateArray2);
                        readableArrayBuilder2.add(i2);
                        readableArrayBuilder2.add((int) j3);
                        readableArrayBuilder2.add((int) jContentLength);
                        Unit unit2 = Unit.a;
                        reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray2);
                    }
                    hv2Var.a = jNanoTime;
                }
                return j2;
        }
    }

    public /* synthetic */ zm0(fq9 fq9Var) {
        super(fq9Var);
    }
}
