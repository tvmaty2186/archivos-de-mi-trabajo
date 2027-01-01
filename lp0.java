package defpackage;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.react.uimanager.ViewManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.opening.h;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import com.newleaf.app.android.victor.share.ui.a;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lp0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lp0(int i2, Object obj, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String book_id;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        String chapter_id;
        EpisodeEntity episodeEntity3;
        int i2 = this.a;
        int serial_number = 0;
        String str = "";
        int i3 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ue3 ue3Var = ((np0) obj).j;
                if (ue3Var != null) {
                    ue3Var.invoke(Integer.valueOf(i3));
                }
                return Unit.a;
            case 1:
                ExpandTextView2 expandTextView2 = (ExpandTextView2) obj;
                int i4 = expandTextView2.l;
                if (i4 <= 0 || i3 <= i4) {
                    expandTextView2.l();
                    Function1 function1 = expandTextView2.clickExpandAction;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                } else {
                    if (expandTextView2.q) {
                        expandTextView2.l();
                        Function1 function2 = expandTextView2.clickExpandAction;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE);
                        }
                    }
                    Function1 function3 = expandTextView2.clickExpandMaxLimitLinesAction;
                    if (function3 != null) {
                        function3.invoke(Integer.valueOf(i3));
                    }
                }
                return Unit.a;
            case 2:
                LiveEventBus.get("interact_catalogue_select").post(Integer.valueOf(i3));
                q05 q05Var = ((InteractCatalogFragment) obj).g;
                if (q05Var != null) {
                    q05Var.invoke();
                }
                return Unit.a;
            case 3:
                HallBookBean hallBookBean = (HallBookBean) obj;
                String book_share_url = hallBookBean.getBook_share_url();
                if (book_share_url != null && book_share_url.length() != 0) {
                    Activity activityD = os6.a.d();
                    AppCompatActivity appCompatActivity = activityD instanceof AppCompatActivity ? (AppCompatActivity) activityD : null;
                    if (appCompatActivity != null) {
                        String share_text = hallBookBean.getShare_text();
                        if (share_text == null) {
                            share_text = "";
                        }
                        String book_share_url2 = hallBookBean.getBook_share_url();
                        a.a(appCompatActivity, share_text, book_share_url2 != null ? book_share_url2 : "", null, new mw3(hallBookBean, i3, 2));
                    }
                }
                return Unit.a;
            case 4:
                h hVar = (h) obj;
                if (i3 != hVar.v) {
                    return Unit.a;
                }
                hVar.j = true;
                hVar.a();
                return Unit.a;
            case 5:
                com.newleaf.app.android.victor.player.dialog.a aVar = (com.newleaf.app.android.victor.player.dialog.a) obj;
                PlayerContainerView2 playerContainerView2 = aVar.d;
                com.newleaf.app.android.victor.player.view.h hVar2 = aVar.b;
                playerContainerView2.setSwitchQualityType(1);
                aVar.d.h1(i3);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_action", "click");
                linkedHashMap.put("_scene_name", "chap_play_scene");
                linkedHashMap.put("_page_name", "player");
                if (hVar2 == null || (episodeEntity3 = hVar2.F) == null || (book_id = episodeEntity3.getBook_id()) == null) {
                    book_id = "";
                }
                linkedHashMap.put("_story_id", book_id);
                if (hVar2 != null && (episodeEntity2 = hVar2.F) != null && (chapter_id = episodeEntity2.getChapter_id()) != null) {
                    str = chapter_id;
                }
                linkedHashMap.put("_chap_id", str);
                if (hVar2 != null && (episodeEntity = hVar2.F) != null) {
                    serial_number = episodeEntity.getSerial_number();
                }
                linkedHashMap.put("_chap_order_id", Integer.valueOf(serial_number));
                lt8.a.I("m_custom_event", "lower_clarity_tip_click", linkedHashMap);
                aVar.k = null;
                return Unit.a;
            case 6:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) obj;
                playerContainerFragment.K().d = true;
                ((sx7) playerContainerFragment.l()).f4153h = "";
                playerContainerFragment.J().g.setValue(0L);
                playerContainerFragment.A(i3);
                return Unit.a;
            case 7:
                we3 we3Var = ((no8) obj).l;
                if (we3Var != null) {
                    we3Var.invoke(Integer.valueOf(i3));
                }
                return Unit.a;
            case 8:
                return Integer.valueOf(((SameTagDialog) obj).y(i3));
            case 9:
                SerialBeforeCompleteView serialBeforeCompleteView = (SerialBeforeCompleteView) obj;
                if (i3 == serialBeforeCompleteView.f2252i && serialBeforeCompleteView.isShown()) {
                    if (!serialBeforeCompleteView.j) {
                        serialBeforeCompleteView.j = true;
                        rea.g(R.string.serial_reminder_enabled_toast);
                    }
                    serialBeforeCompleteView.h();
                }
                return Unit.a;
            default:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                while (serial_number < size) {
                    Object obj2 = arrayList.get(serial_number);
                    serial_number++;
                    ((ViewManager) obj2).onSurfaceStopped(i3);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ lp0(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }
}
