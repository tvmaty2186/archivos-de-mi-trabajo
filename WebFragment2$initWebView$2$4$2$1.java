package com.newleaf.app.android.victor.webReward.fragment;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.c;
import defpackage.anb;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.qc4;
import defpackage.t3b;
import defpackage.ws1;
import defpackage.yz0;
import defpackage.zy5;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.fragment.WebFragment2$initWebView$2$4$2$1", f = "WebFragment2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WebFragment2$initWebView$2$4$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $json;
    int label;
    final /* synthetic */ WebFragment2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFragment2$initWebView$2$4$2$1(WebFragment2 webFragment2, String str, Continuation<? super WebFragment2$initWebView$2$4$2$1> continuation) {
        super(2, continuation);
        this.this$0 = webFragment2;
        this.$json = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebFragment2$initWebView$2$4$2$1(this.this$0, this.$json, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebFragment2$initWebView$2$4$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ds5 viewLifecycleOwner;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        WebFragment2 webFragment2 = this.this$0;
        String str = this.$json;
        Regex regex = WebFragment2.M;
        webFragment2.getClass();
        try {
            WebProtocol webProtocol = (WebProtocol) qc4.a.fromJson(str, WebProtocol.class);
            webProtocol.getClass();
            webFragment2.E(webProtocol);
            AtomicLong atomicLong = c.a;
            Context context = webFragment2.getContext();
            if (webFragment2.getContext() != null) {
                viewLifecycleOwner = webFragment2.getViewLifecycleOwner();
            } else {
                Activity activityD = os6.a.d();
                activityD.getClass();
                viewLifecycleOwner = (AppCompatActivity) activityD;
            }
            c.c(context, viewLifecycleOwner, webProtocol, new anb(webFragment2, 1), new anb(webFragment2, 2), new t3b(2, webFragment2, webProtocol));
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("WebFragment, exception==>", e);
        }
        return Unit.a;
    }
}
