package com.newleaf.app.android.victor.common.vote;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.ds5;
import defpackage.dt1;
import defpackage.dv9;
import defpackage.ge0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteCountDownText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "j", "Lkotlin/jvm/functions/Function0;", "getDownOverAction", "()Lkotlin/jvm/functions/Function0;", "setDownOverAction", "(Lkotlin/jvm/functions/Function0;)V", "downOverAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VoteCountDownText extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dt1 f1932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1933i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function0 downOverAction;

    public /* synthetic */ VoteCountDownText(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static String h(long j, String str) {
        try {
            long j2 = j / 86400;
            String strJ = j((int) ((j / 3600) % 24));
            String strJ2 = j((int) ((j / 60) % 60));
            String strJ3 = j((int) (j % 60));
            return kotlin.text.d.u(kotlin.text.d.u(str, "-F_P-", String.valueOf(j2), false), "-S_P-", strJ + ":" + strJ2 + ":" + strJ3, false);
        } catch (Exception e) {
            dv9.v("formatTime exception=", e.getMessage(), "RewardCoinsCountDownText");
            return str;
        }
    }

    public static String j(int i2) {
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

    public final void i(ds5 ds5Var, long j, String str) {
        bt1 bt1Var;
        bt1 bt1Var2;
        ds5Var.getClass();
        if (str.length() == 0) {
            return;
        }
        int i2 = 2;
        ds5Var.getLifecycle().a(new ge0(this, i2));
        setText(h(j, str));
        if (this.f1932h != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                Object obj = ab6Var.B().get(1000);
                obj.getClass();
                bt1Var2 = (bt1) obj;
            } else {
                bt1Var2 = new bt1(1000);
                ab6Var.B().put(1000, bt1Var2);
            }
            dt1 dt1Var = this.f1932h;
            dt1Var.getClass();
            bt1Var2.d(dt1Var);
        }
        this.f1933i = j;
        this.f1932h = new dt1(i2, this, str);
        ab6 ab6Var2 = ct1.a;
        if (ab6Var2.B().containsKey(1000)) {
            Object obj2 = ab6Var2.B().get(1000);
            obj2.getClass();
            bt1Var = (bt1) obj2;
        } else {
            bt1Var = new bt1(1000);
            ab6Var2.B().put(1000, bt1Var);
        }
        dt1 dt1Var2 = this.f1932h;
        dt1Var2.getClass();
        bt1Var.b(ds5Var, 0L, dt1Var2);
    }

    public final void setDownOverAction(@Nullable Function0<Unit> function0) {
        this.downOverAction = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteCountDownText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteCountDownText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteCountDownText(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
