package com.cms.ad.sdk.store;

import android.content.Context;
import androidx.datastore.preferences.core.a;
import androidx.datastore.preferences.core.c;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import defpackage.a58;
import defpackage.gr3;
import defpackage.h22;
import defpackage.j2b;
import defpackage.m55;
import defpackage.y48;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/cms/ad/sdk/store/Settings;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initSettings", "(Landroid/content/Context;)V", "", "config", "saveConfig", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh22;", "La58;", "dataStore", "Lh22;", "getDataStore", "()Lh22;", "setDataStore", "(Lh22;)V", "", "isInit", "Z", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Settings {

    @NotNull
    public static final Settings INSTANCE = new Settings();

    @Nullable
    private static h22 dataStore;
    private static boolean isInit;

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.Settings$getConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.Settings", f = "Settings.kt", i = {0}, l = {35}, m = "getConfig", n = {"configKey"}, nl = {-1}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Settings.this.getConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.Settings$saveConfig$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/a;", "settings", "", "<anonymous>", "(Landroidx/datastore/preferences/core/a;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.store.Settings$saveConfig$2", f = "Settings.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<a, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $config;
        final /* synthetic */ y48 $configKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(y48 y48Var, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$configKey = y48Var;
            this.$config = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$configKey, this.$config, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(aVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar = (a) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            y48 y48Var = this.$configKey;
            String str = this.$config;
            aVar.getClass();
            y48Var.getClass();
            aVar.d(y48Var, str);
            return Unit.a;
        }
    }

    private Settings() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getConfig(@NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String userId;
        gr3 data;
        y48 y48Var;
        UserInfo userInfo;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objJ = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objJ);
            CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
            if (cmsSdkConfig == null || (userInfo = cmsSdkConfig.getUserInfo()) == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            y48 y48Var2 = new y48(userId);
            h22 h22Var = dataStore;
            if (h22Var != null && (data = h22Var.getData()) != null) {
                anonymousClass1.L$0 = y48Var2;
                anonymousClass1.label = 1;
                objJ = e.j(data, anonymousClass1);
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y48Var = y48Var2;
            }
            return null;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        y48Var = (y48) anonymousClass1.L$0;
        b.b(objJ);
        a58 a58Var = (a58) objJ;
        if (a58Var != null) {
            return (String) a58Var.b(y48Var);
        }
        return null;
    }

    @Nullable
    public final h22 getDataStore() {
        return dataStore;
    }

    public final void initSettings(@NotNull Context context) {
        context.getClass();
        if (isInit) {
            return;
        }
        isInit = true;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        dataStore = SettingsKt.getDataStore(applicationContext);
    }

    @Nullable
    public final Object saveConfig(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        String userId;
        UserInfo userInfo;
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig == null || (userInfo = cmsSdkConfig.getUserInfo()) == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        y48 y48Var = new y48(userId);
        h22 h22Var = dataStore;
        if (h22Var == null) {
            return Unit.a;
        }
        Object objB = c.b(h22Var, new AnonymousClass2(y48Var, str, null), continuation);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public final void setDataStore(@Nullable h22 h22Var) {
        dataStore = h22Var;
    }
}
