package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e06 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ e06(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        a aVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                aVar.f2126h.postValue(UIStatus.STATE_HIDE_LOADING);
                rea.j(ji1.o(R.string.network_exception_des));
                rv.C("--000--", "--thirdLoginPopup exception=" + errException.getMessage() + "--");
                break;
            case 1:
                errException.getClass();
                aVar.f2126h.setValue(UIStatus.STATE_HIDE_LOADING);
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_FAILED).post("");
                rea.j(ji1.o(R.string.login_fail));
                c cVar = lt8.a;
                String code = errException.getCode();
                String str = code == null ? "" : code;
                String message = errException.getMessage();
                c.r(cVar, str, message == null ? "" : message, "binding", null, null, 120);
                zy5.a.e("--000--", "--login  exception=" + errException.getMessage() + "--");
                break;
            default:
                errException.getClass();
                a.r(aVar, "facebook login Exception: " + errException.getMessage());
                zy5.a.e(aVar.g, "-- facebook login Exception=" + errException + " --");
                break;
        }
        return Unit.a;
    }
}
