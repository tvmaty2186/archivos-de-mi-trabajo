package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.PreviewBook;
import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import com.newleaf.app.android.victor.common.vote.WinsBook;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment;
import com.newleaf.app.android.victor.notice.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rjb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VoteWinnerItemV2 b;
    public final /* synthetic */ VotePreviousWinsFragment c;
    public final /* synthetic */ rg5 d;

    public /* synthetic */ rjb(VoteWinnerItemV2 voteWinnerItemV2, rg5 rg5Var, VotePreviousWinsFragment votePreviousWinsFragment) {
        this.a = 3;
        this.b = voteWinnerItemV2;
        this.d = rg5Var;
        this.c = votePreviousWinsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String book_id;
        int i2;
        switch (this.a) {
            case 0:
                VoteWinnerItemV2 voteWinnerItemV2 = this.b;
                VotePreviousWinsFragment votePreviousWinsFragment = this.c;
                rg5 rg5Var = this.d;
                WinsBook win_book = voteWinnerItemV2.getWin_book();
                if (win_book != null && (book_id = win_book.getBook_id()) != null) {
                    i2 = votePreviousWinsFragment.v().p.getValue() != null ? 95208 : 95202;
                    Arguments arguments = votePreviousWinsFragment.v().f1943i;
                    int i3 = (arguments == null || !arguments.getIsHall()) ? i2 : 95204;
                    Context context = rg5Var.r.getContext();
                    context.getClass();
                    a.f(context, book_id, win_book.getBook_type(), null, null, lt8.a.a, false, i3, ji1.j(-1, i3, -1), win_book.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                break;
            case 1:
                VoteWinnerItemV2 voteWinnerItemV3 = this.b;
                VotePreviousWinsFragment votePreviousWinsFragment2 = this.c;
                rg5 rg5Var2 = this.d;
                PreviewBook next_season_book = voteWinnerItemV3.getNext_season_book();
                String book_id2 = next_season_book.getBook_id();
                if (book_id2 != null) {
                    i2 = votePreviousWinsFragment2.v().p.getValue() != null ? 95208 : 95202;
                    Arguments arguments2 = votePreviousWinsFragment2.v().f1943i;
                    int i4 = (arguments2 == null || !arguments2.getIsHall()) ? i2 : 95204;
                    Context context2 = rg5Var2.q.getContext();
                    context2.getClass();
                    a.f(context2, book_id2, next_season_book.getBook_type(), null, null, lt8.a.a, false, i4, ji1.j(-1, i4, -1), next_season_book.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                break;
            case 2:
                VoteWinnerItemV2 voteWinnerItemV4 = this.b;
                VotePreviousWinsFragment votePreviousWinsFragment3 = this.c;
                rg5 rg5Var3 = this.d;
                PreviewBook next_season_book2 = voteWinnerItemV4.getNext_season_book();
                String book_id3 = next_season_book2.getBook_id();
                if (book_id3 != null) {
                    i2 = votePreviousWinsFragment3.v().p.getValue() != null ? 95208 : 95202;
                    Arguments arguments3 = votePreviousWinsFragment3.v().f1943i;
                    int i5 = (arguments3 == null || !arguments3.getIsHall()) ? i2 : 95204;
                    Context context3 = rg5Var3.q.getContext();
                    context3.getClass();
                    a.f(context3, book_id3, next_season_book2.getBook_type(), null, null, lt8.a.a, false, i5, ji1.j(-1, i5, -1), next_season_book2.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                break;
            default:
                VoteWinnerItemV2 voteWinnerItemV5 = this.b;
                rg5 rg5Var4 = this.d;
                VotePreviousWinsFragment votePreviousWinsFragment4 = this.c;
                String book_id4 = voteWinnerItemV5.getNext_season_book().getBook_id();
                if (book_id4 != null) {
                    if (voteWinnerItemV5.getNext_season_book().getSet_remind() == 0) {
                        long online_at = voteWinnerItemV5.getNext_season_book().getOnline_at();
                        if (online_at <= 0) {
                            ((c) votePreviousWinsFragment4.f1939h.getValue()).p(book_id4, new sjb(rg5Var4, voteWinnerItemV5, 1));
                        } else if (System.currentTimeMillis() / 1000 > online_at) {
                            rea.j(rg5Var4.w.getContext().getString(R.string.book_already_online));
                        } else {
                            ((c) votePreviousWinsFragment4.f1939h.getValue()).k(book_id4, new sjb(rg5Var4, voteWinnerItemV5, 0));
                        }
                        p57.p("remind_click", "main_scene", lt8.a.a, book_id4, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32752);
                    } else if (voteWinnerItemV5.getNext_season_book().getSet_remind() == 1) {
                        fp4.a((c) votePreviousWinsFragment4.f1939h.getValue(), book_id4, null, new sjb(voteWinnerItemV5, rg5Var4), 2);
                        p57.p("cancel_remind_click", "main_scene", lt8.a.a, book_id4, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32752);
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rjb(VoteWinnerItemV2 voteWinnerItemV2, VotePreviousWinsFragment votePreviousWinsFragment, rg5 rg5Var, int i2) {
        this.a = i2;
        this.b = voteWinnerItemV2;
        this.c = votePreviousWinsFragment;
        this.d = rg5Var;
    }
}
