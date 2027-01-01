package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.a5;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.gt1;
import defpackage.jc7;
import defpackage.js1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010'\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/view/CountDownSplitTextView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lgt1;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Lgt1;", "mBinding", "Ljc7;", "", "b", "Ljc7;", "getCountDownTask", "()Ljc7;", "setCountDownTask", "(Ljc7;)V", "countDownTask", "c", "I", "getCountDownTime", "()I", "setCountDownTime", "(I)V", "countDownTime", "Lkotlin/Function0;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getDownOverAction", "()Lkotlin/jvm/functions/Function0;", "setDownOverAction", "(Lkotlin/jvm/functions/Function0;)V", "downOverAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountDownSplitTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public jc7 countDownTask;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int countDownTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 downOverAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownSplitTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new a5(this, 20));
    }

    private final gt1 getMBinding() {
        return (gt1) this.mBinding.getValue();
    }

    @Nullable
    public final jc7 getCountDownTask() {
        return this.countDownTask;
    }

    public final int getCountDownTime() {
        return this.countDownTime;
    }

    @Nullable
    public final Function0<Unit> getDownOverAction() {
        return this.downOverAction;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        bt1 bt1Var;
        if (this.countDownTask != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            jc7 jc7Var = this.countDownTask;
            jc7Var.getClass();
            bt1Var.d(jc7Var);
        }
        super.onDetachedFromWindow();
    }

    public final void setCountDownTask(@Nullable jc7 jc7Var) {
        this.countDownTask = jc7Var;
    }

    public final void setCountDownTime(int i2) {
        this.countDownTime = i2;
    }

    public final void setDownOverAction(@Nullable Function0<Unit> function0) {
        this.downOverAction = function0;
    }
}
