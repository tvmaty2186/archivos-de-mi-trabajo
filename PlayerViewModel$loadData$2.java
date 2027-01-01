package com.newleaf.app.android.victor.player.view;

import android.text.TextUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.gd7;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.rea;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2", f = "PlayerViewModel.kt", i = {0, 0, 0, 1, 1}, l = {822, 861}, m = "invokeSuspend", n = {"episodeList", "latestRecordTime", "leaveTime", "latestRecordTime", "leaveTime"}, nl = {861, 866}, s = {"L$0", "J$0", "J$1", "J$0", "J$1"}, v = 2)
final class PlayerViewModel$loadData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ CacheBookEntity $cacheEntity;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $generation;
    final /* synthetic */ boolean $needShowToast;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2$2", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ List<EpisodeEntity> $episodeList;
        final /* synthetic */ int $generation;
        final /* synthetic */ boolean $needShowToast;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(h hVar, int i2, String str, List<EpisodeEntity> list, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$episodeList = list;
            this.$needShowToast = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$generation, this.$bookId, this.$episodeList, this.$needShowToast, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> vtt_lang;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "loadData_apply", str)) {
                return Unit.a;
            }
            EpisodeEntity episodeEntity = this.this$0.F;
            if (episodeEntity == null || TextUtils.isEmpty(episodeEntity.getBook_id()) || this.$episodeList.isEmpty()) {
                h.h0(this.this$0, this.$bookId, true, false, this.$generation, 4);
            } else {
                if (this.$needShowToast && !this.this$0.o0()) {
                    EpisodeEntity episodeEntity2 = this.this$0.F;
                    episodeEntity2.getClass();
                    int video_type = episodeEntity2.getVideo_type();
                    h hVar2 = this.this$0;
                    if (video_type == 1) {
                        EpisodeEntity episodeEntity3 = hVar2.F;
                        episodeEntity3.getClass();
                        rea.k(ji1.p(R.string.last_readed, Boxing.boxInt(episodeEntity3.getSerial_number())));
                    } else {
                        EpisodeEntity episodeEntity4 = hVar2.F;
                        episodeEntity4.getClass();
                        if (episodeEntity4.getVideo_type() == 2) {
                            rea.k(ji1.o(R.string.last_readed_trailer));
                        }
                    }
                }
                h hVar3 = this.this$0;
                EpisodeEntity episodeEntity5 = hVar3.F;
                if (episodeEntity5 != null) {
                    if (episodeEntity5.getPlay_info() == null || (vtt_lang = episodeEntity5.getVtt_lang()) == null || !(!vtt_lang.isEmpty())) {
                        String chapter_id = episodeEntity5.getChapter_id();
                        boolean z = false;
                        boolean z2 = episodeEntity5.getPlay_info() != null;
                        List<String> vtt_lang2 = episodeEntity5.getVtt_lang();
                        if (vtt_lang2 != null && (!vtt_lang2.isEmpty())) {
                            z = true;
                        }
                        rv.C("PlayDate", "[Subtitle] cache invalid chapterId=" + chapter_id + ",playInfo=" + z2 + ",vtt=" + z);
                    } else {
                        Boxing.boxInt(hVar3.z0(hVar3.F, "sdcard"));
                    }
                }
                h hVar4 = this.this$0;
                hVar4.O = true;
                hVar4.r.setValue(this.$episodeList);
                this.this$0.b0.setValue(Boxing.boxBoolean(true));
                this.this$0.b.setValue(Boxing.boxInt(-2));
                h.h0(this.this$0, this.$bookId, false, false, this.$generation, 4);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2$3", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ int $generation;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(h hVar, int i2, String str, String str2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$chapterId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$generation, this.$bookId, this.$chapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "loadData_startPlay", str)) {
                return Unit.a;
            }
            h hVar2 = this.this$0;
            String str2 = this.$bookId;
            String str3 = this.$chapterId;
            int i3 = this.$generation;
            hVar2.getClass();
            str2.getClass();
            hVar2.b.setValue(1);
            hVar2.h("api/video/book/startPlay", new gd7(13), new PlayerViewModel$getStartPlay$2(hVar2, str2, str3, i3, null));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$loadData$2(CacheBookEntity cacheBookEntity, h hVar, int i2, String str, boolean z, String str2, Continuation<? super PlayerViewModel$loadData$2> continuation) {
        super(2, continuation);
        this.$cacheEntity = cacheBookEntity;
        this.this$0 = hVar;
        this.$generation = i2;
        this.$bookId = str;
        this.$needShowToast = z;
        this.$chapterId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$loadData$2(this.$cacheEntity, this.this$0, this.$generation, this.$bookId, this.$needShowToast, this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$loadData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02aa, code lost:
    
        if (defpackage.ki1.S(r2, r17, r41) == r1) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02ad, code lost:
    
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02cf, code lost:
    
        if (defpackage.ki1.S(r2, r11, r41) == r1) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02d1, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
