package defpackage;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.preference.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t58 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ t58(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ((ErrException) obj).getClass();
                cVar.f2278h.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            case 1:
                ((Throwable) obj).getClass();
                cVar.m = false;
                cVar.f2279i.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            case 2:
                ((BaseResp) obj).getClass();
                cVar.m = false;
                cVar.l();
                cVar.j.setValue(Boolean.FALSE);
                cVar.f2279i.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
                cVar.l.setValue(null);
                break;
            default:
                ((ErrException) obj).getClass();
                cVar.n = false;
                cVar.f2279i.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
        }
        return Unit.a;
    }
}
