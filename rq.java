package defpackage;

import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rq implements u44 {
    public final /* synthetic */ int a;

    public /* synthetic */ rq(int i2) {
        this.a = i2;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                ((Integer) obj2).intValue();
                ((String) obj).getClass();
                ((String) obj3).getClass();
                return Unit.a;
            case 1:
                HttpResponse httpResponse = (HttpResponse) obj3;
                ((HttpRetryShouldRetryContext) obj).getClass();
                ((HttpRequest) obj2).getClass();
                httpResponse.getClass();
                int i2 = httpResponse.getC().a;
                return Boolean.valueOf(500 <= i2 && i2 < 600);
            case 2:
                ((Integer) obj2).intValue();
                ((String) obj).getClass();
                ((String) obj3).getClass();
                return Unit.a;
            default:
                ((Integer) obj2).intValue();
                int i3 = TestDialogActivity.O;
                ((RecommendBook) obj).getClass();
                ((String) obj3).getClass();
                return Unit.a;
        }
    }
}
