package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import defpackage.hd1;
import defpackage.ki1;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ Function2 c;

    public /* synthetic */ i(UnlockControlHelpView unlockControlHelpView, Function2 function2, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
        this.c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List<VipSkuDetail> vip_list;
        List<VipSkuDetail> vip_list2;
        List<VipSkuDetail> adVipList;
        int i2;
        UnlockModelBean unlockModelBean;
        List<SkuDetail> fast_pay_list;
        UnlockModelBean unlockModelBean2;
        List<SkuDetail> fast_pay_list2;
        UnlockModelBean unlockModelBean3;
        List<SkuDetail> fast_pay_list3;
        UnlockModelBean unlockModelBean4;
        List<SkuDetail> fast_pay_list4;
        int i3;
        UnlockModelBean unlockModelBean5;
        List<VipSkuDetail> vip_list3;
        UnlockModelBean unlockModelBean6;
        List<VipSkuDetail> vip_list4;
        UnlockModelBean unlockModelBean7;
        List<VipSkuDetail> vip_list5;
        UnlockModelBean unlockModelBean8;
        List<VipSkuDetail> vip_list6;
        h hVar;
        UnlockModelBean unlockModelBean9;
        List<SkuDetail> fast_pay_list5;
        UnlockModelBean unlockModelBean10;
        List<SkuDetail> fast_pay_list6;
        UnlockModelBean unlockModelBean11;
        List<SkuDetail> fast_pay_list7;
        int i4;
        UnlockModelBean unlockModelBean12;
        List<VipSkuDetail> vip_list7;
        UnlockModelBean unlockModelBean13;
        List<VipSkuDetail> vip_list8;
        UnlockModelBean unlockModelBean14;
        List<VipSkuDetail> vip_list9;
        UnlockModelBean unlockModelBean15;
        List<VipSkuDetail> vip_list10;
        int i5;
        UnlockModelBean unlockModelBean16;
        List<SkuDetail> fast_pay_list8;
        UnlockModelBean unlockModelBean17;
        List<SkuDetail> fast_pay_list9;
        UnlockModelBean unlockModelBean18;
        List<SkuDetail> fast_pay_list10;
        UnlockModelBean unlockModelBean19;
        List<SkuDetail> fast_pay_list11;
        final int size = 0;
        switch (this.a) {
            case 0:
                final VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                UnlockControlHelpView unlockControlHelpView = this.b;
                if (vipSkuDetail != null) {
                    h hVar2 = unlockControlHelpView.d;
                    UnlockModelBean unlockModelBean20 = hVar2 != null ? hVar2.l1 : null;
                    final int i6 = 1;
                    if (vipSkuDetail.getVipCategory() != 2 || unlockModelBean20 == null || (adVipList = unlockModelBean20.getAdVipList()) == null || !(!adVipList.isEmpty())) {
                        if (unlockModelBean20 != null && (vip_list2 = unlockModelBean20.getVip_list()) != null) {
                            hd1.w(new Function1() { // from class: lta
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    int i7 = i6;
                                    VipSkuDetail vipSkuDetail2 = vipSkuDetail;
                                    VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj3;
                                    switch (i7) {
                                        case 0:
                                            int i8 = UnlockControlHelpView.q;
                                            vipSkuDetail3.getClass();
                                            return Boolean.valueOf(vipSkuDetail3.getVip_type() == vipSkuDetail2.getVip_type());
                                        default:
                                            int i9 = UnlockControlHelpView.q;
                                            vipSkuDetail3.getClass();
                                            return Boolean.valueOf(vipSkuDetail3.getVip_type() == vipSkuDetail2.getVip_type());
                                    }
                                }
                            }, vip_list2);
                        }
                        if (unlockModelBean20 != null && (vip_list = unlockModelBean20.getVip_list()) != null) {
                            vip_list.add(0, vipSkuDetail);
                        }
                    } else {
                        List<VipSkuDetail> adVipList2 = unlockModelBean20.getAdVipList();
                        if (adVipList2 != null) {
                            hd1.w(new Function1() { // from class: lta
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    int i7 = size;
                                    VipSkuDetail vipSkuDetail2 = vipSkuDetail;
                                    VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj3;
                                    switch (i7) {
                                        case 0:
                                            int i8 = UnlockControlHelpView.q;
                                            vipSkuDetail3.getClass();
                                            return Boolean.valueOf(vipSkuDetail3.getVip_type() == vipSkuDetail2.getVip_type());
                                        default:
                                            int i9 = UnlockControlHelpView.q;
                                            vipSkuDetail3.getClass();
                                            return Boolean.valueOf(vipSkuDetail3.getVip_type() == vipSkuDetail2.getVip_type());
                                    }
                                }
                            }, adVipList2);
                        }
                        List<VipSkuDetail> adVipList3 = unlockModelBean20.getAdVipList();
                        if (adVipList3 != null) {
                            adVipList3.add(0, vipSkuDetail);
                        }
                    }
                } else {
                    int i7 = UnlockControlHelpView.q;
                }
                Context context = unlockControlHelpView.getContext();
                context.getClass();
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                ki1.C(androidx.lifecycle.b.a(appCompatActivity), null, null, new UnlockControlHelpView$checkVIPLimitDialog$3$1(appCompatActivity, unlockControlHelpView, this.c, vipSkuDetail, zBooleanValue, null), 3);
                break;
            default:
                UnlockControlHelpView unlockControlHelpView2 = this.b;
                List<SkuDetail> list = (List) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i8 = UnlockControlHelpView.q;
                try {
                    List list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        ComebackInfo comebackInfo = (ComebackInfo) com.newleaf.app.android.victor.manager.c.f2142h.getValue();
                        List<VipSkuDetail> vip_list11 = comebackInfo != null ? comebackInfo.getVip_list() : null;
                        if (vip_list11 != null) {
                            for (VipSkuDetail vipSkuDetail2 : vip_list11) {
                                h hVar3 = unlockControlHelpView2.d;
                                if (hVar3 == null || (unlockModelBean8 = hVar3.l1) == null || (vip_list6 = unlockModelBean8.getVip_list()) == null) {
                                    i3 = 0;
                                } else {
                                    Iterator<VipSkuDetail> it = vip_list6.iterator();
                                    i3 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        if (it.next().getVip_type() == vipSkuDetail2.getVip_type()) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                h hVar4 = unlockControlHelpView2.d;
                                if (i3 != -1) {
                                    if (hVar4 != null && (unlockModelBean7 = hVar4.l1) != null && (vip_list5 = unlockModelBean7.getVip_list()) != null) {
                                        vip_list5.remove(i3);
                                    }
                                    h hVar5 = unlockControlHelpView2.d;
                                    if (hVar5 != null && (unlockModelBean6 = hVar5.l1) != null && (vip_list4 = unlockModelBean6.getVip_list()) != null) {
                                        vip_list4.add(i3, vipSkuDetail2);
                                    }
                                } else if (hVar4 != null && (unlockModelBean5 = hVar4.l1) != null && (vip_list3 = unlockModelBean5.getVip_list()) != null) {
                                    vip_list3.add(0, vipSkuDetail2);
                                }
                            }
                        }
                        ComebackInfo comebackInfo2 = (ComebackInfo) com.newleaf.app.android.victor.manager.c.f2142h.getValue();
                        List<SkuDetail> iap_list = comebackInfo2 != null ? comebackInfo2.getIap_list() : null;
                        if (iap_list != null) {
                            for (SkuDetail skuDetail : iap_list) {
                                h hVar6 = unlockControlHelpView2.d;
                                if (hVar6 == null || (unlockModelBean4 = hVar6.l1) == null || (fast_pay_list4 = unlockModelBean4.getFast_pay_list()) == null) {
                                    i2 = 0;
                                } else {
                                    Iterator<SkuDetail> it2 = fast_pay_list4.iterator();
                                    i2 = 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i2 = -1;
                                            break;
                                        }
                                        if (it2.next().getGid() == skuDetail.getGid()) {
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                h hVar7 = unlockControlHelpView2.d;
                                if (i2 != -1) {
                                    if (hVar7 != null && (unlockModelBean3 = hVar7.l1) != null && (fast_pay_list3 = unlockModelBean3.getFast_pay_list()) != null) {
                                        fast_pay_list3.remove(i2);
                                    }
                                    h hVar8 = unlockControlHelpView2.d;
                                    if (hVar8 != null && (unlockModelBean2 = hVar8.l1) != null && (fast_pay_list2 = unlockModelBean2.getFast_pay_list()) != null) {
                                        fast_pay_list2.add(i2, skuDetail);
                                    }
                                } else if (hVar7 != null && (unlockModelBean = hVar7.l1) != null && (fast_pay_list = unlockModelBean.getFast_pay_list()) != null) {
                                    fast_pay_list.add(0, skuDetail);
                                }
                            }
                        }
                    } else {
                        for (SkuDetail skuDetail2 : list) {
                            int vip_type = skuDetail2.getVip_type();
                            h hVar9 = unlockControlHelpView2.d;
                            if (vip_type > 0) {
                                if (hVar9 == null || (unlockModelBean15 = hVar9.l1) == null || (vip_list10 = unlockModelBean15.getVip_list()) == null) {
                                    i4 = 0;
                                } else {
                                    Iterator<VipSkuDetail> it3 = vip_list10.iterator();
                                    i4 = 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            i4 = -1;
                                            break;
                                        }
                                        if (it3.next().getVip_type() == skuDetail2.getVip_type()) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                h hVar10 = unlockControlHelpView2.d;
                                if (i4 != -1) {
                                    if (hVar10 != null && (unlockModelBean14 = hVar10.l1) != null && (vip_list9 = unlockModelBean14.getVip_list()) != null) {
                                        vip_list9.remove(i4);
                                    }
                                    h hVar11 = unlockControlHelpView2.d;
                                    if (hVar11 != null && (unlockModelBean13 = hVar11.l1) != null && (vip_list8 = unlockModelBean13.getVip_list()) != null) {
                                        vip_list8.add(i4, (VipSkuDetail) skuDetail2);
                                    }
                                } else if (hVar10 != null && (unlockModelBean12 = hVar10.l1) != null && (vip_list7 = unlockModelBean12.getVip_list()) != null) {
                                    vip_list7.add(0, (VipSkuDetail) skuDetail2);
                                }
                            } else {
                                if (hVar9 == null || (unlockModelBean19 = hVar9.l1) == null || (fast_pay_list11 = unlockModelBean19.getFast_pay_list()) == null) {
                                    i5 = 0;
                                } else {
                                    Iterator<SkuDetail> it4 = fast_pay_list11.iterator();
                                    i5 = 0;
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            i5 = -1;
                                            break;
                                        }
                                        if (it4.next().getGid() == skuDetail2.getGid()) {
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                                h hVar12 = unlockControlHelpView2.d;
                                if (i5 != -1) {
                                    if (hVar12 != null && (unlockModelBean18 = hVar12.l1) != null && (fast_pay_list10 = unlockModelBean18.getFast_pay_list()) != null) {
                                        fast_pay_list10.remove(i5);
                                    }
                                    h hVar13 = unlockControlHelpView2.d;
                                    if (hVar13 != null && (unlockModelBean17 = hVar13.l1) != null && (fast_pay_list9 = unlockModelBean17.getFast_pay_list()) != null) {
                                        fast_pay_list9.add(i5, skuDetail2);
                                    }
                                } else if (hVar12 != null && (unlockModelBean16 = hVar12.l1) != null && (fast_pay_list8 = unlockModelBean16.getFast_pay_list()) != null) {
                                    fast_pay_list8.add(0, skuDetail2);
                                }
                            }
                        }
                    }
                    h hVar14 = unlockControlHelpView2.d;
                    if (hVar14 != null && (unlockModelBean11 = hVar14.l1) != null && (fast_pay_list7 = unlockModelBean11.getFast_pay_list()) != null) {
                        size = fast_pay_list7.size();
                    }
                    if (size > 4 && (hVar = unlockControlHelpView2.d) != null && (unlockModelBean9 = hVar.l1) != null && (fast_pay_list5 = unlockModelBean9.getFast_pay_list()) != null) {
                        h hVar15 = unlockControlHelpView2.d;
                        Integer numValueOf = (hVar15 == null || (unlockModelBean10 = hVar15.l1) == null || (fast_pay_list6 = unlockModelBean10.getFast_pay_list()) == null) ? null : Integer.valueOf(fast_pay_list6.size());
                        numValueOf.getClass();
                        List<SkuDetail> listSubList = fast_pay_list5.subList(4, numValueOf.intValue());
                        if (listSubList != null) {
                            listSubList.clear();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Context context2 = unlockControlHelpView2.getContext();
                context2.getClass();
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) context2;
                ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new UnlockControlHelpView$checkComebackDialog$2$1(appCompatActivity2, this.c, list, zBooleanValue2, null), 3);
                break;
        }
        return Unit.a;
    }
}
