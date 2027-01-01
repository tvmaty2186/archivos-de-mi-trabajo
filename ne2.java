package defpackage;

import com.newleaf.app.android.victor.view.DeleteLibraryView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ne2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteLibraryView b;

    public /* synthetic */ ne2(DeleteLibraryView deleteLibraryView, int i2) {
        this.a = i2;
        this.b = deleteLibraryView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DeleteLibraryView deleteLibraryView = this.b;
        switch (i2) {
            case 0:
                int i3 = DeleteLibraryView.u;
                deleteLibraryView.q();
                break;
            default:
                int i4 = DeleteLibraryView.u;
                goa.i(deleteLibraryView);
                break;
        }
        return Unit.a;
    }
}
