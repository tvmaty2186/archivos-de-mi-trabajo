package com.newleaf.app.android.victor.player.statistics;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import com.newleaf.app.android.victor.player.statistics.StatisticsBean;
import com.newleaf.app.android.victor.player.statistics.e;
import defpackage.at7;
import defpackage.bt7;
import defpackage.ct7;
import defpackage.ds;
import defpackage.dv9;
import defpackage.e61;
import defpackage.ft6;
import defpackage.ft7;
import defpackage.hd1;
import defpackage.ht7;
import defpackage.hya;
import defpackage.ij6;
import defpackage.j27;
import defpackage.jt7;
import defpackage.k5c;
import defpackage.ki1;
import defpackage.kt7;
import defpackage.mr6;
import defpackage.qub;
import defpackage.ss7;
import defpackage.v10;
import defpackage.xh5;
import defpackage.xxa;
import defpackage.ys7;
import defpackage.yt9;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.newleaf.app.android.victor.base.mvvm.a {
    public long A;
    public xh5 B;
    public xh5 C;
    public kt7 D;
    public boolean E;
    public boolean F;
    public kt7 G;
    public final LinkedHashSet H;
    public long I;
    public long J;
    public long K;
    public StatisticsBean L;
    public boolean M;
    public long N;
    public long O;
    public boolean P;
    public long Q;
    public boolean R;
    public boolean S;
    public final mr6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f2239i;
    public final PlayStatisticsWatchRecordRepository j;
    public final e61 k;
    public final ArrayList l;
    public final LinkedHashMap m;
    public final LinkedHashSet n;
    public kt7 o;
    public String p;
    public String q;
    public boolean r;
    public jt7 s;
    public yt9 t;
    public xh5 u;
    public boolean v;
    public long w;
    public ft6 x;
    public xh5 y;
    public kt7 z;

    public e() {
        mr6 mr6Var = new mr6(new ht7("", 0, "", false, 0.0f, false, 0L, false, false));
        this.g = mr6Var;
        this.f2238h = mr6Var;
        this.f2239i = new d();
        this.j = PlayStatisticsWatchRecordRepository.INSTANCE.getInstance();
        this.k = new e61(4);
        this.l = new ArrayList();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashSet();
        this.p = "";
        this.q = "";
        this.H = new LinkedHashSet();
        this.K = Long.MIN_VALUE;
        this.N = Long.MIN_VALUE;
    }

    public static long B(kt7 kt7Var) {
        long j = kt7Var.e.c;
        long j2 = kt7Var.f;
        return j > j2 ? j2 : j;
    }

    public static List x(kt7 kt7Var) {
        Object next;
        long j;
        LinkedHashMap linkedHashMap = kt7Var.e.a;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            at7 at7Var = (at7) entry.getKey();
            arrayList.add(new ys7(at7Var.c, ((Number) entry.getValue()).longValue(), at7Var.a, at7Var.b));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = ((ys7) obj).a;
            Object arrayList2 = linkedHashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        Iterator it = linkedHashMap2.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Iterator it2 = ((List) next).iterator();
            j = 0;
            while (it2.hasNext()) {
                j += ((ys7) it2.next()).c;
            }
        } while (j < 1000);
        List list = (List) next;
        if (list == null) {
            return EmptyList.INSTANCE;
        }
        List<ys7> list2 = list;
        Iterator it3 = list2.iterator();
        long j2 = 0;
        while (it3.hasNext()) {
            j2 += ((ys7) it3.next()).c;
        }
        long j3 = j2 / 1000;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        long j4 = j3 * 1000;
        ArrayList arrayList3 = new ArrayList();
        for (ys7 ys7Var : list2) {
            long jMin = Math.min(ys7Var.c, j4);
            j4 -= jMin;
            ys7 ys7Var2 = jMin > 0 ? new ys7(ys7Var.d, jMin, ys7Var.a, ys7Var.b) : null;
            if (ys7Var2 != null) {
                arrayList3.add(ys7Var2);
            }
        }
        return arrayList3;
    }

    public final void A(jt7 jt7Var) {
        Long l = (Long) this.m.get(jt7Var);
        if (l != null) {
            long jLongValue = l.longValue();
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new PlayStatisticsViewModel$saveChapter$1(this, jt7Var, jLongValue, null));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        m();
    }

    public final void j(kt7 kt7Var, ft7 ft7Var, long j, boolean z) {
        kt7 kt7Var2 = this.o;
        if (kt7Var2 == null) {
            return;
        }
        ss7 ss7Var = kt7Var2.c;
        if (kt7Var2 != kt7Var) {
            return;
        }
        StatisticsBean statisticsBean = ft7Var.a;
        long j2 = ft7Var.b;
        ss7 ss7VarActivityKey = statisticsBean.activityKey();
        if (ss7VarActivityKey == null) {
            this.S = true;
            zy5.a.f("PlayStatistics", "[task] 活动标识或版本无效，不应用响应");
            return;
        }
        int i2 = ss7VarActivityKey.b;
        String str = ss7VarActivityKey.a;
        Integer numCurrentTaskIndex = this.j.currentTaskIndex(str);
        if (numCurrentTaskIndex != null && i2 < numCurrentTaskIndex.intValue()) {
            zy5 zy5Var = zy5.a;
            StringBuilder sbL = v10.l(i2, "[task] 忽略旧版本响应 task=", str, ", index=", ", latest=");
            sbL.append(numCurrentTaskIndex);
            zy5Var.f("PlayStatistics", sbL.toString());
            return;
        }
        if (ss7Var.equals(ss7VarActivityKey) && !z && (kt7Var2.j || j2 >= j)) {
            q(SystemClock.elapsedRealtime());
            return;
        }
        zy5 zy5Var2 = zy5.a;
        long j3 = kt7Var2.b;
        int playSeconds = statisticsBean.getPlaySeconds();
        int totalSeconds = statisticsBean.getTotalSeconds();
        int countDown = statisticsBean.getCountDown();
        boolean finished = statisticsBean.getFinished();
        StringBuilder sb = new StringBuilder("[task] 收到任务 cycle=");
        sb.append(j3);
        sb.append(", refreshExpired=");
        sb.append(z);
        v10.p(playSeconds, totalSeconds, ", playSeconds=", ", totalSeconds=", sb);
        sb.append(", countdown=");
        sb.append(countDown);
        sb.append(", finished=");
        sb.append(finished);
        zy5Var2.f("PlayStatistics", sb.toString());
        if (statisticsBean.getCountDown() <= 0 && ss7Var.equals(ss7VarActivityKey)) {
            kt7Var2.j = true;
            kt7Var2.k = true;
            this.S = true;
            this.k.c = null;
            w();
            return;
        }
        if (statisticsBean.getPlaySeconds() < 0 || statisticsBean.getTotalSeconds() <= 0) {
            this.S = true;
        } else {
            this.N = j2;
            v(ss7VarActivityKey, new j27(this, kt7Var, ft7Var, ss7VarActivityKey, z));
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01ca  */
    public final void k(String str, String str2, final StatisticsBean statisticsBean, final long j, final long j2) {
        boolean z;
        xh5 xh5Var;
        str.getClass();
        str2.getClass();
        if (this.P) {
            return;
        }
        boolean z2 = (Intrinsics.b(this.p, str2) && Intrinsics.b(this.q, str)) ? false : true;
        if (!z2 && this.M && j == this.K && statisticsBean == this.L) {
            return;
        }
        if (z2 || (j >= this.K && j >= this.N)) {
            ss7 ss7VarActivityKey = statisticsBean != null ? statisticsBean.activityKey() : null;
            Integer numCurrentTaskIndex = ss7VarActivityKey != null ? this.j.currentTaskIndex(ss7VarActivityKey.a) : null;
            if (!z2 && ss7VarActivityKey != null) {
                int i2 = ss7VarActivityKey.b;
                if (numCurrentTaskIndex != null && i2 < numCurrentTaskIndex.intValue()) {
                    zy5 zy5Var = zy5.a;
                    StringBuilder sbL = v10.l(i2, "[detail] 忽略旧版本详情 task=", ss7VarActivityKey.a, ", index=", ", latest=");
                    sbL.append(numCurrentTaskIndex);
                    zy5Var.f("PlayStatistics", sbL.toString());
                    return;
                }
            }
            zy5 zy5Var2 = zy5.a;
            String taskId = statisticsBean != null ? statisticsBean.getTaskId() : null;
            Integer numValueOf = statisticsBean != null ? Integer.valueOf(statisticsBean.getTaskIndex()) : null;
            boolean z3 = statisticsBean != null;
            Integer numValueOf2 = statisticsBean != null ? Integer.valueOf(statisticsBean.getPlaySeconds()) : null;
            Integer numValueOf3 = statisticsBean != null ? Integer.valueOf(statisticsBean.getTotalSeconds()) : null;
            Integer numValueOf4 = statisticsBean != null ? Integer.valueOf(statisticsBean.getCountDown()) : null;
            Boolean boolValueOf = statisticsBean != null ? Boolean.valueOf(statisticsBean.getFinished()) : null;
            Boolean boolValueOf2 = statisticsBean != null ? Boolean.valueOf(statisticsBean.isDoubleReward()) : null;
            StringBuilder sbO = dv9.o("[detail] 绑定详情 book=", str, ", task=", taskId, ", index=");
            sbO.append(numValueOf);
            sbO.append(", identityChanged=");
            sbO.append(z2);
            sbO.append(", hasTask=");
            sbO.append(z3);
            sbO.append(", playSeconds=");
            sbO.append(numValueOf2);
            sbO.append(", totalSeconds=");
            k5c.u(sbO, numValueOf3, ", countdown=", numValueOf4, ", finished=");
            sbO.append(boolValueOf);
            sbO.append(", isDoubleReward=");
            sbO.append(boolValueOf2);
            sbO.append(", mock=false");
            zy5Var2.f("PlayStatistics", sbO.toString());
            this.w++;
            xh5 xh5Var2 = this.u;
            if (xh5Var2 != null) {
                xh5Var2.h(null);
            }
            this.u = null;
            this.v = false;
            this.x = null;
            if (z2) {
                l();
                this.F = false;
                u();
                this.O++;
                yt9 yt9Var = this.t;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                this.s = null;
                this.o = null;
                this.K = Long.MIN_VALUE;
                this.N = Long.MIN_VALUE;
                this.R = false;
                this.S = false;
                this.Q = 0L;
            }
            this.p = str2;
            this.q = str;
            if (statisticsBean != null) {
                z = true;
                boolean z4 = statisticsBean.isDoubleReward();
                this.r = z4;
                this.K = j;
                this.L = statisticsBean;
                this.M = z;
                this.k.c = null;
                if (statisticsBean == null && ss7VarActivityKey != null && statisticsBean.getTotalSeconds() > 0 && statisticsBean.getPlaySeconds() >= 0) {
                    final ss7 ss7Var = ss7VarActivityKey;
                    v(ss7Var, new Function0() { // from class: it7
                        /* JADX WARN: Code duplicated, block: B:28:0x0065  */
                        /* JADX WARN: Code duplicated, block: B:35:0x0074  */
                        /* JADX WARN: Code duplicated, block: B:38:0x00be  */
                        /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ss7 ss7Var2;
                            Object objPrevious;
                            kt7 kt7Var;
                            long countDown;
                            e eVar = this.a;
                            eVar.getClass();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            ArrayList arrayList = eVar.l;
                            ListIterator listIterator = arrayList.listIterator(arrayList.size());
                            while (true) {
                                boolean zHasPrevious = listIterator.hasPrevious();
                                ss7Var2 = ss7Var;
                                if (!zHasPrevious) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                                kt7 kt7Var2 = (kt7) objPrevious;
                                if (Intrinsics.b(kt7Var2.a, eVar.p) && kt7Var2.c.equals(ss7Var2) && !kt7Var2.d) {
                                    break;
                                }
                            }
                            kt7 kt7Var3 = (kt7) objPrevious;
                            boolean z5 = kt7Var3 != null && (kt7Var3.j || kt7Var3.g <= jElapsedRealtime);
                            if (kt7Var3 == null || !z5) {
                                StatisticsBean statisticsBean2 = statisticsBean;
                                if (kt7Var3 != null || (z5 && statisticsBean2.getCountDown() > 0)) {
                                    String str3 = eVar.p;
                                    long j3 = eVar.I + 1;
                                    eVar.I = j3;
                                    kt7Var = new kt7(str3, j3, ss7Var2);
                                    arrayList.add(kt7Var);
                                } else {
                                    kt7Var = kt7Var3;
                                }
                                bt7 bt7Var = kt7Var.e;
                                long jMax = Math.max(bt7Var.b, ((long) statisticsBean2.getPlaySeconds()) * 1000);
                                bt7Var.b = jMax;
                                bt7Var.c = Math.max(bt7Var.c, jMax);
                                kt7Var.f = ((long) statisticsBean2.getTotalSeconds()) * 1000;
                                kt7Var.f3526h = statisticsBean2.getFinished();
                                kt7Var.f3527i = statisticsBean2.getJumpUrl();
                                countDown = statisticsBean2.getCountDown();
                                if (countDown < 0) {
                                    countDown = 0;
                                }
                                kt7Var.g = (countDown * 1000) + j2;
                                eVar.o = kt7Var;
                                if (kt7Var == kt7Var3 || !kt7Var.j) {
                                    eVar.l();
                                    eVar.F = false;
                                }
                                eVar.p();
                                eVar.w();
                                eVar.q(jElapsedRealtime);
                            } else {
                                if (j < kt7Var3.g) {
                                    eVar.o = kt7Var3;
                                    if (!eVar.q(jElapsedRealtime)) {
                                        eVar.z(kt7Var3);
                                    }
                                } else {
                                    StatisticsBean statisticsBean3 = statisticsBean;
                                    if (kt7Var3 != null) {
                                        String str4 = eVar.p;
                                        long j4 = eVar.I + 1;
                                        eVar.I = j4;
                                        kt7Var = new kt7(str4, j4, ss7Var2);
                                        arrayList.add(kt7Var);
                                    } else {
                                        String str5 = eVar.p;
                                        long j5 = eVar.I + 1;
                                        eVar.I = j5;
                                        kt7Var = new kt7(str5, j5, ss7Var2);
                                        arrayList.add(kt7Var);
                                    }
                                    bt7 bt7Var2 = kt7Var.e;
                                    long jMax2 = Math.max(bt7Var2.b, ((long) statisticsBean3.getPlaySeconds()) * 1000);
                                    bt7Var2.b = jMax2;
                                    bt7Var2.c = Math.max(bt7Var2.c, jMax2);
                                    kt7Var.f = ((long) statisticsBean3.getTotalSeconds()) * 1000;
                                    kt7Var.f3526h = statisticsBean3.getFinished();
                                    kt7Var.f3527i = statisticsBean3.getJumpUrl();
                                    countDown = statisticsBean3.getCountDown();
                                    if (countDown < 0) {
                                        countDown = 0;
                                    }
                                    kt7Var.g = (countDown * 1000) + j2;
                                    eVar.o = kt7Var;
                                    if (kt7Var == kt7Var3) {
                                        eVar.l();
                                        eVar.F = false;
                                    } else {
                                        eVar.l();
                                        eVar.F = false;
                                    }
                                    eVar.p();
                                    eVar.w();
                                    eVar.q(jElapsedRealtime);
                                }
                            }
                            return Unit.a;
                        }
                    });
                    return;
                }
                zy5Var2.f("PlayStatistics", "[detail] 停用任务：配置、活动标识或时长无效 book=".concat(str));
                this.o = null;
                l();
                this.F = false;
                xh5Var = this.B;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                this.B = null;
                w();
            }
            z = true;
            this.r = z4;
            this.K = j;
            this.L = statisticsBean;
            this.M = z;
            this.k.c = null;
            if (statisticsBean == null) {
            }
            zy5Var2.f("PlayStatistics", "[detail] 停用任务：配置、活动标识或时长无效 book=".concat(str));
            this.o = null;
            l();
            this.F = false;
            xh5Var = this.B;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            this.B = null;
            w();
        }
    }

    public final void l() {
        if (this.C != null) {
            zy5 zy5Var = zy5.a;
            kt7 kt7Var = this.D;
            zy5Var.f("PlayStatistics", "[task] 取消到期刷新等待 cycle=" + (kt7Var != null ? Long.valueOf(kt7Var.b) : null));
        }
        xh5 xh5Var = this.C;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.C = null;
        this.D = null;
    }

    public final void m() {
        bt7 bt7Var;
        if (this.P) {
            return;
        }
        zy5 zy5Var = zy5.a;
        String str = this.q;
        kt7 kt7Var = this.o;
        Long lValueOf = kt7Var != null ? Long.valueOf(kt7Var.b) : null;
        kt7 kt7Var2 = this.o;
        zy5Var.f("PlayStatistics", "[close] 退出统计 book=" + str + ", cycle=" + lValueOf + ", pendingMs=" + ((kt7Var2 == null || (bt7Var = kt7Var2.e) == null) ? null : Long.valueOf(bt7Var.b())));
        u();
        this.P = true;
        this.w = this.w + 1;
        xh5 xh5Var = this.u;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.u = null;
        this.v = false;
        this.x = null;
        l();
        this.F = false;
        yt9 yt9Var = this.t;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        xh5 xh5Var2 = this.B;
        if (xh5Var2 != null) {
            xh5Var2.h(null);
        }
        this.o = null;
        w();
    }

    public final void n(int i2, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.l;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            kt7 kt7Var = (kt7) obj;
            if (kt7Var.c.a.equals(str) && kt7Var.c.b < i2) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            kt7 kt7Var2 = (kt7) obj2;
            kt7Var2.d = true;
            kt7Var2.e.a.clear();
        }
        arrayList2.removeAll(CollectionsKt.t0(arrayList));
        this.H.removeAll(CollectionsKt.t0(arrayList));
        kt7 kt7Var3 = this.G;
        if (kt7Var3 != null && kt7Var3.d) {
            this.G = null;
        }
        hd1.v(this.m.keySet(), new ds(str, i2, 1));
        hd1.v(this.n, new ds(str, i2, 2));
        jt7 jt7Var = this.s;
        if (jt7Var != null) {
            ss7 ss7Var = jt7Var.d;
            if (ss7Var.a.equals(str) && ss7Var.b < i2) {
                yt9 yt9Var = this.t;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                this.s = null;
                this.k.c = null;
            }
        }
        kt7 kt7Var4 = this.D;
        if (kt7Var4 != null && kt7Var4.d) {
            l();
        }
        kt7 kt7Var5 = this.z;
        if (kt7Var5 != null && kt7Var5.d) {
            this.A++;
            xh5 xh5Var = this.y;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            this.y = null;
            this.z = null;
            this.E = false;
            this.F = false;
        }
        kt7 kt7Var6 = this.o;
        if (kt7Var6 != null && kt7Var6.d) {
            this.o = null;
            xh5 xh5Var2 = this.B;
            if (xh5Var2 != null) {
                xh5Var2.h(null);
            }
            this.B = null;
            this.J = 0L;
            this.R = false;
            this.S = false;
            this.Q = 0L;
            this.F = false;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        zy5 zy5Var = zy5.a;
        int size3 = arrayList.size();
        StringBuilder sbL = v10.l(i2, "[version] 清理旧版本内存 task=", str, ", latest=", ", cycles=");
        sbL.append(size3);
        zy5Var.f("PlayStatistics", sbL.toString());
    }

    public final boolean o(kt7 kt7Var) {
        boolean zS = s(kt7Var);
        String str = kt7Var.c.a;
        if (zS) {
            return true;
        }
        Integer numCurrentTaskIndex = this.j.currentTaskIndex(str);
        if (numCurrentTaskIndex != null) {
            n(numCurrentTaskIndex.intValue(), str);
        }
        w();
        return false;
    }

    public final void p() {
        if (this.P || this.o == null) {
            return;
        }
        xh5 xh5Var = this.B;
        if (xh5Var == null || !xh5Var.isActive()) {
            this.B = ki1.C(hya.L(this), null, null, new PlayStatisticsViewModel$ensureDeadlineJob$1(this, null), 3);
        }
    }

    public final boolean q(long j) {
        kt7 kt7Var;
        if (this.v || (kt7Var = this.o) == null) {
            return false;
        }
        long j2 = kt7Var.b;
        if (!o(kt7Var) || kt7Var.g > j || kt7Var.k) {
            return false;
        }
        zy5 zy5Var = zy5.a;
        String str = this.q;
        long jB = B(kt7Var);
        long jB2 = kt7Var.e.b();
        StringBuilder sb = new StringBuilder("[expire] 周期到期 cycle=");
        sb.append(j2);
        sb.append(", book=");
        sb.append(str);
        ij6.y(sb, jB, ", totalMs=", ", pendingMs=");
        sb.append(jB2);
        zy5Var.f("PlayStatistics", sb.toString());
        kt7Var.j = true;
        kt7Var.k = true;
        long jNextLong = Random.Default.nextLong(5001L);
        kt7Var.l = j + jNextLong;
        StringBuilder sbR = ij6.r(j2, "[task] 到期刷新打散 cycle=", ", delayMs=");
        sbR.append(jNextLong);
        zy5Var.f("PlayStatistics", sbR.toString());
        this.k.c = null;
        jt7 jt7Var = this.s;
        if (jt7Var != null) {
            A(jt7Var);
        }
        w();
        z(kt7Var);
        return true;
    }

    public final void r(boolean z) {
        this.E = false;
        Object obj = null;
        this.y = null;
        this.z = null;
        if (this.v) {
            return;
        }
        if (this.F && !this.P) {
            this.F = false;
            kt7 kt7Var = this.o;
            if (kt7Var != null) {
                z(kt7Var);
                if (this.E) {
                    return;
                }
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kt7 kt7Var2 = this.G;
        this.G = null;
        if (kt7Var2 != null && Intrinsics.b(kt7Var2.a, xxa.a.A()) && !kt7Var2.j && jElapsedRealtime < kt7Var2.g && !x(kt7Var2).isEmpty()) {
            y(kt7Var2, true);
            if (this.E) {
                return;
            }
        }
        if (z) {
            for (Object obj2 : this.H) {
                kt7 kt7Var3 = (kt7) obj2;
                if (Intrinsics.b(kt7Var3.a, xxa.a.A()) && !kt7Var3.j && jElapsedRealtime < kt7Var3.g && !x(kt7Var3).isEmpty()) {
                    obj = obj2;
                    break;
                }
            }
            kt7 kt7Var4 = (kt7) obj;
            if (kt7Var4 != null) {
                y(kt7Var4, false);
            }
        }
    }

    public final boolean s(kt7 kt7Var) {
        if (kt7Var.d) {
            return false;
        }
        ss7 ss7Var = kt7Var.c;
        return this.j.isCurrentTask(ss7Var.a, ss7Var.b);
    }

    public final void t() {
        kt7 kt7Var;
        if (this.P) {
            return;
        }
        ft6 ft6Var = this.x;
        if (ft6Var != null) {
            this.x = null;
            ft6Var.invoke();
        }
        if (this.v) {
            return;
        }
        kt7 kt7Var2 = this.o;
        if (kt7Var2 != null) {
            o(kt7Var2);
        }
        zy5 zy5Var = zy5.a;
        String str = this.q;
        boolean z = this.R;
        boolean z2 = this.S;
        LinkedHashSet linkedHashSet = this.n;
        zy5Var.f("PlayStatistics", "[resume] 恢复检查 book=" + str + ", retryReport=" + z + ", retryTask=" + z2 + ", failedChapters=" + linkedHashSet.size());
        this.k.c = null;
        for (jt7 jt7Var : CollectionsKt.q0(linkedHashSet)) {
            if (this.m.containsKey(jt7Var)) {
                A(jt7Var);
            } else {
                linkedHashSet.remove(jt7Var);
            }
        }
        boolean zQ = q(SystemClock.elapsedRealtime());
        p();
        if (!zQ && this.S && (kt7Var = this.o) != null) {
            z(kt7Var);
        }
        if (this.R) {
            this.Q = 0L;
            kt7 kt7Var3 = this.o;
            if (kt7Var3 != null) {
                y(kt7Var3, false);
            }
        }
    }

    public final void u() {
        this.k.c = null;
        jt7 jt7Var = this.s;
        if (jt7Var != null) {
            A(jt7Var);
        }
        kt7 kt7Var = this.o;
        if (kt7Var != null) {
            y(kt7Var, false);
        }
    }

    public final void v(ss7 ss7Var, Function0 function0) {
        if (this.P) {
            return;
        }
        xh5 xh5Var = this.u;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.u = null;
        this.x = null;
        long j = this.w + 1;
        this.w = j;
        long j2 = this.O;
        String str = ss7Var.a;
        int i2 = ss7Var.b;
        Integer numCurrentTaskIndex = this.j.currentTaskIndex(str);
        if (numCurrentTaskIndex == null || numCurrentTaskIndex.intValue() < i2) {
            this.v = true;
            this.k.c = null;
            l();
            w();
            this.u = ki1.C(hya.L(this), null, null, new PlayStatisticsViewModel$prepareActivity$1(this, j, j2, ss7Var, function0, null), 3);
            return;
        }
        this.v = false;
        n(numCurrentTaskIndex.intValue(), str);
        if (numCurrentTaskIndex.intValue() == i2) {
            function0.invoke();
        } else {
            zy5 zy5Var = zy5.a;
            StringBuilder sbL = v10.l(i2, "[version] 忽略旧任务 task=", str, ", index=", ", latest=");
            sbL.append(numCurrentTaskIndex);
            zy5Var.f("PlayStatistics", sbL.toString());
            w();
        }
        if (this.E) {
            return;
        }
        r(true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0111  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public final void w() {
        boolean z;
        ht7 ht7Var;
        float f;
        boolean z2;
        boolean z3;
        mr6 mr6Var;
        ht7 ht7Var2;
        Long lValueOf;
        Boolean boolValueOf;
        float fB;
        kt7 kt7Var = this.o;
        boolean z4 = kt7Var != null && B(kt7Var) >= kt7Var.f;
        if (!z4 || kt7Var == null) {
            z = false;
        } else {
            if (kt7Var.e.c(this.r ? 2 : 1, kt7Var.f, this.q) == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        String str = kt7Var != null ? kt7Var.c.a : null;
        if (str == null) {
            str = "";
        }
        int i2 = kt7Var != null ? kt7Var.c.b : 0;
        String str2 = this.p;
        boolean z5 = (kt7Var == null || kt7Var.j || kt7Var.f3526h || this.P || this.v || !s(kt7Var)) ? false : true;
        if (kt7Var != null) {
            f = 100.0f;
            fB = z4 ? 0.0f : ((B(kt7Var) % 30000) * 100.0f) / 30000.0f;
            long j = this.J;
            z2 = this.r;
            if (kt7Var == null && kt7Var.f3526h) {
                z3 = true;
            } else {
                z3 = false;
            }
            ht7Var = new ht7(str, i2, str2, z5, f, z, j, z2, z3);
            mr6Var = this.g;
            ht7Var2 = (ht7) mr6Var.getValue();
            if (ht7Var2 != null || ht7Var2.d != z5 || ht7Var2.f != z || ht7Var2.f2957h != z2) {
                zy5 zy5Var = zy5.a;
                String str3 = this.q;
                if (kt7Var != null) {
                    lValueOf = Long.valueOf(kt7Var.b);
                } else {
                    lValueOf = null;
                }
                if (kt7Var != null) {
                    boolValueOf = Boolean.valueOf(kt7Var.f3526h);
                } else {
                    boolValueOf = null;
                }
                zy5Var.f("PlayStatistics", "[state] 资格变化 book=" + str3 + ", cycle=" + lValueOf + ", eligible=" + z5 + ", isDoubleReward=" + z2 + ", completed=" + z + ", finished=" + boolValueOf + ", expired=" + (kt7Var != null ? Boolean.valueOf(kt7Var.j) : null));
            }
            if (Intrinsics.b(ht7Var2, ht7Var)) {
            }
            mr6Var.setValue(ht7Var);
        }
        f = fB;
        long j2 = this.J;
        z2 = this.r;
        if (kt7Var == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        ht7Var = new ht7(str, i2, str2, z5, f, z, j2, z2, z3);
        mr6Var = this.g;
        ht7Var2 = (ht7) mr6Var.getValue();
        if (ht7Var2 != null) {
            zy5 zy5Var2 = zy5.a;
            String str4 = this.q;
            if (kt7Var != null) {
                lValueOf = Long.valueOf(kt7Var.b);
            } else {
                lValueOf = null;
            }
            if (kt7Var != null) {
                boolValueOf = Boolean.valueOf(kt7Var.f3526h);
            } else {
                boolValueOf = null;
            }
            if (kt7Var != null) {
            }
            zy5Var2.f("PlayStatistics", "[state] 资格变化 book=" + str4 + ", cycle=" + lValueOf + ", eligible=" + z5 + ", isDoubleReward=" + z2 + ", completed=" + z + ", finished=" + boolValueOf + ", expired=" + (kt7Var != null ? Boolean.valueOf(kt7Var.j) : null));
        } else {
            zy5 zy5Var3 = zy5.a;
            String str5 = this.q;
            if (kt7Var != null) {
                lValueOf = Long.valueOf(kt7Var.b);
            } else {
                lValueOf = null;
            }
            if (kt7Var != null) {
                boolValueOf = Boolean.valueOf(kt7Var.f3526h);
            } else {
                boolValueOf = null;
            }
            if (kt7Var != null) {
            }
            zy5Var3.f("PlayStatistics", "[state] 资格变化 book=" + str5 + ", cycle=" + lValueOf + ", eligible=" + z5 + ", isDoubleReward=" + z2 + ", completed=" + z + ", finished=" + boolValueOf + ", expired=" + (kt7Var != null ? Boolean.valueOf(kt7Var.j) : null));
        }
        if (Intrinsics.b(ht7Var2, ht7Var)) {
            mr6Var.setValue(ht7Var);
        }
    }

    public final void y(kt7 kt7Var, boolean z) {
        if (this.v) {
            return;
        }
        boolean zO = o(kt7Var);
        long j = kt7Var.b;
        bt7 bt7Var = kt7Var.e;
        if (zO && Intrinsics.b(kt7Var.a, xxa.a.A())) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= kt7Var.g) {
                kt7Var.j = true;
            }
            if (kt7Var.j || bt7Var.b() == 0) {
                return;
            }
            if (z || jElapsedRealtime >= this.Q) {
                List listX = x(kt7Var);
                ys7 ys7Var = (ys7) CollectionsKt.firstOrNull(listX);
                if (ys7Var != null) {
                    String str = ys7Var.a;
                    Iterator it = listX.iterator();
                    long j2 = 0;
                    while (it.hasNext()) {
                        j2 += ((ys7) it.next()).c;
                    }
                    if (j2 / 1000 <= 0) {
                        return;
                    }
                    boolean z2 = this.E;
                    LinkedHashSet linkedHashSet = this.H;
                    if (z2) {
                        if (!linkedHashSet.contains(kt7Var) || (z && this.G != kt7Var)) {
                            zy5.a.f("PlayStatistics", "[report] 请求排队 cycle=" + j + ", book=" + str + ", force=" + z);
                        }
                        linkedHashSet.add(kt7Var);
                        if (z) {
                            this.G = kt7Var;
                            return;
                        }
                        return;
                    }
                    String str2 = kt7Var.a;
                    long j3 = this.I + 1;
                    this.I = j3;
                    long j4 = kt7Var.g;
                    ss7 ss7Var = kt7Var.c;
                    ct7 ct7Var = new ct7(str2, str, j3, listX, j4, ss7Var);
                    zy5 zy5Var = zy5.a;
                    String str3 = ss7Var.a;
                    int i2 = ss7Var.b;
                    Iterator it2 = listX.iterator();
                    long j5 = 0;
                    while (it2.hasNext()) {
                        j5 += ((ys7) it2.next()).c;
                        bt7Var = bt7Var;
                    }
                    StringBuilder sb = new StringBuilder("[report] 开始 cycle=");
                    sb.append(j);
                    sb.append(", task=");
                    sb.append(str3);
                    sb.append(", index=");
                    sb.append(i2);
                    sb.append(", batch=");
                    qub.w(sb, j3, ", book=", str);
                    ij6.y(sb, j5 / 1000, ", playSeconds=", ", force=");
                    sb.append(z);
                    zy5Var.f("PlayStatistics", sb.toString());
                    linkedHashSet.remove(kt7Var);
                    Set setKeySet = bt7Var.a.keySet();
                    setKeySet.getClass();
                    Set set = setKeySet;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it3 = set.iterator();
                        while (it3.hasNext()) {
                            if (!((at7) it3.next()).a.equals(str)) {
                                linkedHashSet.add(kt7Var);
                                break;
                            }
                        }
                    }
                    long j6 = this.O;
                    String str4 = this.q;
                    this.E = true;
                    this.z = kt7Var;
                    long j7 = this.A + 1;
                    this.A = j7;
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    this.y = com.newleaf.app.android.victor.util.c.a(new PlayStatisticsViewModel$requestReport$3(this, ct7Var, j7, kt7Var, j6, str4, null));
                }
            }
        }
    }

    public final void z(kt7 kt7Var) {
        xh5 xh5Var;
        if (this.v) {
            this.F = true;
            return;
        }
        if (this.P || this.o != kt7Var) {
            return;
        }
        String str = kt7Var.a;
        long j = kt7Var.b;
        if (Intrinsics.b(str, xxa.a.A()) && !StringsKt.V(this.q) && o(kt7Var)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= kt7Var.g && !kt7Var.k) {
                q(jElapsedRealtime);
                return;
            }
            long j2 = kt7Var.l - jElapsedRealtime;
            if (kt7Var.j && j2 > 0) {
                if (this.D == kt7Var && (xh5Var = this.C) != null && xh5Var.isActive()) {
                    return;
                }
                l();
                long j3 = this.O;
                String str2 = this.q;
                this.D = kt7Var;
                this.C = ki1.C(hya.L(this), null, null, new PlayStatisticsViewModel$scheduleExpiryRefresh$1(j2, this, j3, str2, kt7Var, null), 3);
                return;
            }
            if (this.D == kt7Var) {
                l();
            }
            if (this.E) {
                if (!this.F) {
                    zy5.a.f("PlayStatistics", "[task] 刷新排队 cycle=" + j);
                }
                this.F = true;
                return;
            }
            this.F = false;
            long j4 = this.O;
            String str3 = this.q;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j5 = kt7Var.g;
            boolean z = kt7Var.j || jElapsedRealtime2 >= j5;
            zy5.a.f("PlayStatistics", "[task] 开始刷新 cycle=" + j + ", contextBook=" + str3 + ", refreshExpired=" + z + ", mock=false");
            this.E = true;
            this.z = kt7Var;
            long j6 = this.A + 1;
            this.A = j6;
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            this.y = com.newleaf.app.android.victor.util.c.a(new PlayStatisticsViewModel$requestTaskRefresh$1(this, kt7Var, j6, j4, str3, jElapsedRealtime2, j5, z, null));
        }
    }
}
