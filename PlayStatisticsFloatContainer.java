package com.newleaf.app.android.victor.player.statistics;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$State;
import com.facebook.react.modules.appstate.AppStateModule;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.view.floatview.WatchTaskRetractGuideView;
import defpackage.g58;
import defpackage.gb6;
import defpackage.goa;
import defpackage.ht7;
import defpackage.i2b;
import defpackage.kr1;
import defpackage.ks6;
import defpackage.l25;
import defpackage.l2c;
import defpackage.lt8;
import defpackage.qr5;
import defpackage.v10;
import defpackage.xs7;
import defpackage.zo6;
import defpackage.zy5;
import java.util.Calendar;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatContainer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatContainer$GuideState;", "newState", "", "setGuideState", "(Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatContainer$GuideState;)V", "", AppStateModule.APP_STATE_ACTIVE, "setPageActive", "(Z)V", "getHasDisplayPriority", "()Z", "hasDisplayPriority", "GuideState", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayStatisticsFloatContainer extends ConstraintLayout {
    public static final /* synthetic */ int I = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public GuideState D;
    public Function0 E;
    public Function0 F;
    public final zo6 G;
    public final kr1 H;
    public final PlayStatisticsFloatView s;
    public final WatchTaskRetractGuideView t;
    public final Handler u;
    public final RectF v;
    public final int[] w;
    public AppCompatActivity x;
    public ht7 y;
    public boolean z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatContainer$GuideState;", "", "HIDDEN", "NORMAL", "HIT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GuideState {
        public static final GuideState HIDDEN;
        public static final GuideState HIT;
        public static final GuideState NORMAL;
        public static final /* synthetic */ GuideState[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            GuideState guideState = new GuideState("HIDDEN", 0);
            HIDDEN = guideState;
            GuideState guideState2 = new GuideState("NORMAL", 1);
            NORMAL = guideState2;
            GuideState guideState3 = new GuideState("HIT", 2);
            HIT = guideState3;
            GuideState[] guideStateArr = {guideState, guideState2, guideState3};
            a = guideStateArr;
            b = kotlin.enums.a.a(guideStateArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static GuideState valueOf(String str) {
            return (GuideState) Enum.valueOf(GuideState.class, str);
        }

        public static GuideState[] values() {
            return (GuideState[]) a.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsFloatContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        AttributeSet attributeSet2 = null;
        PlayStatisticsFloatView playStatisticsFloatView = new PlayStatisticsFloatView(context, null);
        int i3 = 0;
        playStatisticsFloatView.setClipChildren(false);
        playStatisticsFloatView.setClipToPadding(false);
        playStatisticsFloatView.setMBottomAvoidHeight(goa.e(325.0f));
        View childAt = playStatisticsFloatView.getChildAt(0);
        PlayStatisticsFloatChildView playStatisticsFloatChildView = childAt instanceof PlayStatisticsFloatChildView ? (PlayStatisticsFloatChildView) childAt : null;
        playStatisticsFloatView.A = playStatisticsFloatChildView;
        if (playStatisticsFloatChildView != null) {
            playStatisticsFloatChildView.setOnShapeChanged(new l25(playStatisticsFloatView, 19));
        }
        this.s = playStatisticsFloatView;
        WatchTaskRetractGuideView watchTaskRetractGuideView = new WatchTaskRetractGuideView(context, attributeSet2, 6, i3);
        this.t = watchTaskRetractGuideView;
        this.u = new Handler(Looper.getMainLooper());
        this.v = new RectF();
        this.w = new int[2];
        this.D = GuideState.HIDDEN;
        this.G = new zo6(this, 23);
        this.H = new kr1(this, 3);
        setClipChildren(false);
        setClipToPadding(false);
        watchTaskRetractGuideView.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, goa.e(136.0f));
        layoutParams.t = 0;
        layoutParams.v = 0;
        layoutParams.l = 0;
        layoutParams.setMarginStart(goa.e(12.0f));
        layoutParams.setMarginEnd(goa.e(12.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = goa.e(12.0f);
        watchTaskRetractGuideView.setLayoutParams(layoutParams);
        addView(watchTaskRetractGuideView);
        playStatisticsFloatView.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams2.f197h = 0;
        layoutParams2.f198i = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = goa.e(6.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(379.0f);
        playStatisticsFloatView.setLayoutParams(layoutParams2);
        playStatisticsFloatView.setOnMove(new ks6(this, 22));
        playStatisticsFloatView.setOnRelease(new Function2() { // from class: com.newleaf.app.android.victor.player.statistics.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PointF pointF = (PointF) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                PlayStatisticsFloatContainer playStatisticsFloatContainer = this.a;
                RectF rectF = playStatisticsFloatContainer.v;
                boolean z = zBooleanValue && playStatisticsFloatContainer.D == PlayStatisticsFloatContainer.GuideState.HIT && pointF != null && playStatisticsFloatContainer.t.f(rectF) && rectF.contains(pointF.x, pointF.y);
                playStatisticsFloatContainer.r();
                ht7 ht7Var = playStatisticsFloatContainer.y;
                if (ht7Var != null) {
                    String str = ht7Var.a;
                    if (z && playStatisticsFloatContainer.getHasDisplayPriority() && playStatisticsFloatContainer.z) {
                        zy5.a.f("PlayStatistics", "[float] 拖到底部当天隐藏 task=".concat(str));
                        Lazy lazy = xs7.a;
                        String str2 = ht7Var.c;
                        int i4 = ht7Var.b;
                        str2.getClass();
                        ((g58) xs7.a.getValue()).h(xs7.a(), xs7.c(i4, str2, str));
                        playStatisticsFloatContainer.A = true;
                        playStatisticsFloatContainer.v();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("_scene_name", "chap_play_scene");
                        linkedHashMap.put("_page_name", "player");
                        linkedHashMap.put("_action", "hide");
                        linkedHashMap.put("ui_type", "2");
                        lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMap);
                        playStatisticsFloatContainer.u();
                        Function0 function0 = playStatisticsFloatContainer.F;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
                return Unit.a;
            }
        });
        playStatisticsFloatView.setOnCancel(new l25(this, 18));
        playStatisticsFloatView.setVisibility(8);
        addView(playStatisticsFloatView);
    }

    public static Unit q(PlayStatisticsFloatContainer playStatisticsFloatContainer, PointF pointF) {
        pointF.getClass();
        RectF rectF = playStatisticsFloatContainer.v;
        int[] iArr = playStatisticsFloatContainer.w;
        if (playStatisticsFloatContainer.s.getVisibility() == 0 && playStatisticsFloatContainer.isShown() && playStatisticsFloatContainer.getHeight() > 0) {
            playStatisticsFloatContainer.getLocationOnScreen(iArr);
            if (pointF.y - iArr[1] < (playStatisticsFloatContainer.getHeight() * 2.0f) / 3.0f) {
                playStatisticsFloatContainer.r();
            } else {
                if (playStatisticsFloatContainer.D == GuideState.HIDDEN) {
                    playStatisticsFloatContainer.setGuideState(GuideState.NORMAL);
                }
                playStatisticsFloatContainer.setGuideState((playStatisticsFloatContainer.t.f(rectF) && rectF.contains(pointF.x, pointF.y)) ? GuideState.HIT : GuideState.NORMAL);
            }
        } else {
            playStatisticsFloatContainer.r();
        }
        return Unit.a;
    }

    private final void setGuideState(GuideState newState) {
        if (this.D == newState) {
            return;
        }
        this.D = newState;
        int i2 = b.$EnumSwitchMapping$1[newState.ordinal()];
        WatchTaskRetractGuideView watchTaskRetractGuideView = this.t;
        if (i2 == 1) {
            watchTaskRetractGuideView.g();
            return;
        }
        if (i2 == 2) {
            watchTaskRetractGuideView.i();
        } else if (i2 != 3) {
            l2c.g();
        } else {
            watchTaskRetractGuideView.h();
            i2b.a();
        }
    }

    public final boolean getHasDisplayPriority() {
        ht7 ht7Var;
        return (this.B || (ht7Var = this.y) == null || !ht7Var.d || !ht7Var.f2957h || this.A) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.B) {
            this.s.setOnFloatClickListener(new gb6(this));
        }
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.C = false;
        this.u.removeCallbacksAndMessages(null);
        this.s.setActive(false);
        this.t.d();
        this.D = GuideState.HIDDEN;
        super.onDetachedFromWindow();
    }

    public final void r() {
        setGuideState(GuideState.HIDDEN);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final void s() {
        boolean z;
        Function0 function0;
        if (this.B) {
            return;
        }
        boolean hasDisplayPriority = getHasDisplayPriority();
        ht7 ht7Var = this.y;
        if (ht7Var != null) {
            Lazy lazy = xs7.a;
            if (xs7.b(ht7Var.b, ht7Var.c, ht7Var.a)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.A = z;
        v();
        u();
        if (hasDisplayPriority == getHasDisplayPriority() || (function0 = this.F) == null) {
            return;
        }
        function0.invoke();
    }

    public final void setPageActive(boolean active) {
        if (this.B || this.z == active) {
            return;
        }
        this.z = active;
        if (active) {
            s();
        } else {
            v();
        }
    }

    public final void t() {
        qr5 lifecycle;
        if (this.B) {
            return;
        }
        this.B = true;
        this.C = false;
        AppCompatActivity appCompatActivity = this.x;
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.c(this.H);
        }
        this.x = null;
        this.F = null;
        this.E = null;
        this.u.removeCallbacksAndMessages(null);
        this.t.d();
        this.D = GuideState.HIDDEN;
        PlayStatisticsFloatView playStatisticsFloatView = this.s;
        playStatisticsFloatView.setVisibility(8);
        PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
        if (playStatisticsFloatChildView != null) {
            playStatisticsFloatChildView.j = false;
            playStatisticsFloatChildView.c();
            playStatisticsFloatChildView.e.j();
            playStatisticsFloatChildView.onShapeChanged = null;
        }
        playStatisticsFloatView.onMove = null;
        playStatisticsFloatView.onRelease = null;
        playStatisticsFloatView.onCancel = null;
        playStatisticsFloatView.l();
    }

    public final void u() {
        Handler handler = this.u;
        zo6 zo6Var = this.G;
        handler.removeCallbacks(zo6Var);
        if (this.A && isAttachedToWindow()) {
            Lazy lazy = xs7.a;
            Calendar calendar = Calendar.getInstance();
            calendar.add(6, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis() - System.currentTimeMillis();
            if (timeInMillis < 1) {
                timeInMillis = 1;
            }
            handler.postDelayed(zo6Var, timeInMillis);
        }
    }

    public final void v() {
        AppCompatActivity appCompatActivity;
        qr5 lifecycle;
        Lifecycle$State lifecycle$StateB;
        boolean z = getHasDisplayPriority() && this.z && isAttachedToWindow() && (appCompatActivity = this.x) != null && (lifecycle = appCompatActivity.getLifecycle()) != null && (lifecycle$StateB = lifecycle.b()) != null && lifecycle$StateB.isAtLeast(Lifecycle$State.RESUMED);
        if ((getVisibility() == 0) != z) {
            zy5 zy5Var = zy5.a;
            boolean hasDisplayPriority = getHasDisplayPriority();
            boolean z2 = this.z;
            boolean z3 = this.A;
            ht7 ht7Var = this.y;
            Boolean boolValueOf = ht7Var != null ? Boolean.valueOf(ht7Var.d) : null;
            ht7 ht7Var2 = this.y;
            zy5Var.f("PlayStatistics", "[float] 显示变化 visible=" + z + ", priority=" + hasDisplayPriority + ", pageActive=" + z2 + ", hiddenToday=" + z3 + ", eligible=" + boolValueOf + ", isDoubleReward=" + (ht7Var2 != null ? Boolean.valueOf(ht7Var2.f2957h) : null));
        }
        setVisibility(z ? 0 : 8);
        int i2 = z ? 0 : 8;
        PlayStatisticsFloatView playStatisticsFloatView = this.s;
        playStatisticsFloatView.setVisibility(i2);
        playStatisticsFloatView.setActive(z);
        if (z && !this.C) {
            LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
            linkedHashMapN.put("_action", "show");
            linkedHashMapN.put("ui_type", "2");
            lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
        }
        this.C = z;
        if (z) {
            return;
        }
        r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsFloatContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsFloatContainer(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PlayStatisticsFloatContainer(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
