package defpackage;

import android.media.MediaPlayer;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.ij0;
import defpackage.ki1;
import defpackage.lj0;
import defpackage.nj0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nj0 {
    public final ds5 a;
    public final a b;
    public com.newleaf.app.android.victor.interackPlayer.bgm.a c;
    public String d;
    public final Lazy e;
    public int f;
    public Pair g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3726i;

    public nj0(ds5 ds5Var, a aVar) {
        aVar.getClass();
        this.a = ds5Var;
        this.b = aVar;
        this.e = kotlin.a.b(new xc0(7));
        this.f = 24;
        aVar.g.observe(ds5Var, new f0(4, new b0(this, 24)));
        final int i2 = 0;
        LiveEventBus.get("interact_play_seek_to").observe(ds5Var, new jc7(this) { // from class: mj0
            public final /* synthetic */ nj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                nj0 nj0Var = this.b;
                switch (i3) {
                    case 0:
                        nj0Var.f3726i = true;
                        break;
                    case 1:
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = nj0Var.c;
                        if (aVar2 != null) {
                            if (!aVar2.isPlaying()) {
                                nj0Var.b();
                            } else {
                                try {
                                    aVar2.pause();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        break;
                    case 2:
                        InteractClipEntity interactClipEntity = nj0Var.b.t;
                        if (interactClipEntity != null && interactClipEntity.getIsLastClip() == 1 && !x05.b(interactClipEntity)) {
                            nj0Var.b();
                            break;
                        }
                        break;
                    default:
                        nj0Var.b();
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get("interact_play_pause").observe(ds5Var, new jc7(this) { // from class: mj0
            public final /* synthetic */ nj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                nj0 nj0Var = this.b;
                switch (i4) {
                    case 0:
                        nj0Var.f3726i = true;
                        break;
                    case 1:
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = nj0Var.c;
                        if (aVar2 != null) {
                            if (!aVar2.isPlaying()) {
                                nj0Var.b();
                            } else {
                                try {
                                    aVar2.pause();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        break;
                    case 2:
                        InteractClipEntity interactClipEntity = nj0Var.b.t;
                        if (interactClipEntity != null && interactClipEntity.getIsLastClip() == 1 && !x05.b(interactClipEntity)) {
                            nj0Var.b();
                            break;
                        }
                        break;
                    default:
                        nj0Var.b();
                        break;
                }
            }
        });
        LiveEventBus.get("interact_play_start").observe(ds5Var, new jc7() { // from class: com.newleaf.app.android.victor.interackPlayer.bgm.c
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                nj0 nj0Var = this.a;
                a aVar2 = nj0Var.c;
                if (aVar2 != null) {
                    ki1.C(androidx.lifecycle.b.a(nj0Var.a), null, null, new BgmPlayerManager$withResumed$1(nj0Var, new ij0(aVar2, 2), null), 3);
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get("interact_play_completed").observe(ds5Var, new jc7(this) { // from class: mj0
            public final /* synthetic */ nj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                nj0 nj0Var = this.b;
                switch (i5) {
                    case 0:
                        nj0Var.f3726i = true;
                        break;
                    case 1:
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = nj0Var.c;
                        if (aVar2 != null) {
                            if (!aVar2.isPlaying()) {
                                nj0Var.b();
                            } else {
                                try {
                                    aVar2.pause();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        break;
                    case 2:
                        InteractClipEntity interactClipEntity = nj0Var.b.t;
                        if (interactClipEntity != null && interactClipEntity.getIsLastClip() == 1 && !x05.b(interactClipEntity)) {
                            nj0Var.b();
                            break;
                        }
                        break;
                    default:
                        nj0Var.b();
                        break;
                }
            }
        });
        final int i5 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_SHOW_UNLOCK_PANEL_VIEW).observe(ds5Var, new jc7(this) { // from class: mj0
            public final /* synthetic */ nj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                nj0 nj0Var = this.b;
                switch (i6) {
                    case 0:
                        nj0Var.f3726i = true;
                        break;
                    case 1:
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = nj0Var.c;
                        if (aVar2 != null) {
                            if (!aVar2.isPlaying()) {
                                nj0Var.b();
                            } else {
                                try {
                                    aVar2.pause();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        break;
                    case 2:
                        InteractClipEntity interactClipEntity = nj0Var.b.t;
                        if (interactClipEntity != null && interactClipEntity.getIsLastClip() == 1 && !x05.b(interactClipEntity)) {
                            nj0Var.b();
                            break;
                        }
                        break;
                    default:
                        nj0Var.b();
                        break;
                }
            }
        });
        ds5Var.getLifecycle().a(new wc(this, i3));
    }

    public static void c(String str, String str2, String str3) {
        c.s(lt8.a, str, str3, "interact_bgm", null, null, 0, 0, null, null, cd1.k(str2), 504);
    }

    public final void a(a aVar, long j) {
        BgmEntity bgm;
        List arrayList;
        List list;
        BgmInfo bgmInfo;
        PlayInfo clipPlayInfo;
        String fps;
        InteractClipEntity interactClipEntity = aVar.t;
        this.f = (interactClipEntity == null || (clipPlayInfo = interactClipEntity.getClipPlayInfo()) == null || (fps = clipPlayInfo.getFps()) == null) ? 24 : Integer.parseInt(fps);
        InteractClipEntity interactClipEntity2 = aVar.t;
        interactClipEntity2.getClass();
        InteractEntity interactEntity = aVar.s;
        if (interactEntity != null && interactEntity.getIs_lock() == 1) {
            b();
            return;
        }
        if (!Intrinsics.b(this.f3725h, interactClipEntity2.getChapter_id())) {
            b();
        }
        this.f3725h = interactClipEntity2.getChapter_id();
        InteractClipEntity interactClipEntity3 = aVar.t;
        if (interactClipEntity3 == null || (bgm = interactClipEntity3.getBgm()) == null) {
            return;
        }
        Pair pair = this.g;
        String strI = do3.i(interactClipEntity2.getChapter_id(), interactClipEntity2.getClip_id());
        if (pair == null || !Intrinsics.b(pair.getFirst(), strI)) {
            List<BgmInfo> list2 = bgm.getList();
            if (list2 == null || (arrayList = CollectionsKt.i0(list2, new se7(6))) == null) {
                arrayList = new ArrayList();
            }
            this.g = new Pair(strI, arrayList);
            list = arrayList;
        } else {
            list = (List) pair.getSecond();
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                if (j >= x05.a(bgm.getClear_bgm_frame(), this.f) || this.f3726i) {
                    this.f3726i = false;
                    try {
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = this.c;
                        if (aVar2 != null) {
                            aVar2.c = true;
                            aVar2.b.U(aVar2, aVar2.a, 0.0f, new ij0(aVar2, 0), new ij0(aVar2, 1));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.c = null;
                    this.d = null;
                    return;
                }
                return;
            }
            bgmInfo = (BgmInfo) it.next();
        } while (j < x05.a(bgmInfo.getFrame_start(), this.f));
        if (bgmInfo.getFrame_end() > bgmInfo.getFrame_start() && j >= x05.a(bgmInfo.getFrame_end(), this.f)) {
            try {
                com.newleaf.app.android.victor.interackPlayer.bgm.a aVar3 = this.c;
                if (aVar3 != null) {
                    aVar3.c = true;
                    aVar3.b.U(aVar3, aVar3.a, 0.0f, new ij0(aVar3, 0), new ij0(aVar3, 1));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.c = null;
            this.d = null;
            this.f3726i = false;
            return;
        }
        String bgm_name = bgmInfo.getBgm_name();
        if (bgm_name == null) {
            bgm_name = "";
        }
        String url = bgmInfo.getUrl();
        String str = url != null ? url : "";
        final float volume = bgmInfo.getVolume();
        if (!Intrinsics.b(this.d, bgm_name) || this.c == null) {
            this.d = bgm_name;
            try {
                jv2 jv2Var = (jv2) this.e.getValue();
                File fileA = jv2Var != null ? jv2Var.a(new r94(str)) : null;
                com.newleaf.app.android.victor.interackPlayer.bgm.a aVar4 = this.c;
                if (aVar4 != null) {
                    aVar4.c = true;
                    aVar4.b.U(aVar4, aVar4.a, 0.0f, new ij0(aVar4, 0), new ij0(aVar4, 1));
                }
                final com.newleaf.app.android.victor.interackPlayer.bgm.a aVar5 = new com.newleaf.app.android.victor.interackPlayer.bgm.a();
                this.c = aVar5;
                aVar5.setOnInfoListener(new jj0());
                aVar5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.newleaf.app.android.victor.interackPlayer.bgm.b
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        lj0 lj0Var = new lj0(aVar5, volume);
                        nj0 nj0Var = this.a;
                        ki1.C(androidx.lifecycle.b.a(nj0Var.a), null, null, new BgmPlayerManager$withResumed$1(nj0Var, lj0Var, null), 3);
                    }
                });
                aVar5.setOnErrorListener(new kj0(this, str));
                if (fileA == null || !fileA.exists()) {
                    aVar5.setDataSource(str);
                    aVar5.prepareAsync();
                } else {
                    String path = fileA.getPath();
                    path.getClass();
                    aVar5.setDataSource(path);
                    aVar5.prepareAsync();
                }
                aVar5.setLooping(true);
            } catch (Exception e3) {
                c(ji1.v() ? "-1" : "-2", str, e3.toString());
            }
        }
        this.f3726i = false;
    }

    public final void b() {
        try {
            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = this.c;
            if (aVar != null) {
                aVar.release();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.c = null;
        this.d = null;
    }
}
