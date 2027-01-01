package com.newleaf.app.android.victor.hall.foryou.manage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.e5b;
import defpackage.j2b;
import defpackage.je0;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.manage.ForYouPlayerManage2$doPlaybackFallbackStrategy$1", f = "ForYouPlayerManage2.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {1753, 1762}, m = "invokeSuspend", n = {"videoViewHolder", "countNum", "waitTime", "delayUnit", "videoViewHolder", "countNum", "waitTime", "delayUnit"}, nl = {1754, 1817}, s = {"L$0", "L$1", "I$0", "J$0", "L$0", "L$1", "I$0", "J$0"}, v = 2)
final class ForYouPlayerManage2$doPlaybackFallbackStrategy$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.manage.ForYouPlayerManage2$doPlaybackFallbackStrategy$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.manage.ForYouPlayerManage2$doPlaybackFallbackStrategy$1$4", f = "ForYouPlayerManage2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(a aVar, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            je0 je0Var;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            a aVar = this.this$0;
            c0 c0VarFindViewHolderForAdapterPosition = aVar.b.findViewHolderForAdapterPosition(aVar.m);
            je0 je0Var2 = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
            if (je0Var2 == null) {
                return Unit.a;
            }
            a aVar2 = this.this$0;
            aVar2.M = true;
            aVar2.L = false;
            e5b e5bVar = aVar2.q;
            if (!(e5bVar instanceof e5b)) {
                e5bVar = null;
            }
            if (e5bVar != null) {
                e5bVar.p = aVar2.M;
            }
            aVar2.d.r.f2230i = aVar2.M;
            rv.C("PlayForYou", "updatePlay url begin user low H264 cur=" + aVar2.m);
            je0Var2.m(aVar2.d.q);
            je0Var2.a(aVar2.d.q);
            HallBookBean hallBookBeanF = aVar2.f(aVar2.m);
            if (hallBookBeanF != null) {
                String forYouEntityUUID = hallBookBeanF.getForYouEntityUUID(aVar2.m);
                PlayInfo playInfo = hallBookBeanF.getPlayInfo();
                List<String> vtt_lang = hallBookBeanF.getVtt_lang();
                String str2 = vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null;
                long j = a.Q;
                String str3 = str2;
                int screen_mode = hallBookBeanF.getScreen_mode();
                boolean z = hallBookBeanF.getVideo_type() == 5;
                String thumbnail_url = hallBookBeanF.getThumbnail_url();
                if (thumbnail_url == null) {
                    thumbnail_url = "";
                }
                str = "PlayForYou";
                String str4 = thumbnail_url;
                je0Var = null;
                je0Var2.f(forYouEntityUUID, playInfo, str3, j, screen_mode, z, str4, aVar2.M, hallBookBeanF.getAspectRatio());
            } else {
                str = "PlayForYou";
                je0Var = null;
            }
            je0Var2.h();
            je0Var2.k();
            a aVar3 = this.this$0;
            int i2 = aVar3.n;
            if (i2 != aVar3.m && i2 != -1) {
                rv.C(str, "updatePlay url begin user low H264 next=" + i2);
                a aVar4 = this.this$0;
                c0 c0VarFindViewHolderForAdapterPosition2 = aVar4.b.findViewHolderForAdapterPosition(aVar4.n);
                je0 je0Var3 = c0VarFindViewHolderForAdapterPosition2 instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition2 : je0Var;
                if (je0Var3 != null) {
                    a aVar5 = this.this$0;
                    je0Var3.m(aVar5.d.q);
                    je0Var3.a(aVar5.d.q);
                    HallBookBean hallBookBeanF2 = aVar5.f(aVar5.n);
                    if (hallBookBeanF2 != null) {
                        String forYouEntityUUID2 = hallBookBeanF2.getForYouEntityUUID(aVar5.m);
                        PlayInfo playInfo2 = hallBookBeanF2.getPlayInfo();
                        List<String> vtt_lang2 = hallBookBeanF2.getVtt_lang();
                        String str5 = vtt_lang2 != null ? (String) CollectionsKt.R(0, vtt_lang2) : je0Var;
                        int screen_mode2 = hallBookBeanF2.getScreen_mode();
                        boolean z2 = hallBookBeanF2.getVideo_type() == 5;
                        String thumbnail_url2 = hallBookBeanF2.getThumbnail_url();
                        je0Var3.f(forYouEntityUUID2, playInfo2, str5, 0L, screen_mode2, z2, thumbnail_url2 == null ? "" : thumbnail_url2, aVar5.M, hallBookBeanF2.getAspectRatio());
                    }
                    je0Var3.k();
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouPlayerManage2$doPlaybackFallbackStrategy$1(a aVar, Continuation<? super ForYouPlayerManage2$doPlaybackFallbackStrategy$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouPlayerManage2$doPlaybackFallbackStrategy$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouPlayerManage2$doPlaybackFallbackStrategy$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023 A[ExcHandler: Exception -> 0x0023] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e A[Catch: all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Merged into TryCatch #0 {all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Exception -> 0x0023, blocks: (B:7:0x001b, B:50:0x00ca, B:16:0x0038, B:37:0x0089, B:28:0x0067, B:30:0x006e, B:32:0x0074, B:34:0x0078, B:38:0x008f, B:40:0x0095, B:43:0x009c, B:47:0x00c4, B:19:0x003f, B:21:0x004d, B:24:0x0053, B:27:0x0059), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[Catch: all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Merged into TryCatch #0 {all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Exception -> 0x0023, blocks: (B:7:0x001b, B:50:0x00ca, B:16:0x0038, B:37:0x0089, B:28:0x0067, B:30:0x006e, B:32:0x0074, B:34:0x0078, B:38:0x008f, B:40:0x0095, B:43:0x009c, B:47:0x00c4, B:19:0x003f, B:21:0x004d, B:24:0x0053, B:27:0x0059), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095 A[Catch: all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Merged into TryCatch #0 {all -> 0x0020, Exception -> 0x0023, CancellationException -> 0x00c0, Exception -> 0x0023, blocks: (B:7:0x001b, B:50:0x00ca, B:16:0x0038, B:37:0x0089, B:28:0x0067, B:30:0x006e, B:32:0x0074, B:34:0x0078, B:38:0x008f, B:40:0x0095, B:43:0x009c, B:47:0x00c4, B:19:0x003f, B:21:0x004d, B:24:0x0053, B:27:0x0059), top: B:57:0x000d }] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
    
        if (defpackage.ki1.S(r15, r4, r14) == r0) goto L45;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0086 -> B:37:0x0089). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.manage.ForYouPlayerManage2$doPlaybackFallbackStrategy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
