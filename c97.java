package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.crazymaple.reelshort.novel.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c97 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelBookDetailFragment b;

    public /* synthetic */ c97(NovelBookDetailFragment novelBookDetailFragment, int i2) {
        this.a = i2;
        this.b = novelBookDetailFragment;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BookCatalog bookCatalog;
        List<BookCatalog> chapterList;
        Object next;
        BookInfoEntity bookInfo;
        BookInfoEntity bookInfo2;
        int i2 = this.a;
        NovelBookDetailFragment novelBookDetailFragment = this.b;
        switch (i2) {
            case 0:
                ((a) novelBookDetailFragment.l()).D(true);
                return Unit.a;
            case 1:
                FragmentActivity activity = novelBookDetailFragment.getActivity();
                if (activity != null) {
                    a aVar = (a) novelBookDetailFragment.l();
                    BookDetailEntity bookDetailEntity = aVar.W;
                    String last_read_chapter_id = (bookDetailEntity == null || (bookInfo = bookDetailEntity.getBookInfo()) == null) ? null : bookInfo.getLast_read_chapter_id();
                    if (last_read_chapter_id == null || last_read_chapter_id.length() <= 0) {
                        last_read_chapter_id = null;
                    } else {
                        BookDetailEntity bookDetailEntity2 = aVar.W;
                        if (bookDetailEntity2 == null || (chapterList = bookDetailEntity2.getChapterList()) == null) {
                            bookCatalog = null;
                        } else {
                            Iterator<T> it = chapterList.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.b(((BookCatalog) next).getChapterId(), last_read_chapter_id));
                            bookCatalog = (BookCatalog) next;
                        }
                        if (bookCatalog == null || bookCatalog.getLockStatus() == 1) {
                            last_read_chapter_id = null;
                        }
                    }
                    int i3 = NovelActivity.E;
                    mf9.k(activity, "story_detail", ((a) novelBookDetailFragment.l()).g, (3976 & 8) != 0 ? null : last_read_chapter_id, ((a) novelBookDetailFragment.l()).j, ((a) novelBookDetailFragment.l()).k, ((a) novelBookDetailFragment.l()).l, (3976 & 128) != 0 ? -1 : ((a) novelBookDetailFragment.l()).p, (3976 & 256) != 0 ? -1 : ((a) novelBookDetailFragment.l()).q, (3976 & 512) != 0 ? "" : ((a) novelBookDetailFragment.l()).r, false, (3976 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : ((a) novelBookDetailFragment.l()).n);
                    c.S(lt8.a, "main_scene", "read", ((a) novelBookDetailFragment.l()).g, null, null, 0, 120);
                }
                return Unit.a;
            case 2:
                FragmentActivity activity2 = novelBookDetailFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.a;
            case 3:
                return new f97(novelBookDetailFragment);
            default:
                BookDetailEntity bookDetailEntity3 = ((a) novelBookDetailFragment.l()).W;
                if (bookDetailEntity3 != null && (bookInfo2 = bookDetailEntity3.getBookInfo()) != null) {
                    boolean z = bookInfo2.getIs_collect() == 0;
                    if (z) {
                        bookInfo2.setCollect(1);
                        bookInfo2.setCollectCount(bookInfo2.getCollect_count() + 1);
                    } else {
                        bookInfo2.setCollect(0);
                        bookInfo2.setCollectCount(bookInfo2.getCollect_count() - 1);
                    }
                    ImageView imageView = ((d14) novelBookDetailFragment.k()).v;
                    imageView.getClass();
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(((d14) novelBookDetailFragment.k()).d.getContext(), R.anim.baner_text_anim_click_in);
                    animationLoadAnimation.setDuration(120L);
                    animationLoadAnimation.setAnimationListener(new hr1(new ve1(novelBookDetailFragment, imageView, z, 5), 2));
                    imageView.startAnimation(animationLoadAnimation);
                    CollectBookEntity collectBookEntity = new CollectBookEntity();
                    CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                    String bookId = bookInfo2.getBookId();
                    Lazy lazy = qy9.a;
                    if (bookId == null) {
                        bookId = "";
                    }
                    collectBookEntity.setKey(companion.getKey(bookId));
                    collectBookEntity.setBookId(bookInfo2.getBookId());
                    collectBookEntity.setBookType(bookInfo2.getBook_type());
                    collectBookEntity.setTBookId(bookInfo2.getT_book_id());
                    collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                    collectBookEntity.setBookTitle(bookInfo2.getBook_title());
                    collectBookEntity.setBookPic(bookInfo2.getBook_pic());
                    collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                    collectBookEntity.setIsSyncNetwork(false);
                    ds5 viewLifecycleOwner = novelBookDetailFragment.getViewLifecycleOwner();
                    String strK = ((a) novelBookDetailFragment.l()).l;
                    if (strK == null) {
                        strK = ji1.k(-1, ((a) novelBookDetailFragment.l()).j, -1, "");
                    }
                    net.a.b(collectBookEntity, z, "", -1, "main_scene", "story_detail", viewLifecycleOwner, 0, -1, "story_detail", strK, ((a) novelBookDetailFragment.l()).k, 640);
                }
                return Unit.a;
        }
    }
}
