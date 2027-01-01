package com.newleaf.app.android.victor.common;

import android.content.Context;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailActivity;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import defpackage.bxb;
import defpackage.j2b;
import defpackage.jna;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1", f = "ActivityExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId$inlined;
    final /* synthetic */ String $chapterId$inlined;
    final /* synthetic */ int $hallDataId$inlined;
    final /* synthetic */ boolean $hasCache$inlined;
    final /* synthetic */ boolean $isFixedChapter$inlined;
    final /* synthetic */ boolean $isFromDeeplink$inlined;
    final /* synthetic */ String $pageFrom$inlined;
    final /* synthetic */ String $playTraceId$inlined;
    final /* synthetic */ String $reportInfo$inlined;
    final /* synthetic */ int $shelfId$inlined;
    final /* synthetic */ String $sonTabId$inlined;
    final /* synthetic */ int $subPageId$inlined;
    final /* synthetic */ Context $this_jumpToPlayerActivity$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, boolean z2, String str, String str2, Context context, String str3, String str4, int i2, String str5, int i3, int i4, String str6, boolean z3) {
        super(2, continuation);
        this.$isFromDeeplink$inlined = z;
        this.$hasCache$inlined = z2;
        this.$bookId$inlined = str;
        this.$reportInfo$inlined = str2;
        this.$this_jumpToPlayerActivity$inlined = context;
        this.$pageFrom$inlined = str3;
        this.$chapterId$inlined = str4;
        this.$shelfId$inlined = i2;
        this.$playTraceId$inlined = str5;
        this.$hallDataId$inlined = i3;
        this.$subPageId$inlined = i4;
        this.$sonTabId$inlined = str6;
        this.$isFixedChapter$inlined = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1 activityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1 = new ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$isFromDeeplink$inlined, this.$hasCache$inlined, this.$bookId$inlined, this.$reportInfo$inlined, this.$this_jumpToPlayerActivity$inlined, this.$pageFrom$inlined, this.$chapterId$inlined, this.$shelfId$inlined, this.$playTraceId$inlined, this.$hallDataId$inlined, this.$subPageId$inlined, this.$sonTabId$inlined, this.$isFixedChapter$inlined);
        activityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return activityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean z = this.$isFromDeeplink$inlined;
        if (z || this.$hasCache$inlined) {
            int i2 = ComicActivity.E;
            String str = this.$bookId$inlined;
            String str2 = str != null ? str : "";
            String str3 = this.$reportInfo$inlined;
            jna.J(this.$this_jumpToPlayerActivity$inlined, this.$pageFrom$inlined, str2, this.$chapterId$inlined, this.$shelfId$inlined, str3 != null ? str3 : "", this.$playTraceId$inlined, this.$hallDataId$inlined, this.$subPageId$inlined, this.$sonTabId$inlined, this.$isFixedChapter$inlined, z);
        } else {
            int i3 = ComicBookDetailActivity.H;
            Context context = this.$this_jumpToPlayerActivity$inlined;
            String str4 = this.$pageFrom$inlined;
            String str5 = this.$bookId$inlined;
            String str6 = str5 != null ? str5 : "";
            Integer numBoxInt = Boxing.boxInt(this.$shelfId$inlined);
            String str7 = this.$playTraceId$inlined;
            String str8 = this.$reportInfo$inlined;
            bxb.G(context, str4, str6, numBoxInt, str7, str8 != null ? str8 : "", "cover", Boxing.boxInt(this.$hallDataId$inlined), Boxing.boxInt(this.$subPageId$inlined), this.$sonTabId$inlined, Boxing.boxBoolean(this.$isFromDeeplink$inlined));
        }
        return Unit.a;
    }
}
