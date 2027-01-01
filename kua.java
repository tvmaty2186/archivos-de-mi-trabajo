package defpackage;

import com.newleaf.app.android.victor.bean.SkuDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kua implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ SkuDetail c;

    public /* synthetic */ kua(Function1 function1, SkuDetail skuDetail, int i2) {
        this.a = i2;
        this.b = function1;
        this.c = skuDetail;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SkuDetail skuDetail = this.c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(skuDetail);
                break;
            case 1:
                function1.invoke(skuDetail);
                break;
            case 2:
                function1.invoke(skuDetail);
                break;
            case 3:
                function1.invoke(skuDetail);
                break;
            default:
                function1.invoke(skuDetail);
                break;
        }
        return Unit.a;
    }
}
