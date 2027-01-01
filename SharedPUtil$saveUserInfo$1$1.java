package com.newleaf.app.android.victor.util;

import com.facebook.AccessToken;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import defpackage.g58;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.SharedPUtil$saveUserInfo$1$1", f = "SharedPUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SharedPUtil$saveUserInfo$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserInfo $info;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPUtil$saveUserInfo$1$1(UserInfo userInfo, Continuation<? super SharedPUtil$saveUserInfo$1$1> continuation) {
        super(2, continuation);
        this.$info = userInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedPUtil$saveUserInfo$1$1(this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SharedPUtil$saveUserInfo$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strEncryptSrc;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        UserInfoDetail user_info = this.$info.getUser_info();
        g58Var.i(user_info != null ? user_info.getUid() : 0L, AccessToken.USER_ID_KEY);
        g gVar = g.a;
        boolean sequential_switches = this.$info.getSequential_switches();
        g58 g58Var2 = g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var2.g("sequential_switches", sequential_switches);
        boolean threadShrinking = this.$info.getThreadShrinking();
        g58 g58Var3 = g.b;
        if (g58Var3 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var3.g("thread_shrinking", threadShrinking);
        boolean lowMemoryKillApp = this.$info.getLowMemoryKillApp();
        g58 g58Var4 = g.b;
        if (g58Var4 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var4.g("low_memory_kill_app", lowMemoryKillApp);
        Integer backgroundKillMinutes = this.$info.getBackgroundKillMinutes();
        g58 g58Var5 = g.b;
        if (g58Var5 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var5.h(backgroundKillMinutes != null ? backgroundKillMinutes.intValue() : 60, "kill_app_mintues");
        Integer adTriggerDuration = this.$info.getAdTriggerDuration();
        g58 g58Var6 = g.b;
        if (g58Var6 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var6.h(adTriggerDuration != null ? adTriggerDuration.intValue() : 6, "ad_duration");
        try {
            strEncryptSrc = SBUtil.encryptSrc(qc4.a.toJson(this.$info), SBUtil.PRIVATE_KEY_OLD_VERSION);
        } catch (Exception e) {
            e.printStackTrace();
            strEncryptSrc = "";
        }
        if (strEncryptSrc != null && strEncryptSrc.length() != 0) {
            g58 g58Var7 = g.b;
            if (g58Var7 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var7.j("user_info", strEncryptSrc);
        }
        return Unit.a;
    }
}
