package defpackage;

import com.newleaf.app.android.victor.hall.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kq2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qq2 b;

    public /* synthetic */ kq2(qq2 qq2Var, int i2) {
        this.a = i2;
        this.b = qq2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        qq2 qq2Var = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(((b) qq2Var.d.getValue()).a(false));
            default:
                return new b(qq2Var.a);
        }
    }
}
