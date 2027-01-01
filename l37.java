package defpackage;

import android.view.View;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.CountDownTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l37 extends c0 {
    public final BookCoverView c;
    public final CountDownTextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l37(View view) {
        super(view);
        view.getClass();
        View viewFindViewById = view.findViewById(R.id.book_cover);
        viewFindViewById.getClass();
        this.c = (BookCoverView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_count_down_time);
        viewFindViewById2.getClass();
        this.d = (CountDownTextView) viewFindViewById2;
    }
}
