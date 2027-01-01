package com.newleaf.app.android.victor.player.realPlayer;

import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import defpackage.hj;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.realPlayer.AliPlayerPreload2$preLoadDirector$2$1", f = "AliPlayerPreload2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AliPlayerPreload2$preLoadDirector$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bufferDuration;
    final /* synthetic */ PlayInfo $info;
    final /* synthetic */ String $uuidKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliPlayerPreload2$preLoadDirector$2$1(String str, PlayInfo playInfo, int i2, Continuation<? super AliPlayerPreload2$preLoadDirector$2$1> continuation) {
        super(2, continuation);
        this.$uuidKey = str;
        this.$info = playInfo;
        this.$bufferDuration = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AliPlayerPreload2$preLoadDirector$2$1(this.$uuidKey, this.$info, this.$bufferDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AliPlayerPreload2$preLoadDirector$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        String str = this.$uuidKey;
        String playURL = this.$info.getPlayURL();
        if (playURL == null) {
            playURL = "";
        }
        String str2 = playURL;
        PlayMapInfo currentMapInfo = this.$info.getCurrentMapInfo();
        int width = currentMapInfo != null ? currentMapInfo.getWidth() : 0;
        PlayMapInfo currentMapInfo2 = this.$info.getCurrentMapInfo();
        a.d(str, str2, Boxing.boxInt(width * (currentMapInfo2 != null ? currentMapInfo2.getHeight() : 0)), this.$bufferDuration, new hj(), null, 32);
        return Unit.a;
    }
}
