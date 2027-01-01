package com.newleaf.app.android.victor.player.realPlayer;

import android.os.SystemClock;
import com.aliyun.loader.MediaLoaderV2;
import com.aliyun.loader.OnPreloadListener;
import com.aliyun.loader.PreloadTask;
import com.aliyun.player.nativeclass.PreloadConfig;
import com.aliyun.player.source.UrlSource;
import com.crazymaple.common.base.AppConfig;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import defpackage.x58;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.realPlayer.AliPlayerPreload2$preloadMedia$1", f = "AliPlayerPreload2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AliPlayerPreload2$preloadMedia$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bufferDuration;
    final /* synthetic */ OnPreloadListener $listener;
    final /* synthetic */ x58 $preloadResultCallback;
    final /* synthetic */ Integer $resolution;
    final /* synthetic */ String $uuidKey;
    final /* synthetic */ String $videoUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliPlayerPreload2$preloadMedia$1(OnPreloadListener onPreloadListener, String str, Integer num, int i2, x58 x58Var, String str2, Continuation<? super AliPlayerPreload2$preloadMedia$1> continuation) {
        super(2, continuation);
        this.$listener = onPreloadListener;
        this.$videoUrl = str;
        this.$resolution = num;
        this.$bufferDuration = i2;
        this.$preloadResultCallback = x58Var;
        this.$uuidKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AliPlayerPreload2$preloadMedia$1(this.$listener, this.$videoUrl, this.$resolution, this.$bufferDuration, this.$preloadResultCallback, this.$uuidKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AliPlayerPreload2$preloadMedia$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        MediaLoaderV2 mediaLoaderV2 = a.a;
        if (AppConfig.INSTANCE.getInitAliPlayerSDK() == 2 && a.a == null) {
            rv.S("PlayerCore", "[Preload] checkAndInitMediaLoader su");
            a.a = MediaLoaderV2.getInstance();
        }
        try {
            UrlSource urlSource = new UrlSource();
            urlSource.setUri(this.$videoUrl);
            PreloadConfig preloadConfig = new PreloadConfig();
            Integer num = this.$resolution;
            int i2 = this.$bufferDuration;
            preloadConfig.setDefaultResolution(num != null ? num.intValue() : 0);
            preloadConfig.setDuration(i2);
            PreloadTask preloadTask = new PreloadTask(urlSource, preloadConfig);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            MediaLoaderV2 mediaLoaderV3 = a.a;
            String strAddTask = mediaLoaderV3 != null ? mediaLoaderV3.addTask(preloadTask, this.$listener) : null;
            if (strAddTask != null) {
                x58 x58Var = this.$preloadResultCallback;
                Integer num2 = this.$resolution;
                int i3 = this.$bufferDuration;
                if (x58Var != null) {
                    x58Var.c(new PreloadResult(strAddTask, Boxing.boxInt(0), num2, Boxing.boxInt(i3), Boxing.boxLong(jElapsedRealtime), null, 32, null));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
