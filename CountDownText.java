package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.ds5;
import defpackage.xa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/view/CountDownText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "j", "Lkotlin/jvm/functions/Function0;", "getDownOverAction", "()Lkotlin/jvm/functions/Function0;", "setDownOverAction", "(Lkotlin/jvm/functions/Function0;)V", "downOverAction", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountDownText extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xa f2346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2347i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function0 downOverAction;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CountDownText(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public static void h(CountDownText countDownText, ds5 ds5Var, int i2) {
        String strConcat;
        bt1 bt1Var;
        bt1 bt1Var2;
        String str;
        countDownText.getClass();
        ds5Var.getClass();
        try {
            int i3 = i2 / 3600;
            if (i3 > 999) {
                str = "4444";
            } else {
                str = i3 > 99 ? "444" : "44";
            }
            strConcat = str.concat(":44:44");
        } catch (Exception unused) {
            strConcat = "44:44:44";
        }
        countDownText.getLayoutParams().width = countDownText.getPaddingRight() + countDownText.getPaddingLeft() + ((int) countDownText.getPaint().measureText(strConcat));
        if (countDownText.f2346h != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                Object obj = ab6Var.B().get(1000);
                obj.getClass();
                bt1Var2 = (bt1) obj;
            } else {
                bt1Var2 = new bt1(1000);
                ab6Var.B().put(1000, bt1Var2);
            }
            xa xaVar = countDownText.f2346h;
            xaVar.getClass();
            bt1Var2.d(xaVar);
        }
        countDownText.f2347i = i2;
        countDownText.f2346h = new xa(countDownText, 7);
        ab6 ab6Var2 = ct1.a;
        if (ab6Var2.B().containsKey(1000)) {
            Object obj2 = ab6Var2.B().get(1000);
            obj2.getClass();
            bt1Var = (bt1) obj2;
        } else {
            bt1Var = new bt1(1000);
            ab6Var2.B().put(1000, bt1Var);
        }
        xa xaVar2 = countDownText.f2346h;
        xaVar2.getClass();
        bt1Var.b(ds5Var, 0L, xaVar2);
    }

    @Nullable
    public final Function0<Unit> getDownOverAction() {
        return this.downOverAction;
    }

    public final void setDownOverAction(@Nullable Function0<Unit> function0) {
        this.downOverAction = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public /* synthetic */ CountDownText(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
