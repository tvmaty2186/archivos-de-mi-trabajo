package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vt6 extends c0 {
    public final View c;
    public final ImageView d;
    public final CountDownTextView e;
    public final HallWatchHistoryProgress f;
    public final BookMarkView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f4418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f4419i;
    public final TextView j;
    public final TextView k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt6(View view) {
        super(view);
        view.getClass();
        View viewFindViewById = view.findViewById(R.id.cl_poster);
        viewFindViewById.getClass();
        this.c = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.img_poster);
        viewFindViewById2.getClass();
        this.d = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tv_count_down_time);
        viewFindViewById3.getClass();
        this.e = (CountDownTextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.play_progress);
        viewFindViewById4.getClass();
        this.f = (HallWatchHistoryProgress) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.bookMarkView);
        viewFindViewById5.getClass();
        this.g = (BookMarkView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.img_front);
        viewFindViewById6.getClass();
        this.f4418h = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.img_check);
        viewFindViewById7.getClass();
        this.f4419i = viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.tv_book_name);
        viewFindViewById8.getClass();
        this.j = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.tv_progress);
        viewFindViewById9.getClass();
        this.k = (TextView) viewFindViewById9;
    }
}
