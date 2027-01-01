package defpackage;

import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fjb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ fjb(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String chapId;
        String bookId;
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                za3 za3Var = cVar.n;
                if (za3Var != null) {
                    za3Var.invoke();
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String str = Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene";
                String str2 = cVar2.a;
                Arguments arguments = cVar.a.f1944h;
                String str3 = (arguments == null || (bookId = arguments.getBookId()) == null) ? "" : bookId;
                Arguments arguments2 = cVar.a.f1944h;
                String str4 = (arguments2 == null || (chapId = arguments2.getChapId()) == null) ? "" : chapId;
                Arguments arguments3 = cVar.a.f1944h;
                p57.p("view_full", str, str2, str3, str4, arguments3 != null ? arguments3.getChapOrderId() : -1, cVar.a.l, 0, 0, 0, 0, null, null, null, 0, 32640);
                break;
            case 1:
                cVar.f1934h = false;
                break;
            case 2:
                cVar.f1934h = true;
                break;
            case 3:
                cVar.g = false;
                break;
            default:
                cVar.g = true;
                break;
        }
        return Unit.a;
    }
}
