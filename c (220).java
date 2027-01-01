package com.newleaf.app.android.victor.view.floatview;

import android.animation.ValueAnimator;
import android.os.HandlerThread;
import android.view.animation.LinearInterpolator;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.bt3;
import defpackage.cw9;
import defpackage.dv9;
import defpackage.dw9;
import defpackage.ew9;
import defpackage.g58;
import defpackage.i71;
import defpackage.lg;
import defpackage.slb;
import defpackage.u57;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.zy5;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final ConcurrentHashMap r = new ConcurrentHashMap();
    public slb a;
    public volatile long b;
    public boolean c;
    public boolean d;
    public yt9 f;
    public long j;
    public boolean k;
    public boolean l;
    public Test3WatchTaskFloatChildView m;
    public yt9 n;
    public final boolean o;
    public final ValueAnimator p;
    public final bt3 q;
    public boolean e = true;
    public final HandlerThread g = new HandlerThread("play-watch-task");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2418h = kotlin.a.b(new cw9(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public StatisticsWatchTaskViewModel$AnimatorStatus f2419i = StatisticsWatchTaskViewModel$AnimatorStatus.None;

    public c() {
        this.o = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        valueAnimatorOfFloat.addUpdateListener(new lg(this, 22));
        valueAnimatorOfFloat.addListener(new ew9(this, 1));
        androidx.core.animation.a.a(valueAnimatorOfFloat, new dw9(this, 0));
        valueAnimatorOfFloat.addListener(new ew9(this, 0));
        valueAnimatorOfFloat.addListener(new i71(3, this, valueAnimatorOfFloat));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(30000L);
        Lazy lazy = q.a;
        boolean zP = q.p(valueAnimatorOfFloat);
        this.o = zP;
        zy5.a.f("StatisticsTask", "areAnimatorsEnabled==>" + zP);
        valueAnimatorOfFloat.setCurrentPlayTime(q.k());
        this.p = valueAnimatorOfFloat;
        bt3 bt3Var = new bt3();
        bt3Var.e = new cw9(this, 1);
        bt3Var.f = new cw9(this, 2);
        bt3Var.b = q.k();
        float fMin = Math.min(100.0f, ((System.currentTimeMillis() - (System.currentTimeMillis() - bt3Var.b)) / 30000.0f) * 100.0f);
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = this.m;
        if (test3WatchTaskFloatChildView != null) {
            test3WatchTaskFloatChildView.n(fMin);
        }
        Unit unit = Unit.a;
        this.q = bt3Var;
    }

    public final void a() {
        StatisticsWatchTaskViewModel$AnimatorStatus statisticsWatchTaskViewModel$AnimatorStatus = this.f2419i;
        StatisticsWatchTaskViewModel$AnimatorStatus statisticsWatchTaskViewModel$AnimatorStatus2 = StatisticsWatchTaskViewModel$AnimatorStatus.Pause;
        if (statisticsWatchTaskViewModel$AnimatorStatus != statisticsWatchTaskViewModel$AnimatorStatus2) {
            zy5.a.f("StatisticsTask", "ValueAnimator pause");
        }
        if (this.o) {
            this.p.pause();
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new StatisticsWatchTaskViewModel$pauseProgress$1(this, null));
        }
        this.f2419i = statisticsWatchTaskViewModel$AnimatorStatus2;
    }

    public final void b(long j) {
        String clip_id;
        InteractClipEntity interactClipEntity;
        Lazy lazy = q.a;
        q.f += j;
        List<WatchVideoTask> list = q.d;
        if (list != null) {
            for (WatchVideoTask watchVideoTask : list) {
                if (watchVideoTask.getCanStatistics()) {
                    WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                    long statisticsMillisecond = watchVideo != null ? watchVideo.getStatisticsMillisecond() : 0L;
                    WatchTaskConfig watchVideo2 = watchVideoTask.getWatchVideo();
                    if (statisticsMillisecond <= ((long) (watchVideo2 != null ? watchVideo2.getTotalSeconds() : 0)) * 1000) {
                        WatchTaskConfig watchVideo3 = watchVideoTask.getWatchVideo();
                        if (watchVideo3 != null) {
                            watchVideo3.setStatisticsMillisecond(watchVideo3.getStatisticsMillisecond() + j);
                        }
                        watchVideoTask.getPendant();
                    }
                }
            }
        }
        slb slbVar = this.a;
        if (slbVar != null) {
            String strA = slbVar.a();
            String strB = slbVar.b();
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = slbVar.c;
            if (aVar == null || (interactClipEntity = aVar.t) == null || (clip_id = interactClipEntity.getClip_id()) == null) {
                clip_id = "";
            }
            String strK = dv9.k(xxa.a.A(), strA, strB, clip_id);
            ConcurrentHashMap concurrentHashMap = r;
            Long l = (Long) concurrentHashMap.get(strK);
            concurrentHashMap.put(strK, Long.valueOf((l != null ? l.longValue() : 0L) + j));
        }
    }

    public final void c() {
        slb slbVar = this.a;
        String strA = slbVar != null ? slbVar.a() : "";
        slb slbVar2 = this.a;
        String strB = slbVar2 != null ? slbVar2.b() : "";
        Lazy lazy = q.a;
        q.o(strA, strB);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    public final void d(String str) {
        int serial_number;
        long j;
        slb slbVar = this.a;
        if (slbVar != null) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = slbVar.c;
            com.newleaf.app.android.victor.hall.foryou.viewmodel.f fVar = slbVar.b;
            h hVar = slbVar.a;
            String str2 = (hVar == null && aVar == null) ? "main_play_scene" : "chap_play_scene";
            String str3 = (hVar == null && aVar == null) ? "for_you" : "player";
            String strA = slbVar.a();
            String strB = slbVar.b();
            if (hVar != null) {
                EpisodeEntity episodeEntityK = hVar.K();
                if (episodeEntityK != null) {
                    serial_number = episodeEntityK.getSerial_number();
                } else {
                    serial_number = 0;
                }
            } else if (aVar != null) {
                InteractEntity interactEntity = aVar.s;
                if (interactEntity != null) {
                    serial_number = interactEntity.getSerial_number();
                } else {
                    serial_number = 0;
                }
            } else if (fVar != null) {
                HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(fVar.t, fVar.f2054i);
                if (hallBookBean != null) {
                    serial_number = hallBookBean.getSerial_number();
                } else {
                    serial_number = 0;
                }
            } else {
                serial_number = 0;
            }
            Integer numValueOf = Integer.valueOf(serial_number);
            if (hVar != null) {
                j = hVar.u1;
            } else if (aVar != null) {
                j = aVar.X;
            } else {
                j = fVar != null ? fVar.u : 0L;
            }
            u57.l(str2, str3, str, strA, strB, numValueOf, Long.valueOf(j), aVar != null ? 1 : 0, 256);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final boolean e() {
        boolean z;
        boolean z2;
        Lazy lazy = q.a;
        boolean zJ = q.j();
        if (xxa.a.P()) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            if (com.newleaf.app.android.victor.util.g.o()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        slb slbVar = this.a;
        if (slbVar == null || slbVar.b == null) {
            UserSysConfigInfo userSysConfigInfoT = k.k.t();
            if (userSysConfigInfoT != null ? userSysConfigInfoT.getWatchVideoFloatSwitchVideoPlayer() : false) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            k.k.getClass();
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (g58Var.a("video_float_switch_foryou", false).booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        zy5.a.f("StatisticsTask", "shouldHide(), isConfig-->" + zJ + ", userPower-->" + z + ", switchLimit-->" + z2);
        return zJ || z || z2;
    }
}
