package defpackage;

import android.content.Context;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uz7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayingDetailFragment b;

    public /* synthetic */ uz7(PlayingDetailFragment playingDetailFragment, int i2) {
        this.a = i2;
        this.b = playingDetailFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        sp4 sp4Var;
        String chapter_id;
        int i2 = this.a;
        PlayingDetailFragment playingDetailFragment = this.b;
        switch (i2) {
            case 0:
                playingDetailFragment.f1994i = false;
                return Unit.a;
            case 1:
                sp4 sp4Var2 = ((k) playingDetailFragment.l()).l;
                if (sp4Var2 != null) {
                    return sp4Var2.getBookId();
                }
                return null;
            case 2:
                sp4 sp4Var3 = ((k) playingDetailFragment.l()).l;
                if (sp4Var3 != null) {
                    return sp4Var3.getBookId();
                }
                return null;
            case 3:
                sp4 sp4Var4 = ((k) playingDetailFragment.l()).l;
                if (sp4Var4 != null) {
                    return sp4Var4.getBookId();
                }
                return null;
            case 4:
                return ((k) playingDetailFragment.l()).l();
            case 5:
                return Integer.valueOf(((k) playingDetailFragment.l()).r);
            case 6:
                c cVar = lt8.a;
                sp4 sp4Var5 = ((k) playingDetailFragment.l()).l;
                cVar.Y0("show", sp4Var5 != null ? sp4Var5.getBookId() : null, null, ((k) playingDetailFragment.l()).l());
                return Unit.a;
            case 7:
                FragmentActivity activity = playingDetailFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 8:
                sp4 sp4Var6 = playingDetailFragment.f1993h;
                sp4 sp4Var7 = sp4Var6;
                if (sp4Var6 != null || (sp4Var = ((k) playingDetailFragment.l()).l) != null) {
                    sp4Var7 = sp4Var;
                    ?? r9 = sp4Var7.getIs_collect() == 0 ? 1 : 0;
                    sp4Var7.setCollect(r9);
                    int collect_count = sp4Var7.getCollect_count() + (r9 != 0 ? 1 : -1);
                    if (collect_count < 0) {
                        collect_count = 0;
                    }
                    sp4Var7.setCollectCount(collect_count);
                    if (r9 != 0) {
                        ImageView imageView = ((j14) playingDetailFragment.k()).t;
                        imageView.getClass();
                        lb0.p(imageView);
                    } else {
                        ImageView imageView2 = ((j14) playingDetailFragment.k()).t;
                        imageView2.getClass();
                        lb0.r(imageView2);
                    }
                    ((j14) playingDetailFragment.k()).v.setContentDescription(ji1.o(r9 != 0 ? R.string.description_un_collect : R.string.description_collect));
                    String strK = ji1.k(-1, ((k) playingDetailFragment.l()).o, -1, String.valueOf(((k) playingDetailFragment.l()).r));
                    CollectBookEntity collectBookEntity = new CollectBookEntity();
                    CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                    String bookId = sp4Var7.getBookId();
                    Lazy lazy = qy9.a;
                    if (bookId == null) {
                        bookId = "";
                    }
                    collectBookEntity.setKey(companion.getKey(bookId));
                    collectBookEntity.setBookId(sp4Var7.getBookId());
                    collectBookEntity.setBookType(sp4Var7.getBook_type());
                    collectBookEntity.setTBookId(sp4Var7.getT_book_id());
                    collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                    collectBookEntity.setBookTitle(sp4Var7.getBook_title());
                    collectBookEntity.setBookPic(sp4Var7.getBook_pic());
                    collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                    collectBookEntity.setIsSyncNetwork(false);
                    BaseEpisodeEntity curEpisodeEntity = sp4Var7.getCurEpisodeEntity();
                    String chapter_id2 = curEpisodeEntity != null ? curEpisodeEntity.getChapter_id() : null;
                    String str = chapter_id2 == null ? "" : chapter_id2;
                    String strL = ((k) playingDetailFragment.l()).l();
                    ds5 viewLifecycleOwner = playingDetailFragment.getViewLifecycleOwner();
                    BaseEpisodeEntity curEpisodeEntity2 = sp4Var7.getCurEpisodeEntity();
                    a.b(collectBookEntity, r9, str, -1, strL, "story_detail", viewLifecycleOwner, 0, curEpisodeEntity2 != null ? curEpisodeEntity2.getVideo_type() : 1, "story_detail", strK, ((k) playingDetailFragment.l()).s, 640);
                }
                sp4Var7 = sp4Var;
                return Unit.a;
            case 9:
                sp4 sp4Var8 = playingDetailFragment.f1993h;
                if (sp4Var8 != null || (sp4Var8 = ((k) playingDetailFragment.l()).l) != null) {
                    if (((k) playingDetailFragment.l()).u.length() > 0) {
                        c cVar2 = lt8.a;
                        String strL2 = ((k) playingDetailFragment.l()).l();
                        String bookId2 = sp4Var8.getBookId();
                        String str2 = bookId2 == null ? "" : bookId2;
                        BaseEpisodeEntity curEpisodeEntity3 = sp4Var8.getCurEpisodeEntity();
                        String str3 = (curEpisodeEntity3 == null || (chapter_id = curEpisodeEntity3.getChapter_id()) == null) ? "" : chapter_id;
                        BaseEpisodeEntity curEpisodeEntity4 = sp4Var8.getCurEpisodeEntity();
                        cVar2.e0((128 & 128) != 0 ? 0 : 3, curEpisodeEntity4 != null ? Integer.valueOf(curEpisodeEntity4.getSerial_number()) : null, "jump_player", strL2, "story_detail", str2, str3, ((k) playingDetailFragment.l()).u, (128 & 256) != 0 ? "" : "foryou");
                    }
                    String strK2 = ji1.k(-1, ((k) playingDetailFragment.l()).o, -1, String.valueOf(((k) playingDetailFragment.l()).r));
                    String bookId3 = sp4Var8.getBookId();
                    if (bookId3 != null) {
                        if (bookId3.length() <= 0) {
                            bookId3 = null;
                        }
                        if (bookId3 != null) {
                            LiveEventBus.get("event_resume_play_after_detail", String.class).post(bookId3);
                        }
                    }
                    Context context = playingDetailFragment.getContext();
                    if (context != null) {
                        String bookId4 = sp4Var8.getBookId();
                        int book_type = sp4Var8.getBook_type();
                        BaseEpisodeEntity curEpisodeEntity5 = sp4Var8.getCurEpisodeEntity();
                        com.newleaf.app.android.victor.common.a.f(context, bookId4, book_type, curEpisodeEntity5 != null ? curEpisodeEntity5.getChapter_id() : null, null, "story_detail", false, ((k) playingDetailFragment.l()).o, strK2, null, null, null, ((k) playingDetailFragment.l()).s, false, 0, 0, null, null, null, null, null, false, true, 268417112);
                    }
                }
                return Unit.a;
            default:
                ((k) playingDetailFragment.l()).k(true);
                return Unit.a;
        }
    }
}
