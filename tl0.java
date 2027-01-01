package defpackage;

import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tl0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailActivityV3 b;

    public /* synthetic */ tl0(BindEmailActivityV3 bindEmailActivityV3, int i2) {
        this.a = i2;
        this.b = bindEmailActivityV3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BindEmailActivityV3 bindEmailActivityV3 = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailActivityV3.F;
                bindEmailActivityV3.finish();
                return Unit.a;
            default:
                int i4 = BindEmailActivityV3.F;
                return new xw5(bindEmailActivityV3);
        }
    }
}
