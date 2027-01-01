package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pe1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComebackWebDialog b;

    public /* synthetic */ pe1(ComebackWebDialog comebackWebDialog, int i2) {
        this.a = i2;
        this.b = comebackWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2 = this.a;
        ComebackWebDialog comebackWebDialog = this.b;
        switch (i2) {
            case 0:
                FragmentContainerView fragmentContainerView = ((y0a) comebackWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                comebackWebDialog.f1978h = true;
                comebackWebDialog.x.removeCallbacksAndMessages(null);
                ((y0a) comebackWebDialog.o()).q.setVisibility(8);
                Function0 function0 = comebackWebDialog.v;
                if (function0 != null) {
                    comebackWebDialog.v = null;
                    function0.invoke();
                }
                comebackWebDialog.H("show", "");
                ArrayList arrayList3 = new ArrayList();
                ComebackInfo comebackInfo = comebackWebDialog.f1979i;
                if (comebackInfo != null) {
                    List<SkuDetail> iap_list = comebackInfo.getIap_list();
                    if (iap_list != null) {
                        arrayList = new ArrayList();
                        Iterator<T> it = iap_list.iterator();
                        while (it.hasNext()) {
                            String report = ((SkuDetail) it.next()).getReport();
                            if (report != null) {
                                arrayList.add(report);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && (!arrayList.isEmpty())) {
                        arrayList3.addAll(arrayList);
                    }
                    List<VipSkuDetail> vip_list = comebackInfo.getVip_list();
                    if (vip_list != null) {
                        arrayList2 = new ArrayList();
                        Iterator<T> it2 = vip_list.iterator();
                        while (it2.hasNext()) {
                            String report2 = ((VipSkuDetail) it2.next()).getReport();
                            if (report2 != null) {
                                arrayList2.add(report2);
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null && (!arrayList2.isEmpty())) {
                        arrayList3.addAll(arrayList2);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    c cVar = lt8.a;
                    ReportBean reportBean = comebackWebDialog.j;
                    String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                    ReportBean reportBean2 = comebackWebDialog.j;
                    c.x0(cVar, sceneName, reportBean2 != null ? reportBean2.getPageName() : null, arrayList3, PopPosition.RETURN_GIFT_PACK_POPUP.getValue(), -1, "return_gift_pack_popup", 128);
                }
                return Unit.a;
            case 1:
                ComebackInfo comebackInfo2 = comebackWebDialog.f1979i;
                ComebackInfo comebackInfoDeepCopy = comebackInfo2 != null ? comebackInfo2.deepCopy() : null;
                if (comebackInfoDeepCopy != null) {
                    comebackInfoDeepCopy.setSus_config(null);
                }
                if (comebackInfoDeepCopy != null) {
                    if (com.newleaf.app.android.victor.manager.c.c < 0) {
                        com.newleaf.app.android.victor.manager.c.c = 0;
                    }
                    rv.S("ComebackTimeDiscountManager", "--getCountDownValue = " + com.newleaf.app.android.victor.manager.c.c + " --");
                    comebackInfoDeepCopy.setCount_down(com.newleaf.app.android.victor.manager.c.c);
                }
                return comebackInfoDeepCopy;
            case 2:
                comebackWebDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                xw5 xw5Var = comebackWebDialog.g;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 4:
                comebackWebDialog.o = true;
                comebackWebDialog.dismissAllowingStateLoss();
                return Unit.a;
            default:
                xw5 xw5Var2 = comebackWebDialog.g;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
        }
    }
}
