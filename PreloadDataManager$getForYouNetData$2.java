package com.newleaf.app.android.victor.manager;

import com.aliyun.loader.MediaLoaderV2;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.ForyouCacheEntity;
import com.newleaf.app.android.victor.database.ForyouCacheRepository;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qc4;
import defpackage.r32;
import defpackage.ws1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.PreloadDataManager$getForYouNetData$2", f = "PreloadDataManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE, 81}, m = "invokeSuspend", n = {"cacheVideoList", "videoMap", "videoJson", "apiServer", "cacheVideoList", "videoMap", "videoJson", "apiServer", "respForYouChannel", "forUChannel", "$i$a$-let-PreloadDataManager$getForYouNetData$2$3"}, nl = {Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, v = 2)
final class PreloadDataManager$getForYouNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadDataManager$getForYouNetData$2(i iVar, Continuation<? super PreloadDataManager$getForYouNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadDataManager$getForYouNetData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PreloadDataManager$getForYouNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0205  */
    /* JADX WARN: Code duplicated, block: B:89:0x0216  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<ForyouCacheEntity> listQueryPlayRecord;
        HashMap map;
        String json;
        n3b n3bVar;
        Object objO0;
        ?? r14;
        Object next;
        Object objB2;
        i iVar;
        BaseResp baseResp;
        List<HallBookBean> lists;
        ForYouResp forYouResp;
        String show_session_id;
        ForYouResp forYouResp2;
        List<HallBookBean> lists2;
        List<HallBookBean> listL0;
        List<PlayInfo> decodeInfo;
        Iterator it;
        Object next2;
        PlayInfo playInfo;
        Integer multiBit;
        int iIntValue;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            listQueryPlayRecord = ForyouCacheRepository.INSTANCE.getInstance().queryPlayRecord();
            map = new HashMap();
            if (!ji1.s(listQueryPlayRecord)) {
                for (ForyouCacheEntity foryouCacheEntity : listQueryPlayRecord) {
                    map.put(foryouCacheEntity.videoId, Boxing.boxLong(foryouCacheEntity.showTime));
                }
            }
            json = qc4.a.toJson(map);
            n3bVar = (n3b) ji1.n(n3b.class);
            this.L$0 = SpillingKt.nullOutSpilledVariable(listQueryPlayRecord);
            this.L$1 = SpillingKt.nullOutSpilledVariable(map);
            this.L$2 = json;
            this.L$3 = n3bVar;
            this.label = 1;
            objO0 = n3bVar.o0(this);
            if (objO0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            n3bVar = (n3b) this.L$3;
            json = (String) this.L$2;
            map = (HashMap) this.L$1;
            listQueryPlayRecord = (List) this.L$0;
            kotlin.b.b(obj);
            objO0 = obj;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i iVar2 = (i) this.L$5;
            kotlin.b.b(obj);
            r14 = 1;
            iVar = iVar2;
            objB2 = obj;
        }
        baseResp = (BaseResp) objB2;
        if (baseResp.isResponceOk() && (lists = ((ForYouResp) baseResp.data).getLists()) != null && !lists.isEmpty()) {
            forYouResp = (ForYouResp) baseResp.data;
            iVar.a = forYouResp;
            if (forYouResp != null) {
                show_session_id = forYouResp.getShow_session_id();
            } else {
                show_session_id = null;
            }
            iVar.d = show_session_id;
            forYouResp2 = iVar.a;
            if (forYouResp2 != null && (lists2 = forYouResp2.getLists()) != null && (listL0 = CollectionsKt.l0(lists2, 2)) != null) {
                for (HallBookBean hallBookBean : listL0) {
                    decodeInfo = hallBookBean.getDecodeInfo();
                    if (decodeInfo != null) {
                        if (((decodeInfo.isEmpty() ? 1 : 0) ^ (r14 == true ? 1 : 0)) == r14) {
                            it = decodeInfo.iterator();
                            do {
                                if (it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                                multiBit = ((PlayInfo) next2).getMultiBit();
                                if (multiBit != null) {
                                    iIntValue = multiBit.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } while (iIntValue < r14);
                            playInfo = (PlayInfo) next2;
                            if (playInfo == null) {
                                playInfo = decodeInfo.get(0);
                            }
                            if (r32.z().booleanValue()) {
                                playInfo.setMultiDpi(540);
                            }
                            MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                            com.newleaf.app.android.victor.player.realPlayer.a.b(hallBookBean.getChapter_id(), playInfo);
                        }
                    }
                }
            }
        }
        this.this$0.c = r14;
        return Unit.a;
        BaseResp baseResp2 = (BaseResp) objO0;
        if (baseResp2.isResponceOk()) {
            i iVar3 = this.this$0;
            ForYouChannelResp forYouChannelResp = (ForYouChannelResp) baseResp2.data;
            iVar3.b = forYouChannelResp;
            List<ForYouChannelInfo> list = forYouChannelResp != null ? forYouChannelResp.getList() : null;
            if (list != null) {
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                if (com.newleaf.app.android.victor.util.g.n()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((ForYouChannelInfo) it2.next()).getType() == 2) {
                            LiveEventBus.get(EventBusConfigKt.EVENT_NEW_FORYOU_RED_POINT_SHOW).post(Boolean.TRUE);
                            break;
                        }
                    }
                }
            }
            List<ForYouChannelInfo> list2 = ((ForYouChannelResp) baseResp2.data).getList();
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (((ForYouChannelInfo) next).getType() != 1);
                ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) next;
                if (forYouChannelInfo != null) {
                    i iVar4 = this.this$0;
                    n3bVar.getClass();
                    String str = json;
                    int type = forYouChannelInfo.getType();
                    HashMap map2 = map;
                    int tabId = forYouChannelInfo.getTabId();
                    str.getClass();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(listQueryPlayRecord);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(map2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(n3bVar);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(baseResp2);
                    this.L$5 = iVar4;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(forYouChannelInfo);
                    this.I$0 = 0;
                    this.label = 2;
                    r14 = 1;
                    objB2 = n3bVar.b2(1, type, tabId, (480 & 8) != 0 ? 0 : 1, (480 & 16) != 0 ? "" : str, (480 & 32) != 0 ? null : null, (480 & 64) != 0 ? null : null, (480 & 128) != 0 ? "" : null, (480 & 256) != 0 ? null : null, this);
                    if (objB2 != coroutine_suspended) {
                        iVar = iVar4;
                        baseResp = (BaseResp) objB2;
                        if (baseResp.isResponceOk()) {
                            forYouResp = (ForYouResp) baseResp.data;
                            iVar.a = forYouResp;
                            if (forYouResp != null) {
                                show_session_id = forYouResp.getShow_session_id();
                            } else {
                                show_session_id = null;
                            }
                            iVar.d = show_session_id;
                            forYouResp2 = iVar.a;
                            if (forYouResp2 != null) {
                                while (r0.hasNext()) {
                                    decodeInfo = hallBookBean.getDecodeInfo();
                                    if (decodeInfo != null) {
                                        if (((decodeInfo.isEmpty() ? 1 : 0) ^ (r14 == true ? 1 : 0)) == r14) {
                                            it = decodeInfo.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    next2 = null;
                                                    break;
                                                }
                                                next2 = it.next();
                                                multiBit = ((PlayInfo) next2).getMultiBit();
                                                if (multiBit != null) {
                                                    iIntValue = multiBit.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                            } while (iIntValue < r14);
                                            playInfo = (PlayInfo) next2;
                                            if (playInfo == null) {
                                                playInfo = decodeInfo.get(0);
                                            }
                                            if (r32.z().booleanValue()) {
                                                playInfo.setMultiDpi(540);
                                            }
                                            MediaLoaderV2 mediaLoaderV3 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                                            com.newleaf.app.android.victor.player.realPlayer.a.b(hallBookBean.getChapter_id(), playInfo);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                this.this$0.c = r14;
                return Unit.a;
            }
        }
        r14 = 1;
        this.this$0.c = r14;
        return Unit.a;
    }
}
