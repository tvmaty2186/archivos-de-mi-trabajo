package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.manager.k;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$directPlay$1", f = "InteractViewModel.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, nl = {280}, s = {}, v = 2)
final class InteractViewModel$directPlay$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $fixedChapterId;
    final /* synthetic */ StartPlay $startPlay;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$directPlay$1(String str, a aVar, String str2, StartPlay startPlay, String str3, Continuation<? super InteractViewModel$directPlay$1> continuation) {
        super(2, continuation);
        this.$fixedChapterId = str;
        this.this$0 = aVar;
        this.$bookId = str2;
        this.$startPlay = startPlay;
        this.$chapterId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$directPlay$1(this.$fixedChapterId, this.this$0, this.$bookId, this.$startPlay, this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$directPlay$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        StartPlay startPlay;
        String clip_id;
        String sum_clip_id;
        String chapter_id;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            pa2 pa2Var = ow2.a;
            u82 u82Var = u82.b;
            InteractViewModel$directPlay$1$bookRecord$1 interactViewModel$directPlay$1$bookRecord$1 = new InteractViewModel$directPlay$1$bookRecord$1(this.this$0, this.$bookId, null);
            this.label = 1;
            objS = ki1.S(u82Var, interactViewModel$directPlay$1$bookRecord$1, this);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            objS = obj;
        }
        CacheBookEntity cacheBookEntity = (CacheBookEntity) objS;
        if (this.$fixedChapterId.length() > 0) {
            if (!Intrinsics.b(cacheBookEntity != null ? cacheBookEntity.chapterId : null, this.$fixedChapterId)) {
                a.F(this.this$0, this.$bookId, true, 4);
                return Unit.a;
            }
        }
        StartPlay startPlay2 = this.$startPlay;
        String play_info = startPlay2 != null ? startPlay2.getPlay_info() : null;
        if (cacheBookEntity != null || TextUtils.isEmpty(this.$chapterId) || TextUtils.isEmpty(play_info) || (startPlay = this.$startPlay) == null) {
            this.this$0.D(this.$bookId, cacheBookEntity);
        } else {
            a aVar = this.this$0;
            InteractPlayletEntity interactPlayletEntity = new InteractPlayletEntity(this.$bookId, startPlay.getAdult_content_remind(), this.$startPlay.getAdult_content_remind() == 2 ? k.k.j() : k.k.d());
            String str = this.$chapterId;
            StartPlay startPlay3 = this.$startPlay;
            if (str == null) {
                str = "";
            }
            interactPlayletEntity.setPreLoad(new Preload(str, play_info, startPlay3.getVideo_pic()));
            interactPlayletEntity.setInstanceEntity(true);
            interactPlayletEntity.setScreen_mode(startPlay3.getScreen_mode());
            aVar.r = interactPlayletEntity;
            StartPlay startPlay4 = this.$startPlay;
            if (startPlay4 == null || (clip_id = startPlay4.getClip_id()) == null) {
                clip_id = "";
            }
            StartPlay startPlay5 = this.$startPlay;
            if (startPlay5 == null || (sum_clip_id = startPlay5.getSum_clip_id()) == null) {
                sum_clip_id = "";
            }
            InteractClipEntity interactClipEntity = new InteractClipEntity(clip_id, sum_clip_id);
            StartPlay startPlay6 = this.$startPlay;
            String str2 = this.$chapterId;
            interactClipEntity.setDuration(startPlay6 != null ? startPlay6.getDuration() : 0L);
            interactClipEntity.setPlay_info(startPlay6.getPlay_info());
            String chapter_id2 = startPlay6.getChapter_id();
            if (chapter_id2 != null) {
                str2 = chapter_id2;
            } else if (str2 == null) {
                str2 = "";
            }
            interactClipEntity.setChapter_id(str2);
            a aVar2 = this.this$0;
            InteractEntity interactEntity = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
            String str3 = this.$bookId;
            StartPlay startPlay7 = this.$startPlay;
            String str4 = this.$chapterId;
            interactEntity.setBook_id(str3);
            if (startPlay7 != null && (chapter_id = startPlay7.getChapter_id()) != null) {
                str4 = chapter_id;
            } else if (str4 == null) {
                str4 = "";
            }
            interactEntity.setChapter_id(str4);
            interactEntity.setPlay_info(play_info);
            interactEntity.setVideo_pic(startPlay7.getVideo_pic());
            interactEntity.setSerial_number(startPlay7.getChapter_index());
            interactEntity.getClipEntitys().add(interactClipEntity);
            interactEntity.setFirstLoad(true);
            aVar2.s = interactEntity;
            ArrayList arrayList = new ArrayList();
            InteractEntity interactEntity2 = this.this$0.s;
            interactEntity2.getClass();
            arrayList.add(interactEntity2);
            this.this$0.f2099h.setValue(arrayList);
            CopyOnWriteArrayList copyOnWriteArrayList = this.this$0.j;
            String str5 = this.$chapterId;
            copyOnWriteArrayList.add(new InteractCatalogBean(str5 != null ? str5 : ""));
            this.this$0.Q = true;
            this.$startPlay.getChapter_index();
            this.this$0.b.setValue(Boxing.boxInt(-2));
            rv.C("Reelshort_player", "directplay over time= " + System.currentTimeMillis());
            a.F(this.this$0, this.$bookId, false, 4);
        }
        return Unit.a;
    }
}
