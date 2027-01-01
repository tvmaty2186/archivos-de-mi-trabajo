package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m37 extends SupperMultiViewBinder {
    public final NewMyListSavedFragment a;
    public final e b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m37(NewMyListSavedFragment newMyListSavedFragment, e eVar) {
        super(newMyListSavedFragment.getViewLifecycleOwner());
        eVar.getClass();
        this.a = newMyListSavedFragment;
        this.b = eVar;
        this.c = Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        String text;
        String string;
        l37 l37Var = (l37) c0Var;
        rs6 rs6Var = (rs6) obj;
        l37Var.getClass();
        BookCoverView bookCoverView = l37Var.c;
        rs6Var.getClass();
        int position = getPosition(l37Var);
        LibraryBookBean libraryBookBean = rs6Var.a;
        if (position < pq8.g) {
            e.m(this.b, libraryBookBean);
        }
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new lh1(position, libraryBookBean, this, 7), 22);
        CountDownTextView countDownTextView = l37Var.d;
        bookCoverView.x(false, false);
        bookCoverView.v(false, false, null);
        if (libraryBookBean.is_preview() == 1) {
            BookCoverView.u(l37Var.c, libraryBookBean, false, false, 0, 8);
            if (libraryBookBean.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string2 = bookCoverView.getContext().getString(R.string.coming_in_time);
                string2.getClass();
                string = String.format(locale, string2, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean.getOnline_count_down())}, 1));
            } else {
                string = bookCoverView.getContext().getString(R.string.coming_soon);
                string.getClass();
            }
            bookCoverView.setStatusText(string);
        } else {
            boolean z = libraryBookBean.getLast_view() > 0;
            BookCoverView.u(l37Var.c, libraryBookBean, false, z, 0, 8);
            if (z) {
                n39.G(bookCoverView, libraryBookBean, true);
            }
        }
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            ds5 mLifecycleOwner = getMLifecycleOwner();
            if (libraryBookBean.getRent_count_down() <= 0 || mLifecycleOwner == null) {
                countDownTextView.setVisibility(8);
            } else {
                countDownTextView.setVisibility(0);
                countDownTextView.h(mLifecycleOwner, libraryBookBean);
            }
        } else {
            countDownTextView.setVisibility(8);
        }
        goa.n(new pe(libraryBookBean, l37Var, this, l37Var, 14), l37Var.itemView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.item_new_my_list_library_book_plain_layout, viewGroup, false);
        viewInflate.getClass();
        return new l37(viewInflate);
    }
}
