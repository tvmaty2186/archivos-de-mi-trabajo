package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.activity.b;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q97 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelControlPanelFragment b;

    public /* synthetic */ q97(NovelControlPanelFragment novelControlPanelFragment, int i2) {
        this.a = i2;
        this.b = novelControlPanelFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b onBackPressedDispatcher;
        String share_text;
        String book_share_url;
        Window window;
        b onBackPressedDispatcher2;
        int i2 = this.a;
        NovelControlPanelFragment novelControlPanelFragment = this.b;
        switch (i2) {
            case 0:
                return new xc(novelControlPanelFragment.getViewLifecycleOwner());
            case 1:
                return new v97(novelControlPanelFragment);
            case 2:
                FragmentActivity activity = novelControlPanelFragment.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.d();
                }
                return Unit.a;
            case 3:
                Object value = novelControlPanelFragment.A().b0.getValue();
                value.getClass();
                novelControlPanelFragment.A().K(!((Boolean) value).booleanValue(), new r97(4));
                return Unit.a;
            case 4:
                Object value2 = novelControlPanelFragment.A().b0.getValue();
                value2.getClass();
                novelControlPanelFragment.A().K(((Boolean) value2).booleanValue(), new r97(3));
                return Unit.a;
            case 5:
                ds5 viewLifecycleOwner = novelControlPanelFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                w childFragmentManager = novelControlPanelFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                qhc.V(viewLifecycleOwner, childFragmentManager, novelControlPanelFragment.A().S(), novelControlPanelFragment.A().T(), CatalogOpenType.READ);
                c cVar = lt8.a;
                String strS = novelControlPanelFragment.A().S();
                String strT = novelControlPanelFragment.A().T();
                int iV = novelControlPanelFragment.A().V();
                BookChapterEntity bookChapterEntityK = novelControlPanelFragment.A().k();
                c.J0(cVar, "chap_play_scene", "novel_reader", "list_click", strS, strT, iV, (bookChapterEntityK == null || bookChapterEntityK.getLock_status() != 2) ? 0 : 1, novelControlPanelFragment.A().W(), "novel_reader", null, 0, null, 0, null, 0, 32256);
                return Unit.a;
            case 6:
                NovelControlPanelFragment novelControlPanelFragment2 = this.b;
                BookChapterEntity bookChapterEntityK2 = novelControlPanelFragment2.A().k();
                if (bookChapterEntityK2 != null) {
                    if (bookChapterEntityK2.is_collect() == 1) {
                        bookChapterEntityK2.set_collect(0);
                        bookChapterEntityK2.setCollect_num(bookChapterEntityK2.getCollect_num() - 1);
                    } else {
                        bookChapterEntityK2.set_collect(1);
                        bookChapterEntityK2.setCollect_num(bookChapterEntityK2.getCollect_num() + 1);
                    }
                    novelControlPanelFragment2.w(true);
                    com.crazymaple.reelshort.novel.read.activity.c cVarA = novelControlPanelFragment2.A();
                    boolean z = bookChapterEntityK2.is_collect() == 1;
                    long collect_num = bookChapterEntityK2.getCollect_num();
                    BookChapterEntity bookChapterEntityK3 = cVarA.k();
                    if (bookChapterEntityK3 != null) {
                        CollectBookEntity collectBookEntity = new CollectBookEntity();
                        collectBookEntity.setKey(CollectRepository.INSTANCE.getInstance().getKey(bookChapterEntityK3.getBook_id()));
                        collectBookEntity.setBookId(bookChapterEntityK3.getBook_id());
                        collectBookEntity.setBookType(4);
                        collectBookEntity.setTBookId(bookChapterEntityK3.getT_book_id());
                        collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                        collectBookEntity.setBookTitle(bookChapterEntityK3.getBook_title());
                        collectBookEntity.setBookPic(bookChapterEntityK3.getBook_pic());
                        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                        collectBookEntity.setIsSyncNetwork(false);
                        boolean z2 = z;
                        a.b(collectBookEntity, z2, cVarA.T(), cVarA.V(), "chap_play_scene", "novel_reader", novelControlPanelFragment2, 0, -1, "player_tool", cVarA.l, cVarA.k, 640);
                        for (Map.Entry entry : cVarA.Q(cVarA.S()).entrySet()) {
                            ((BookChapterEntity) entry.getValue()).set_collect(z2 ? 1 : 0);
                            ((BookChapterEntity) entry.getValue()).setCollect_num(collect_num);
                        }
                    }
                }
                return Unit.a;
            case 7:
                BookChapterEntity bookChapterEntityK4 = novelControlPanelFragment.A().k();
                if (bookChapterEntityK4 != null && bookChapterEntityK4.getIsDbData()) {
                    return Unit.a;
                }
                BookChapterEntity bookChapterEntityK5 = novelControlPanelFragment.A().k();
                if (bookChapterEntityK5 != null) {
                    if (bookChapterEntityK5.is_like() == 1) {
                        bookChapterEntityK5.set_like(0);
                        bookChapterEntityK5.setLike_num(bookChapterEntityK5.getLike_num() - 1);
                    } else {
                        bookChapterEntityK5.set_like(1);
                        bookChapterEntityK5.setLike_num(bookChapterEntityK5.getLike_num() + 1);
                    }
                    novelControlPanelFragment.w(false);
                    novelControlPanelFragment.A().n0(bookChapterEntityK5.is_like() == 1, new t97(0, bookChapterEntityK5, novelControlPanelFragment));
                }
                return Unit.a;
            case 8:
                w parentFragmentManager = novelControlPanelFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                BookChapterEntity bookChapterEntityK6 = novelControlPanelFragment.A().k();
                if (bookChapterEntityK6 == null || (share_text = bookChapterEntityK6.getShare_text()) == null) {
                    share_text = "";
                }
                BookChapterEntity bookChapterEntityK7 = novelControlPanelFragment.A().k();
                if (bookChapterEntityK7 == null || (book_share_url = bookChapterEntityK7.getBook_share_url()) == null) {
                    book_share_url = "";
                }
                com.newleaf.app.android.victor.share.ui.a.c(parentFragmentManager, share_text, book_share_url, new c35(28), false, new p97(novelControlPanelFragment, 7));
                return Unit.a;
            case 9:
                ReadSettingDialog readSettingDialog = new ReadSettingDialog();
                w parentFragmentManager2 = novelControlPanelFragment.getParentFragmentManager();
                parentFragmentManager2.getClass();
                readSettingDialog.x(parentFragmentManager2);
                readSettingDialog.j = new q97(novelControlPanelFragment, 11);
                novelControlPanelFragment.A().W.setValue(Boolean.FALSE);
                return Unit.a;
            case 10:
                ConstraintLayout constraintLayout = ((e14) novelControlPanelFragment.k()).r;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                View view = ((e14) novelControlPanelFragment.k()).F.d;
                view.getClass();
                view.setVisibility(8);
                return Unit.a;
            case 11:
                Context context = novelControlPanelFragment.getContext();
                AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
                    u8b.j(window, true);
                }
                return Unit.a;
            case 12:
                novelControlPanelFragment.C();
                FragmentActivity activity2 = novelControlPanelFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                novelControlPanelFragment.o = null;
                return Unit.a;
            default:
                FragmentActivity activity3 = novelControlPanelFragment.getActivity();
                if (activity3 != null && (onBackPressedDispatcher2 = activity3.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher2.d();
                }
                return Unit.a;
        }
    }
}
