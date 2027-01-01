package com.newleaf.app.android.victor.profile.setting.v2;

import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.newleaf.app.android.victor.manager.e;
import defpackage.do3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$initView$1$2", f = "SettingActivityV2.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m = "invokeSuspend", n = {}, nl = {90}, s = {}, v = 2)
final class SettingActivityV2$initView$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SettingActivityV2 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$initView$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2$initView$1$2$1", f = "SettingActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jC;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            Object obj2 = e.a;
            try {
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
                long jC2 = e.c(file);
                long jC3 = e.c(file2);
                long jC4 = e.c(file3);
                long jC5 = e.c(file4);
                long jC6 = e.c(file5);
                long jC7 = e.c(file6);
                long jC8 = e.c(file7);
                long jC9 = e.c(file8);
                e.c(file9);
                synchronized (e.a) {
                    jC = e.c(e.b());
                }
                long j = jC2 + jC3 + jC4 + jC5 + jC6 + jC7 + jC8 + jC9 + jC;
                if (j <= 0) {
                    return "0M";
                }
                BigDecimal bigDecimal = new BigDecimal(j);
                BigDecimal bigDecimal2 = new BigDecimal(1024.0d);
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                return do3.i(bigDecimal.divide(bigDecimal2, 2, roundingMode).divide(new BigDecimal(1024.0d), 2, roundingMode).toPlainString(), "M");
            } catch (Exception e) {
                e.printStackTrace();
                return "0M";
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingActivityV2$initView$1$2(SettingActivityV2 settingActivityV2, Continuation<? super SettingActivityV2$initView$1$2> continuation) {
        super(2, continuation);
        this.this$0 = settingActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingActivityV2$initView$1$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SettingActivityV2$initView$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SettingActivityV2 settingActivityV2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            SettingActivityV2 settingActivityV3 = this.this$0;
            pa2 pa2Var = ow2.a;
            u82 u82Var = u82.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.L$0 = settingActivityV3;
            this.label = 1;
            Object objS = ki1.S(u82Var, anonymousClass1, this);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            settingActivityV2 = settingActivityV3;
            obj = objS;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            settingActivityV2 = (SettingActivityV2) this.L$0;
            b.b(obj);
        }
        settingActivityV2.H = (String) obj;
        this.this$0.H();
        return Unit.a;
    }
}
