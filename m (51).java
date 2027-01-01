package com.newleaf.app.android.victor.manager;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SysConfigInfo;
import com.newleaf.app.android.victor.common.VictorNoticeData;
import com.newleaf.app.android.victor.hall.TabType;
import defpackage.dq8;
import defpackage.ds5;
import defpackage.e92;
import defpackage.eq8;
import defpackage.f6c;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.n3b;
import defpackage.nk2;
import defpackage.qp;
import defpackage.rv;
import defpackage.xh5;
import defpackage.xxa;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements e92 {
    public static final m a = new m();
    public static xh5 b;
    public static ds5 c;
    public static boolean d;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(m mVar, ContinuationImpl continuationImpl) {
        VictorNoticeManager$requestNotice$1 victorNoticeManager$requestNotice$1;
        mVar.getClass();
        if (continuationImpl instanceof VictorNoticeManager$requestNotice$1) {
            victorNoticeManager$requestNotice$1 = (VictorNoticeManager$requestNotice$1) continuationImpl;
            int i2 = victorNoticeManager$requestNotice$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                victorNoticeManager$requestNotice$1.label = i2 - Integer.MIN_VALUE;
            } else {
                victorNoticeManager$requestNotice$1 = new VictorNoticeManager$requestNotice$1(mVar, continuationImpl);
            }
        } else {
            victorNoticeManager$requestNotice$1 = new VictorNoticeManager$requestNotice$1(mVar, continuationImpl);
        }
        Object objS1 = victorNoticeManager$requestNotice$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = victorNoticeManager$requestNotice$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS1);
            if (xxa.a.z() <= 0) {
                rv.C("VictorNoticeManager", "requestNotice, uid<=0 skip request");
                return Unit.a;
            }
            rv.S("VictorNoticeManager", "requestNotice start request");
            n3b n3bVarC = qp.c();
            victorNoticeManager$requestNotice$1.label = 1;
            objS1 = n3bVarC.S1(victorNoticeManager$requestNotice$1);
            if (objS1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS1);
        }
        BaseResp baseResp = (BaseResp) objS1;
        if (baseResp == null || !baseResp.isResponceOk()) {
            rv.C("VictorNoticeManager", "requestNotice error  code:" + (baseResp != null ? Boxing.boxInt(baseResp.code) : null) + "  msg:" + (baseResp != null ? baseResp.msg : null));
        } else {
            VictorNoticeData victorNoticeData = (VictorNoticeData) baseResp.data;
            if (victorNoticeData == null) {
                return Unit.a;
            }
            String remindId = victorNoticeData.getRemindId();
            if (remindId == null || remindId.length() <= 0) {
                VictorNoticeData victorNoticeData2 = (VictorNoticeData) baseResp.data;
                jl5.t("requestNotice error remindId:", victorNoticeData2 != null ? victorNoticeData2.getRemindId() : null, "VictorNoticeManager");
            } else {
                SysConfigInfo sysConfigInfo = k.k.b;
                List<Integer> remindPosition = sysConfigInfo != null ? sysConfigInfo.getRemindPosition() : null;
                if (remindPosition != null && remindPosition.contains(Boxing.boxInt(1))) {
                    HashMap map = nk2.a;
                    nk2.a(TabType.HOME).c(f6c.s(victorNoticeData.getShowSecond(), victorNoticeData));
                }
                if (remindPosition != null && remindPosition.contains(Boxing.boxInt(2))) {
                    HashMap map2 = nk2.a;
                    nk2.a(TabType.FOR_YOU).c(f6c.s(victorNoticeData.getShowSecond(), victorNoticeData));
                }
                if (remindPosition != null && remindPosition.contains(Boxing.boxInt(3))) {
                    HashMap map3 = nk2.a;
                    nk2.a(TabType.LIBRARY).c(f6c.s(victorNoticeData.getShowSecond(), victorNoticeData));
                }
                if (remindPosition != null && remindPosition.contains(Boxing.boxInt(4))) {
                    HashMap map4 = nk2.a;
                    nk2.a(TabType.REWARDS).c(f6c.s(victorNoticeData.getShowSecond(), victorNoticeData));
                }
                if (remindPosition != null && remindPosition.contains(Boxing.boxInt(5))) {
                    HashMap map5 = nk2.a;
                    nk2.a(TabType.PROFILE).c(f6c.s(victorNoticeData.getShowSecond(), victorNoticeData));
                }
            }
            if (victorNoticeData.getExistsUnread() > 0) {
                dq8 dq8VarB = eq8.a.b();
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/redPoint", new VictorNoticeManager$updateMsgRedPoint$1(null), new VictorNoticeManager$updateMsgRedPoint$2(dq8VarB, null));
            }
        }
        return Unit.a;
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        ds5Var.getClass();
        rv.S("VictorNoticeManager", "release");
        ds5Var.getLifecycle().c(this);
        if (c == ds5Var) {
            c = null;
            rv.S("VictorNoticeManager", "stopPolling");
            xh5 xh5Var = b;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            b = null;
        }
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        c = ds5Var;
        rv.S("VictorNoticeManager", "startPolling");
        if (d) {
            d = false;
            rv.S("VictorNoticeManager", "startPolling skip current resume, switching language");
            return;
        }
        if (ds5Var.getLifecycle().b() == Lifecycle$State.RESUMED) {
            xh5 xh5Var = b;
            if (xh5Var == null || !xh5Var.isActive()) {
                xh5 xh5Var2 = b;
                if (xh5Var2 != null) {
                    xh5Var2.h(null);
                }
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                b = com.newleaf.app.android.victor.util.c.b(null, null, new VictorNoticeManager$startPolling$1(null), 7);
            }
        }
    }

    @Override // defpackage.e92
    public final void onStop(ds5 ds5Var) {
        ds5Var.getClass();
        if (c == ds5Var) {
            c = null;
            rv.S("VictorNoticeManager", "stopPolling");
            xh5 xh5Var = b;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            b = null;
        }
    }
}
