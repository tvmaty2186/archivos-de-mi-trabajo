package com.newleaf.app.android.victor.common.vote;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.goa;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.nw7;
import defpackage.os6;
import defpackage.qx1;
import defpackage.rfb;
import defpackage.rx1;
import defpackage.w34;
import defpackage.xx1;
import defpackage.xz8;
import defpackage.z69;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteEntranceView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "data", "", "setData", "(Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;)V", "Lrfb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lrfb;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VoteEntranceView extends ConstraintLayout {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteEntranceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 24));
        List listB = kotlin.collections.a.b(new qx1(Color.parseColor("#211313"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        setBackground(new xx1(kotlin.collections.a.b(new rx1(listB, customBackgroundLinearDrawable$Angle)), z69.a(4.0f), new rx1(cd1.i(new qx1(Color.parseColor("#FFC195"), 0.0f), new qx1(Color.parseColor("#4D997459"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        ImageView imageView = getMBinding().r;
        imageView.getClass();
        jr0.O(imageView, goa.g(4.0f));
        if (ji1.x()) {
            getMBinding().q.setScaleX(-1.0f);
            getMBinding().r.setScaleX(-1.0f);
            getMBinding().w.setScaleX(-1.0f);
        }
    }

    private final rfb getMBinding() {
        return (rfb) this.mBinding.getValue();
    }

    public final void q(int i2) {
        AppCompatTextView appCompatTextView = getMBinding().v;
        if (i2 < 0) {
            i2 = 0;
        }
        appCompatTextView.setText(String.valueOf(i2));
    }

    public final void setData(@NotNull VoteNextSeasonBean data) {
        data.getClass();
        AppCompatTextView appCompatTextView = getMBinding().u;
        String title = data.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = getMBinding().u;
        appCompatTextView2.getClass();
        w34.J(appCompatTextView2, new String[]{"#FFF1D9", "#FF9350"}, 0);
        AppCompatTextView appCompatTextView3 = getMBinding().v;
        int vote = data.getVote();
        appCompatTextView3.setText(String.valueOf(vote >= 0 ? vote : 0));
        String subtitle = data.getSubtitle();
        if ((subtitle != null ? subtitle : "").length() > 0) {
            long remainCountdown$default = VoteNextSeasonBean.getRemainCountdown$default(data, 0L, 1, null);
            String subtitle2 = data.getSubtitle();
            subtitle2.getClass();
            ds5 ds5VarD = xz8.D(this);
            if (ds5VarD == null) {
                Activity activityD = os6.a.d();
                activityD.getClass();
                ds5VarD = (AppCompatActivity) activityD;
            }
            getMBinding().t.i(ds5VarD, remainCountdown$default, subtitle2);
        } else {
            VoteCountDownText voteCountDownText = getMBinding().t;
            voteCountDownText.getClass();
            voteCountDownText.setVisibility(8);
        }
        if (data.getExpired()) {
            LinearLayout linearLayout = getMBinding().s;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteEntranceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteEntranceView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VoteEntranceView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
