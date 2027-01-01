package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i5b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;
    public final /* synthetic */ k5b c;

    public /* synthetic */ i5b(k5b k5bVar, l lVar) {
        this.a = 4;
        this.c = k5bVar;
        this.b = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<Cast> arrayList;
        x19 x19VarG0;
        String host;
        Intent intent;
        int i2 = this.a;
        int i3 = 0;
        k5b k5bVar = this.c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                l5b l5bVar = k5bVar.q;
                int bindingAdapterPosition = l5bVar != null ? l5bVar.getBindingAdapterPosition() : -1;
                if (bindingAdapterPosition != -1) {
                    lVar.k.j0(bindingAdapterPosition, true);
                }
                break;
            case 1:
                EpisodeEntity episodeEntity = k5bVar.m;
                if (episodeEntity != null) {
                    Context context = lVar.j;
                    context.getClass();
                    ((AppCompatActivity) context).setRequestedOrientation(0);
                    String book_id = episodeEntity.getBook_id();
                    String chapter_id = episodeEntity.getChapter_id();
                    int serial_number = episodeEntity.getSerial_number();
                    chapter_id.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("_scene_name", "chap_play_scene");
                    linkedHashMap.put("_page_name", "player");
                    linkedHashMap.put("_action", "click");
                    linkedHashMap.put("_story_id", book_id);
                    yz0.t(linkedHashMap, "_chap_id", chapter_id, serial_number, "_chap_order_id");
                    lt8.a.I("m_custom_event", "full_screen_entry_click", linkedHashMap);
                }
                break;
            case 2:
                h hVar = lVar.k;
                PlayletEntity playletEntity = hVar.E;
                if (playletEntity != null) {
                    List<Cast> cast = playletEntity.getCast();
                    Cast cast2 = cast != null ? (Cast) CollectionsKt.firstOrNull(cast) : null;
                    if (cast2 != null) {
                        c cVar = lt8.a;
                        String book_id2 = playletEntity.getBook_id();
                        String actor_id = cast2.getActor_id();
                        String str = actor_id == null ? "" : actor_id;
                        String actor_name = cast2.getActor_name();
                        c.J(1, 128, cVar, "player", "book_intro", book_id2, str, actor_name == null ? "" : actor_name, "chap_play_scene");
                        LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                        PlayletEntity playletEntity2 = hVar.E;
                        if (playletEntity2 != null) {
                            playletEntity2.setCurEpisodeEntity(hVar.F);
                        }
                        Context context2 = k5bVar.l.d.getContext();
                        context2.getClass();
                        w supportFragmentManager = ((AppCompatActivity) context2).getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        String str2 = hVar.B1;
                        String actor_id2 = cast2.getActor_id();
                        PlayletEntity playletEntity3 = hVar.E;
                        if (playletEntity3 == null || (arrayList = playletEntity3.getCast()) == null) {
                            arrayList = new ArrayList<>();
                        }
                        k5bVar.r = mq5.W(supportFragmentManager, str2, "chap_play_scene", "player", actor_id2, arrayList, hVar.E, 1, hVar.x1, new h5b(k5bVar, i3));
                    }
                }
                break;
            case 3:
                h hVar2 = lVar.k;
                PlayletEntity playletEntity4 = hVar2.E;
                if (playletEntity4 != null) {
                    List<TagBean> tag_list = playletEntity4.getTag_list();
                    TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
                    if (tagBean != null) {
                        c cVar2 = lt8.a;
                        String book_id3 = playletEntity4.getBook_id();
                        String tagId = tagBean.getTagId();
                        String str3 = tagId == null ? "" : tagId;
                        String tagName = tagBean.getTagName();
                        c.a1(cVar2, "player", "book_intro", book_id3, str3, tagName == null ? "" : tagName, 1, null, "chap_play_scene", 64);
                        LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                        PlayletEntity playletEntity5 = hVar2.E;
                        if (playletEntity5 != null) {
                            playletEntity5.setCurEpisodeEntity(hVar2.F);
                        }
                        Context context3 = k5bVar.l.d.getContext();
                        context3.getClass();
                        w supportFragmentManager2 = ((AppCompatActivity) context3).getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        n39.H(supportFragmentManager2, hVar2.B1, "chap_play_scene", "player", tagBean, hVar2.E, 5, 1, new tka(23));
                    }
                }
                break;
            case 4:
                if (!ji1.t()) {
                    h hVar3 = k5bVar.n;
                    if (hVar3 != null && (x19VarG0 = hVar3.G0()) != null) {
                        lVar.t.b.R.s("VideoMultipleAdapter2.rstvEntryClick");
                        k5bVar.L("click");
                        Context context4 = k5bVar.a;
                        String str4 = x19VarG0.c;
                        context4.getClass();
                        if (!StringsKt.V(str4)) {
                            Uri uri = Uri.parse(str4);
                            if (Intrinsics.b(uri.getScheme(), "https") && (host = uri.getHost()) != null && !StringsKt.V(host)) {
                                try {
                                    context4.getPackageManager().getPackageInfo("com.reelshortllc.app.android.victor", 0);
                                    intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("rsllctv").authority("rs-guidance").path("/open").appendQueryParameter("tv_guidance_link", str4).build()).setPackage("com.reelshortllc.app.android.victor");
                                } catch (PackageManager.NameNotFoundException unused) {
                                    intent = new Intent("android.intent.action.VIEW", uri);
                                }
                                intent.getClass();
                                try {
                                    context4.startActivity(intent.addFlags(268435456));
                                    break;
                                } catch (ActivityNotFoundException | SecurityException unused2) {
                                }
                            }
                        }
                    }
                }
                break;
            case 5:
                lVar.e(k5bVar);
                break;
            case 6:
                lVar.e(k5bVar);
                break;
            case 7:
                lVar.d(k5bVar);
                break;
            default:
                lVar.d(k5bVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ i5b(l lVar, k5b k5bVar, int i2) {
        this.a = i2;
        this.b = lVar;
        this.c = k5bVar;
    }
}
