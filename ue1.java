package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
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
public final /* synthetic */ class ue1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicBookDetailFragment b;

    public /* synthetic */ ue1(ComicBookDetailFragment comicBookDetailFragment, int i2) {
        this.a = i2;
        this.b = comicBookDetailFragment;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BookInfoEntity bookInfo;
        BookCatalog bookCatalog;
        List<BookCatalog> chapterList;
        Object next;
        BookInfoEntity bookInfo2;
        int i2 = this.a;
        ComicBookDetailFragment comicBookDetailFragment = this.b;
        switch (i2) {
            case 0:
                BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                    int i3 = 0;
                    boolean z = bookInfo.getIs_collect() == 0;
                    if (z) {
                        bookInfo.setCollect(1);
                        bookInfo.setCollectCount(bookInfo.getCollect_count() + 1);
                    } else {
                        bookInfo.setCollect(0);
                        bookInfo.setCollectCount(bookInfo.getCollect_count() - 1);
                    }
                    ImageView imageView = ((cz3) comicBookDetailFragment.k()).v;
                    imageView.getClass();
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(((cz3) comicBookDetailFragment.k()).d.getContext(), R.anim.baner_text_anim_click_in);
                    animationLoadAnimation.setDuration(120L);
                    animationLoadAnimation.setAnimationListener(new hr1(new ve1(comicBookDetailFragment, imageView, z, i3), 2));
                    imageView.startAnimation(animationLoadAnimation);
                    CollectBookEntity collectBookEntity = new CollectBookEntity();
                    CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                    String bookId = bookInfo.getBookId();
                    Lazy lazy = qy9.a;
                    if (bookId == null) {
                        bookId = "";
                    }
                    collectBookEntity.setKey(companion.getKey(bookId));
                    collectBookEntity.setBookId(bookInfo.getBookId());
                    collectBookEntity.setBookType(bookInfo.getBook_type());
                    collectBookEntity.setTBookId(bookInfo.getT_book_id());
                    collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                    collectBookEntity.setBookTitle(bookInfo.getBook_title());
                    collectBookEntity.setBookPic(bookInfo.getBook_pic());
                    collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                    collectBookEntity.setIsSyncNetwork(false);
                    ds5 viewLifecycleOwner = comicBookDetailFragment.getViewLifecycleOwner();
                    String strK = ((a) comicBookDetailFragment.l()).l;
                    if (strK == null) {
                        strK = ji1.k(-1, ((a) comicBookDetailFragment.l()).j, -1, "");
                    }
                    net.a.b(collectBookEntity, z, "", -1, "main_scene", "story_detail", viewLifecycleOwner, 0, -1, "story_detail", strK, ((a) comicBookDetailFragment.l()).k, 640);
                }
                return Unit.a;
            case 1:
                FragmentActivity activity = comicBookDetailFragment.getActivity();
                if (activity != null) {
                    a aVar = (a) comicBookDetailFragment.l();
                    BookDetailEntity bookDetailEntity2 = aVar.W;
                    String last_read_chapter_id = (bookDetailEntity2 == null || (bookInfo2 = bookDetailEntity2.getBookInfo()) == null) ? null : bookInfo2.getLast_read_chapter_id();
                    if (last_read_chapter_id == null || last_read_chapter_id.length() <= 0) {
                        last_read_chapter_id = null;
                    } else {
                        BookDetailEntity bookDetailEntity3 = aVar.W;
                        if (bookDetailEntity3 == null || (chapterList = bookDetailEntity3.getChapterList()) == null) {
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
                    int i4 = ComicActivity.E;
                    jna.J(activity, "story_detail", ((a) comicBookDetailFragment.l()).g, last_read_chapter_id, ((a) comicBookDetailFragment.l()).j, ((a) comicBookDetailFragment.l()).k, ((a) comicBookDetailFragment.l()).l, ((a) comicBookDetailFragment.l()).p, ((a) comicBookDetailFragment.l()).q, ((a) comicBookDetailFragment.l()).r, false, ((a) comicBookDetailFragment.l()).n);
                }
                c.S(lt8.a, "main_scene", "read", ((a) comicBookDetailFragment.l()).g, null, null, 0, 120);
                return Unit.a;
            case 2:
                a.E((a) comicBookDetailFragment.l());
                return Unit.a;
            case 3:
                return new ye1(comicBookDetailFragment);
            default:
                FragmentActivity activity2 = comicBookDetailFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.a;
        }
    }
}
