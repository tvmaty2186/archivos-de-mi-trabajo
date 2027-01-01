package defpackage;

import androidx.compose.runtime.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h98 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ h98(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(xj6.m == i3);
            case 1:
                return e.f(Integer.valueOf(i3), ck6.e);
            default:
                return e.f(Integer.valueOf(i3), ck6.e);
        }
    }
}
