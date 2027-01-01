package defpackage;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.token.CmImTokens;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qf8 implements ResultCallback {
    public final /* synthetic */ wj1 a;

    public qf8(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public final void onFail(Throwable th) {
        th.getClass();
        wj1.n(1001, th.getMessage());
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public final void onSuccess(Object obj) {
        Object objH;
        CmImTokens cmImTokens = (CmImTokens) obj;
        cmImTokens.getClass();
        wj1 wj1Var = this.a;
        if (wj1Var.b == lf8.c.get() && Intrinsics.b(lf8.b, (String) wj1Var.c)) {
            String str = cmImTokens.accessToken;
            if (str == null) {
                str = "";
            }
            if (StringsKt.V(str)) {
                rv.C("RSIMLoginHelper_IM_LOG", "request IM token success, but accessToken is empty");
                return;
            }
            rf8 rf8Var = (rf8) wj1Var.d;
            String str2 = (String) wj1Var.c;
            try {
                px8 px8Var = Result.Companion;
                rf8Var.a(str2, str, new oya(15));
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                jl5.t("login IM exception: ", thM809exceptionOrNullimpl.getMessage(), "RSIMLoginHelper_IM_LOG");
            }
        }
    }
}
