package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookCoverView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r37 implements op8 {
    @Override // defpackage.op8
    public final void b(View view) {
        view.getClass();
    }

    @Override // defpackage.op8
    public final void d(View view) {
        view.getClass();
        BookCoverView bookCoverView = (BookCoverView) view.findViewById(R.id.book_cover);
        if (bookCoverView != null) {
            bookCoverView.z();
        }
    }
}
