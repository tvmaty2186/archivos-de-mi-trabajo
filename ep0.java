package defpackage;

import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ep0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BookDetailDialog b;

    public /* synthetic */ ep0(BookDetailDialog bookDetailDialog, int i2) {
        this.a = i2;
        this.b = bookDetailDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BookDetailDialog bookDetailDialog = this.b;
        switch (i2) {
            case 0:
                PlayletEntity playletEntity = (PlayletEntity) obj;
                if (playletEntity != null) {
                    bookDetailDialog.z(playletEntity);
                    bookDetailDialog.y(playletEntity);
                }
                break;
            default:
                ((v69) obj).getClass();
                bookDetailDialog.l();
                break;
        }
        return Unit.a;
    }
}
