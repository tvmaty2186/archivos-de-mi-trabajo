package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import defpackage.abc;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.os6;
import defpackage.rea;
import defpackage.rv;
import defpackage.rz9;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadEpisodeContent$1", f = "InteractViewModel.kt", i = {0, 1, 1}, l = {772, 774}, m = "invokeSuspend", n = {"keyMap", "keyMap", "episodeResp"}, nl = {773, 845}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class InteractViewModel$loadEpisodeContent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isAccountBind;
    final /* synthetic */ boolean $isAdvUnlock;
    final /* synthetic */ int $isAutoUnlock;
    final /* synthetic */ boolean $isFirstloadChapter;
    final /* synthetic */ int $isHandPay;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadEpisodeContent$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadEpisodeContent$1$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chapterId;
        final /* synthetic */ BaseResp<InteractEntity> $episodeResp;
        final /* synthetic */ boolean $isAdvUnlock;
        final /* synthetic */ boolean $isFirstloadChapter;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, BaseResp<InteractEntity> baseResp, boolean z, String str, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$episodeResp = baseResp;
            this.$isAdvUnlock = z;
            this.$chapterId = str;
            this.$isFirstloadChapter = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$episodeResp, this.$isAdvUnlock, this.$chapterId, this.$isFirstloadChapter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0108  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            Object next;
            Object next2;
            Toast toast;
            AdvUnlockEntity advUnlock;
            String book_id;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.this$0.b.setValue(Boxing.boxInt(0));
            BaseResp<InteractEntity> baseResp = this.$episodeResp;
            InteractEntity interactEntity = baseResp.data;
            if (interactEntity == null || baseResp.code != 0) {
                LiveEventBus.get("load_episode_content_fail").post(new Pair(this.$chapterId, Boxing.boxInt(this.$episodeResp.code)));
                return Unit.a;
            }
            l lVar = xxa.a;
            lVar.y0(interactEntity.getCoins());
            lVar.x0(this.$episodeResp.data.getBonus());
            if (this.$episodeResp.data.getAccount() != null) {
                lVar.E0(this.$episodeResp.data.getAccount(), false);
            }
            if (this.$isAdvUnlock && this.$episodeResp.data.getIs_lock() != 1) {
                a aVar = this.this$0;
                InteractEntity interactEntity2 = aVar.s;
                if (interactEntity2 != null && (advUnlock = interactEntity2.getAdvUnlock()) != null && advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times() - 1) {
                    InteractEntity interactEntity3 = aVar.s;
                    if (interactEntity3 == null || (book_id = interactEntity3.getBook_id()) == null) {
                        book_id = "";
                    }
                    a.w(aVar, book_id, false, null, 28);
                }
                if (this.this$0.R.getUnlock_flow() != 3) {
                    Locale locale = Locale.ENGLISH;
                    String strO = ji1.o(R.string.ad_free_unlock);
                    strO.getClass();
                    InteractEntity interactEntity4 = this.this$0.s;
                    String str = String.format(locale, strO, Arrays.copyOf(new Object[]{interactEntity4 != null ? Boxing.boxInt(interactEntity4.getSerial_number()) : null}, 1));
                    Handler handler = rea.a;
                    Activity activityD = os6.a.d();
                    if (activityD == null || activityD.isDestroyed() || activityD.isFinishing()) {
                        toast = null;
                    } else if (Build.VERSION.SDK_INT >= 31 ? activityD.isInPictureInPictureMode() : false) {
                        toast = null;
                    } else {
                        View viewInflate = View.inflate(activityD, R.layout.toast_custom_layout, null);
                        toast = new Toast(activityD);
                        toast.setDuration(0);
                        toast.setGravity(17, 0, 0);
                        toast.setView(viewInflate);
                        ((TextView) viewInflate.findViewById(android.R.id.message)).setText(str);
                    }
                    if (toast != null) {
                        abc.E("toast_window_show", "ToastUtils", "showToastApp", new rz9(toast, 9));
                    }
                }
            }
            AdvUnlockEntity advUnlock2 = this.$episodeResp.data.getAdvUnlock();
            if (advUnlock2 != null) {
                advUnlock2.setRequestLocalTime(SystemClock.elapsedRealtime());
            }
            int iR = this.this$0.r(this.$episodeResp.data.getChapter_id());
            mr6 mr6Var = this.this$0.f2099h;
            List list = (List) mr6Var.getValue();
            if (list != null) {
                List<InteractEntity> list2 = list;
                BaseResp<InteractEntity> baseResp2 = this.$episodeResp;
                boolean z = this.$isFirstloadChapter;
                arrayList = new ArrayList(dd1.o(list2, 10));
                for (InteractEntity interactEntity5 : list2) {
                    if (Intrinsics.b(interactEntity5.getChapter_id(), baseResp2.data.getChapter_id())) {
                        interactEntity5.set_lock(baseResp2.data.getIs_lock());
                        interactEntity5.setPlay_info(baseResp2.data.getPlay_info());
                        interactEntity5.setVideo_pic(baseResp2.data.getVideo_pic());
                        interactEntity5.setCost_coins(baseResp2.data.getCost_coins());
                        interactEntity5.setLike_count(baseResp2.data.getLike_count());
                        interactEntity5.setCollect_count(baseResp2.data.getCollect_count());
                        interactEntity5.set_collect(baseResp2.data.getIs_collect());
                        interactEntity5.set_like(baseResp2.data.getIs_like());
                        interactEntity5 = baseResp2.data;
                        interactEntity5.setRealServiceData(true);
                        interactEntity5.setFirstLoad(z);
                    }
                    arrayList.add(interactEntity5);
                }
            } else {
                arrayList = null;
            }
            mr6Var.setValue(arrayList);
            if (this.$episodeResp.data.getIs_lock() != 1) {
                ((InteractCatalogBean) this.this$0.j.get(iR)).set_lock(this.$episodeResp.data.getIs_lock());
            }
            this.this$0.m.setValue(Boxing.boxInt(this.$episodeResp.data.is_auto()));
            rv.S("interact_Player", "LOAD_NEXT_EPISODE_SUCCESS " + this.$chapterId);
            Observable<Object> observable = LiveEventBus.get("load_interact_episode_success");
            List listT = this.this$0.t();
            String str2 = this.$chapterId;
            Iterator it = listT.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((InteractEntity) next).getChapter_id(), str2));
            observable.post(next);
            if (this.$isFirstloadChapter) {
                this.this$0.b.setValue(Boxing.boxInt(-4));
            }
            List<String> advUnlockChapters = this.$episodeResp.data.getAdvUnlockChapters();
            if (advUnlockChapters == null) {
                return null;
            }
            a aVar2 = this.this$0;
            if (!advUnlockChapters.isEmpty()) {
                CopyOnWriteArrayList copyOnWriteArrayList = aVar2.j;
                for (String str3 : advUnlockChapters) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.b(((InteractCatalogBean) next2).getChapter_id(), str3));
                    InteractCatalogBean interactCatalogBean = (InteractCatalogBean) next2;
                    if (interactCatalogBean != null) {
                        interactCatalogBean.set_lock(2);
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$loadEpisodeContent$1(String str, String str2, int i2, int i3, boolean z, boolean z2, a aVar, boolean z3, Continuation<? super InteractViewModel$loadEpisodeContent$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$chapterId = str2;
        this.$isHandPay = i2;
        this.$isAutoUnlock = i3;
        this.$isAdvUnlock = z;
        this.$isAccountBind = z2;
        this.this$0 = aVar;
        this.$isFirstloadChapter = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$loadEpisodeContent$1(this.$bookId, this.$chapterId, this.$isHandPay, this.$isAutoUnlock, this.$isAdvUnlock, this.$isAccountBind, this.this$0, this.$isFirstloadChapter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$loadEpisodeContent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00de, code lost:
    
        if (r13 == r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadEpisodeContent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
