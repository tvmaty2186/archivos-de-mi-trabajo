package com.newleaf.app.android.victor.util;

import android.accounts.Account;
import android.app.Activity;
import com.facebook.login.i0;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ofa;
import defpackage.os6;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "CommonNetWorkUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $action$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Ref$BooleanRef $result$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, Ref$BooleanRef ref$BooleanRef, Function1 function1) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$result$inlined = ref$BooleanRef;
        this.$action$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 commonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$result$inlined, this.$action$inlined);
        commonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return commonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$resp$inlined.isResponceOk()) {
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            if (lVar.w() == 2) {
                i0.f924i.a().d();
            } else if (lVar.w() == 3) {
                Lazy lazy = c.a;
                c.c(null, null, new CommonNetWorkUtils$logoutAccount$1(null), new CommonNetWorkUtils$logoutAccount$2(null));
                Activity activityD = os6.a.d();
                if (activityD != null) {
                    try {
                        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.DEFAULT_SIGN_IN;
                        new HashSet();
                        new HashMap();
                        Preconditions.checkNotNull(googleSignInOptions);
                        HashSet hashSet = new HashSet(googleSignInOptions.zah);
                        boolean z = googleSignInOptions.zak;
                        boolean z2 = googleSignInOptions.zal;
                        boolean z3 = googleSignInOptions.zaj;
                        String str = googleSignInOptions.zam;
                        Account account = googleSignInOptions.zai;
                        String str2 = googleSignInOptions.zan;
                        Map mapZam = GoogleSignInOptions.zam(googleSignInOptions.zao);
                        String str3 = googleSignInOptions.zap;
                        hashSet.add(GoogleSignInOptions.zab);
                        if (hashSet.contains(GoogleSignInOptions.zae)) {
                            Scope scope = GoogleSignInOptions.zad;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        if (z3 && (account == null || !hashSet.isEmpty())) {
                            hashSet.add(GoogleSignInOptions.zac);
                        }
                        ofa.n(activityD, new GoogleSignInOptions(new ArrayList(hashSet), account, z3, z, z2, str, str2, mapZam, str3)).signOut();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Unit unit = Unit.a;
                    }
                }
            }
            b.b(b.a, (UserInfo) this.$resp$inlined.data);
            lt8.a.B(false);
            this.$result$inlined.element = true;
            b.l();
        }
        this.$action$inlined.invoke(Boxing.boxBoolean(this.$result$inlined.element));
        return Unit.a;
    }
}
