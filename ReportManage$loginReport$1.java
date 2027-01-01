package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.manager.l;
import defpackage.gx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.qc4;
import defpackage.r32;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$loginReport$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$loginReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isEmailSignUp;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$loginReport$1(boolean z, c cVar, Continuation<? super ReportManage$loginReport$1> continuation) {
        super(2, continuation);
        this.$isEmailSignUp = z;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$loginReport$1(this.$isEmailSignUp, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$loginReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String json;
        Account account;
        Account account2;
        Account account3;
        m55.getCOROUTINE_SUSPENDED();
        Integer numBoxInt = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null) {
            boolean z = this.$isEmailSignUp;
            c cVar = this.this$0;
            UserInfoDetail user_info = userInfoB.getUser_info();
            if (user_info != null) {
                Integer is_new_user = userInfoB.getIs_new_user();
                String str = ((is_new_user != null && is_new_user.intValue() == 1) || z) ? "signup" : "signin";
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_app_account_bindtype", lVar.d());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("vc_01", Boxing.boxInt(user_info.getCoins()));
                linkedHashMap2.put("vc_02", Boxing.boxInt(user_info.getBonus()));
                Unit unit = Unit.a;
                linkedHashMap.put("_vc_stock", linkedHashMap2);
                linkedHashMap.put("is_pay", Boxing.boxInt(user_info.getIs_pay()));
                ArrayList<UserTestGroupInfo> test_group = userInfoB.getTest_group();
                if (test_group == null || (json = qc4.a.toJson(test_group)) == null) {
                    json = "";
                }
                linkedHashMap.put("ab_test_group", json);
                UserInfoDetail user_info2 = userInfoB.getUser_info();
                linkedHashMap.put("sub_status", (user_info2 == null || (account3 = user_info2.getAccount()) == null) ? null : Boxing.boxInt(account3.getSub_status()));
                UserInfoDetail user_info3 = userInfoB.getUser_info();
                linkedHashMap.put("sub_type", (user_info3 == null || (account2 = user_info3.getAccount()) == null) ? null : Boxing.boxInt(account2.getSub_type()));
                UserInfoDetail user_info4 = userInfoB.getUser_info();
                linkedHashMap.put("ad_mode", user_info4 != null ? Boxing.boxInt(user_info4.getAd_mode()) : null);
                UserInfoDetail user_info5 = userInfoB.getUser_info();
                if (user_info5 != null && (account = user_info5.getAccount()) != null) {
                    numBoxInt = Boxing.boxInt(account.getHis_sub_type());
                }
                linkedHashMap.put("his_sub_type", numBoxInt);
                if (str.equals("signup")) {
                    int[] iArrT = r32.t(os6.a.d());
                    linkedHashMap.put("_cpu_hertz", Boxing.boxInt(r32.m() / 1024));
                    linkedHashMap.put("_device_rom", Boxing.boxLong(((r32.x() / 1024) / 1024) / 1024));
                    linkedHashMap.put("_device_ram", gx.d());
                    linkedHashMap.put("_device_screen_h", Boxing.boxInt(iArrT[1]));
                    linkedHashMap.put("_device_screen_w", Boxing.boxInt(iArrT[0]));
                }
                cVar.v0("m_user_signin", str, linkedHashMap);
            }
        }
        return Unit.a;
    }
}
