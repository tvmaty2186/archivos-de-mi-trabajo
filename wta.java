package defpackage;

import com.newleaf.app.android.victor.bean.SkuDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wta implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c47 b;
    public final /* synthetic */ SkuDetail c;

    public /* synthetic */ wta(c47 c47Var, SkuDetail skuDetail, int i2) {
        this.a = i2;
        this.b = c47Var;
        this.c = skuDetail;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SkuDetail skuDetail = this.c;
        c47 c47Var = this.b;
        switch (i2) {
            case 0:
                c47Var.invoke(skuDetail);
                break;
            default:
                c47Var.invoke(skuDetail);
                break;
        }
        return Unit.a;
    }
}
