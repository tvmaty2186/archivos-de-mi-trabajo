package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.abc;
import defpackage.e94;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList A;
    public final ObservableArrayList B;
    public final ObservableArrayList C;
    public final ObservableArrayList D;
    public int E;
    public HallSecondChannelDetail F;
    public com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e G;
    public com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f H;
    public boolean I;
    public boolean J;
    public final f0 K;
    public Boolean L;
    public Integer M;
    public ActivityInfo N;
    public long O;
    public long P;
    public int Q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Arguments f1943i;
    public final b0 k;
    public final b0 l;
    public List m;
    public final b0 n;
    public final b0 o;
    public final f0 p;
    public final b0 q;
    public final b0 r;
    public final b0 s;
    public final b0 t;
    public final b0 u;
    public final b0 v;
    public final b0 w;
    public final b0 x;
    public final b0 y;
    public final b0 z;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f1942h = new mr6();
    public String j = "";

    public c() {
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.k = b0VarD;
        this.l = b0VarD;
        b0 b0VarD2 = e94.d(0, 0, null, 7);
        this.n = b0VarD2;
        this.o = b0VarD2;
        this.p = abc.d(null);
        this.q = e94.d(0, 0, null, 7);
        b0 b0VarD3 = e94.d(0, 0, null, 7);
        this.r = b0VarD3;
        this.s = b0VarD3;
        b0 b0VarD4 = e94.d(0, 0, null, 7);
        this.t = b0VarD4;
        this.u = b0VarD4;
        this.v = e94.d(0, 0, null, 7);
        this.w = e94.d(0, 0, null, 7);
        this.x = e94.d(0, 0, null, 7);
        this.y = e94.d(0, 0, null, 7);
        this.z = e94.d(0, 0, null, 7);
        this.A = new ObservableArrayList();
        this.B = new ObservableArrayList();
        this.C = new ObservableArrayList();
        this.D = new ObservableArrayList();
        this.E = -1;
        new mr6();
        this.K = abc.d(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object j(c cVar, List list, ContinuationImpl continuationImpl) {
        EpisodeVoteChannelViewModel$cacheTrailerData$1 episodeVoteChannelViewModel$cacheTrailerData$1;
        cVar.getClass();
        if (continuationImpl instanceof EpisodeVoteChannelViewModel$cacheTrailerData$1) {
            episodeVoteChannelViewModel$cacheTrailerData$1 = (EpisodeVoteChannelViewModel$cacheTrailerData$1) continuationImpl;
            int i2 = episodeVoteChannelViewModel$cacheTrailerData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                episodeVoteChannelViewModel$cacheTrailerData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                episodeVoteChannelViewModel$cacheTrailerData$1 = new EpisodeVoteChannelViewModel$cacheTrailerData$1(cVar, continuationImpl);
            }
        } else {
            episodeVoteChannelViewModel$cacheTrailerData$1 = new EpisodeVoteChannelViewModel$cacheTrailerData$1(cVar, continuationImpl);
        }
        Object obj = episodeVoteChannelViewModel$cacheTrailerData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = episodeVoteChannelViewModel$cacheTrailerData$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                EpisodeVoteChannelViewModel$cacheTrailerData$2 episodeVoteChannelViewModel$cacheTrailerData$2 = new EpisodeVoteChannelViewModel$cacheTrailerData$2(list, null);
                episodeVoteChannelViewModel$cacheTrailerData$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                episodeVoteChannelViewModel$cacheTrailerData$1.label = 1;
                if (ki1.S(u82Var, episodeVoteChannelViewModel$cacheTrailerData$2, episodeVoteChannelViewModel$cacheTrailerData$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return Unit.a;
    }

    public final void k(RefreshScene refreshScene, boolean z) {
        this.I = true;
        if (z) {
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/ms/hall/infoV4", new Function1() { // from class: com.newleaf.app.android.victor.common.vote.v2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ErrException errException = (ErrException) obj;
                errException.getClass();
                c cVar = this.a;
                cVar.I = false;
                ki1.C(hya.L(cVar), null, null, new EpisodeVoteChannelViewModel$getHallRankPageV2$1$1(cVar, null), 3);
                cVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                rv.C("EpisodeVoteChannelViewModel", "--getHallRankPageV2 exception=" + errException + " --");
                return Unit.a;
            }
        }, new EpisodeVoteChannelViewModel$getHallRankPageV2$2(this, refreshScene, null));
    }

    public final void l(String str, String str2) {
        ki1.C(hya.L(this), null, null, new EpisodeVoteChannelViewModel$getPreviousWinsRankPage$1(str, this, str2, null), 3);
    }

    public final void m(int i2, int i3, String str, String str2) {
        long j = this.O + 1;
        this.O = j;
        ki1.C(hya.L(this), null, null, new EpisodeVoteChannelViewModel$getRankPageV2$1(str, i2, str2, i3, j, this, this.P, null), 3);
    }
}
