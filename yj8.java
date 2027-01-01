package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yj8 extends md7 {
    @Override // defpackage.md7, defpackage.sa2
    /* JADX INFO: renamed from: Y */
    public final void s(ld7 ld7Var, ee6 ee6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ld7Var.getClass();
        ld7Var.f = SystemClock.elapsedRealtime();
        og0 og0Var = ld7Var.b;
        Uri uri = og0Var.a.b;
        uri.getClass();
        ut4 ut4Var = og0Var.a;
        boolean z5 = true;
        Map mapD = null;
        boolean z6 = false;
        int i2 = -1;
        if (ut4Var instanceof wj8) {
            wj8 wj8Var = (wj8) ut4Var;
            ReadableMap readableMap = wj8Var.r;
            if (readableMap != null) {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
                HashMap map = new HashMap();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    String string = readableMap.getString(strNextKey);
                    if (string != null) {
                        map.put(strNextKey, string);
                    }
                }
                mapD = map;
            }
            int i3 = xj8.$EnumSwitchMapping$0[wj8Var.s.ordinal()];
            if (i3 != 1) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (i3 == 2) {
                    timeUnit.getClass();
                    z4 = false;
                    z5 = false;
                } else if (i3 == 3) {
                    timeUnit.getClass();
                    z4 = true;
                    z5 = false;
                } else if (i3 != 4) {
                    l2c.g();
                    return;
                } else {
                    z4 = false;
                    z6 = true;
                    z5 = false;
                }
                i2 = Integer.MAX_VALUE;
            } else {
                z4 = false;
                z6 = true;
            }
            z3 = z4;
            z2 = z5;
            z = z6;
        } else {
            z = true;
            z2 = false;
            z3 = false;
        }
        int i4 = i2;
        if (mapD == null) {
            mapD = b.d();
        }
        zh4 zh4VarA = abc.a(mapD);
        mu8 mu8Var = new mu8();
        mu8Var.c = zh4VarA.i();
        mu8Var.c(new lx0(z2, z, -1, -1, false, false, false, i4, -1, z3, false, false, null));
        String string2 = uri.toString();
        string2.getClass();
        mu8Var.h(string2);
        mu8Var.d();
        Z(ld7Var, ee6Var, mu8Var.b());
    }
}
