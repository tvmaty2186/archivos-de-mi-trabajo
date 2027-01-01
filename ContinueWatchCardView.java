package com.newleaf.app.android.victor.hall.foryou.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchBookInfo;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.a5;
import defpackage.ds5;
import defpackage.fr1;
import defpackage.goa;
import defpackage.gr1;
import defpackage.hr1;
import defpackage.im0;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.rv;
import defpackage.x94;
import defpackage.y8b;
import defpackage.yz0;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/view/ContinueWatchCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ly8b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Ly8b;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContinueWatchCardView extends ConstraintLayout implements LifecycleEventObserver {
    public static boolean C;
    public im0 A;
    public Animation B;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public String t;
    public final int u;
    public float v;
    public float w;
    public final int x;
    public ContinueWatchCardInfo y;
    public final fr1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinueWatchCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = a.b(new a5(this, 18));
        this.t = "";
        this.u = 95003;
        this.x = ViewConfiguration.get(context).getScaledTouchSlop();
        this.z = new fr1(this, 0);
        setClickable(true);
    }

    private final y8b getMBinding() {
        return (y8b) this.mBinding.getValue();
    }

    public static void q(ContinueWatchCardView continueWatchCardView, ContinueWatchCardInfo continueWatchCardInfo) {
        ContinueWatchBookInfo continueBook;
        if (continueWatchCardView.isAttachedToWindow()) {
            Integer numValueOf = Integer.valueOf(R.drawable.reward_banner_default_place);
            ContinueWatchCardInfo continueWatchCardInfo2 = continueWatchCardView.y;
            if (continueWatchCardInfo2 != null && (continueBook = continueWatchCardInfo2.getContinueBook()) != null) {
                int i2 = 0;
                continueWatchCardView.setVisibility(0);
                continueWatchCardView.r();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(continueWatchCardView.getContext(), R.anim.anim_internal_notice_in);
                animationLoadAnimation.setDuration(300L);
                continueWatchCardView.B = animationLoadAnimation;
                continueWatchCardView.startAnimation(animationLoadAnimation);
                continueWatchCardView.setBackgroundResource(R.drawable.bg_background_4_corners_4);
                Set set = x94.a;
                String bookPic = continueBook.getBookPic();
                RoundImageView roundImageView = continueWatchCardView.getMBinding().q;
                roundImageView.getClass();
                x94.g(bookPic, roundImageView, numValueOf, numValueOf, null, null, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.f(48)), null, null, 6, null), 4080);
                continueWatchCardView.getMBinding().t.setText(continueBook.getDisplayType() == 2 ? ji1.p(R.string.last_watched_s, ji1.p(R.string.d_min, Integer.valueOf(Math.max((int) Math.ceil(((double) continueBook.getCurrentPlaySecond()) / 60.0d), 1))), ji1.p(R.string.d_min, Integer.valueOf(Math.max((int) Math.ceil(((double) continueBook.getTotalSecond()) / 60.0d), 1)))) : ji1.p(R.string.last_watched_s, ji1.p(R.string.ep_d, Integer.valueOf(continueBook.getReadProgress())), ji1.p(R.string.ep_d, Integer.valueOf(continueBook.getChapterCount()))));
                TextView textView = continueWatchCardView.getMBinding().s;
                String bookTitle = continueBook.getBookTitle();
                if (bookTitle == null) {
                    bookTitle = "";
                }
                textView.setText(bookTitle);
                goa.n(new gr1(i2, continueWatchCardView, continueBook), continueWatchCardView);
                continueWatchCardView.u("show");
            }
            rv.S("ForYou", "display continue watch card");
            int cardShowSecond = continueWatchCardInfo.getCardShowSecond();
            if (cardShowSecond < 3) {
                cardShowSecond = 3;
            }
            continueWatchCardView.postDelayed(continueWatchCardView.z, ((long) cardShowSecond) * 1000);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.v = motionEvent.getX();
            this.w = motionEvent.getY();
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(y - this.w) > Math.abs(x - this.v)) {
                float f = this.w;
                if (y < f && f - y > this.x) {
                    try {
                        removeCallbacks(this.z);
                        t(this);
                        return true;
                    } catch (Exception e) {
                        s();
                        rv.C("ForYou", "ContinueWatchCardView dispatchTouchEvent error: " + e);
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
        if (lifecycle$Event == lifecycle$Event2 || lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
            removeCallbacks(this.z);
            r();
            if (lifecycle$Event == lifecycle$Event2) {
                ds5Var.getLifecycle().c(this);
            }
        }
    }

    public final void r() {
        Animation animation = this.B;
        if (animation != null) {
            animation.setAnimationListener(null);
        }
        Animation animation2 = this.B;
        if (animation2 != null) {
            animation2.cancel();
        }
        this.B = null;
        clearAnimation();
    }

    public final void s() {
        try {
            if (getVisibility() == 0) {
                setVisibility(8);
            }
            removeCallbacks(this.z);
        } catch (Exception unused) {
            rv.C("ForYou", "hide continue watch card error");
        }
    }

    public final void t(View view) {
        r();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.anim_internal_notice_out);
        animationLoadAnimation.setDuration(300L);
        animationLoadAnimation.setAnimationListener(new hr1(this, 0));
        this.B = animationLoadAnimation;
        view.startAnimation(animationLoadAnimation);
    }

    public final void u(String str) {
        ContinueWatchBookInfo continueBook;
        ContinueWatchBookInfo continueBook2;
        String chapterId;
        ContinueWatchBookInfo continueBook3;
        String bookId;
        c cVar = lt8.a;
        String str2 = this.t;
        String str3 = str2 == null ? "" : str2;
        ContinueWatchCardInfo continueWatchCardInfo = this.y;
        String str4 = (continueWatchCardInfo == null || (continueBook3 = continueWatchCardInfo.getContinueBook()) == null || (bookId = continueBook3.getBookId()) == null) ? "" : bookId;
        ContinueWatchCardInfo continueWatchCardInfo2 = this.y;
        String str5 = (continueWatchCardInfo2 == null || (continueBook2 = continueWatchCardInfo2.getContinueBook()) == null || (chapterId = continueBook2.getChapterId()) == null) ? "" : chapterId;
        ContinueWatchCardInfo continueWatchCardInfo3 = this.y;
        c.d0(32, cVar, (continueWatchCardInfo3 == null || (continueBook = continueWatchCardInfo3.getContinueBook()) == null) ? null : Integer.valueOf(continueBook.getReadProgress()), str, str3, str4, str5);
    }

    public final void v(ds5 ds5Var, String str, ContinueWatchCardInfo continueWatchCardInfo) {
        continueWatchCardInfo.getClass();
        try {
            if (getVisibility() == 0) {
                return;
            }
            this.t = str;
            this.y = continueWatchCardInfo;
            if (ds5Var != null) {
                ds5Var.getLifecycle().a(this);
            }
            removeCallbacks(this.z);
            Runnable runnable = this.A;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            im0 im0Var = new im0(18, this, continueWatchCardInfo);
            this.A = im0Var;
            postDelayed(im0Var, 800L);
        } catch (Exception e) {
            yz0.n(e, "ContinueWatchCardView show error: ", "ForYou");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContinueWatchCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ ContinueWatchCardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
