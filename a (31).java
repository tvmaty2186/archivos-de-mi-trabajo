package net;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.AutoCollectionCfg;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import defpackage.ds5;
import defpackage.f89;
import defpackage.g58;
import defpackage.ji1;
import defpackage.m2b;
import defpackage.os6;
import defpackage.qc9;
import defpackage.qr5;
import defpackage.qy9;
import defpackage.rea;
import defpackage.rs7;
import defpackage.xxa;
import defpackage.yt9;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r5 == r8) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        if (r5 == r8) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(net.a r5, boolean r6, java.lang.String r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.a.a(net.a, boolean, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static void b(CollectBookEntity collectBookEntity, boolean z, String str, int i2, String str2, String str3, ds5 ds5Var, int i3, int i4, String str4, String str5, String str6, int i5) {
        qr5 lifecycle;
        int i6 = 0;
        int i7 = (i5 & 128) != 0 ? 0 : i3;
        int i8 = (i5 & 256) != 0 ? 0 : i4;
        String str7 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str5;
        String str8 = (i5 & 4096) != 0 ? "" : str6;
        collectBookEntity.getClass();
        str.getClass();
        str2.getClass();
        if (z) {
            if (i7 != 0) {
                rea.d(os6.a.d(), ji1.o(R.string.added_to_library), 2000, 49, i7, "showToastWithOffset");
            } else {
                rea.g(R.string.added_to_library);
            }
        }
        Lazy lazy = c.a;
        yt9 yt9VarC = c.c(null, z ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$1(null, null), new VictorApiUtils$addCollectBook$job$2(collectBookEntity, str, i2, z, str2, str3, i8, str4, str7, str8, null, null));
        if (ds5Var == null || (lifecycle = ds5Var.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new m2b(yt9VarC, i6));
    }

    public static void c(ds5 ds5Var, Function1 function1) {
        qr5 lifecycle;
        rs7 rs7Var = new rs7();
        rs7Var.a = false;
        rs7Var.b = "";
        rs7Var.c = "main_scene";
        rs7Var.d = "";
        rs7Var.e = 0;
        rs7Var.f = "";
        rs7Var.g = "";
        function1.invoke(rs7Var);
        String str = rs7Var.b;
        String string = StringsKt.x0(str != null ? str : "").toString();
        if (string.length() == 0) {
            return;
        }
        Lazy lazy = c.a;
        yt9 yt9VarC = c.c(null, rs7Var.a ? "api/ms/playlist/collect" : "api/ms/playlist/uncollect", new VictorApiUtils$addPlayListCollect$job$1(rs7Var, null), new VictorApiUtils$addPlayListCollect$job$2(rs7Var, string, ds5Var, null));
        if (ds5Var == null || (lifecycle = ds5Var.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new m2b(yt9VarC, 2));
    }

    public static void d(BaseEpisodeEntity baseEpisodeEntity, ds5 ds5Var, String str, String str2, String str3, String str4, Function1 function1) {
        baseEpisodeEntity.getClass();
        k kVar = k.k;
        AutoCollectionCfg auto_collection_cfg = kVar.r().getAuto_collection_cfg();
        if (auto_collection_cfg == null || !auto_collection_cfg.getAuto_collection_switch()) {
            return;
        }
        g gVar = g.a;
        String book_id = baseEpisodeEntity.getBook_id();
        book_id.getClass();
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        l lVar = xxa.a;
        if (g58Var.a("has_cancel_collect_book" + lVar.A() + book_id, false).booleanValue()) {
            return;
        }
        UserSysConfigInfo userSysConfigInfoT = kVar.t();
        if ((userSysConfigInfoT != null ? userSysConfigInfoT.getCollectCount() : 0) >= auto_collection_cfg.getUser_watch_depth_m() || baseEpisodeEntity.getSerial_number() < auto_collection_cfg.getUser_watch_depth_n()) {
            return;
        }
        CollectBookEntity collectBookEntity = new CollectBookEntity();
        CollectRepository companion = CollectRepository.INSTANCE.getInstance();
        String book_id2 = baseEpisodeEntity.getBook_id();
        Lazy lazy = qy9.a;
        if (book_id2 == null) {
            book_id2 = "";
        }
        collectBookEntity.setKey(companion.getKey(book_id2));
        collectBookEntity.setBookId(baseEpisodeEntity.getBook_id());
        collectBookEntity.setBookType(baseEpisodeEntity.getBook_type());
        collectBookEntity.setTBookId(baseEpisodeEntity.getT_book_id());
        collectBookEntity.setUserId(String.valueOf(lVar.z()));
        collectBookEntity.setBookTitle(str2 == null ? "" : str2);
        collectBookEntity.setBookPic(str3 != null ? str3 : "");
        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        collectBookEntity.setIsSyncNetwork(false);
        b(collectBookEntity, true, baseEpisodeEntity.getChapter_id(), baseEpisodeEntity.getSerial_number(), "chap_play_scene", "player", ds5Var, 0, baseEpisodeEntity.getVideo_type(), "auto_collect", str, str4, 640);
        function1.invoke(Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010b, code lost:
    
        if (r14.equals("story_detail") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
    
        if (r14.equals("genre") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0133, code lost:
    
        com.jeremyliao.liveeventbus.LiveEventBus.get(com.newleaf.app.android.victor.config.EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG).post("book_collect");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.a.e(java.lang.String):void");
    }

    public static void f(String str, boolean z) {
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return;
        }
        qc9.a.g(str, z);
        if (z) {
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD).post(str);
        } else {
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL).post(str);
        }
    }

    public static void g(String str, boolean z) {
        Object next;
        HallBookBean hallBookBean;
        str.getClass();
        Iterator it = SearchViewModel.A.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof f89) && Intrinsics.b(((f89) next).c.getBook_id(), str)) {
                break;
            }
        }
        if (next != null) {
            f89 f89Var = next instanceof f89 ? (f89) next : null;
            if (f89Var == null || (hallBookBean = f89Var.c) == null) {
                return;
            }
            hallBookBean.setCollect(z);
        }
    }
}
