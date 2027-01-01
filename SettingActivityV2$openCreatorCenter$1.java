package com.newleaf.app.android.victor.profile.setting.v2;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.UgcCreatorPermanentConfig;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.d0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.v57;
import defpackage.w34;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$openCreatorCenter$1", f = "SettingActivityV2.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, nl = {186}, s = {}, v = 2)
final class SettingActivityV2$openCreatorCenter$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ UgcCreatorPermanentConfig $config;
    int label;
    final /* synthetic */ SettingActivityV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingActivityV2$openCreatorCenter$1(UgcCreatorPermanentConfig ugcCreatorPermanentConfig, SettingActivityV2 settingActivityV2, Continuation<? super SettingActivityV2$openCreatorCenter$1> continuation) {
        super(2, continuation);
        this.$config = ugcCreatorPermanentConfig;
        this.this$0 = settingActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingActivityV2$openCreatorCenter$1(this.$config, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SettingActivityV2$openCreatorCenter$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SettingActivityV2$openCreatorCenter$1 settingActivityV2$openCreatorCenter$1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            String offlinePackageId = this.$config.getOfflinePackageId();
            String str = offlinePackageId == null ? "" : offlinePackageId;
            String h5Url = this.$config.getH5Url();
            String str2 = h5Url == null ? "" : h5Url;
            String offlinePackageVersion = this.$config.getOfflinePackageVersion();
            String str3 = offlinePackageVersion == null ? "" : offlinePackageVersion;
            this.label = 1;
            settingActivityV2$openCreatorCenter$1 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str, str2, str3, null, settingActivityV2$openCreatorCenter$1, 24);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            settingActivityV2$openCreatorCenter$1 = this;
        }
        String str4 = (String) obj;
        if (!settingActivityV2$openCreatorCenter$1.this$0.isFinishing() && settingActivityV2$openCreatorCenter$1.this$0.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            int i3 = RewardWebActivity.H;
            w34.A(settingActivityV2$openCreatorCenter$1.this$0, new d0(str4, 16));
        }
        return Unit.a;
    }
}
