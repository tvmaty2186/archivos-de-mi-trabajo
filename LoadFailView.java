package com.newleaf.app.android.victor.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.ds5;
import defpackage.e15;
import defpackage.goa;
import defpackage.iu2;
import defpackage.ji1;
import defpackage.mi1;
import defpackage.ni1;
import defpackage.oj2;
import defpackage.os6;
import defpackage.pq1;
import defpackage.qe8;
import defpackage.qr5;
import defpackage.tc2;
import defpackage.z02;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001lB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\rR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\rR\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR$\u0010.\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\"\u00102\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001dR$\u00106\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#\"\u0004\b5\u0010%R$\u0010:\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010!\u001a\u0004\b8\u0010#\"\u0004\b9\u0010%R$\u0010>\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010!\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R\"\u0010@\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u000f\u001a\u0004\b@\u0010\u0011\"\u0004\bA\u0010\rR\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u000f\u001a\u0004\bC\u0010\u0011\"\u0004\bD\u0010\rR\"\u0010H\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\u000f\u001a\u0004\bF\u0010\u0011\"\u0004\bG\u0010\rR\"\u0010L\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u000f\u001a\u0004\bJ\u0010\u0011\"\u0004\bK\u0010\rR\"\u0010N\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010\u000f\u001a\u0004\bN\u0010\u0011\"\u0004\bO\u0010\rR*\u0010W\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010_\u001a\u00020X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R*\u0010c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010R\u001a\u0004\ba\u0010T\"\u0004\bb\u0010VR\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\"\u0010j\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010\u000f\u001a\u0004\bj\u0010\u0011\"\u0004\bk\u0010\r¨\u0006m"}, d2 = {"Lcom/newleaf/app/android/victor/view/LoadFailView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "canClick", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "wrapContent", "", "setErrorContentWrapContent", "(Z)V", "a", "Z", "getCanClick", "()Z", "setCanClick", "c", "getAsyncBackground", "setAsyncBackground", "asyncBackground", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getEmptyIconResId", "()I", "setEmptyIconResId", "(I)V", "emptyIconResId", "", "e", "Ljava/lang/String;", "getEmptyErrorMsg", "()Ljava/lang/String;", "setEmptyErrorMsg", "(Ljava/lang/String;)V", "emptyErrorMsg", "f", "getFailIconResId", "setFailIconResId", "failIconResId", "g", "getFailErrorMsg", "setFailErrorMsg", "failErrorMsg", "h", "getNetworkErrorIconResId", "setNetworkErrorIconResId", "networkErrorIconResId", "i", "getNetworkErrorMsg", "setNetworkErrorMsg", "networkErrorMsg", "j", "getFailButtonText", "setFailButtonText", "failButtonText", CampaignEx.JSON_KEY_AD_K, "getEmptyButtonText", "setEmptyButtonText", "emptyButtonText", "l", "isShowButtonToFail", "setShowButtonToFail", "m", "isShowButtonToEmpty", "setShowButtonToEmpty", "n", "getNeedShowBack", "setNeedShowBack", "needShowBack", "o", "getBackNeedMarginStatusBar", "setBackNeedMarginStatusBar", "backNeedMarginStatusBar", "p", "isBlackBack", "setBlackBack", "Lkotlin/Function0;", "t", "Lkotlin/jvm/functions/Function0;", "getOnClickRefresh", "()Lkotlin/jvm/functions/Function0;", "setOnClickRefresh", "(Lkotlin/jvm/functions/Function0;)V", "onClickRefresh", "Lcom/newleaf/app/android/victor/view/LoadFailView$Status;", "u", "Lcom/newleaf/app/android/victor/view/LoadFailView$Status;", "getStatus", "()Lcom/newleaf/app/android/victor/view/LoadFailView$Status;", "setStatus", "(Lcom/newleaf/app/android/victor/view/LoadFailView$Status;)V", NotificationCompat.CATEGORY_STATUS, "v", "getOnclickAction", "setOnclickAction", "onclickAction", "Landroidx/lifecycle/LifecycleEventObserver;", "w", "Lkotlin/Lazy;", "getMLifecycleEventObserver", "()Landroidx/lifecycle/LifecycleEventObserver;", "mLifecycleEventObserver", "isDark", "setDark", "Status", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoadFailView extends FrameLayout {
    public static final /* synthetic */ int z = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean canClick;
    public final int b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean asyncBackground;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int emptyIconResId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String emptyErrorMsg;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int failIconResId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String failErrorMsg;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int networkErrorIconResId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String networkErrorMsg;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String failButtonText;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String emptyButtonText;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isShowButtonToFail;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean isShowButtonToEmpty;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean needShowBack;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean backNeedMarginStatusBar;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean isBlackBack;
    public ni1 q;
    public oj2 r;
    public mi1 s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function0 onClickRefresh;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Status status;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Function0 onclickAction;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy mLifecycleEventObserver;
    public final int x;
    public final tc2 y;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/view/LoadFailView$Status;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "FAIL", "EMPTY", "NONE", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        LOADING,
        FAIL,
        EMPTY,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFailView(Context context, AttributeSet attributeSet, boolean z2) {
        super(context, attributeSet);
        context.getClass();
        this.canClick = z2;
        this.isShowButtonToFail = true;
        this.status = Status.NONE;
        this.mLifecycleEventObserver = kotlin.a.b(new iu2(this, 3));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.c);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.b = color;
        this.canClick = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (color != 0) {
            setBackgroundColor(color);
        }
        if (!this.canClick) {
            setOnClickListener(new e15(this, 2));
        }
        this.x = 101;
        Looper mainLooper = Looper.getMainLooper();
        mainLooper.getClass();
        this.y = new tc2(mainLooper, 101, new iu2(this, 4));
    }

    public static void a(LoadFailView loadFailView, ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        oj2 oj2Var;
        LottieAnimationView lottieAnimationView;
        oj2 oj2Var2;
        LottieAnimationView lottieAnimationView2;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_RESUME) {
            if (!goa.k(loadFailView) || loadFailView.status != Status.LOADING || (oj2Var2 = loadFailView.r) == null || (lottieAnimationView2 = oj2Var2.r) == null) {
                return;
            }
            lottieAnimationView2.i();
            return;
        }
        if (lifecycle$Event != Lifecycle$Event.ON_PAUSE) {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                ds5Var.getLifecycle().c(loadFailView.getMLifecycleEventObserver());
            }
        } else {
            if (!goa.k(loadFailView) || loadFailView.status != Status.LOADING || (oj2Var = loadFailView.r) == null || (lottieAnimationView = oj2Var.r) == null) {
                return;
            }
            lottieAnimationView.h();
        }
    }

    private final LifecycleEventObserver getMLifecycleEventObserver() {
        return (LifecycleEventObserver) this.mLifecycleEventObserver.getValue();
    }

    public final void b() {
        ImageView imageView;
        mi1 mi1Var = this.s;
        if (mi1Var == null || (imageView = mi1Var.q) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.ic_title_bar_back_rs);
        imageView.setColorFilter(pq1.getColor(imageView.getContext(), this.isBlackBack ? R.color.color_black : R.color.color_white));
    }

    public final void c() {
        ImageView imageView;
        View view;
        if (this.s == null) {
            int i2 = 1;
            mi1 mi1Var = (mi1) z02.c(LayoutInflater.from(getContext()), R.layout.common_view_back, this, true);
            this.s = mi1Var;
            if (this.backNeedMarginStatusBar && mi1Var != null && (view = mi1Var.d) != null) {
                view.setPadding(0, z69.b, 0, 0);
            }
            mi1 mi1Var2 = this.s;
            if (mi1Var2 == null || (imageView = mi1Var2.q) == null) {
                return;
            }
            goa.n(new iu2(this, i2), imageView);
        }
    }

    public final void d() {
        TextView textView;
        if (this.q == null) {
            ni1 ni1Var = (ni1) z02.c(LayoutInflater.from(getContext()), R.layout.common_view_load_fail_error, this, true);
            this.q = ni1Var;
            if (ni1Var == null || (textView = ni1Var.r) == null) {
                return;
            }
            goa.n(new iu2(this, 2), textView);
        }
    }

    public final void e() {
        View view;
        View view2;
        View view3;
        LottieAnimationView lottieAnimationView;
        View view4;
        View view5;
        Status status = this.status;
        Status status2 = Status.LOADING;
        if (status != status2) {
            this.status = status2;
            setVisibility(0);
            if (this.r == null) {
                oj2 oj2Var = (oj2) z02.c(LayoutInflater.from(getContext()), R.layout.dialog_common_view_loading, this, true);
                this.r = oj2Var;
                ViewGroup.LayoutParams layoutParams = (oj2Var == null || (view5 = oj2Var.d) == null) ? null : view5.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 17;
                }
            }
            if (this.needShowBack) {
                c();
                b();
                mi1 mi1Var = this.s;
                if (mi1Var != null && (view4 = mi1Var.d) != null) {
                    view4.setVisibility(0);
                }
            } else {
                mi1 mi1Var2 = this.s;
                if (mi1Var2 != null && (view = mi1Var2.d) != null) {
                    view.setVisibility(8);
                }
            }
            oj2 oj2Var2 = this.r;
            if (oj2Var2 != null && (lottieAnimationView = oj2Var2.r) != null) {
                lottieAnimationView.i();
            }
            oj2 oj2Var3 = this.r;
            if (oj2Var3 != null && (view3 = oj2Var3.d) != null) {
                view3.setVisibility(0);
            }
            ni1 ni1Var = this.q;
            if (ni1Var == null || (view2 = ni1Var.d) == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    public final void f() {
        tc2 tc2Var = this.y;
        if (tc2Var != null) {
            tc2Var.removeMessages(this.x);
        }
        this.status = Status.NONE;
        setVisibility(8);
    }

    public final void g(qr5 qr5Var) {
        qr5Var.getClass();
        qr5Var.a(getMLifecycleEventObserver());
    }

    public final boolean getAsyncBackground() {
        return this.asyncBackground;
    }

    public final boolean getBackNeedMarginStatusBar() {
        return this.backNeedMarginStatusBar;
    }

    public final boolean getCanClick() {
        return this.canClick;
    }

    @Nullable
    public final String getEmptyButtonText() {
        return this.emptyButtonText;
    }

    @Nullable
    public final String getEmptyErrorMsg() {
        return this.emptyErrorMsg;
    }

    public final int getEmptyIconResId() {
        return this.emptyIconResId;
    }

    @Nullable
    public final String getFailButtonText() {
        return this.failButtonText;
    }

    @Nullable
    public final String getFailErrorMsg() {
        return this.failErrorMsg;
    }

    public final int getFailIconResId() {
        return this.failIconResId;
    }

    public final boolean getNeedShowBack() {
        return this.needShowBack;
    }

    public final int getNetworkErrorIconResId() {
        return this.networkErrorIconResId;
    }

    @Nullable
    public final String getNetworkErrorMsg() {
        return this.networkErrorMsg;
    }

    @Nullable
    public final Function0<Unit> getOnClickRefresh() {
        return this.onClickRefresh;
    }

    @Nullable
    public final Function0<Unit> getOnclickAction() {
        return this.onclickAction;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public final void h() {
        View view;
        View view2;
        LottieAnimationView lottieAnimationView;
        Activity activityD;
        View view3;
        ni1 ni1Var;
        View view4;
        tc2 tc2Var = this.y;
        if (tc2Var != null) {
            tc2Var.removeMessages(this.x);
        }
        this.status = Status.EMPTY;
        setVisibility(0);
        d();
        if (this.asyncBackground && (ni1Var = this.q) != null && (view4 = ni1Var.d) != null) {
            view4.setBackgroundColor(this.b);
        }
        if (this.needShowBack) {
            c();
            b();
            mi1 mi1Var = this.s;
            if (mi1Var != null && (view3 = mi1Var.d) != null) {
                view3.setVisibility(0);
            }
        } else {
            mi1 mi1Var2 = this.s;
            if (mi1Var2 != null && (view = mi1Var2.d) != null) {
                view.setVisibility(8);
            }
        }
        ni1 ni1Var2 = this.q;
        if (ni1Var2 != null) {
            TextView textView = ni1Var2.s;
            TextView textView2 = ni1Var2.r;
            View view5 = ni1Var2.d;
            view5.getClass();
            view5.setVisibility(0);
            String str = this.emptyButtonText;
            if (str == null || str.length() == 0) {
                textView2.setText(R.string.try_again);
            } else {
                textView2.setText(this.emptyButtonText);
            }
            int i2 = this.emptyIconResId;
            ImageView imageView = ni1Var2.q;
            if (i2 > 0) {
                imageView.setImageResource(i2);
            } else {
                imageView.setImageResource(R.drawable.icon_empty_night);
            }
            String str2 = this.emptyErrorMsg;
            if (str2 == null || str2.length() == 0) {
                textView.setText(R.string.common_load_fail_data_error);
            } else {
                textView.setText(this.emptyErrorMsg);
            }
            textView2.setTextColor(ji1.g(R.color.rs_texticon_fixed_primary));
            if (this.isShowButtonToEmpty) {
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            try {
                if (getContext() instanceof Activity) {
                    Context context = getContext();
                    context.getClass();
                    activityD = (Activity) context;
                } else {
                    activityD = os6.a.d();
                }
                if (activityD != null) {
                    abc.I(activityD);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        oj2 oj2Var = this.r;
        if (oj2Var != null && (lottieAnimationView = oj2Var.r) != null) {
            lottieAnimationView.h();
        }
        oj2 oj2Var2 = this.r;
        if (oj2Var2 == null || (view2 = oj2Var2.d) == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void i() {
        View view;
        View view2;
        LottieAnimationView lottieAnimationView;
        Activity activityD;
        View view3;
        ni1 ni1Var;
        View view4;
        tc2 tc2Var = this.y;
        if (tc2Var != null) {
            tc2Var.removeMessages(this.x);
        }
        this.status = Status.FAIL;
        setVisibility(0);
        d();
        if (this.asyncBackground && (ni1Var = this.q) != null && (view4 = ni1Var.d) != null) {
            view4.setBackgroundColor(this.b);
        }
        if (this.needShowBack) {
            c();
            b();
            mi1 mi1Var = this.s;
            if (mi1Var != null && (view3 = mi1Var.d) != null) {
                view3.setVisibility(0);
            }
        } else {
            mi1 mi1Var2 = this.s;
            if (mi1Var2 != null && (view = mi1Var2.d) != null) {
                view.setVisibility(8);
            }
        }
        ni1 ni1Var2 = this.q;
        if (ni1Var2 != null) {
            ImageView imageView = ni1Var2.q;
            TextView textView = ni1Var2.s;
            TextView textView2 = ni1Var2.r;
            String str = this.failButtonText;
            if (str == null || str.length() == 0) {
                textView2.setText(R.string.try_again);
            } else {
                textView2.setText(this.failButtonText);
            }
            if (ji1.w(getContext())) {
                int i2 = this.failIconResId;
                if (i2 > 0) {
                    imageView.setImageResource(i2);
                } else {
                    imageView.setImageResource(R.drawable.icon_network_error_night);
                }
                String str2 = this.failErrorMsg;
                if (str2 == null || str2.length() == 0) {
                    textView.setText(R.string.common_load_fail_data_error);
                } else {
                    textView.setText(this.failErrorMsg);
                }
            } else {
                int i3 = this.networkErrorIconResId;
                if (i3 > 0) {
                    imageView.setImageResource(i3);
                } else {
                    imageView.setImageResource(R.drawable.icon_network_error_night);
                }
                String str3 = this.networkErrorMsg;
                if (str3 == null || str3.length() == 0) {
                    textView.setText(R.string.common_load_fail_network_error);
                } else {
                    textView.setText(this.networkErrorMsg);
                }
            }
            try {
                if (getContext() instanceof Activity) {
                    Context context = getContext();
                    context.getClass();
                    activityD = (Activity) context;
                } else {
                    activityD = os6.a.d();
                }
                if (activityD != null) {
                    abc.I(activityD);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            textView2.setTextColor(ji1.g(R.color.rs_texticon_fixed_primary));
            if (this.isShowButtonToFail) {
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            View view5 = ni1Var2.d;
            view5.getClass();
            view5.setVisibility(0);
        }
        oj2 oj2Var = this.r;
        if (oj2Var != null && (lottieAnimationView = oj2Var.r) != null) {
            lottieAnimationView.h();
        }
        oj2 oj2Var2 = this.r;
        if (oj2Var2 == null || (view2 = oj2Var2.d) == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void j(boolean z2) {
        this.asyncBackground = z2;
        i();
    }

    public final void k() {
        tc2 tc2Var = this.y;
        if (tc2Var != null) {
            tc2Var.sendEmptyMessageDelayed(this.x, 200L);
        }
    }

    public final void setAsyncBackground(boolean z2) {
        this.asyncBackground = z2;
    }

    public final void setBackNeedMarginStatusBar(boolean z2) {
        this.backNeedMarginStatusBar = z2;
    }

    public final void setBlackBack(boolean z2) {
        this.isBlackBack = z2;
    }

    public final void setCanClick(boolean z2) {
        this.canClick = z2;
    }

    public final void setEmptyButtonText(@Nullable String str) {
        this.emptyButtonText = str;
    }

    public final void setEmptyErrorMsg(@Nullable String str) {
        this.emptyErrorMsg = str;
    }

    public final void setEmptyIconResId(int i2) {
        this.emptyIconResId = i2;
    }

    public final void setErrorContentWrapContent(boolean wrapContent) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        View view2;
        d();
        ni1 ni1Var = this.q;
        if (ni1Var == null || (view = ni1Var.d) == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = wrapContent ? -2 : -1;
        ni1 ni1Var2 = this.q;
        if (ni1Var2 == null || (view2 = ni1Var2.d) == null) {
            return;
        }
        view2.setLayoutParams(layoutParams);
    }

    public final void setFailButtonText(@Nullable String str) {
        this.failButtonText = str;
    }

    public final void setFailErrorMsg(@Nullable String str) {
        this.failErrorMsg = str;
    }

    public final void setFailIconResId(int i2) {
        this.failIconResId = i2;
    }

    public final void setNeedShowBack(boolean z2) {
        this.needShowBack = z2;
    }

    public final void setNetworkErrorIconResId(int i2) {
        this.networkErrorIconResId = i2;
    }

    public final void setNetworkErrorMsg(@Nullable String str) {
        this.networkErrorMsg = str;
    }

    public final void setOnClickRefresh(@Nullable Function0<Unit> function0) {
        this.onClickRefresh = function0;
    }

    public final void setOnclickAction(@Nullable Function0<Unit> function0) {
        this.onclickAction = function0;
    }

    public final void setShowButtonToEmpty(boolean z2) {
        this.isShowButtonToEmpty = z2;
    }

    public final void setShowButtonToFail(boolean z2) {
        this.isShowButtonToFail = z2;
    }

    public final void setStatus(@NotNull Status status) {
        status.getClass();
        this.status = status;
    }

    public final void setDark(boolean z2) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadFailView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadFailView(Context context) {
        this(context, null, false, 6, null);
        context.getClass();
    }

    public /* synthetic */ LoadFailView(Context context, AttributeSet attributeSet, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? false : z2);
    }
}
