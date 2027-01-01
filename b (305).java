package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.manager.l;
import defpackage.b46;
import defpackage.cp3;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.je2;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mr6;
import defpackage.n3b;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qp;
import defpackage.xd2;
import defpackage.xxa;
import defpackage.yd2;
import defpackage.yg4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.newleaf.app.android.victor.profile.setting.deleteaccount.b {
    public boolean A;
    public volatile boolean B;
    public volatile boolean C;
    public boolean D;
    public boolean E;
    public final ObservableArrayList l = new ObservableArrayList();
    public final ObservableArrayList m = new ObservableArrayList();
    public final mr6 n = new mr6();
    public final mr6 o = new mr6();
    public final mr6 p = new mr6(Boolean.FALSE);
    public final mr6 q = new mr6();
    public final cp3 r = new cp3(1);
    public final cp3 s = new cp3(1);
    public final cp3 t = new cp3(1);
    public String u = "";
    public boolean v;
    public DeleteAccountNoticeInfo w;
    public Account x;
    public volatile int y;
    public volatile int z;

    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object l(b bVar, String str, String str2, ContinuationImpl continuationImpl) {
        DeleteAccountViewModelV2$requestDeleteAccount$1 deleteAccountViewModelV2$requestDeleteAccount$1;
        BaseResp baseResp;
        mr6 mr6Var = bVar.q;
        if (continuationImpl instanceof DeleteAccountViewModelV2$requestDeleteAccount$1) {
            deleteAccountViewModelV2$requestDeleteAccount$1 = (DeleteAccountViewModelV2$requestDeleteAccount$1) continuationImpl;
            int i2 = deleteAccountViewModelV2$requestDeleteAccount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deleteAccountViewModelV2$requestDeleteAccount$1.label = i2 - Integer.MIN_VALUE;
            } else {
                deleteAccountViewModelV2$requestDeleteAccount$1 = new DeleteAccountViewModelV2$requestDeleteAccount$1(bVar, continuationImpl);
            }
        } else {
            deleteAccountViewModelV2$requestDeleteAccount$1 = new DeleteAccountViewModelV2$requestDeleteAccount$1(bVar, continuationImpl);
        }
        Object objR0 = deleteAccountViewModelV2$requestDeleteAccount$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = deleteAccountViewModelV2$requestDeleteAccount$1.label;
        if (i3 == 0) {
            kotlin.b.b(objR0);
            n3b n3bVarC = qp.c();
            deleteAccountViewModelV2$requestDeleteAccount$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            deleteAccountViewModelV2$requestDeleteAccount$1.L$1 = str2;
            deleteAccountViewModelV2$requestDeleteAccount$1.label = 1;
            objR0 = n3bVarC.r0(str, deleteAccountViewModelV2$requestDeleteAccount$1);
            if (objR0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str2 = (String) deleteAccountViewModelV2$requestDeleteAccount$1.L$1;
            str = (String) deleteAccountViewModelV2$requestDeleteAccount$1.L$0;
            kotlin.b.b(objR0);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            baseResp = (BaseResp) deleteAccountViewModelV2$requestDeleteAccount$1.L$2;
            str2 = (String) deleteAccountViewModelV2$requestDeleteAccount$1.L$1;
            kotlin.b.b(objR0);
        }
        if (baseResp.isSuccess()) {
            p("delete_success", "delete_double_check", str2, null, null);
            l.L(xxa.a, new je2(bVar, 3));
        } else if (baseResp.code == 6100001) {
            mr6Var.postValue(UIStatus.STATE_HIDE_LOADING);
            bVar.f2284h.postValue(Boxing.boxInt(3));
        } else {
            p("delete_fail", "delete_double_check", str2, null, null);
            mr6Var.postValue(UIStatus.STATE_REQUEST_ERROR);
        }
        return Unit.a;
        BaseResp baseResp2 = (BaseResp) objR0;
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        DeleteAccountViewModelV2$requestDeleteAccount$$inlined$runOnMain$1 deleteAccountViewModelV2$requestDeleteAccount$$inlined$runOnMain$1 = new DeleteAccountViewModelV2$requestDeleteAccount$$inlined$runOnMain$1(null, bVar);
        deleteAccountViewModelV2$requestDeleteAccount$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        deleteAccountViewModelV2$requestDeleteAccount$1.L$1 = str2;
        deleteAccountViewModelV2$requestDeleteAccount$1.L$2 = baseResp2;
        deleteAccountViewModelV2$requestDeleteAccount$1.I$0 = 0;
        deleteAccountViewModelV2$requestDeleteAccount$1.label = 2;
        if (ki1.S(yg4Var, deleteAccountViewModelV2$requestDeleteAccount$$inlined$runOnMain$1, deleteAccountViewModelV2$requestDeleteAccount$1) != coroutine_suspended) {
            baseResp = baseResp2;
            if (baseResp.isSuccess()) {
                p("delete_success", "delete_double_check", str2, null, null);
                l.L(xxa.a, new je2(bVar, 3));
            } else if (baseResp.code == 6100001) {
                mr6Var.postValue(UIStatus.STATE_HIDE_LOADING);
                bVar.f2284h.postValue(Boxing.boxInt(3));
            } else {
                p("delete_fail", "delete_double_check", str2, null, null);
                mr6Var.postValue(UIStatus.STATE_REQUEST_ERROR);
            }
            return Unit.a;
        }
        return coroutine_suspended;
    }

    public static void p(String str, String str2, String str3, DeleteAccountPageStatus deleteAccountPageStatus, ArrayList arrayList) {
        LinkedHashMap linkedHashMapP = dv9.p(str, str3, "_action", str);
        linkedHashMapP.put("_page_name", str2);
        linkedHashMapP.put("popup_name", str3);
        if (deleteAccountPageStatus != null) {
            linkedHashMapP.put("page_status", deleteAccountPageStatus);
        }
        if (arrayList != null) {
            linkedHashMapP.put("questionnaire_page_status", arrayList);
        }
        lt8.a.I("m_custom_event", "delete_warning_click_v2", linkedHashMapP);
    }

    public final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.l;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            if (((yd2) t).b()) {
                arrayList.add(t);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                if (((yd2) obj) instanceof xd2) {
                    if (!StringsKt.V(this.u)) {
                        break;
                    }
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj2 = arrayList.get(i2);
            i2++;
            yd2 yd2Var = (yd2) obj2;
            arrayList2.add(new DeleteAccountReasonInfo(yd2Var instanceof xd2 ? this.u : yd2Var.getContent(), yd2Var.getId()));
        }
        return arrayList2;
    }

    public final void n() {
        if (this.A) {
            return;
        }
        boolean zIsEmpty = this.l.isEmpty();
        mr6 mr6Var = this.n;
        if (!zIsEmpty && !this.m.isEmpty()) {
            mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
            return;
        }
        this.A = true;
        mr6Var.setValue(UIStatus.STATE_SHOW_LOADING);
        h("api/video/user/getDeleteAccountInfo", new je2(this, 0), new DeleteAccountViewModelV2$getDeleteAccountInfo$2(this, null));
    }

    public final void o() {
        this.A = false;
        this.l.clear();
        this.m.clear();
        this.o.setValue("");
        this.y = 0;
        this.z = 0;
        this.w = null;
        this.x = null;
        this.p.setValue(Boolean.FALSE);
        this.n.setValue(UIStatus.STATE_REQUEST_ERROR);
    }

    public final void q(int i2) {
        yd2 yd2Var = (yd2) CollectionsKt.R(i2, this.l);
        if (yd2Var == null) {
            return;
        }
        yd2Var.a(!yd2Var.b());
        if ((yd2Var instanceof xd2) && !((xd2) yd2Var).c) {
            this.u = "";
        }
        r();
        this.r.setValue(Integer.valueOf(i2));
    }

    public final void r() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.l;
        int size = observableArrayList.size();
        boolean z2 = false;
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            if (t instanceof xd2) {
                arrayList.add(t);
            }
        }
        xd2 xd2Var = (xd2) CollectionsKt.firstOrNull(arrayList);
        if (!observableArrayList.isEmpty()) {
            int size2 = observableArrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    z = false;
                    break;
                }
                T t2 = observableArrayList.get(i3);
                i3++;
                if (((yd2) t2).b()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        boolean z3 = (xd2Var != null && xd2Var.c && StringsKt.V(this.u)) ? false : true;
        if (z && z3) {
            z2 = true;
        }
        this.p.setValue(Boolean.valueOf(z2));
    }
}
