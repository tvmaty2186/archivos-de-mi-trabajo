package com.newleaf.app.android.victor.common;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.NewVipBenefitsDesc;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.dialog.UserProtocolDialog;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.report.entity.ReportActivityParams;
import defpackage.b5;
import defpackage.c81;
import defpackage.do3;
import defpackage.ds5;
import defpackage.g58;
import defpackage.igb;
import defpackage.l2c;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.ok2;
import defpackage.os6;
import defpackage.pk2;
import defpackage.qk2;
import defpackage.qr5;
import defpackage.r32;
import defpackage.rg1;
import defpackage.s;
import defpackage.tv3;
import defpackage.u81;
import defpackage.wmb;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xxa;
import defpackage.yi1;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements LifecycleEventObserver {
    public final TabType a;
    public final CopyOnWriteArrayList b;
    public Object c;
    public final Lazy d;
    public boolean e;
    public qr5 f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f1922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f1923i;
    public boolean j;
    public final Lazy k;

    public b(TabType tabType) {
        tabType.getClass();
        this.a = tabType;
        this.b = new CopyOnWriteArrayList();
        this.d = kotlin.a.b(new ok2(this, 0));
        this.j = true;
        this.k = kotlin.a.b(new ok2(this, 1));
    }

    public static String h() {
        return do3.k(do3.i(AppConfig.INSTANCE.getApplication().getCacheDir().getAbsolutePath(), "/report_dialog/"), lt8.a.l, "_", xxa.a.A(), ".json");
    }

    public static void q(FragmentActivity fragmentActivity, NoticeDetail noticeDetail) {
        if (TextUtils.isEmpty(noticeDetail.getGif()) || r32.z().booleanValue()) {
            Set set = x94.a;
            x94.n(fragmentActivity, noticeDetail.getPic(), new rg1(1, fragmentActivity, noticeDetail), 8);
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new DialogManagerImp$showDefaultDialog$1(noticeDetail, fragmentActivity, null));
        }
    }

    public final void a(qk2 qk2Var) {
        qk2Var.getClass();
        if (r(qk2Var)) {
            return;
        }
        this.b.add(qk2Var);
    }

    public final void b(qk2 qk2Var) {
        qk2Var.getClass();
        if (r(qk2Var)) {
            return;
        }
        this.b.add(0, qk2Var);
    }

    public final void c(VictorNoticeDialog victorNoticeDialog) {
        l(wq8.a(VictorNoticeDialog.class));
        if (r(victorNoticeDialog)) {
            return;
        }
        this.b.add(victorNoticeDialog);
    }

    public final void d() {
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((qk2) next) instanceof wmb));
            qk2 qk2Var = (qk2) next;
            if (qk2Var != null) {
                copyOnWriteArrayList.remove(qk2Var);
            }
        }
    }

    public final void e(WebCustomDialog webCustomDialog) {
        Object next;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qk2 qk2Var = (qk2) next;
            if ((qk2Var instanceof WebCustomDialog) && ((WebCustomDialog) qk2Var).q == 2) {
                break;
            }
        }
        if (((qk2) next) != null || igb.d.a(VipLimitTimeDiscountManager$DialogShowScene.DISCOVER)) {
            return;
        }
        a(webCustomDialog);
    }

    public final void f(String str) {
        if (this.a != TabType.HOME) {
            return;
        }
        if (!this.b.isEmpty()) {
            n(str);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.d.getValue();
        if (copyOnWriteArrayList == null) {
            return;
        }
        ArrayList arrayList = d.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (obj instanceof com.newleaf.app.android.victor.dialog.g) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList.size() != arrayList2.size()) {
                n(str);
                return;
            }
        }
        d.d = null;
        copyOnWriteArrayList.clear();
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.k.getValue();
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(new s(this, 12));
        }
    }

    public final void g() {
        this.e = false;
        this.c = null;
        f("clearAll");
        this.b.clear();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.d.getValue();
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        d.d = null;
    }

    public final boolean i(c81 c81Var) {
        if (c81Var.isInstance(this.c)) {
            return true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (c81Var.isInstance((qk2) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void j(qr5 qr5Var, tv3 tv3Var, tv3 tv3Var2) {
        boolean zBooleanValue;
        Boolean userProtocolSwitch;
        ThreadPoolExecutor threadPoolExecutor;
        qr5Var.getClass();
        this.f1922h = tv3Var;
        this.f1923i = tv3Var2;
        TabType tabType = TabType.HOME;
        TabType tabType2 = this.a;
        if (tabType2 == tabType && (threadPoolExecutor = (ThreadPoolExecutor) this.k.getValue()) != null) {
            threadPoolExecutor.execute(new s(this, 13));
        }
        if (tabType2 == tabType || tabType2 == TabType.FOR_YOU) {
            UserInfo userInfoB = xxa.a.B();
            if ((userInfoB == null || (userProtocolSwitch = userInfoB.getUserProtocolSwitch()) == null) ? true : userProtocolSwitch.booleanValue()) {
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                zBooleanValue = g58Var.a("user_protocol", true).booleanValue();
            } else {
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                com.newleaf.app.android.victor.util.g.w0();
                zBooleanValue = false;
            }
            this.j = !zBooleanValue;
        }
        this.g = xxa.a.A();
        qr5 qr5Var2 = this.f;
        if (qr5Var2 != null) {
            qr5Var2.c(this);
        }
        qr5Var.a(this);
        this.f = qr5Var;
    }

    public final boolean k() {
        qr5 qr5Var = this.f;
        return qr5Var != null && qr5Var.b() == Lifecycle$State.RESUMED && !this.e && this.j;
    }

    public final void l(c81 c81Var) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        for (Object obj : copyOnWriteArrayList) {
            if (c81Var.isInstance((qk2) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        copyOnWriteArrayList.removeAll(CollectionsKt.t0(arrayList));
    }

    public final void m(c81 c81Var) {
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        Iterator it = copyOnWriteArrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!c81Var.isInstance((qk2) next));
        qk2 qk2Var = (qk2) next;
        if (qk2Var != null) {
            copyOnWriteArrayList.remove(qk2Var);
        }
    }

    public final void n(String str) {
        if (this.a != TabType.HOME) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<Activity> copyOnWriteArrayList = os6.a.b;
            copyOnWriteArrayList.getClass();
            for (Activity activity : copyOnWriteArrayList) {
                arrayList.add(new ReportActivityParams(activity.getClass().getSimpleName(), activity instanceof AppCompatActivity ? ((AppCompatActivity) activity).getLifecycle().b().toString() : ""));
            }
            ArrayList arrayList2 = new ArrayList();
            for (qk2 qk2Var : this.b) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", qk2Var.b());
                linkedHashMap.put("name", qk2Var.getClass().getSimpleName());
                linkedHashMap.put("show_time", Long.valueOf(qk2Var.getF1985i()));
                linkedHashMap.put("close_time", Long.valueOf(qk2Var.getJ()));
                arrayList2.add(linkedHashMap);
            }
            CopyOnWriteArrayList<qk2> copyOnWriteArrayList2 = (CopyOnWriteArrayList) this.d.getValue();
            if (copyOnWriteArrayList2 != null) {
                for (qk2 qk2Var2 : copyOnWriteArrayList2) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("id", qk2Var2.b());
                    linkedHashMap2.put("name", qk2Var2.getClass().getSimpleName());
                    linkedHashMap2.put("show_time", Long.valueOf(qk2Var2.getF1985i()));
                    linkedHashMap2.put("close_time", Long.valueOf(qk2Var2.getJ()));
                    arrayList2.add(linkedHashMap2);
                }
            }
            String str2 = this.g;
            boolean z = (str2 == null || str2.length() == 0 || MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(this.g) || Intrinsics.b(this.g, xxa.a.A())) ? false : true;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("cur_activity_list", arrayList);
            boolean z2 = d.a;
            linkedHashMap3.put("report_before_activity_list", (List) d.g.getValue());
            linkedHashMap3.put("report_after_activity_list", (List) d.f1926h.getValue());
            linkedHashMap3.put("notices", d.d);
            linkedHashMap3.put("report_begin_time", Long.valueOf(d.e));
            linkedHashMap3.put("report_duration", Long.valueOf(d.f));
            linkedHashMap3.put("is_change_user", Boolean.valueOf(z));
            if (z) {
                linkedHashMap3.put("last_user_id", this.g);
            }
            linkedHashMap3.put("dialogs", arrayList2);
            linkedHashMap3.put("scene", str);
            LinkedHashMap linkedHashMapT1 = lt8.a.t1("m_custom_log", "notice_dialog_exception", linkedHashMap3);
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.k.getValue();
            if (threadPoolExecutor != null) {
                threadPoolExecutor.execute(new u81(linkedHashMapT1, this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o() {
        this.e = false;
        this.c = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            g();
            d.d = null;
            if (ds5Var.getLifecycle() == this.f) {
                this.f = null;
            }
            this.f1922h = null;
            this.f1923i = null;
            return;
        }
        if (lifecycle$Event == Lifecycle$Event.ON_RESUME) {
            HashMap map = nk2.a;
            TabType tabType = this.a;
            nk2.b = tabType;
            int i2 = 0;
            switch (pk2.$EnumSwitchMapping$0[tabType.ordinal()]) {
                case 1:
                    yt9 yt9Var = e.a;
                    ArrayList arrayListB = e.b();
                    if (arrayListB != null) {
                        int size = arrayListB.size();
                        while (i2 < size) {
                            Object obj = arrayListB.get(i2);
                            i2++;
                            a((qk2) obj);
                        }
                    }
                    break;
                case 2:
                    yt9 yt9Var2 = e.a;
                    ArrayList arrayListC = e.c();
                    if (arrayListC != null) {
                        int size2 = arrayListC.size();
                        while (i2 < size2) {
                            Object obj2 = arrayListC.get(i2);
                            i2++;
                            a((qk2) obj2);
                        }
                    }
                    break;
                case 3:
                    yt9 yt9Var3 = e.a;
                    ArrayList arrayListE = e.e();
                    if (arrayListE != null) {
                        int size3 = arrayListE.size();
                        while (i2 < size3) {
                            Object obj3 = arrayListE.get(i2);
                            i2++;
                            a((qk2) obj3);
                        }
                    }
                    break;
                case 4:
                    yt9 yt9Var4 = e.a;
                    ArrayList arrayListI = e.i();
                    if (arrayListI != null) {
                        int size4 = arrayListI.size();
                        while (i2 < size4) {
                            Object obj4 = arrayListI.get(i2);
                            i2++;
                            a((qk2) obj4);
                        }
                    }
                    break;
                case 5:
                    yt9 yt9Var5 = e.a;
                    ArrayList arrayListM = e.m();
                    if (arrayListM != null) {
                        int size5 = arrayListM.size();
                        while (i2 < size5) {
                            Object obj5 = arrayListM.get(i2);
                            i2++;
                            a((qk2) obj5);
                        }
                    }
                    break;
                case 6:
                case 7:
                    break;
                case 8:
                    yt9 yt9Var6 = e.a;
                    ArrayList arrayListG = e.g();
                    if (arrayListG != null) {
                        int size6 = arrayListG.size();
                        while (i2 < size6) {
                            Object obj6 = arrayListG.get(i2);
                            i2++;
                            a((qk2) obj6);
                        }
                    }
                    break;
                default:
                    l2c.g();
                    return;
            }
            p();
        }
    }

    public final void p() {
        qk2 qk2Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList.isEmpty() || !k() || (qk2Var = (qk2) copyOnWriteArrayList.remove(0)) == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) this.d.getValue();
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.add(qk2Var);
        }
        this.e = true;
        this.c = qk2Var;
        qk2Var.e(this.a);
        Function0 function0 = this.f1923i;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean r(qk2 qk2Var) {
        if (!k() || !this.b.isEmpty()) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.d.getValue();
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(qk2Var);
        }
        this.e = true;
        this.c = qk2Var;
        qk2Var.e(this.a);
        Function0 function0 = this.f1923i;
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }

    public final void s() {
        this.c = null;
        this.e = false;
        if (!this.b.isEmpty()) {
            p();
            return;
        }
        Function0 function0 = this.f1922h;
        if (function0 != null) {
            function0.invoke();
        }
        f("noShowNext");
    }

    public final void t(FragmentActivity fragmentActivity, ArrayList arrayList) {
        arrayList.getClass();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            NoticeDetail noticeDetail = (NoticeDetail) obj;
            int type = noticeDetail.getType();
            if (type == 5) {
                a(new yi1(fragmentActivity, noticeDetail));
                boolean z = d.a;
            } else if (type != 7) {
                if (type != 8) {
                    q(fragmentActivity, noticeDetail);
                } else {
                    if (noticeDetail.getUiType() == 1) {
                        List<String> newVipBenefits = noticeDetail.getNewVipBenefits();
                        if (newVipBenefits != null) {
                            String title = noticeDetail.getTitle();
                            if (title == null) {
                                title = "";
                            }
                            a(new b5(fragmentActivity, new NewVipBenefitsDesc(title, newVipBenefits, noticeDetail)));
                        }
                    } else {
                        q(fragmentActivity, noticeDetail);
                    }
                    boolean z2 = d.a;
                }
            }
        }
    }

    public final void u(w wVar, String str) {
        boolean zBooleanValue;
        Boolean userProtocolSwitch;
        wVar.getClass();
        UserInfo userInfoB = xxa.a.B();
        if ((userInfoB == null || (userProtocolSwitch = userInfoB.getUserProtocolSwitch()) == null) ? true : userProtocolSwitch.booleanValue()) {
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            zBooleanValue = g58Var.a("user_protocol", true).booleanValue();
        } else {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            com.newleaf.app.android.victor.util.g.w0();
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            UserProtocolDialog userProtocolDialog = new UserProtocolDialog();
            userProtocolDialog.g = new ok2(this, 2);
            Bundle bundle = new Bundle();
            bundle.putString("params_key_from_page", str);
            userProtocolDialog.setArguments(bundle);
            this.c = userProtocolDialog;
            this.e = true;
            userProtocolDialog.show(wVar, "UserProtocolDialog");
        }
    }
}
