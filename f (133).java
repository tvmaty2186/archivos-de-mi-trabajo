package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import defpackage.iv6;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.mv6;
import defpackage.wv6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends mv6 {
    public final /* synthetic */ NativeAnimatedModule b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ReadableArray d;

    public f(NativeAnimatedModule nativeAnimatedModule, int i2, ReadableArray readableArray) {
        this.b = nativeAnimatedModule;
        this.c = i2;
        this.d = readableArray;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        wv6Var.getClass();
        NativeAnimatedModule nativeAnimatedModule = this.b;
        nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
        int i2 = 0;
        while (i2 < this.c) {
            c cVar = NativeAnimatedModule.BatchExecutionOpCodes.Companion;
            int i3 = i2 + 1;
            ReadableArray readableArray = this.d;
            int i4 = readableArray.getInt(i2);
            cVar.getClass();
            switch (e.$EnumSwitchMapping$0[c.a(i4).ordinal()]) {
                case 1:
                    int i5 = i2 + 2;
                    int i6 = readableArray.getInt(i3);
                    i2 += 3;
                    ReadableMap map = readableArray.getMap(i5);
                    if (map == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    wv6Var.d(i6, map);
                    break;
                case 2:
                    int i7 = i2 + 2;
                    int i8 = readableArray.getInt(i3);
                    i2 += 3;
                    ReadableMap map2 = readableArray.getMap(i7);
                    if (map2 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    wv6Var.v(i8, map2);
                    break;
                case 3:
                    i2 += 2;
                    wv6Var.j(readableArray.getInt(i3), null);
                    break;
                case 4:
                    i2 += 2;
                    int i9 = readableArray.getInt(i3);
                    wv6Var.r(i9, new iv6(nativeAnimatedModule, i9, 1));
                    break;
                case 5:
                    i2 += 2;
                    wv6Var.u(readableArray.getInt(i3));
                    break;
                case 6:
                    int i10 = i2 + 2;
                    i2 += 3;
                    wv6Var.c(readableArray.getInt(i3), readableArray.getInt(i10));
                    break;
                case 7:
                    int i11 = i2 + 2;
                    i2 += 3;
                    wv6Var.f(readableArray.getInt(i3), readableArray.getInt(i11));
                    break;
                case 8:
                    int i12 = readableArray.getInt(i3);
                    int i13 = i2 + 3;
                    int i14 = readableArray.getInt(i2 + 2);
                    i2 += 4;
                    ReadableMap map3 = readableArray.getMap(i13);
                    if (map3 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    wv6Var.q(i12, i14, map3, null);
                    break;
                case 9:
                    i2 += 2;
                    wv6Var.s(readableArray.getInt(i3));
                    break;
                case 10:
                    int i15 = i2 + 2;
                    i2 += 3;
                    wv6Var.p(readableArray.getInt(i3), readableArray.getDouble(i15));
                    break;
                case 11:
                    int i16 = i2 + 2;
                    i2 += 3;
                    wv6Var.o(readableArray.getInt(i3), readableArray.getDouble(i16));
                    break;
                case 12:
                    i2 += 2;
                    wv6Var.h(readableArray.getInt(i3));
                    break;
                case 13:
                    i2 += 2;
                    wv6Var.g(readableArray.getInt(i3));
                    break;
                case 14:
                    int i17 = i2 + 2;
                    i2 += 3;
                    wv6Var.b(readableArray.getInt(i3), readableArray.getInt(i17));
                    break;
                case 15:
                    int i18 = i2 + 2;
                    int i19 = readableArray.getInt(i3);
                    i2 += 3;
                    int i20 = readableArray.getInt(i18);
                    nativeAnimatedModule.decrementInFlightAnimationsForViewTag(i20);
                    wv6Var.e(i19, i20);
                    break;
                case 16:
                    i2 += 2;
                    wv6Var.m(readableArray.getInt(i3));
                    break;
                case 17:
                    i2 += 2;
                    int i21 = readableArray.getInt(i3);
                    wv6Var.b.remove(i21);
                    wv6Var.d.remove(i21);
                    break;
                case 18:
                    int i22 = readableArray.getInt(i3);
                    int i23 = i2 + 3;
                    String string = readableArray.getString(i2 + 2);
                    if (string == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    i2 += 4;
                    ReadableMap map4 = readableArray.getMap(i23);
                    if (map4 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    wv6Var.a(i22, string, map4);
                    break;
                    break;
                case 19:
                    int i24 = readableArray.getInt(i3);
                    nativeAnimatedModule.decrementInFlightAnimationsForViewTag(i24);
                    int i25 = i2 + 3;
                    String string2 = readableArray.getString(i2 + 2);
                    if (string2 == null) {
                        j2b.h("Required value was null.");
                        return;
                    } else {
                        i2 += 4;
                        wv6Var.l(i24, readableArray.getInt(i25), string2);
                    }
                    break;
                case 20:
                case 21:
                    i2 += 2;
                    break;
                default:
                    l2c.g();
                    return;
            }
        }
    }
}
