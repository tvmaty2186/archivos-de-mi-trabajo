package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.report.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class te3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExitPlayRetainDialog b;

    public /* synthetic */ te3(ExitPlayRetainDialog exitPlayRetainDialog, int i2) {
        this.a = i2;
        this.b = exitPlayRetainDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        wi wiVarB;
        String chapter_id;
        String book_id;
        int i2 = this.a;
        ExitPlayRetainDialog exitPlayRetainDialog = this.b;
        switch (i2) {
            case 0:
                Context context = exitPlayRetainDialog.getContext();
                if (context == null) {
                    return null;
                }
                wi wiVar = new wi(context);
                wiVar.c(Controller.RECOMMEND);
                wiVar.o = context;
                return wiVar;
            case 1:
                exitPlayRetainDialog.C("watch_click");
                return Unit.a;
            case 2:
                BaseEpisodeEntity baseEpisodeEntity = exitPlayRetainDialog.p;
                String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                BaseEpisodeEntity baseEpisodeEntity2 = exitPlayRetainDialog.p;
                String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                BaseEpisodeEntity baseEpisodeEntity3 = exitPlayRetainDialog.p;
                a.a("exit", "", str, str2, baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0, 2, 0);
                if (exitPlayRetainDialog.m != null && (wiVarB = exitPlayRetainDialog.B()) != null) {
                    wiVarB.z();
                }
                exitPlayRetainDialog.dismissAllowingStateLoss();
                FragmentActivity activity = exitPlayRetainDialog.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 3:
                exitPlayRetainDialog.C("watch_click");
                return Unit.a;
            default:
                wi wiVarB2 = exitPlayRetainDialog.B();
                if (wiVarB2 != null) {
                    wiVarB2.o();
                }
                return Unit.a;
        }
    }
}
