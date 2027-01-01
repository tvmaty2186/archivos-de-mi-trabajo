package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.dv9;
import defpackage.k17;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/view/RewardCoinsCountDownText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "j", "Lkotlin/jvm/functions/Function0;", "getDownOverAction", "()Lkotlin/jvm/functions/Function0;", "setDownOverAction", "(Lkotlin/jvm/functions/Function0;)V", "downOverAction", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardCoinsCountDownText extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k17 f2379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2380i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function0 downOverAction;

    public /* synthetic */ RewardCoinsCountDownText(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static String i(int i2) {
        if (i2 >= 10) {
            return String.valueOf(i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        return dv9.h(MBridgeConstans.ENDCARD_URL_TYPE_PL, i2);
    }

    @Nullable
    public final Function0<Unit> getDownOverAction() {
        return this.downOverAction;
    }

    public final String h(long j) {
        try {
            long j2 = j / 86400;
            String strI = i((int) ((j / 3600) % 24));
            String strI2 = i((int) ((j / 60) % 60));
            String strI3 = i((int) (j % 60));
            String string = getContext().getString(R.string.d_days_s, Long.valueOf(j2), strI + ":" + strI2 + ":" + strI3);
            string.getClass();
            return string;
        } catch (Exception e) {
            dv9.v("formatTime exception=", e.getMessage(), "RewardCoinsCountDownText");
            return "00:00:00";
        }
    }

    public final void setDownOverAction(@Nullable Function0<Unit> function0) {
        this.downOverAction = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardCoinsCountDownText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardCoinsCountDownText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardCoinsCountDownText(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
