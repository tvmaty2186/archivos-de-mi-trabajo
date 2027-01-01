package com.newleaf.app.android.victor.player.realPlayer;

import com.unity3d.ads.BuildConfig;
import defpackage.a53;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.realPlayer.SubtitleManager$downloadFontVideoWithLan$1", f = "SubtitleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SubtitleManager$downloadFontVideoWithLan$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mCurrentLanguage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleManager$downloadFontVideoWithLan$1(String str, Continuation<? super SubtitleManager$downloadFontVideoWithLan$1> continuation) {
        super(2, continuation);
        this.$mCurrentLanguage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleManager$downloadFontVideoWithLan$1(this.$mCurrentLanguage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubtitleManager$downloadFontVideoWithLan$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        m55.getCOROUTINE_SUSPENDED();
        Object obj3 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (!f.b.get()) {
            f.a.g();
        }
        f fVar = f.a;
        boolean zA = f.a(this.$mCurrentLanguage);
        String str = this.$mCurrentLanguage;
        if (zA) {
            rv.S("SubtitleManager", " loadFontFromLanguage success " + str + " ");
            return Unit.a;
        }
        rv.S("SubtitleManager", " loadFontFromLanguage fail  " + str + " ");
        ArrayList arrayList = f.c;
        String str2 = this.$mCurrentLanguage;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i3);
            i3++;
        } while (!Intrinsics.b(((SubtitleManager$FontInfo) obj2).getLang(), str2));
        SubtitleManager$FontInfo subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj2;
        if (subtitleManager$FontInfo == null) {
            ArrayList arrayList2 = f.c;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj4 = arrayList2.get(i2);
                i2++;
                if (Intrinsics.b(((SubtitleManager$FontInfo) obj4).getLang(), BuildConfig.FLAVOR)) {
                    obj3 = obj4;
                    break;
                }
            }
            subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj3;
        }
        String str3 = this.$mCurrentLanguage;
        a53 a53Var = new a53(str3, 3);
        if (subtitleManager$FontInfo != null) {
            f fVar2 = f.a;
            f.b(subtitleManager$FontInfo, a53Var);
            return Unit.a;
        }
        a53Var.b(str3, "no name " + str3);
        return Unit.a;
    }
}
