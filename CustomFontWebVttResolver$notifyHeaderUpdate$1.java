package com.newleaf.app.android.victor.player.realPlayer;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cicada.player.utils.webVtt.WebVttHeader;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.u57;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.realPlayer.CustomFontWebVttResolver$notifyHeaderUpdate$1", f = "CustomFontWebVttResolver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CustomFontWebVttResolver$notifyHeaderUpdate$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomFontWebVttResolver$notifyHeaderUpdate$1(c cVar, Continuation<? super CustomFontWebVttResolver$notifyHeaderUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomFontWebVttResolver$notifyHeaderUpdate$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomFontWebVttResolver$notifyHeaderUpdate$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        WebVttHeader vttHeader = this.this$0.getVttHeader();
        Object defaultStyle = vttHeader != null ? vttHeader.getDefaultStyle() : null;
        VttCssStyle vttCssStyle = defaultStyle instanceof VttCssStyle ? (VttCssStyle) defaultStyle : null;
        String str = vttCssStyle != null ? vttCssStyle.fontName : null;
        if (str != null && str.length() != 0) {
            f fVar = f.a;
            if (!f.b.get()) {
                fVar.g();
            }
            if (f.h(str)) {
                rv.S("SubtitleManager", "mCustomFonts has fontName=".concat(str));
            } else {
                ArrayList arrayList = f.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (Intrinsics.b(((SubtitleManager$FontInfo) obj3).getFontID(), str)) {
                        obj2 = obj3;
                        break;
                    }
                }
                SubtitleManager$FontInfo subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj2;
                u57 u57Var = new u57(16);
                if (subtitleManager$FontInfo == null) {
                    u57Var.b(str, str);
                } else {
                    f.b(subtitleManager$FontInfo, u57Var);
                }
            }
        }
        return Unit.a;
    }
}
