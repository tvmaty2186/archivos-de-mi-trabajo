package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayerPlaylistInfo;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h5b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k5b b;

    public /* synthetic */ h5b(k5b k5bVar, int i2) {
        this.a = i2;
        this.b = k5bVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        mr6 mr6Var;
        PlayerPlaylistInfo playerPlaylistInfo;
        x19 x19VarG0;
        int i2 = this.a;
        k5b k5bVar = this.b;
        switch (i2) {
            case 0:
                k5bVar.r = null;
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                break;
            case 1:
                h hVar = k5bVar.n;
                if (hVar != null && (mr6Var = hVar.g) != null && (playerPlaylistInfo = (PlayerPlaylistInfo) mr6Var.getValue()) != null) {
                    String playlistId = playerPlaylistInfo.getPlaylistId();
                    if (playlistId != null) {
                        if (StringsKt.V(playlistId)) {
                            playlistId = null;
                        }
                        if (playlistId != null) {
                            h hVar2 = k5bVar.n;
                            if (hVar2 != null) {
                                c cVar = lt8.a;
                                EpisodeEntity episodeEntity = k5bVar.m;
                                String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
                                EpisodeEntity episodeEntity2 = k5bVar.m;
                                String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
                                EpisodeEntity episodeEntity3 = k5bVar.m;
                                cVar.R("chap_play_scene", "player_watch_list", book_id, chapter_id, episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null, hVar2.I, hVar2.F1);
                                int i3 = PlantGrassSeriesDetailActivity.G;
                                Context context = k5bVar.l.d.getContext();
                                context.getClass();
                                ol4.B(context, "player", 0, playlistId);
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                k5b k5bVar2 = this.b;
                dz7 dz7Var = k5bVar2.l;
                h hVar3 = k5bVar2.n;
                if (hVar3 != null && (x19VarG0 = hVar3.G0()) != null && k5bVar2.s == null) {
                    int width = dz7Var.F.getWidth();
                    int width2 = dz7Var.A.getWidth();
                    k5bVar2.s = x19VarG0.b;
                    if (hVar3.G0() != null) {
                        h.h2.setValue(Boolean.TRUE);
                    }
                    dz7Var.I.animate().alpha(0.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).withEndAction(new mea(width2, k5bVar2, hVar3, width, 1)).start();
                }
                break;
            default:
                dz7 dz7Var2 = k5bVar.l;
                LinearLayout linearLayout = dz7Var2.z;
                TextView textView = dz7Var2.O;
                int width3 = linearLayout.getWidth();
                if (width3 > 0) {
                    TextPaint paint = textView.getPaint();
                    CharSequence text = textView.getText();
                    String string = text != null ? text.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    int iMeasureText = (int) (paint.measureText(string) + 0.5f);
                    TextView textView2 = dz7Var2.P;
                    int iE = (width3 - iMeasureText) - goa.e(16.0f);
                    textView2.setMaxWidth(iE >= 0 ? iE : 0);
                }
                break;
        }
        return Unit.a;
    }
}
