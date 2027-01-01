package defpackage;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gp2 implements Function1 {
    public static final gp2 b = new gp2(0);
    public static final gp2 c = new gp2(1);
    public final /* synthetic */ int a;

    public /* synthetic */ gp2(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(obj instanceof pd9);
            default:
                ((Rect) obj).getClass();
                return Unit.a;
        }
    }
}
