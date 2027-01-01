package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.vip.VipInfo;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class bhb implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipMainActivityV2 b;

    public /* synthetic */ bhb(VipMainActivityV2 vipMainActivityV2, int i2) {
        this.a = i2;
        this.b = vipMainActivityV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VipInfo vip_module;
        int i2 = this.a;
        Intent intent = null;
        Object obj3 = null;
        VipSkuDetail vipSkuDetail = null;
        Intent intent2 = null;
        VipMainActivityV2 vipMainActivityV2 = this.b;
        switch (i2) {
            case 0:
                HallBookBean hallBookBean = (HallBookBean) obj;
                String str = (String) obj2;
                int i3 = VipMainActivityV2.W;
                hallBookBean.getClass();
                str.getClass();
                VipMainActivityV2 vipMainActivityV3 = this.b;
                w supportFragmentManager = vipMainActivityV3.getSupportFragmentManager();
                supportFragmentManager.getClass();
                b.a(vipMainActivityV3, supportFragmentManager, vipMainActivityV3.getLifecycle(), "my_vip", hallBookBean.getBook_id(), 20004, str, null, null, null, 896);
                break;
            case 1:
                int i4 = VipMainActivityV2.W;
                vipMainActivityV2.L((VipSkuDetail) obj, (SubscriptionCouponInfo) obj2);
                break;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i5 = VipMainActivityV2.W;
                Object[] objArr = vipMainActivityV2.R() || ((a) vipMainActivityV2.D()).n == 110 || Intrinsics.b(((a) vipMainActivityV2.D()).q, "story_vote");
                if (objArr == true) {
                    vipMainActivityV2.T(iIntValue != 1 || zBooleanValue);
                    os6.a.b("EarnRewardsActivity");
                    if (iIntValue == 1) {
                        intent2 = new Intent();
                        intent2.putExtra("isLoginNewUser", zBooleanValue);
                    }
                    vipMainActivityV2.setResult(106, intent2);
                    vipMainActivityV2.finish();
                } else if (objArr == true) {
                    os6.a.b("EarnRewardsActivity");
                    if (iIntValue == 1) {
                        intent = new Intent();
                        intent.putExtra("isLoginNewUser", zBooleanValue);
                    }
                    vipMainActivityV2.setResult(106, intent);
                    vipMainActivityV2.finish();
                }
                break;
            case 3:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str2 = (String) obj2;
                int i6 = VipMainActivityV2.W;
                ((a) vipMainActivityV2.D()).j(true);
                vipMainActivityV2.W(vipSkuDetail2, str2 != null ? str2 : "", PopPosition.VIP_RETAIN.getValue());
                break;
            case 4:
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj;
                String str3 = (String) obj2;
                int i7 = VipMainActivityV2.W;
                ((a) vipMainActivityV2.D()).j(false);
                vipMainActivityV2.W(vipSkuDetail3, str3 != null ? str3 : "", PopPosition.VIP_DISCOUNT.getValue());
                break;
            default:
                VipSkuDetail vipSkuDetail4 = (VipSkuDetail) obj;
                ((Boolean) obj2).getClass();
                int i8 = VipMainActivityV2.W;
                com.newleaf.app.android.victor.deeplink.b.I.H = null;
                if (vipSkuDetail4 != null) {
                    a aVar = (a) vipMainActivityV2.D();
                    String product_id = vipSkuDetail4.getProduct_id();
                    try {
                        VipMainInfoResp vipMainInfoResp = (VipMainInfoResp) aVar.g.getValue();
                        List<VipSkuDetail> vip_list = (vipMainInfoResp == null || (vip_module = vipMainInfoResp.getVip_module()) == null) ? null : vip_module.getVip_list();
                        if (vip_list != null) {
                            for (Object obj4 : vip_list) {
                                if (TextUtils.equals(product_id, ((VipSkuDetail) obj4).getProduct_id())) {
                                    obj3 = obj4;
                                    break;
                                }
                            }
                            vipSkuDetail = (VipSkuDetail) obj3;
                        }
                        if (vipSkuDetail == null || vipSkuDetail.getHasDiscount() == 0) {
                            aVar.j(false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
        }
        return Unit.a;
    }
}
