package com.newleaf.app.android.victor.deeplink;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.bean.AppLinkInfo;
import com.newleaf.app.android.victor.bean.CustomLinkData;
import com.newleaf.app.android.victor.common.h;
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

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "CustomDeepLinkHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $this_run$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a aVar) {
        super(2, continuation);
        this.$this_run$inlined = baseResp;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 customDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$this_run$inlined, this.this$0);
        customDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return customDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        AppLinkInfo ap_link;
        AppLinkInfo ap_link2;
        String str2;
        m55.getCOROUTINE_SUSPENDED();
        String str3 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            boolean zIsResponceOk = this.$this_run$inlined.isResponceOk();
            a aVar = this.this$0;
            if (zIsResponceOk) {
                CustomLinkData customLinkData = (CustomLinkData) this.$this_run$inlined.data;
                if (customLinkData != null && (ap_link2 = customLinkData.getAp_link()) != null && (str2 = ap_link2.get_goto()) != null) {
                    str3 = str2;
                }
                aVar.b = str3;
                a aVar2 = this.this$0;
                CustomLinkData customLinkData2 = (CustomLinkData) this.$this_run$inlined.data;
                if (customLinkData2 == null || (ap_link = customLinkData2.getAp_link()) == null || (str = ap_link.get_report()) == null) {
                    str = "";
                }
                a.a(aVar2, TtmlNode.END, 2, str, null, SystemClock.elapsedRealtime() - b.I.B, 0, 40);
                if (!TextUtils.isEmpty(this.this$0.b)) {
                    this.this$0.getClass();
                    Object objFromJson = qc4.a.fromJson(this.this$0.b, (Class<Object>) AppLinkDetail.class);
                    AppLinkDetail appLinkDetail = (AppLinkDetail) objFromJson;
                    b bVar = this.this$0.a;
                    appLinkDetail.getClass();
                    bVar.getClass();
                    bVar.f = appLinkDetail;
                    h hVar = h.a;
                    h.c();
                    this.this$0.a.o();
                }
            } else {
                aVar.getClass();
                a.a(this.this$0, "error", 0, null, "isResponceOk is false", 0L, 0, 52);
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            th.printStackTrace();
            this.this$0.getClass();
            a.a(this.this$0, "error", 0, null, String.valueOf(th.getMessage()), 0L, 0, 52);
            Unit unit2 = Unit.a;
        }
        return Unit.a;
    }
}
