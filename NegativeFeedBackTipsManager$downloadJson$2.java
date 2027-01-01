package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import defpackage.d0;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.mu8;
import defpackage.ow8;
import defpackage.q21;
import defpackage.rv;
import defpackage.uw8;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$downloadJson$2", f = "NegativeFeedBackTipsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NegativeFeedBackTipsManager$downloadJson$2 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $lottieJsonUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NegativeFeedBackTipsManager$downloadJson$2(String str, Context context, Continuation<? super NegativeFeedBackTipsManager$downloadJson$2> continuation) {
        super(2, continuation);
        this.$lottieJsonUrl = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NegativeFeedBackTipsManager$downloadJson$2(this.$lottieJsonUrl, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
        return ((NegativeFeedBackTipsManager$downloadJson$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        String str = this.$lottieJsonUrl;
        if (str != null && str.length() != 0) {
            File file = new File(this.$context.getFilesDir(), "feedback_json");
            if (!file.exists()) {
                file.mkdirs();
            }
            String absolutePath = new File(file, "negative_feed_back_tips.json").getAbsolutePath();
            if (new File(absolutePath).exists()) {
                absolutePath.getClass();
                return absolutePath;
            }
            try {
                String str2 = this.$lottieJsonUrl;
                absolutePath.getClass();
                try {
                    String strD = q21.d(str2);
                    mu8 mu8Var = new mu8();
                    if (strD != null) {
                        str2 = strD;
                    }
                    mu8Var.h(str2);
                    zBooleanValue = ((Boolean) ow8.a(mu8Var.b(), new uw8(10, 30, 30, 17), new d0(absolutePath, 7))).booleanValue();
                } catch (Exception unused) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return absolutePath;
                }
                rv.C("NegativeFeedBackTipsManager", "JSON 文件下载失败");
            } catch (Exception e) {
                jl5.t("JSON 文件下载异常: ", e.getMessage(), "NegativeFeedBackTipsManager");
            }
        }
        return "";
    }
}
