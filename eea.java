package defpackage;

import android.app.Activity;
import android.content.Context;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class eea implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fea b;

    public /* synthetic */ eea(fea feaVar, int i2) {
        this.a = i2;
        this.b = feaVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String book_id;
        String chapter_id;
        String book_id2;
        String chapter_id2;
        int i2 = this.a;
        String str = "";
        fea feaVar = this.b;
        switch (i2) {
            case 0:
                int i3 = EarnRewardsActivity.H;
                Context context = feaVar.d;
                context.getClass();
                mf9.p((Activity) context, "player", 12);
                c cVar = lt8.a;
                BaseEpisodeEntity baseEpisodeEntity = feaVar.f2766h;
                if (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) {
                    book_id = "";
                }
                Pair pair = new Pair("_story_id", book_id);
                if (baseEpisodeEntity != null && (chapter_id = baseEpisodeEntity.getChapter_id()) != null) {
                    str = chapter_id;
                }
                c.i0(cVar, "click", "story_to_earn_reward_popup", "chap_play_scene", "player", c94.H(b.g(pair, new Pair("_chap_id", str), new Pair("_chap_order_id", String.valueOf(baseEpisodeEntity != null ? baseEpisodeEntity.getSerial_number() : 1)))), 32);
                Function0 function0 = feaVar.j;
                if (function0 != null) {
                    function0.invoke();
                }
                feaVar.dismiss();
                break;
            default:
                c cVar2 = lt8.a;
                BaseEpisodeEntity baseEpisodeEntity2 = feaVar.f2766h;
                if (baseEpisodeEntity2 == null || (book_id2 = baseEpisodeEntity2.getBook_id()) == null) {
                    book_id2 = "";
                }
                Pair pair2 = new Pair("_story_id", book_id2);
                if (baseEpisodeEntity2 != null && (chapter_id2 = baseEpisodeEntity2.getChapter_id()) != null) {
                    str = chapter_id2;
                }
                c.i0(cVar2, "close", "story_to_earn_reward_popup", "chap_play_scene", "player", c94.H(b.g(pair2, new Pair("_chap_id", str), new Pair("_chap_order_id", String.valueOf(baseEpisodeEntity2 != null ? baseEpisodeEntity2.getSerial_number() : 1)))), 32);
                feaVar.dismiss();
                Function0 function1 = feaVar.f2767i;
                if (function1 != null) {
                    function1.invoke();
                } else {
                    Context context2 = feaVar.d;
                    context2.getClass();
                    ((Activity) context2).finish();
                }
                break;
        }
        return Unit.a;
    }
}
