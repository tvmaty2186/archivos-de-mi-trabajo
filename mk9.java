package defpackage;

import com.newleaf.app.android.victor.bean.VipSkuDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mk9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ mk9(Function2 function2, int i2) {
        this.a = i2;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    function2.invoke(1, null);
                } else {
                    function2.invoke(2, null);
                }
                break;
            case 1:
                function2.invoke((VipSkuDetail) obj, Boolean.TRUE);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    function2.invoke(null, Boolean.FALSE);
                }
                break;
        }
        return Unit.a;
    }
}
