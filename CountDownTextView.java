package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.ds5;
import defpackage.dt1;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.mq5;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/view/CountDownTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljc7;", "", "h", "Ljc7;", "getCountDownTask", "()Ljc7;", "setCountDownTask", "(Ljc7;)V", "countDownTask", "Lkotlin/Function0;", "", "i", "Lkotlin/jvm/functions/Function0;", "getDownOverAction", "()Lkotlin/jvm/functions/Function0;", "setDownOverAction", "(Lkotlin/jvm/functions/Function0;)V", "downOverAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountDownTextView extends AppCompatTextView {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public jc7 countDownTask;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Function0 downOverAction;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CountDownTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    @Nullable
    public final jc7 getCountDownTask() {
        return this.countDownTask;
    }

    @Nullable
    public final Function0<Unit> getDownOverAction() {
        return this.downOverAction;
    }

    public final void h(ds5 ds5Var, LibraryBookBean libraryBookBean) {
        bt1 bt1Var;
        bt1 bt1Var2;
        libraryBookBean.getClass();
        Locale locale = Locale.ENGLISH;
        String strO = ji1.o(R.string.rent_limit_time);
        strO.getClass();
        String str = String.format(locale, strO, Arrays.copyOf(new Object[]{mq5.a0(0L)}, 1));
        getLayoutParams().width = getPaddingRight() + getPaddingLeft() + ((int) getPaint().measureText(str));
        if (this.countDownTask != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                Object obj = ab6Var.B().get(1000);
                obj.getClass();
                bt1Var2 = (bt1) obj;
            } else {
                bt1Var2 = new bt1(1000);
                ab6Var.B().put(1000, bt1Var2);
            }
            jc7 jc7Var = this.countDownTask;
            jc7Var.getClass();
            bt1Var2.d(jc7Var);
        }
        this.countDownTask = new dt1(0, libraryBookBean, this);
        ab6 ab6Var2 = ct1.a;
        if (ab6Var2.B().containsKey(1000)) {
            Object obj2 = ab6Var2.B().get(1000);
            obj2.getClass();
            bt1Var = (bt1) obj2;
        } else {
            bt1Var = new bt1(1000);
            ab6Var2.B().put(1000, bt1Var);
        }
        jc7 jc7Var2 = this.countDownTask;
        jc7Var2.getClass();
        bt1Var.b(ds5Var, 0L, jc7Var2);
    }

    public final void setCountDownTask(@Nullable jc7 jc7Var) {
        this.countDownTask = jc7Var;
    }

    public final void setDownOverAction(@Nullable Function0<Unit> function0) {
        this.downOverAction = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public /* synthetic */ CountDownTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
