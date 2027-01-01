package com.newleaf.app.android.victor.common.vote;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.a5;
import defpackage.cd1;
import defpackage.djb;
import defpackage.ds5;
import defpackage.goa;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.jx1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.p57;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.s7b;
import defpackage.xx1;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.z69;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/CurVoteCountView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/common/vote/MyVotes;", "myVotes", "", "setData", "(Lcom/newleaf/app/android/victor/common/vote/MyVotes;)V", "Ls7b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Ls7b;", "mBinding", "Lkotlin/Function0;", "u", "Lkotlin/jvm/functions/Function0;", "getOnSubVipSuccess", "()Lkotlin/jvm/functions/Function0;", "setOnSubVipSuccess", "(Lkotlin/jvm/functions/Function0;)V", "onSubVipSuccess", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurVoteCountView extends ConstraintLayout {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public ActivityInfo t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Function0 onSubVipSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurVoteCountView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new a5(this, 21));
        List listB = kotlin.collections.a.b(new qx1(Color.parseColor("#211313"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        setBackground(new xx1(kotlin.collections.a.b(new rx1(listB, customBackgroundLinearDrawable$Angle)), z69.a(4.0f), new rx1(cd1.i(new qx1(Color.parseColor("#FFC195"), 0.0f), new qx1(Color.parseColor("#00997459"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        ConstraintLayout constraintLayout = getMBinding().r;
        float fG = goa.g(4.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#0DFFC786"));
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fG, fG, fG, fG});
        constraintLayout.setBackground(gradientDrawable);
        getMBinding().u.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
        AppCompatTextView appCompatTextView = getMBinding().u;
        appCompatTextView.getClass();
        jr0.O(appCompatTextView, goa.g(4.0f));
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.common.vote.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CurVoteCountView curVoteCountView = this.a;
                int i3 = CurVoteCountView.v;
                p57.p("get_vote_click", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                ActivityInfo activityInfo = curVoteCountView.t;
                if (activityInfo != null) {
                    ds5 ds5VarD = xz8.D(curVoteCountView);
                    if (ds5VarD == null) {
                        return Unit.a;
                    }
                    ki1.C(androidx.lifecycle.b.a(ds5VarD), null, null, new CurVoteCountView$1$1$1(activityInfo, ds5VarD, curVoteCountView, null), 3);
                }
                return Unit.a;
            }
        }, getMBinding().u);
        if (ji1.x()) {
            getMBinding().s.setScaleX(-1.0f);
        }
        goa.n(new jx1(this, 0), getMBinding().r);
    }

    private final s7b getMBinding() {
        return (s7b) this.mBinding.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnSubVipSuccess() {
        return this.onSubVipSuccess;
    }

    public final void q() {
        ConstraintLayout constraintLayout = getMBinding().r;
        constraintLayout.getClass();
        constraintLayout.setVisibility(!xxa.a.p0() ? 0 : 8);
        ConstraintLayout constraintLayout2 = getMBinding().r;
        constraintLayout2.getClass();
        if (constraintLayout2.getVisibility() == 0) {
            p57.p("get_vip_show", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
        }
    }

    public final void setData(@NotNull MyVotes myVotes) {
        myVotes.getClass();
        this.t = myVotes.getWebInfo();
        AppCompatTextView appCompatTextView = getMBinding().v;
        String title = myVotes.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        getMBinding().x.setText(String.valueOf(myVotes.getVote()));
        AppCompatTextView appCompatTextView2 = getMBinding().t;
        String subtitle = myVotes.getSubtitle();
        if (subtitle == null) {
            subtitle = "";
        }
        appCompatTextView2.setText(subtitle);
        AppCompatTextView appCompatTextView3 = getMBinding().u;
        String get_votes_btn_text = myVotes.getGet_votes_btn_text();
        if (get_votes_btn_text == null) {
            get_votes_btn_text = "";
        }
        appCompatTextView3.setText(get_votes_btn_text);
        AppCompatTextView appCompatTextView4 = getMBinding().w;
        String vip_guide_text = myVotes.getVip_guide_text();
        appCompatTextView4.setText(vip_guide_text != null ? vip_guide_text : "");
        q();
    }

    public final void setOnSubVipSuccess(@Nullable Function0<Unit> function0) {
        this.onSubVipSuccess = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CurVoteCountView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CurVoteCountView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ CurVoteCountView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
