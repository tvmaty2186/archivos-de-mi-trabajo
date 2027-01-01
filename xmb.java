package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.BundleDialogArgs;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xmb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebCustomDialog b;

    public /* synthetic */ xmb(WebCustomDialog webCustomDialog, int i2) {
        this.a = i2;
        this.b = webCustomDialog;
    }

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        WebCustomDialog webCustomDialog = this.b;
        switch (i2) {
            case 0:
                FragmentContainerView fragmentContainerView = ((y0a) webCustomDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                webCustomDialog.f1988h = true;
                webCustomDialog.C.removeCallbacksAndMessages(null);
                ((y0a) webCustomDialog.o()).q.setVisibility(8);
                Function0 function0 = webCustomDialog.y;
                if (function0 != null) {
                    webCustomDialog.y = null;
                    function0.invoke();
                }
                webCustomDialog.H("show");
                BundleDialogArgs bundleDialogArgs = webCustomDialog.A;
                if (bundleDialogArgs != null && !webCustomDialog.B) {
                    webCustomDialog.B = true;
                    fu0.a.g(bundleDialogArgs.getPopupId());
                }
                return Unit.a;
            case 1:
                VipDialogBean vipDialogBean = webCustomDialog.j;
                VipDialogBean vipDialogBeanDeepCopy = vipDialogBean != null ? vipDialogBean.deepCopy() : null;
                if (vipDialogBeanDeepCopy != null) {
                    VipSkuDetail product = vipDialogBeanDeepCopy.getProduct();
                    if (product != null) {
                        product.setOrder_source("");
                    }
                    vipDialogBeanDeepCopy.setPromotionMark("");
                    if (webCustomDialog.A == null) {
                        VipSkuDetail product2 = vipDialogBeanDeepCopy.getProduct();
                        if (product2 != null) {
                            product2.setCount_down(p.a.i());
                        }
                        vipDialogBeanDeepCopy.setCount_down(p.a.i());
                    } else if (webCustomDialog.q == 2) {
                        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = webCustomDialog.k;
                        int countDown = vipLimitTimeDiscountInfo != null ? vipLimitTimeDiscountInfo.getCountDown() : 0;
                        VipSkuDetail product3 = vipDialogBeanDeepCopy.getProduct();
                        if (product3 != null) {
                            product3.setCount_down(countDown);
                        }
                        vipDialogBeanDeepCopy.setCount_down(countDown);
                    }
                }
                return vipDialogBeanDeepCopy;
            case 2:
                webCustomDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                xw5 xw5Var = webCustomDialog.g;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 4:
                webCustomDialog.s = true;
                Function2 function2 = webCustomDialog.w;
                if (function2 != null) {
                    VipDialogBean vipDialogBean2 = webCustomDialog.j;
                    VipSkuDetail product4 = vipDialogBean2 != null ? vipDialogBean2.getProduct() : null;
                    ReportBean reportBean = webCustomDialog.l;
                    function2.invoke(product4, reportBean != null ? reportBean.getTraceId() : null);
                }
                webCustomDialog.dismissAllowingStateLoss();
                return Unit.a;
            default:
                xw5 xw5Var2 = webCustomDialog.g;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
        }
    }
}
