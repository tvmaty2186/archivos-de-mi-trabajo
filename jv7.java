package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jv7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerFragment b;

    public /* synthetic */ jv7(PlayerContainerFragment playerContainerFragment, int i2) {
        this.a = i2;
        this.b = playerContainerFragment;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String t_book_id;
        String chapter_id;
        String book_id;
        InteractPlayletEntity interactPlayletEntity;
        InteractPlayletEntity interactPlayletEntity2;
        w supportFragmentManager;
        InteractCatalogDialog interactCatalogDialog;
        String t_book_id2;
        String chapter_id2;
        String book_id2;
        int i2 = this.a;
        int i3 = 4;
        PlayerContainerFragment playerContainerFragment = this.b;
        switch (i2) {
            case 0:
                if (playerContainerFragment.J().r != null) {
                    InteractEntity interactEntity = playerContainerFragment.J().s;
                    if (interactEntity == null || interactEntity.getIs_lock() != 1) {
                        PlayerMoreDialog playerMoreDialog = playerContainerFragment.x;
                        if (playerMoreDialog != null) {
                            playerMoreDialog.dismissAllowingStateLoss();
                        }
                        playerContainerFragment.L();
                        PlayerMoreDialog playerMoreDialog2 = new PlayerMoreDialog();
                        PlayerMoreDialog.A(playerMoreDialog2, 2, playerContainerFragment.L().e, TJAdUnitConstants.String.FALSE, 56);
                        playerContainerFragment.x = playerMoreDialog2;
                        InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                        interactPlayerControlView.getClass();
                        yn4.a(interactPlayerControlView, false, false, 4);
                        PlayerMoreDialog playerMoreDialog3 = playerContainerFragment.x;
                        if (playerMoreDialog3 != null) {
                            playerMoreDialog3.g = new jv7(playerContainerFragment, 6);
                            playerMoreDialog3.f2187h = new r55(29, playerContainerFragment, playerMoreDialog3);
                        }
                        if (playerMoreDialog3 != null) {
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            playerMoreDialog3.show(((FragmentActivity) context).getSupportFragmentManager(), "PlayerMenuDialog");
                        }
                        c cVar = lt8.a;
                        InteractEntity interactEntity2 = playerContainerFragment.J().s;
                        String str = (interactEntity2 == null || (book_id = interactEntity2.getBook_id()) == null) ? "" : book_id;
                        InteractEntity interactEntity3 = playerContainerFragment.J().s;
                        String str2 = (interactEntity3 == null || (chapter_id = interactEntity3.getChapter_id()) == null) ? "" : chapter_id;
                        InteractEntity interactEntity4 = playerContainerFragment.J().s;
                        int serial_number = interactEntity4 != null ? interactEntity4.getSerial_number() : 0;
                        InteractEntity interactEntity5 = playerContainerFragment.J().s;
                        String str3 = (interactEntity5 == null || (t_book_id = interactEntity5.getT_book_id()) == null) ? "" : t_book_id;
                        InteractEntity interactEntity6 = playerContainerFragment.J().s;
                        cVar.D0("open", "player", serial_number, "chap_play_scene", str, interactEntity6 != null ? Integer.valueOf(interactEntity6.getVideo_type()) : null, Integer.valueOf(playerContainerFragment.J().v), str2, str3);
                    } else {
                        playerContainerFragment.i0(false);
                    }
                }
                return Unit.a;
            case 1:
                InteractEntity interactEntity7 = playerContainerFragment.J().s;
                String chapter_id3 = interactEntity7 != null ? interactEntity7.getChapter_id() : null;
                if ((playerContainerFragment.J().s != null || chapter_id3 != null) && (((interactPlayletEntity = playerContainerFragment.J().r) == null || !interactPlayletEntity.getIsInstanceEntity()) && (interactPlayletEntity2 = playerContainerFragment.J().r) != null)) {
                    InteractCatalogDialog interactCatalogDialog2 = new InteractCatalogDialog();
                    interactCatalogDialog2.t = playerContainerFragment.J().I;
                    interactCatalogDialog2.u = new kv7(playerContainerFragment, i3);
                    interactCatalogDialog2.w = new jv7(playerContainerFragment, 5);
                    Bundle bundle = new Bundle();
                    bundle.putString("t_book_id", interactPlayletEntity2.getT_book_id());
                    bundle.putString("book_id", interactPlayletEntity2.getBook_id());
                    bundle.putString("book_name", interactPlayletEntity2.getBook_title());
                    bundle.putString("book_pic", interactPlayletEntity2.getBook_pic());
                    bundle.putLong("read_count", interactPlayletEntity2.getRead_count());
                    bundle.putBoolean("has_series_book", playerContainerFragment.J().D);
                    bundle.putString("series_id", playerContainerFragment.J().E);
                    bundle.putString("series_season_name", playerContainerFragment.J().F);
                    bundle.putSerializable("book_detail_series", playerContainerFragment.J().G);
                    bundle.putSerializable("book_related", new ArrayList(playerContainerFragment.J().H));
                    bundle.putInt("update_status", interactPlayletEntity2.getUpdate_status());
                    bundle.putString("update_time_text", interactPlayletEntity2.getUpdate_time_text());
                    if (chapter_id3 == null) {
                        InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
                        chapter_id3 = interactClipEntity != null ? interactClipEntity.getChapter_id() : null;
                    }
                    bundle.putString("chapter_id", chapter_id3);
                    CopyOnWriteArrayList copyOnWriteArrayList = playerContainerFragment.J().j;
                    copyOnWriteArrayList.getClass();
                    bundle.putSerializable("catalogList", copyOnWriteArrayList);
                    interactCatalogDialog2.setArguments(bundle);
                    playerContainerFragment.q = interactCatalogDialog2;
                    Context context2 = playerContainerFragment.getContext();
                    FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? (FragmentActivity) context2 : null;
                    if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (interactCatalogDialog = playerContainerFragment.q) != null) {
                        interactCatalogDialog.x(supportFragmentManager);
                    }
                }
                InteractEntity interactEntity8 = playerContainerFragment.J().s;
                if (interactEntity8 != null) {
                    c.J0(lt8.a, "chap_play_scene", "player", "list_click", interactEntity8.getBook_id(), interactEntity8.getChapter_id(), interactEntity8.getSerial_number(), interactEntity8.getIs_lock() == 1 ? 0 : 1, interactEntity8.getT_book_id(), null, null, 0, null, 0, null, 0, 32512);
                }
                return Unit.a;
            case 2:
                playerContainerFragment.U("pause_on");
                InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                interactPlayerControlView2.getClass();
                interactPlayerControlView2.m();
                return Unit.a;
            case 3:
                return new nj0(playerContainerFragment, playerContainerFragment.J());
            case 4:
                playerContainerFragment.R();
                return Unit.a;
            case 5:
                playerContainerFragment.T("title", false);
                return Unit.a;
            case 6:
                InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                interactPlayerControlView3.getClass();
                yn4.a(interactPlayerControlView3, false, true ^ playerContainerFragment.P(), 4);
                c cVar2 = lt8.a;
                InteractEntity interactEntity9 = playerContainerFragment.J().s;
                String str4 = (interactEntity9 == null || (book_id2 = interactEntity9.getBook_id()) == null) ? "" : book_id2;
                InteractEntity interactEntity10 = playerContainerFragment.J().s;
                String str5 = (interactEntity10 == null || (chapter_id2 = interactEntity10.getChapter_id()) == null) ? "" : chapter_id2;
                InteractEntity interactEntity11 = playerContainerFragment.J().s;
                int serial_number2 = interactEntity11 != null ? interactEntity11.getSerial_number() : 0;
                InteractEntity interactEntity12 = playerContainerFragment.J().s;
                String str6 = (interactEntity12 == null || (t_book_id2 = interactEntity12.getT_book_id()) == null) ? "" : t_book_id2;
                InteractEntity interactEntity13 = playerContainerFragment.J().s;
                cVar2.D0("close", "player", serial_number2, "chap_play_scene", str4, interactEntity13 != null ? Integer.valueOf(interactEntity13.getVideo_type()) : null, Integer.valueOf(playerContainerFragment.J().v), str5, str6);
                playerContainerFragment.x = null;
                return Unit.a;
            case 7:
                playerContainerFragment.R();
                return Unit.a;
            case 8:
                playerContainerFragment.K().d = true;
                ((sx7) playerContainerFragment.l()).k = true;
                ((r25) playerContainerFragment.k()).t.smoothScrollToPosition(((sx7) playerContainerFragment.l()).f4154i);
                return Unit.a;
            case 9:
                playerContainerFragment.R();
                return Unit.a;
            case 10:
                PlayerContainerFragment.h0(playerContainerFragment);
                return Unit.a;
            case 11:
                playerContainerFragment.E.onClick();
                return Unit.a;
            case 12:
                PlayerContainerFragment playerContainerFragment2 = (PlayerContainerFragment) playerContainerFragment.E.a;
                InteractEntity interactEntity14 = playerContainerFragment2.J().s;
                if (interactEntity14 == null || !interactEntity14.isComplete()) {
                    ((r25) playerContainerFragment2.k()).r.e();
                }
                return Unit.a;
            default:
                InteractPlayerControlView interactPlayerControlView4 = ((r25) playerContainerFragment.k()).r;
                interactPlayerControlView4.getClass();
                return interactPlayerControlView4;
        }
    }
}
