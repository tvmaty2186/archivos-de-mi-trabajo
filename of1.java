package defpackage;

import android.view.View;
import androidx.activity.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class of1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicControlPanelFragment b;

    public /* synthetic */ of1(ComicControlPanelFragment comicControlPanelFragment, int i2) {
        this.a = i2;
        this.b = comicControlPanelFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b onBackPressedDispatcher;
        b onBackPressedDispatcher2;
        String book_share_url;
        String share_text;
        int i2 = this.a;
        int i3 = 9;
        ComicControlPanelFragment comicControlPanelFragment = this.b;
        switch (i2) {
            case 0:
                return new rf1(comicControlPanelFragment);
            case 1:
                ConstraintLayout constraintLayout = ((ez3) comicControlPanelFragment.k()).r;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                View view = ((ez3) comicControlPanelFragment.k()).C.d;
                view.getClass();
                view.setVisibility(8);
                return Unit.a;
            case 2:
                FragmentActivity activity = comicControlPanelFragment.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.d();
                }
                return Unit.a;
            case 3:
                FragmentActivity activity2 = comicControlPanelFragment.getActivity();
                if (activity2 != null && (onBackPressedDispatcher2 = activity2.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher2.d();
                }
                return Unit.a;
            case 4:
                Object value = comicControlPanelFragment.y().Z.getValue();
                value.getClass();
                comicControlPanelFragment.y().J(!((Boolean) value).booleanValue(), new ba1(9));
                return Unit.a;
            case 5:
                Object value2 = comicControlPanelFragment.y().Z.getValue();
                value2.getClass();
                comicControlPanelFragment.y().J(((Boolean) value2).booleanValue(), new ba1(7));
                return Unit.a;
            case 6:
                ds5 viewLifecycleOwner = comicControlPanelFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                w childFragmentManager = comicControlPanelFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                yzb.L(viewLifecycleOwner, childFragmentManager, comicControlPanelFragment.y().S(), comicControlPanelFragment.y().W(), CatalogOpenType.READ);
                c cVar = lt8.a;
                String strS = comicControlPanelFragment.y().S();
                String strT = comicControlPanelFragment.y().T();
                int iV = comicControlPanelFragment.y().V();
                BookChapterEntity bookChapterEntityK = comicControlPanelFragment.y().k();
                c.J0(cVar, "chap_play_scene", "comic_reader", "list_click", strS, strT, iV, (bookChapterEntityK == null || bookChapterEntityK.getLock_status() != 2) ? 0 : 1, comicControlPanelFragment.y().W(), "comic_reader", null, 0, null, 0, null, 0, 32256);
                return Unit.a;
            case 7:
                ComicControlPanelFragment comicControlPanelFragment2 = this.b;
                BookChapterEntity bookChapterEntityK2 = comicControlPanelFragment2.y().k();
                if (bookChapterEntityK2 != null) {
                    if (bookChapterEntityK2.is_collect() == 1) {
                        bookChapterEntityK2.set_collect(0);
                        bookChapterEntityK2.setCollect_num(bookChapterEntityK2.getCollect_num() - 1);
                    } else {
                        bookChapterEntityK2.set_collect(1);
                        bookChapterEntityK2.setCollect_num(bookChapterEntityK2.getCollect_num() + 1);
                    }
                    comicControlPanelFragment2.w(true);
                    com.crazymaple.reelshort.comic.read.activity.c cVarY = comicControlPanelFragment2.y();
                    ?? r2 = bookChapterEntityK2.is_collect() == 1 ? 1 : 0;
                    long collect_num = bookChapterEntityK2.getCollect_num();
                    BookChapterEntity bookChapterEntityK3 = cVarY.k();
                    if (bookChapterEntityK3 != null) {
                        CollectBookEntity collectBookEntity = new CollectBookEntity();
                        collectBookEntity.setKey(CollectRepository.INSTANCE.getInstance().getKey(bookChapterEntityK3.getBook_id()));
                        collectBookEntity.setBookId(bookChapterEntityK3.getBook_id());
                        collectBookEntity.setBookType(3);
                        collectBookEntity.setTBookId(bookChapterEntityK3.getT_book_id());
                        collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                        collectBookEntity.setBookTitle(bookChapterEntityK3.getBook_title());
                        collectBookEntity.setBookPic(bookChapterEntityK3.getBook_pic());
                        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                        collectBookEntity.setIsSyncNetwork(false);
                        a.b(collectBookEntity, r2, cVarY.T(), cVarY.V(), "chap_play_scene", "comic_reader", comicControlPanelFragment2, 0, -1, "player_tool", cVarY.l, cVarY.k, 640);
                        for (Map.Entry entry : cVarY.O(cVarY.S()).entrySet()) {
                            ((BookChapterEntity) entry.getValue()).set_collect(r2);
                            ((BookChapterEntity) entry.getValue()).setCollect_num(collect_num);
                        }
                    }
                }
                return Unit.a;
            case 8:
                BookChapterEntity bookChapterEntityK4 = comicControlPanelFragment.y().k();
                if (bookChapterEntityK4 != null && bookChapterEntityK4.getIsDbData()) {
                    return Unit.a;
                }
                BookChapterEntity bookChapterEntityK5 = comicControlPanelFragment.y().k();
                if (bookChapterEntityK5 != null) {
                    if (bookChapterEntityK5.is_like() == 1) {
                        bookChapterEntityK5.set_like(0);
                        bookChapterEntityK5.setLike_num(bookChapterEntityK5.getLike_num() - 1);
                    } else {
                        bookChapterEntityK5.set_like(1);
                        bookChapterEntityK5.setLike_num(bookChapterEntityK5.getLike_num() + 1);
                    }
                    comicControlPanelFragment.w(false);
                    comicControlPanelFragment.y().g0(bookChapterEntityK5.is_like() == 1, new hb(18, bookChapterEntityK5, comicControlPanelFragment));
                }
                return Unit.a;
            default:
                w parentFragmentManager = comicControlPanelFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                BookChapterEntity bookChapterEntityK6 = comicControlPanelFragment.y().k();
                String str = (bookChapterEntityK6 == null || (share_text = bookChapterEntityK6.getShare_text()) == null) ? "" : share_text;
                BookChapterEntity bookChapterEntityK7 = comicControlPanelFragment.y().k();
                com.newleaf.app.android.victor.share.ui.a.c(parentFragmentManager, str, (bookChapterEntityK7 == null || (book_share_url = bookChapterEntityK7.getBook_share_url()) == null) ? "" : book_share_url, new yo0(18), false, new mf1(comicControlPanelFragment, i3));
                return Unit.a;
        }
    }
}
