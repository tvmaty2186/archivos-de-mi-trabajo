package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.manager.l;
import defpackage.b0;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mr6;
import defpackage.n3b;
import defpackage.qd0;
import defpackage.qp;
import defpackage.rd0;
import defpackage.xxa;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2284h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2285i = 11000;
    public final long j = 1000;
    public final Lazy k = kotlin.a.b(new qd0(this, 0));

    public static void k(String str, String str2, String str3) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_page_name", str2);
        if (str3 != null) {
            linkedHashMap.put("page_status", str3);
        }
        lt8.a.I("m_custom_event", "delete_warning_click", linkedHashMap);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        ((rd0) this.k.getValue()).cancel();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, String str2, ContinuationImpl continuationImpl) {
        BaseDeleteAccountViewModel$deleteAccount$1 baseDeleteAccountViewModel$deleteAccount$1;
        if (continuationImpl instanceof BaseDeleteAccountViewModel$deleteAccount$1) {
            baseDeleteAccountViewModel$deleteAccount$1 = (BaseDeleteAccountViewModel$deleteAccount$1) continuationImpl;
            int i2 = baseDeleteAccountViewModel$deleteAccount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                baseDeleteAccountViewModel$deleteAccount$1.label = i2 - Integer.MIN_VALUE;
            } else {
                baseDeleteAccountViewModel$deleteAccount$1 = new BaseDeleteAccountViewModel$deleteAccount$1(this, continuationImpl);
            }
        } else {
            baseDeleteAccountViewModel$deleteAccount$1 = new BaseDeleteAccountViewModel$deleteAccount$1(this, continuationImpl);
        }
        Object objR0 = baseDeleteAccountViewModel$deleteAccount$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = baseDeleteAccountViewModel$deleteAccount$1.label;
        if (i3 == 0) {
            kotlin.b.b(objR0);
            n3b n3bVarC = qp.c();
            n3bVarC.getClass();
            baseDeleteAccountViewModel$deleteAccount$1.L$0 = str;
            baseDeleteAccountViewModel$deleteAccount$1.L$1 = str2;
            baseDeleteAccountViewModel$deleteAccount$1.label = 1;
            objR0 = n3bVarC.r0("", baseDeleteAccountViewModel$deleteAccount$1);
            if (objR0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = (String) baseDeleteAccountViewModel$deleteAccount$1.L$1;
            str = (String) baseDeleteAccountViewModel$deleteAccount$1.L$0;
            kotlin.b.b(objR0);
        }
        BaseResp baseResp = (BaseResp) objR0;
        if (baseResp.isSuccess()) {
            k("delete_success", str, str2);
            l.L(xxa.a, new b0(this, 20));
        } else {
            int i4 = baseResp.code;
            mr6 mr6Var = this.f2284h;
            if (i4 == 6100001) {
                mr6Var.postValue(Boxing.boxInt(3));
                k("delete_fail", str, str2);
            } else {
                mr6Var.postValue(Boxing.boxInt(2));
                k("delete_fail", str, str2);
            }
        }
        return Unit.a;
    }
}
