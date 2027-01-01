package com.newleaf.app.android.victor.view.floatview;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchTaskRewardsConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.database.BookWatchRecordEntity;
import com.newleaf.app.android.victor.database.BookWatchRecordRepository;
import com.newleaf.app.android.victor.database.InteractBookWatchRecordEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.AnimatablePillProgressView;
import com.tapjoy.TJAdUnitConstants;
import defpackage.b46;
import defpackage.bt3;
import defpackage.do3;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.dw9;
import defpackage.fo4;
import defpackage.gb6;
import defpackage.goa;
import defpackage.he9;
import defpackage.i71;
import defpackage.i7a;
import defpackage.jl5;
import defpackage.jr0;
import defpackage.ki1;
import defpackage.l8a;
import defpackage.m8a;
import defpackage.mr6;
import defpackage.nw7;
import defpackage.oq7;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qf1;
import defpackage.slb;
import defpackage.sr5;
import defpackage.uo5;
import defpackage.wc;
import defpackage.wcb;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002:\u0001\u000eB%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\"\u0010%\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0016¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/Test3WatchTaskFloatChildView;", "Landroid/widget/FrameLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/PointF;", "getPendantCenterOnScreen", "()Landroid/graphics/PointF;", "Lm8a;", "callback", "", "setCallback", "(Lm8a;)V", "", TJAdUnitConstants.String.VISIBLE, "setVisible", "(Z)V", "Lwcb;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "getMBinding", "()Lwcb;", "mBinding", "Landroid/os/Handler;", "j", "getMHandler", "()Landroid/os/Handler;", "mHandler", "l", "Z", "isInited", "()Z", "setInited", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Test3WatchTaskFloatChildView extends FrameLayout {
    public static final /* synthetic */ int o = 0;
    public yt9 a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mBinding;
    public c c;
    public ObjectAnimator d;
    public ObjectAnimator e;
    public ObjectAnimator f;
    public AnimatorSet g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m8a f2416i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy mHandler;
    public int k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isInited;
    public final l8a m;
    public final l8a n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Test3WatchTaskFloatChildView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 16));
        this.mHandler = kotlin.a.b(new i7a(3));
        this.k = 1;
        this.m = new l8a(this, 0);
        this.n = new l8a(this, 1);
    }

    public static void a(Test3WatchTaskFloatChildView test3WatchTaskFloatChildView) {
        AppCompatTextView appCompatTextView = test3WatchTaskFloatChildView.getMBinding().x;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wcb getMBinding() {
        return (wcb) this.mBinding.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisible(boolean visible) {
        if (!visible || getVisibility() == 0) {
            if (visible) {
                return;
            }
            setVisibility(8);
        } else {
            setVisibility(0);
            Handler mHandler = getMHandler();
            l8a l8aVar = this.m;
            mHandler.removeCallbacks(l8aVar);
            getMHandler().postDelayed(l8aVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    public final void d(View view) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        AnimatablePillProgressView animatablePillProgressView = getMBinding().u;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams)) {
            layoutParams3 = null;
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (layoutParams4 != null) {
            layoutParams4.e = animatablePillProgressView != null ? animatablePillProgressView.getId() : -1;
            layoutParams4.f = -1;
            layoutParams = layoutParams4;
        } else {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            int i2 = layoutParams5 != null ? layoutParams5.width : 0;
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams6 != null ? layoutParams6.height : 0)};
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(objArr[0].getClass());
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            Object objC = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
            ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) objC;
            layoutParams7.e = animatablePillProgressView != null ? animatablePillProgressView.getId() : -1;
            layoutParams7.f = -1;
            layoutParams = (ViewGroup.LayoutParams) objC;
        }
        view.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams8 instanceof ViewGroup.MarginLayoutParams ? layoutParams8 : null);
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = uo5.b(0);
            layoutParams2 = marginLayoutParams;
        } else {
            ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
            int i3 = layoutParams9 != null ? layoutParams9.width : 0;
            ViewGroup.LayoutParams layoutParams10 = view.getLayoutParams();
            Object[] objArr2 = {new ViewGroup.LayoutParams(i3, layoutParams10 != null ? layoutParams10.height : 0)};
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(objArr2[0].getClass());
            Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
            Object objC2 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length)), true, objArr2, 1);
            ((ViewGroup.MarginLayoutParams) objC2).rightMargin = uo5.b(0);
            layoutParams2 = (ViewGroup.LayoutParams) objC2;
        }
        view.setLayoutParams(layoutParams2);
    }

    public final void e(View view) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams)) {
            layoutParams3 = null;
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (layoutParams4 != null) {
            layoutParams4.e = uo5.c("-1");
            layoutParams4.f = -1;
            layoutParams = layoutParams4;
        } else {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            int i2 = layoutParams5 != null ? layoutParams5.width : 0;
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams6 != null ? layoutParams6.height : 0)};
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(objArr[0].getClass());
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            Object objC = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
            ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) objC;
            layoutParams7.e = uo5.c("-1");
            layoutParams7.f = -1;
            layoutParams = (ViewGroup.LayoutParams) objC;
        }
        view.setLayoutParams(layoutParams);
        int id = view.getId();
        int iE = (id != getMBinding().w.getId() && id == getMBinding().y.getId()) ? goa.e(3.0f) : goa.e(1.0f);
        Integer numValueOf = Integer.valueOf(iE);
        ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams8 instanceof ViewGroup.MarginLayoutParams ? layoutParams8 : null);
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = uo5.b(numValueOf);
            layoutParams2 = marginLayoutParams;
        } else {
            ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
            int i3 = layoutParams9 != null ? layoutParams9.width : 0;
            ViewGroup.LayoutParams layoutParams10 = view.getLayoutParams();
            Object[] objArr2 = {new ViewGroup.LayoutParams(i3, layoutParams10 != null ? layoutParams10.height : 0)};
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(objArr2[0].getClass());
            Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
            Object objC2 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length)), true, objArr2, 1);
            ((ViewGroup.MarginLayoutParams) objC2).rightMargin = uo5.b(numValueOf);
            layoutParams2 = (ViewGroup.LayoutParams) objC2;
        }
        view.setLayoutParams(layoutParams2);
    }

    public final void f(final ds5 ds5Var, final slb slbVar) {
        c cVar;
        h hVar = slbVar.a;
        zy5.a.f("Test3WatchTaskFloatChildView", "init(), isInited-->" + this.isInited);
        int i2 = 1;
        if (this.isInited) {
            c cVar2 = this.c;
            if (cVar2 == null || !cVar2.e()) {
                setVisible(true);
                return;
            } else {
                this.f2415h = true;
                setVisible(false);
                return;
            }
        }
        this.isInited = true;
        final c cVar3 = new c();
        cVar3.m = this;
        cVar3.a = slbVar;
        ds5Var.getLifecycle().a(new wc(cVar3, 9));
        mr6 mr6Var = null;
        mr6 mr6Var2 = hVar != null ? hVar.N1 : null;
        if (mr6Var2 != null) {
            mr6Var2.observe(ds5Var, new he9(i2, new dw9(cVar3, i2)));
        }
        if (hVar != null) {
            mr6Var = hVar.o;
        } else {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = slbVar.c;
            if (aVar != null) {
                mr6Var = aVar.g;
            } else {
                com.newleaf.app.android.victor.hall.foryou.viewmodel.f fVar = slbVar.b;
                if (fVar != null) {
                    mr6Var = fVar.s;
                }
            }
        }
        if (mr6Var != null) {
            mr6Var.observe(ds5Var, new he9(i2, new Function1() { // from class: com.newleaf.app.android.victor.view.floatview.a
                /* JADX WARN: Code duplicated, block: B:33:0x0062  */
                /* JADX WARN: Code duplicated, block: B:35:0x0066  */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zE;
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
                    long j;
                    h hVar2;
                    oq7 oq7Var;
                    final c cVar4 = cVar3;
                    final slb slbVar2 = slbVar;
                    final ds5 ds5Var2 = ds5Var;
                    Long l = (Long) obj;
                    if (!cVar4.d) {
                        cVar4.d = true;
                        zy5 zy5Var = zy5.a;
                        Lazy lazy = q.a;
                        slb slbVar3 = cVar4.a;
                        if (slbVar3 != null) {
                            slbVar3.a();
                        }
                        slb slbVar4 = cVar4.a;
                        if (slbVar4 != null) {
                            slbVar4.b();
                        }
                    }
                    h hVar3 = slbVar2.a;
                    if (hVar3 == null || (oq7Var = hVar3.w1) == null) {
                        zE = false;
                    } else {
                        AtomicBoolean atomicBoolean = oq7.o;
                        zE = oq7Var.e(null);
                    }
                    if (zE) {
                        test3WatchTaskFloatChildView = cVar4.m;
                        if (test3WatchTaskFloatChildView != null) {
                            test3WatchTaskFloatChildView.m(false);
                        }
                    } else {
                        h hVar4 = slbVar2.a;
                        mr6 mr6Var3 = hVar4 != null ? hVar4.N1 : null;
                        if ((mr6Var3 != null ? Intrinsics.b(mr6Var3.getValue(), Boolean.TRUE) : false) || ((hVar2 = slbVar2.a) != null && hVar2.k1 == 1)) {
                            test3WatchTaskFloatChildView = cVar4.m;
                            if (test3WatchTaskFloatChildView != null) {
                                test3WatchTaskFloatChildView.m(false);
                            }
                        } else {
                            Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = cVar4.m;
                            if (test3WatchTaskFloatChildView2 != null) {
                                test3WatchTaskFloatChildView2.m(true);
                            }
                        }
                    }
                    Lazy lazy2 = q.a;
                    long j2 = 30000;
                    if (!q.g()) {
                        if (System.currentTimeMillis() - cVar4.b > 30000) {
                            cVar4.b = System.currentTimeMillis();
                            zy5 zy5Var2 = zy5.a;
                            slb slbVar5 = cVar4.a;
                            String strA = slbVar5 != null ? slbVar5.a() : null;
                            slb slbVar6 = cVar4.a;
                            zy5Var2.f("StatisticsTask", do3.j("cur have not can statistics task,bookId==>", strA, ", chapterId==>", slbVar6 != null ? slbVar6.b() : null));
                        }
                        return Unit.a;
                    }
                    List<WatchVideoTask> list = q.d;
                    if (list != null) {
                        j = 0;
                        for (WatchVideoTask watchVideoTask : list) {
                            WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                            long statisticsMillisecond = (watchVideo != null ? watchVideo.getStatisticsMillisecond() : 0L) / 1000;
                            WatchTaskConfig watchVideo2 = watchVideoTask.getWatchVideo();
                            int totalSeconds = watchVideo2 != null ? watchVideo2.getTotalSeconds() : 0;
                            if (watchVideoTask.getCanStatistics()) {
                                long j3 = totalSeconds;
                                if (statisticsMillisecond <= j3) {
                                    long j4 = j3 - statisticsMillisecond;
                                    if (j4 > j) {
                                        j = j4;
                                    }
                                }
                            }
                            j2 = j2;
                        }
                    } else {
                        j = 0;
                    }
                    long j5 = j2;
                    if (j > 0) {
                        if (cVar4.e || (l != null && l.longValue() == 0)) {
                            cVar4.e = false;
                            return Unit.a;
                        }
                        if (cVar4.c) {
                            cVar4.c = false;
                        }
                        yt9 yt9Var = cVar4.f;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        cVar4.f = ki1.C(androidx.lifecycle.b.a(ds5Var2), null, null, new StatisticsWatchTaskViewModel$initObserver$3$1(cVar4, null), 3);
                        ((Handler) cVar4.f2418h.getValue()).post(new Runnable() { // from class: com.newleaf.app.android.victor.view.floatview.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                String clip_id;
                                InteractClipEntity interactClipEntity;
                                slb slbVar7 = slbVar2;
                                ds5 ds5Var3 = ds5Var2;
                                c cVar5 = cVar4;
                                long jC = slbVar7.c();
                                String strA2 = slbVar7.a();
                                String strB = slbVar7.b();
                                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = slbVar7.c;
                                if (aVar2 == null || (interactClipEntity = aVar2.t) == null || (clip_id = interactClipEntity.getClip_id()) == null) {
                                    clip_id = "";
                                }
                                l lVar = xxa.a;
                                String strK = dv9.k(lVar.A(), strA2, strB, clip_id);
                                ConcurrentHashMap concurrentHashMap = c.r;
                                if (concurrentHashMap.get(strK) == null) {
                                    if (slbVar7.c != null) {
                                        InteractBookWatchRecordEntity itemInteract = BookWatchRecordRepository.INSTANCE.getInstance().getItemInteract(lVar.A(), strA2, strB, clip_id);
                                        concurrentHashMap.put(strK, Long.valueOf(itemInteract != null ? itemInteract.getValidWatchTime() : 0L));
                                    } else {
                                        BookWatchRecordEntity item = BookWatchRecordRepository.INSTANCE.getInstance().getItem(lVar.A(), strA2, strB);
                                        concurrentHashMap.put(strK, Long.valueOf(item != null ? item.getValidWatchTime() : 0L));
                                    }
                                }
                                Long l2 = (Long) concurrentHashMap.get(strK);
                                if (jC >= (l2 != null ? l2.longValue() : 0L) / 1000) {
                                    sr5 sr5VarA = androidx.lifecycle.b.a(ds5Var3);
                                    pa2 pa2Var = ow2.a;
                                    ki1.C(sr5VarA, b46.a, null, new StatisticsWatchTaskViewModel$initObserver$3$2$1(cVar5, null), 2);
                                    return;
                                }
                                if (System.currentTimeMillis() - cVar5.b > 30000) {
                                    cVar5.b = System.currentTimeMillis();
                                    zy5 zy5Var3 = zy5.a;
                                    StringBuilder sbO = dv9.o("watch video time statistics chapter limit, bookId==>", strA2, ", chapterId==>", strB, ", chapterDuration==>");
                                    sbO.append(jC);
                                    zy5Var3.f("StatisticsTask", sbO.toString());
                                }
                                sr5 sr5VarA2 = androidx.lifecycle.b.a(ds5Var3);
                                pa2 pa2Var2 = ow2.a;
                                ki1.C(sr5VarA2, b46.a, null, new StatisticsWatchTaskViewModel$initObserver$3$2$2(cVar5, null), 2);
                            }
                        });
                        return Unit.a;
                    }
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView3 = cVar4.m;
                    if (test3WatchTaskFloatChildView3 != null) {
                        Lazy lazy3 = q.a;
                        q.m();
                        test3WatchTaskFloatChildView3.o();
                    }
                    Lazy lazy4 = q.a;
                    if (q.f - q.g >= 1000) {
                        cVar4.c();
                    }
                    if (System.currentTimeMillis() - cVar4.b > j5) {
                        cVar4.b = System.currentTimeMillis();
                        zy5 zy5Var3 = zy5.a;
                        slb slbVar7 = cVar4.a;
                        String strA2 = slbVar7 != null ? slbVar7.a() : null;
                        slb slbVar8 = cVar4.a;
                        zy5Var3.f("StatisticsTask", do3.j("already is max statistics duration,bookId==>", strA2, ", chapterId==>", slbVar8 != null ? slbVar8.b() : null));
                    }
                    return Unit.a;
                }
            }));
        }
        this.c = cVar3;
        if (cVar3.e()) {
            this.f2415h = true;
            setVisible(false);
        } else {
            c cVar4 = this.c;
            if (cVar4 != null && !cVar4.e()) {
                this.f2415h = false;
                setVisible(true);
            }
        }
        q();
        if (getVisibility() != 0 || (cVar = this.c) == null) {
            return;
        }
        cVar.d("show");
    }

    public final boolean g() {
        return getMBinding().u.getWidth() == getMBinding().u.getHeight();
    }

    @Nullable
    public final PointF getPendantCenterOnScreen() {
        AnimatablePillProgressView animatablePillProgressView = getMBinding().u;
        animatablePillProgressView.getClass();
        if (!animatablePillProgressView.isShown() || animatablePillProgressView.getWidth() <= 0 || animatablePillProgressView.getHeight() <= 0) {
            return null;
        }
        int[] iArr = new int[2];
        animatablePillProgressView.getLocationOnScreen(iArr);
        return new PointF((animatablePillProgressView.getWidth() / 2.0f) + iArr[0], (animatablePillProgressView.getHeight() / 2.0f) + iArr[1]);
    }

    public final void h() {
        if (getMBinding().u.getWidth() != getMBinding().u.getHeight()) {
            AppCompatTextView appCompatTextView = getMBinding().y;
            appCompatTextView.getClass();
            e(appCompatTextView);
            AnimatablePillProgressView animatablePillProgressView = getMBinding().u;
            int iE = goa.e(92.0f);
            int iE2 = goa.e(32.0f);
            animatablePillProgressView.b(iE, 300L);
            animatablePillProgressView.a(iE2, 300L);
            Handler mHandler = getMHandler();
            l8a l8aVar = this.n;
            mHandler.removeCallbacks(l8aVar);
            getMHandler().postDelayed(l8aVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            postDelayed(new l8a(this, 2), 200L);
        }
    }

    public final void i() {
        int lapsBonus;
        List<WatchTaskRewardsConfig> list;
        AppCompatTextView appCompatTextView = getMBinding().y;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(0);
        getMBinding().y.setAlpha(0.0f);
        AppCompatTextView appCompatTextView2 = getMBinding().y;
        Lazy lazy = q.a;
        WatchTaskConfig watchTaskConfigD = q.d();
        if (watchTaskConfigD != null && (list = watchTaskConfigD.getList()) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    lapsBonus = 0;
                    break;
                }
                WatchTaskRewardsConfig watchTaskRewardsConfig = (WatchTaskRewardsConfig) it.next();
                if (watchTaskRewardsConfig.getRewardSeconds() >= watchTaskConfigD.getPlaySeconds() / 1000) {
                    zy5 zy5Var = zy5.a;
                    zy5.a.f("reelshort", "getCurrentTaskReward-->" + watchTaskRewardsConfig.getRewardSeconds() + ", " + (watchTaskConfigD.getPlaySeconds() / 1000));
                    lapsBonus = watchTaskRewardsConfig.getLapsBonus();
                    break;
                }
            }
        } else {
            lapsBonus = 0;
            break;
        }
        appCompatTextView2.setText(Marker.ANY_NON_NULL_MARKER + lapsBonus);
        ImageView imageView = getMBinding().t;
        imageView.getClass();
        int i2 = 4;
        imageView.setVisibility(4);
        AppCompatTextView appCompatTextView3 = getMBinding().y;
        appCompatTextView3.getClass();
        ImageView imageView2 = getMBinding().t;
        imageView2.getClass();
        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
        this.a = com.newleaf.app.android.victor.util.c.c(null, null, null, new Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1(imageView2, appCompatTextView3, null));
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView3, "translationY", -goa.e(6.0f));
        this.d = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(165L);
        }
        ObjectAnimator objectAnimator2 = this.d;
        if (objectAnimator2 != null) {
            objectAnimator2.addListener(new i71(i2, this, appCompatTextView3));
        }
        ObjectAnimator objectAnimator3 = this.e;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView3, "alpha", 0.0f, 1.0f);
        this.e = objectAnimatorOfFloat2;
        if (objectAnimatorOfFloat2 != null) {
            objectAnimatorOfFloat2.setDuration(100L);
        }
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g = animatorSet2;
        animatorSet2.playTogether(this.d, this.e);
        AnimatorSet animatorSet3 = this.g;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        ConstraintLayout constraintLayout = getMBinding().w;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        getMBinding().v.i();
    }

    public final void j() {
        ViewGroup.LayoutParams layoutParams;
        if (getMBinding().u.getWidth() != getMBinding().u.getHeight()) {
            m8a m8aVar = this.f2416i;
            if (m8aVar != null) {
                Test3WatchTaskFloatView test3WatchTaskFloatView = (Test3WatchTaskFloatView) ((fo4) m8aVar).a;
                ViewGroup.LayoutParams layoutParams2 = test3WatchTaskFloatView.getLayoutParams();
                if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams2 = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = uo5.b(13);
                    layoutParams = marginLayoutParams;
                } else {
                    ViewGroup.LayoutParams layoutParams3 = test3WatchTaskFloatView.getLayoutParams();
                    int i2 = layoutParams3 != null ? layoutParams3.width : 0;
                    ViewGroup.LayoutParams layoutParams4 = test3WatchTaskFloatView.getLayoutParams();
                    Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams4 != null ? layoutParams4.height : 0)};
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(objArr[0].getClass());
                    Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
                    Object objC = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
                    ((ViewGroup.MarginLayoutParams) objC).rightMargin = uo5.b(13);
                    layoutParams = (ViewGroup.LayoutParams) objC;
                }
                test3WatchTaskFloatView.setLayoutParams(layoutParams);
                test3WatchTaskFloatView.j = true;
            }
            getMHandler().removeCallbacks(this.n);
            AppCompatTextView appCompatTextView = getMBinding().y;
            appCompatTextView.getClass();
            d(appCompatTextView);
            ImageView imageView = getMBinding().t;
            imageView.getClass();
            d(imageView);
            ConstraintLayout constraintLayout = getMBinding().w;
            constraintLayout.getClass();
            d(constraintLayout);
            AnimatablePillProgressView animatablePillProgressView = getMBinding().u;
            int iE = goa.e(48.0f);
            animatablePillProgressView.b(iE, 10L);
            animatablePillProgressView.a(iE, 10L);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getMBinding().x.animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(100L);
            viewPropertyAnimatorAlpha.start();
            ViewPropertyAnimator viewPropertyAnimatorScaleY = getMBinding().t.animate().scaleX(1.0f).scaleY(1.0f);
            viewPropertyAnimatorScaleY.setDuration(100L);
            viewPropertyAnimatorScaleY.start();
            ViewPropertyAnimator viewPropertyAnimatorScaleY2 = getMBinding().v.animate().scaleX(1.0f).scaleY(1.0f);
            viewPropertyAnimatorScaleY2.setDuration(100L);
            viewPropertyAnimatorScaleY2.start();
            ViewPropertyAnimator viewPropertyAnimatorScaleY3 = getMBinding().y.animate().scaleX(1.0f).scaleY(1.0f);
            viewPropertyAnimatorScaleY3.setDuration(100L);
            viewPropertyAnimatorScaleY3.start();
            q();
        }
    }

    public final void k() {
        getMBinding().q.setText(getMBinding().q.getContext().getString(R.string.reward_coins_more));
        getMBinding().x.setText(getMBinding().q.getContext().getString(R.string.reward_coins_more));
    }

    public final void l(int i2) {
        l8a l8aVar = this.m;
        if (i2 == 0) {
            getMHandler().removeCallbacks(l8aVar);
        } else {
            if (i2 != 1) {
                return;
            }
            getMHandler().removeCallbacks(l8aVar);
            getMHandler().postDelayed(l8aVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    public final void m(boolean z) {
        if (this.k == 2) {
            return;
        }
        if (z && !this.f2415h) {
            setVisible(true);
        } else {
            if (z) {
                return;
            }
            setVisible(false);
        }
    }

    public final void n(float f) {
        if (getVisibility() == 0) {
            getMBinding().u.setProgress(f);
        }
        Lazy lazy = q.a;
        if (q.j()) {
            setVisibility(8);
            this.f2415h = true;
        }
    }

    public final void o() {
        getMBinding().u.setProgress(100.0f);
        getMBinding().q.setText(getMBinding().q.getContext().getString(R.string.reward_coins_more));
        getMBinding().x.setText(getMBinding().q.getContext().getString(R.string.reward_coins_more));
        Lazy lazy = q.a;
        if (q.j()) {
            setVisibility(8);
            this.f2415h = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zy5.a.f("Test3WatchTaskFloatChildView", " === child onAttachedToWindow ===");
        if (xxa.a.n0()) {
            getMBinding().r.setText(getMBinding().r.getContext().getString(R.string.bonus_v2));
            getMBinding().t.setImageResource(R.drawable.icon_bonus_34);
        } else {
            getMBinding().r.setText(getMBinding().r.getContext().getString(R.string.coins));
            getMBinding().t.setImageResource(R.drawable.icon_reward_floating_coins);
        }
        TextView textView = getMBinding().q;
        textView.getClass();
        jr0.O(textView, goa.e(4.0f));
        TextView textView2 = getMBinding().r;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#3D3D3D"));
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        textView2.setBackground(gradientDrawable);
        q.f2149h = new gb6(this);
        getMBinding().v.j();
        getMBinding().v.c(new qf1(this, 10));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        c cVar;
        Integer numValueOf = configuration != null ? Integer.valueOf(configuration.orientation) : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        this.k = iIntValue;
        if (iIntValue == 2) {
            setVisible(false);
        } else {
            if (iIntValue != 1 || (cVar = this.c) == null || cVar.e()) {
                return;
            }
            setVisible(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zy5.a.f("Test3WatchTaskFloatChildView", " === child onDetachedFromWindow ===");
        c cVar = this.c;
        if (cVar != null) {
            yt9 yt9Var = cVar.n;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            cVar.n = null;
            cVar.p.cancel();
        }
        q.f2149h = null;
        yt9 yt9Var2 = this.a;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        getMBinding().v.d();
        getMHandler().removeCallbacks(this.n);
        getMHandler().removeCallbacks(this.m);
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d = null;
        this.f = null;
        this.g = null;
    }

    public final void p() {
        c cVar;
        c cVar2 = this.c;
        boolean zE = cVar2 != null ? cVar2.e() : false;
        setVisible(!zE);
        this.f2415h = zE;
        if (getVisibility() != 0 || (cVar = this.c) == null) {
            return;
        }
        ValueAnimator valueAnimator = cVar.p;
        boolean z = cVar.o;
        if (z) {
            valueAnimator.cancel();
        } else {
            yt9 yt9Var = cVar.n;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            cVar.n = null;
        }
        cVar.f2419i = StatisticsWatchTaskViewModel$AnimatorStatus.Cancel;
        Lazy lazy = q.a;
        if (q.h()) {
            Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = cVar.m;
            if (test3WatchTaskFloatChildView != null) {
                test3WatchTaskFloatChildView.n(100.0f);
            }
            Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = cVar.m;
            if (test3WatchTaskFloatChildView2 != null) {
                test3WatchTaskFloatChildView2.k();
                return;
            }
            return;
        }
        if (z) {
            valueAnimator.setCurrentPlayTime(q.k());
            return;
        }
        bt3 bt3Var = cVar.q;
        long jK = q.k();
        bt3Var.getClass();
        bt3Var.b = jK;
        float fMin = Math.min(100.0f, ((System.currentTimeMillis() - (System.currentTimeMillis() - bt3Var.b)) / 30000.0f) * 100.0f);
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView3 = cVar.m;
        if (test3WatchTaskFloatChildView3 != null) {
            test3WatchTaskFloatChildView3.n(fMin);
        }
        Unit unit = Unit.a;
    }

    public final void q() {
        Lazy lazy = q.a;
        if (q.m()) {
            TextView textView = getMBinding().q;
            textView.getClass();
            textView.setVisibility(0);
            TextView textView2 = getMBinding().r;
            textView2.getClass();
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = getMBinding().q;
        textView3.getClass();
        textView3.setVisibility(8);
        TextView textView4 = getMBinding().r;
        textView4.getClass();
        textView4.setVisibility(0);
    }

    public final void r(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        TextView textView = getMBinding().q;
        textView.getClass();
        textView.setVisibility(8);
        TextView textView2 = getMBinding().r;
        textView2.getClass();
        textView2.setVisibility(8);
        m8a m8aVar = this.f2416i;
        if (m8aVar != null) {
            goa.e(z ? 16.0f : 17.0f);
            Test3WatchTaskFloatView test3WatchTaskFloatView = (Test3WatchTaskFloatView) ((fo4) m8aVar).a;
            ViewGroup.LayoutParams layoutParams2 = test3WatchTaskFloatView.getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams2 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = uo5.b(-2);
                layoutParams = marginLayoutParams;
            } else {
                ViewGroup.LayoutParams layoutParams3 = test3WatchTaskFloatView.getLayoutParams();
                int i2 = layoutParams3 != null ? layoutParams3.width : 0;
                ViewGroup.LayoutParams layoutParams4 = test3WatchTaskFloatView.getLayoutParams();
                Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams4 != null ? layoutParams4.height : 0)};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(objArr[0].getClass());
                Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
                Object objC = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
                ((ViewGroup.MarginLayoutParams) objC).rightMargin = uo5.b(-2);
                layoutParams = (ViewGroup.LayoutParams) objC;
            }
            test3WatchTaskFloatView.setLayoutParams(layoutParams);
        }
        AnimatablePillProgressView animatablePillProgressView = getMBinding().u;
        int iE = goa.e(z ? 92.0f : 35.0f);
        int iE2 = goa.e(32.0f);
        animatablePillProgressView.b(iE, 300L);
        animatablePillProgressView.a(iE2, 300L);
        if (z) {
            AppCompatTextView appCompatTextView = getMBinding().y;
            appCompatTextView.getClass();
            e(appCompatTextView);
        } else {
            AppCompatTextView appCompatTextView2 = getMBinding().y;
            appCompatTextView2.getClass();
            d(appCompatTextView2);
        }
        ImageView imageView = getMBinding().t;
        imageView.getClass();
        e(imageView);
        ConstraintLayout constraintLayout = getMBinding().w;
        constraintLayout.getClass();
        e(constraintLayout);
        AppCompatTextView appCompatTextView3 = getMBinding().x;
        appCompatTextView3.getClass();
        appCompatTextView3.setVisibility(z ? 0 : 8);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = getMBinding().x.animate().alpha(1.0f);
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.start();
        ViewPropertyAnimator viewPropertyAnimatorScaleY = getMBinding().t.animate().scaleX(0.6f).scaleY(0.6f);
        viewPropertyAnimatorScaleY.setDuration(300L);
        viewPropertyAnimatorScaleY.start();
        ViewPropertyAnimator viewPropertyAnimatorScaleY2 = getMBinding().v.animate().scaleX(0.6f).scaleY(0.6f);
        viewPropertyAnimatorScaleY2.setDuration(300L);
        viewPropertyAnimatorScaleY2.start();
        ViewPropertyAnimator viewPropertyAnimatorScaleY3 = getMBinding().y.animate().scaleX(0.8f).scaleY(0.8f);
        viewPropertyAnimatorScaleY3.setDuration(300L);
        viewPropertyAnimatorScaleY3.start();
        if (z) {
            Handler mHandler = getMHandler();
            l8a l8aVar = this.n;
            mHandler.removeCallbacks(l8aVar);
            getMHandler().postDelayed(l8aVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    public final void setCallback(@NotNull m8a callback) {
        callback.getClass();
        this.f2416i = callback;
    }

    public final void setInited(boolean z) {
        this.isInited = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Test3WatchTaskFloatChildView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
