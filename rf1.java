package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rf1 extends vd7 {
    public final /* synthetic */ ComicControlPanelFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(ComicControlPanelFragment comicControlPanelFragment) {
        super(true);
        this.d = comicControlPanelFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        kp0 kp0Var;
        String book_id;
        String chapter_id;
        String volume_id;
        String book_id2;
        String chapter_id2;
        String volume_id2;
        ComicControlPanelFragment comicControlPanelFragment = this.d;
        BookChapterEntity bookChapterEntityK = comicControlPanelFragment.y().k();
        String str = "";
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            BookChapterEntity bookChapterEntity = comicControlPanelFragment.y().F;
            if (bookChapterEntity == null || (book_id = bookChapterEntity.getBook_id()) == null) {
                book_id = "";
            }
            BookChapterEntity bookChapterEntity2 = comicControlPanelFragment.y().F;
            if (bookChapterEntity2 == null || (chapter_id = bookChapterEntity2.getChapter_id()) == null) {
                chapter_id = "";
            }
            BookChapterEntity bookChapterEntity3 = comicControlPanelFragment.y().F;
            if (bookChapterEntity3 != null && (volume_id = bookChapterEntity3.getVolume_id()) != null) {
                str = volume_id;
            }
            BookChapterEntity bookChapterEntity4 = comicControlPanelFragment.y().F;
            kp0Var = new kp0(book_id, chapter_id, str, bookChapterEntity4 != null ? bookChapterEntity4.getSequence() : 0);
        } else {
            BookChapterEntity bookChapterEntityK2 = comicControlPanelFragment.y().k();
            if (bookChapterEntityK2 == null || (book_id2 = bookChapterEntityK2.getBook_id()) == null) {
                book_id2 = "";
            }
            BookChapterEntity bookChapterEntityK3 = comicControlPanelFragment.y().k();
            if (bookChapterEntityK3 == null || (chapter_id2 = bookChapterEntityK3.getChapter_id()) == null) {
                chapter_id2 = "";
            }
            BookChapterEntity bookChapterEntityK4 = comicControlPanelFragment.y().k();
            if (bookChapterEntityK4 != null && (volume_id2 = bookChapterEntityK4.getVolume_id()) != null) {
                str = volume_id2;
            }
            BookChapterEntity bookChapterEntityK5 = comicControlPanelFragment.y().k();
            kp0Var = new kp0(book_id2, chapter_id2, str, bookChapterEntityK5 != null ? bookChapterEntityK5.getSequence() : 0);
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_COMIC_READER).post(kp0Var);
        FragmentActivity activity = comicControlPanelFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
