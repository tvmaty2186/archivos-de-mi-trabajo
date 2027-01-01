package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.lottery.a;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class eta implements Function2 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ UnlockControlHelpView d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eta(UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity, boolean z, boolean z2) {
        this.d = unlockControlHelpView;
        this.e = episodeEntity;
        this.b = z;
        this.c = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PlayletEntity playletEntity;
        PlayletEntity playletEntity2;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        PlayletEntity playletEntity3;
        PlayletEntity playletEntity4;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        UnlockControlHelpView unlockControlHelpView = this.d;
        Object obj3 = this.e;
        boolean z = this.c;
        boolean z2 = this.b;
        switch (i2) {
            case 0:
                EpisodeEntity episodeEntity3 = (EpisodeEntity) obj3;
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i3 = UnlockControlHelpView.q;
                int serial_number = 0;
                if (iIntValue == 1 && !zBooleanValue) {
                    unlockControlHelpView.s(episodeEntity3, z2, false);
                } else if (z) {
                    Context context = unlockControlHelpView.getContext();
                    context.getClass();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                    h hVar = unlockControlHelpView.d;
                    Integer numValueOf = null;
                    String book_id = (hVar == null || (playletEntity4 = hVar.E) == null) ? null : playletEntity4.getBook_id();
                    String str = book_id == null ? "" : book_id;
                    h hVar2 = unlockControlHelpView.d;
                    String t_book_id = (hVar2 == null || (playletEntity3 = hVar2.E) == null) ? null : playletEntity3.getT_book_id();
                    String str2 = t_book_id == null ? "" : t_book_id;
                    h hVar3 = unlockControlHelpView.d;
                    String chapter_id = (hVar3 == null || (episodeEntity2 = hVar3.F) == null) ? null : episodeEntity2.getChapter_id();
                    String str3 = chapter_id == null ? "" : chapter_id;
                    h hVar4 = unlockControlHelpView.d;
                    if (hVar4 != null && (episodeEntity = hVar4.F) != null) {
                        serial_number = episodeEntity.getSerial_number();
                    }
                    int i4 = serial_number;
                    h hVar5 = unlockControlHelpView.d;
                    String str4 = hVar5 != null ? hVar5.R0 : null;
                    String str5 = str4 == null ? "" : str4;
                    String str6 = hVar5 != null ? hVar5.x1 : null;
                    Integer book_source = (hVar5 == null || (playletEntity2 = hVar5.E) == null) ? null : playletEntity2.getBook_source();
                    h hVar6 = unlockControlHelpView.d;
                    CopyOnWriteArrayList copyOnWriteArrayList = hVar6 != null ? hVar6.t : null;
                    if (hVar6 != null && (playletEntity = hVar6.E) != null) {
                        numValueOf = Integer.valueOf(playletEntity.getChapter_count());
                    }
                    a.f(appCompatActivity, str, str2, str3, i4, str5, str6, book_source, a.a(copyOnWriteArrayList, numValueOf), new cta(unlockControlHelpView, 5), new jta(unlockControlHelpView, episodeEntity3, z2));
                } else {
                    UnlockControlHelpView.t(unlockControlHelpView, episodeEntity3, z2, false, 12);
                }
                break;
            default:
                h hVar7 = (h) obj3;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i5 = UnlockControlHelpView.q;
                if (zBooleanValue2 || z2 || z) {
                    unlockControlHelpView.C();
                } else {
                    EpisodeEntity episodeEntity4 = hVar7.F;
                    if (episodeEntity4 == null || (advUnlock = episodeEntity4.getAdvUnlock()) == null || advUnlock.getAdv_chapters() <= 0 || advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                        unlockControlHelpView.v(hVar7);
                    } else {
                        AdUnlockGuidePopBean adUnlockPop = hVar7.l1.getAdUnlockPop();
                        if (adUnlockPop == null || !adUnlockPop.getPop_switch()) {
                            unlockControlHelpView.C();
                        } else {
                            unlockControlHelpView.u();
                            LiveEventBus.get("hide_new_unlock").post("");
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ eta(boolean z, boolean z2, h hVar, UnlockControlHelpView unlockControlHelpView) {
        this.b = z;
        this.c = z2;
        this.e = hVar;
        this.d = unlockControlHelpView;
    }
}
