package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c4 extends Lambda implements Function0 {
    public final /* synthetic */ j4 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ AdjoeBottomSheetParam c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(j4 j4Var, Activity activity, AdjoeBottomSheetParam adjoeBottomSheetParam) {
        super(0);
        this.a = j4Var;
        this.b = activity;
        this.c = adjoeBottomSheetParam;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.f3054i = AdjoeBottomSheet.INSTANCE.show(this.b, this.c);
        this.a.f.a(this.b, new c9("playtime_login_screen_shown", d9.USER));
        return Unit.a;
    }
}
