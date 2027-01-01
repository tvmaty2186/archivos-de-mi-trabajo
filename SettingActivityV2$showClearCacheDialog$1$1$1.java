package com.newleaf.app.android.victor.profile.setting.v2;

import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.e;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1", f = "SettingActivityV2.kt", i = {}, l = {204, 205}, m = "invokeSuspend", n = {}, nl = {205, 206}, s = {}, v = 2)
final class SettingActivityV2$showClearCacheDialog$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SettingActivityV2 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1$1", f = "SettingActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            try {
                synchronized (e.a) {
                    e.b++;
                    ex0.d(e.b());
                    Unit unit = Unit.a;
                }
                AppConfig appConfig = AppConfig.INSTANCE;
                File file = new File(appConfig.getApplication().getCacheDir(), "KissImages");
                File file2 = new File(appConfig.getApplication().getCacheDir(), HttpHost.DEFAULT_SCHEME_NAME);
                File file3 = new File(appConfig.getApplication().getCacheDir(), "svga");
                File file4 = new File(appConfig.getApplication().getCacheDir(), "video");
                File file5 = new File(appConfig.getApplication().getCacheDir(), "rs_lru_disk_file");
                File file6 = new File(appConfig.getApplication().getCacheDir(), "lottieSource");
                File file7 = new File(appConfig.getApplication().getCacheDir(), "bgm_file");
                File file8 = new File(appConfig.getApplication().getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
                File file9 = new File(appConfig.getApplication().getFilesDir(), "SubtitleFonts");
                ex0.d(file);
                ex0.d(file2);
                ex0.d(file3);
                ex0.d(file4);
                ex0.d(file5);
                ex0.d(file6);
                ex0.d(file7);
                ex0.d(file8);
                ex0.d(file9);
                LiveEventBus.get(EventBusConfigKt.EVENT_DISK_CACHE_CLEAR).post(Boolean.TRUE);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingActivityV2$showClearCacheDialog$1$1$1(SettingActivityV2 settingActivityV2, Continuation<? super SettingActivityV2$showClearCacheDialog$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = settingActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingActivityV2$showClearCacheDialog$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SettingActivityV2$showClearCacheDialog$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (defpackage.l8c.e(800, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r6)
            goto L4c
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r2
        L19:
            kotlin.b.b(r6)
            goto L41
        L1d:
            kotlin.b.b(r6)
            com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2 r6 = r5.this$0
            int r1 = com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2.J
            kotlin.Lazy r6 = r6.E
            java.lang.Object r6 = r6.getValue()
            xw5 r6 = (defpackage.xw5) r6
            r6.show()
            pa2 r6 = defpackage.ow2.a
            u82 r6 = defpackage.u82.b
            com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1$1 r1 = new com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1$1
            r1.<init>(r2)
            r5.label = r4
            java.lang.Object r6 = defpackage.ki1.S(r6, r1, r5)
            if (r6 != r0) goto L41
            goto L4b
        L41:
            r5.label = r3
            r1 = 800(0x320, double:3.953E-321)
            java.lang.Object r6 = defpackage.l8c.e(r1, r5)
            if (r6 != r0) goto L4c
        L4b:
            return r0
        L4c:
            com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2 r6 = r5.this$0
            java.lang.String r0 = "0M"
            r6.H = r0
            r6.H()
            com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2 r5 = r5.this$0
            kotlin.Lazy r5 = r5.E
            java.lang.Object r5 = r5.getValue()
            xw5 r5 = (defpackage.xw5) r5
            r5.dismiss()
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$showClearCacheDialog$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
