package defpackage;

import com.newleaf.app.android.victor.bean.VipSkuDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zn2 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jk9 b;
    public final /* synthetic */ uka c;

    public zn2(uka ukaVar, jk9 jk9Var) {
        this.a = 0;
        this.c = ukaVar;
        this.b = jk9Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        uka ukaVar = this.c;
        jk9 jk9Var = this.b;
        switch (i2) {
            case 0:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                ((Boolean) obj2).getClass();
                Function1 function1 = ukaVar.q;
                if (function1 != null) {
                    function1.invoke(vipSkuDetail);
                }
                jk9Var.b.invoke();
                break;
            case 1:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str = (String) obj2;
                jx5 jx5Var = jk9Var.c;
                Unit unit = Unit.a;
                Function2 function2 = ukaVar.r;
                if (function2 != null) {
                    function2.invoke(vipSkuDetail2, str);
                }
                break;
            default:
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj;
                String str2 = (String) obj2;
                jx5 jx5Var2 = jk9Var.c;
                Unit unit2 = Unit.a;
                Function2 function3 = ukaVar.s;
                if (function3 != null) {
                    function3.invoke(vipSkuDetail3, str2);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zn2(jk9 jk9Var, uka ukaVar, int i2) {
        this.a = i2;
        this.b = jk9Var;
        this.c = ukaVar;
    }
}
