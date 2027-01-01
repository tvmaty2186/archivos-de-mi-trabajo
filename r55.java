package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.crazymaple.apm.runtime.incident.a;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.i;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.m;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.realPlayer.f;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.language.LanguageActivity;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.permissionx.guolindev.request.InvisibleFragment;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.JsonException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r55 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r55(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:407:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:410:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:412:0x0906 A[LOOP:6: B:408:0x08f6->B:412:0x0906, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:417:0x0914  */
    /* JADX WARN: Code duplicated, block: B:419:0x091d A[EDGE_INSN: B:419:0x091d->B:420:0x0922 BREAK  A[LOOP:6: B:408:0x08f6->B:412:0x0906]] */
    /* JADX WARN: Code duplicated, block: B:422:0x0926 A[EDGE_INSN: B:422:0x0926->B:445:0x0955 BREAK  A[LOOP:4: B:219:0x0689->B:473:0x0689]] */
    /* JADX WARN: Code duplicated, block: B:423:0x0929  */
    /* JADX WARN: Code duplicated, block: B:425:0x092d  */
    /* JADX WARN: Code duplicated, block: B:427:0x0931  */
    /* JADX WARN: Code duplicated, block: B:429:0x0935  */
    /* JADX WARN: Code duplicated, block: B:484:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x090c A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        so7 so7Var;
        Iterator it;
        so7 so7Var2;
        q31 q31Var;
        String str;
        so7 so7Var3;
        so7 so7Var4;
        String str2;
        String[] strArrNames;
        PlayletEntity playletEntity;
        String t_book_id;
        String chapter_id;
        String book_id;
        InteractPlayletEntity interactPlayletEntity;
        int i2 = 10;
        int i3 = 6;
        int i4 = 1;
        Object obj = null;
        switch (this.a) {
            case 0:
                InvisibleFragment invisibleFragment = (InvisibleFragment) this.b;
                Map map = (Map) this.c;
                map.getClass();
                if (invisibleFragment.k()) {
                    so7 so7Var5 = invisibleFragment.b;
                    if (so7Var5 == null) {
                        Intrinsics.h("pb");
                        throw null;
                    }
                    so7Var5.f4137h.clear();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = map.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            String str3 = (String) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                so7 so7Var6 = invisibleFragment.b;
                                if (so7Var6 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var6.f4137h.add(str3);
                                so7 so7Var7 = invisibleFragment.b;
                                if (so7Var7 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var7.f4138i.remove(str3);
                                so7 so7Var8 = invisibleFragment.b;
                                if (so7Var8 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var8.j.remove(str3);
                            } else if (invisibleFragment.shouldShowRequestPermissionRationale(str3)) {
                                arrayList.add(str3);
                                so7 so7Var9 = invisibleFragment.b;
                                if (so7Var9 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var9.f4138i.add(str3);
                            } else {
                                arrayList2.add(str3);
                                so7 so7Var10 = invisibleFragment.b;
                                if (so7Var10 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var10.j.add(str3);
                                so7 so7Var11 = invisibleFragment.b;
                                if (so7Var11 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                so7Var11.f4138i.remove(str3);
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 34) {
                                so7 so7Var12 = invisibleFragment.b;
                                if (so7Var12 == null) {
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                if (so7Var12.f4137h.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                                    so7 so7Var13 = invisibleFragment.b;
                                    if (so7Var13 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    boolean zContains = so7Var13.f4138i.contains("android.permission.READ_MEDIA_IMAGES");
                                    so7 so7Var14 = invisibleFragment.b;
                                    if (zContains) {
                                        if (so7Var14 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        so7Var14.f4138i.remove("android.permission.READ_MEDIA_IMAGES");
                                        arrayList.remove("android.permission.READ_MEDIA_IMAGES");
                                        so7 so7Var15 = invisibleFragment.b;
                                        if (so7Var15 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        so7Var15.l.add("android.permission.READ_MEDIA_IMAGES");
                                    } else {
                                        if (so7Var14 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        if (so7Var14.j.contains("android.permission.READ_MEDIA_IMAGES")) {
                                            so7 so7Var16 = invisibleFragment.b;
                                            if (so7Var16 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var16.j.remove("android.permission.READ_MEDIA_IMAGES");
                                            arrayList2.remove("android.permission.READ_MEDIA_IMAGES");
                                            so7 so7Var17 = invisibleFragment.b;
                                            if (so7Var17 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var17.l.add("android.permission.READ_MEDIA_IMAGES");
                                        }
                                    }
                                    so7 so7Var18 = invisibleFragment.b;
                                    if (so7Var18 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    boolean zContains2 = so7Var18.f4138i.contains("android.permission.READ_MEDIA_VIDEO");
                                    so7 so7Var19 = invisibleFragment.b;
                                    if (zContains2) {
                                        if (so7Var19 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        so7Var19.f4138i.remove("android.permission.READ_MEDIA_VIDEO");
                                        arrayList.remove("android.permission.READ_MEDIA_VIDEO");
                                        so7 so7Var20 = invisibleFragment.b;
                                        if (so7Var20 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        so7Var20.l.add("android.permission.READ_MEDIA_VIDEO");
                                    } else {
                                        if (so7Var19 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        if (so7Var19.j.contains("android.permission.READ_MEDIA_VIDEO")) {
                                            so7 so7Var21 = invisibleFragment.b;
                                            if (so7Var21 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var21.j.remove("android.permission.READ_MEDIA_VIDEO");
                                            arrayList2.remove("android.permission.READ_MEDIA_VIDEO");
                                            so7 so7Var22 = invisibleFragment.b;
                                            if (so7Var22 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var22.l.add("android.permission.READ_MEDIA_VIDEO");
                                        }
                                    }
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            so7 so7Var23 = invisibleFragment.b;
                            if (so7Var23 == null) {
                                Intrinsics.h("pb");
                                throw null;
                            }
                            arrayList3.addAll(so7Var23.f4138i);
                            so7 so7Var24 = invisibleFragment.b;
                            if (so7Var24 == null) {
                                Intrinsics.h("pb");
                                throw null;
                            }
                            arrayList3.addAll(so7Var24.j);
                            int size = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    so7 so7Var25 = invisibleFragment.b;
                                    if (so7Var25 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    int size2 = so7Var25.f4137h.size();
                                    so7 so7Var26 = invisibleFragment.b;
                                    if (so7Var26 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    if (size2 == so7Var26.d.size()) {
                                        q31 q31Var2 = invisibleFragment.c;
                                        if (q31Var2 != null) {
                                            ((ch0) q31Var2).b();
                                            break;
                                        }
                                        Intrinsics.h("task");
                                        throw null;
                                    }
                                    so7 so7Var27 = invisibleFragment.b;
                                    if (so7Var27 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    if (so7Var27.o == null || arrayList.isEmpty()) {
                                        so7 so7Var28 = invisibleFragment.b;
                                        if (so7Var28 == null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        if (so7Var28.p != null) {
                                            if (arrayList2.isEmpty()) {
                                                so7 so7Var29 = invisibleFragment.b;
                                                if (so7Var29 == null) {
                                                    Intrinsics.h("pb");
                                                    throw null;
                                                }
                                                if (!so7Var29.k.isEmpty()) {
                                                }
                                                so7Var4 = invisibleFragment.b;
                                                if (so7Var4 != null) {
                                                    so7Var4.f = false;
                                                    break;
                                                }
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7 so7Var30 = invisibleFragment.b;
                                            if (so7Var30 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var30.k.clear();
                                            so7 so7Var31 = invisibleFragment.b;
                                            if (so7Var31 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            rx3 rx3Var = so7Var31.p;
                                            rx3Var.getClass();
                                            q31 q31Var3 = invisibleFragment.c;
                                            if (q31Var3 == null) {
                                                Intrinsics.h("task");
                                                throw null;
                                            }
                                            qx3 qx3Var = ((ch0) q31Var3).d;
                                            so7 so7Var32 = invisibleFragment.b;
                                            if (so7Var32 == null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            rx3Var.c(qx3Var, new ArrayList(so7Var32.j));
                                        }
                                        so7Var = invisibleFragment.b;
                                        if (so7Var != null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        it = so7Var.l.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                so7Var2 = invisibleFragment.b;
                                                if (so7Var2 != null) {
                                                    Intrinsics.h("pb");
                                                    throw null;
                                                }
                                                so7Var2.l.clear();
                                                q31Var = invisibleFragment.c;
                                                if (q31Var != null) {
                                                    ((ch0) q31Var).b();
                                                    break;
                                                }
                                                Intrinsics.h("task");
                                                throw null;
                                            }
                                            str = (String) it.next();
                                            so7Var3 = invisibleFragment.b;
                                            if (so7Var3 != null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var3.f4138i.add(str);
                                        }
                                        so7Var4 = invisibleFragment.b;
                                        if (so7Var4 != null) {
                                            so7Var4.f = false;
                                            break;
                                        }
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    so7 so7Var33 = invisibleFragment.b;
                                    if (so7Var33 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    tg3 tg3Var = so7Var33.o;
                                    tg3Var.getClass();
                                    q31 q31Var4 = invisibleFragment.c;
                                    if (q31Var4 == null) {
                                        Intrinsics.h("task");
                                        throw null;
                                    }
                                    ug3 ug3Var = ((ch0) q31Var4).c;
                                    so7 so7Var34 = invisibleFragment.b;
                                    if (so7Var34 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    tg3Var.a(ug3Var, new ArrayList(so7Var34.f4138i));
                                    so7 so7Var35 = invisibleFragment.b;
                                    if (so7Var35 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    so7Var35.k.addAll(arrayList2);
                                    so7 so7Var36 = invisibleFragment.b;
                                    if (so7Var36 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    if (!so7Var36.f) {
                                        so7Var = invisibleFragment.b;
                                        if (so7Var != null) {
                                            Intrinsics.h("pb");
                                            throw null;
                                        }
                                        it = so7Var.l.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                so7Var2 = invisibleFragment.b;
                                                if (so7Var2 != null) {
                                                    Intrinsics.h("pb");
                                                    throw null;
                                                }
                                                so7Var2.l.clear();
                                                q31Var = invisibleFragment.c;
                                                if (q31Var != null) {
                                                    ((ch0) q31Var).b();
                                                    break;
                                                }
                                                Intrinsics.h("task");
                                                throw null;
                                            }
                                            str = (String) it.next();
                                            so7Var3 = invisibleFragment.b;
                                            if (so7Var3 != null) {
                                                Intrinsics.h("pb");
                                                throw null;
                                            }
                                            so7Var3.f4138i.add(str);
                                        }
                                    }
                                    so7Var4 = invisibleFragment.b;
                                    if (so7Var4 != null) {
                                        so7Var4.f = false;
                                        break;
                                    }
                                    Intrinsics.h("pb");
                                    throw null;
                                }
                                Object obj2 = arrayList3.get(i5);
                                i5++;
                                String str4 = (String) obj2;
                                if (tv.J(invisibleFragment.requireContext(), str4)) {
                                    so7 so7Var37 = invisibleFragment.b;
                                    if (so7Var37 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    so7Var37.f4138i.remove(str4);
                                    so7 so7Var38 = invisibleFragment.b;
                                    if (so7Var38 == null) {
                                        Intrinsics.h("pb");
                                        throw null;
                                    }
                                    so7Var38.f4137h.add(str4);
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            case 1:
                we9 we9Var = (we9) this.b;
                zi5 zi5Var = (zi5) this.c;
                synchronized (we9Var.c) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - we9Var.e > 900000) {
                            String string = UUID.randomUUID().toString();
                            string.getClass();
                            we9Var.d = d.u(string, "-", "", false);
                        }
                        we9Var.e = jCurrentTimeMillis;
                        str2 = we9Var.d;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                String str5 = (String) we9Var.b.getValue();
                String str6 = zi5Var.b;
                Lazy lazy = qh2.a;
                return new dt8(str2, str5, str6);
            case 2:
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.b;
                fj5 fj5Var = (fj5) this.c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kj5 kj5Var = fj5Var.a;
                l55.T(fj5Var, serialDescriptor);
                int iE = serialDescriptor.e();
                int i6 = 0;
                while (true) {
                    if (i6 >= iE) {
                        return linkedHashMap.isEmpty() ? b.d() : linkedHashMap;
                    }
                    List listG = serialDescriptor.g(i6);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : listG) {
                        if (obj3 instanceof bk5) {
                            arrayList4.add(obj3);
                        }
                    }
                    bk5 bk5Var = (bk5) CollectionsKt.f0(arrayList4);
                    if (bk5Var != null && (strArrNames = bk5Var.names()) != null) {
                        for (String str7 : strArrNames) {
                            String str8 = Intrinsics.b(serialDescriptor.getKind(), cc9.r) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str7)) {
                                throw new JsonException("The suggested name '" + str7 + "' for " + str8 + ' ' + serialDescriptor.f(i6) + " is already one of the names for " + str8 + ' ' + serialDescriptor.f(((Number) s76.a(str7, linkedHashMap)).intValue()) + " in " + serialDescriptor);
                            }
                            linkedHashMap.put(str7, Integer.valueOf(i6));
                        }
                    }
                    i6++;
                }
                break;
            case 3:
                cn5 cn5Var = (cn5) this.b;
                String str9 = (String) this.c;
                cn5Var.e().remove("hang_ms");
                vq vqVar = cn5Var.a;
                vqVar.j.b();
                if (vqVar.c.e.f) {
                    ((a) cn5Var.r.getValue()).a(str9);
                }
                return Unit.a;
            case 4:
                ((cn5) this.b).j((Long) this.c);
                return Unit.a;
            case 5:
                LanguageActivity languageActivity = (LanguageActivity) this.b;
                String str10 = (String) this.c;
                int i7 = LanguageActivity.F;
                com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
                com.newleaf.app.android.victor.hall.discover.viewmodel.a.c();
                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                id8.a(new vc8(2));
                Lazy lazy2 = com.newleaf.app.android.victor.webReward.b.d;
                v57.p().getClass();
                com.newleaf.app.android.victor.webReward.b.f();
                f8 f8Var = (f8) languageActivity.B();
                TextView textView = f8Var.S;
                jl5.q(textView, str10, "en", textView, 3);
                TextView textView2 = f8Var.e0;
                jl5.q(textView2, str10, "es", textView2, 3);
                TextView textView3 = f8Var.b0;
                jl5.q(textView3, str10, "pt", textView3, 3);
                TextView textView4 = f8Var.f0;
                jl5.q(textView4, str10, "th", textView4, 3);
                TextView textView5 = f8Var.W;
                jl5.q(textView5, str10, "in", textView5, 3);
                TextView textView6 = f8Var.R;
                jl5.q(textView6, str10, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, textView6, 3);
                TextView textView7 = f8Var.U;
                jl5.q(textView7, str10, "fr", textView7, 3);
                TextView textView8 = f8Var.V;
                jl5.q(textView8, str10, "hi", textView8, 3);
                TextView textView9 = f8Var.T;
                jl5.q(textView9, str10, "fil", textView9, 3);
                TextView textView10 = f8Var.g0;
                jl5.q(textView10, str10, "tr", textView10, 3);
                TextView textView11 = f8Var.Y;
                jl5.q(textView11, str10, "ja", textView11, 3);
                TextView textView12 = f8Var.Z;
                jl5.q(textView12, str10, "ko", textView12, 3);
                TextView textView13 = f8Var.d0;
                jl5.q(textView13, str10, "ru", textView13, 3);
                TextView textView14 = f8Var.h0;
                jl5.q(textView14, str10, "zh-TW", textView14, 3);
                TextView textView15 = f8Var.P;
                jl5.q(textView15, str10, "zh", textView15, 3);
                TextView textView16 = f8Var.N;
                jl5.q(textView16, str10, "ar", textView16, 3);
                TextView textView17 = f8Var.a0;
                jl5.q(textView17, str10, "pl", textView17, 3);
                TextView textView18 = f8Var.X;
                jl5.q(textView18, str10, "it", textView18, 3);
                TextView textView19 = f8Var.c0;
                jl5.q(textView19, str10, "ro", textView19, 3);
                TextView textView20 = f8Var.Q;
                jl5.q(textView20, str10, "cs", textView20, 3);
                TextView textView21 = f8Var.O;
                jl5.q(textView21, str10, "bg", textView21, 3);
                TextView textView22 = f8Var.i0;
                jl5.q(textView22, str10, "vi", textView22, 3);
                r32.I(languageActivity, str10);
                r32.k = true;
                g gVar = g.a;
                if (str10.length() == 0) {
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.c().t("app_current_language");
                } else {
                    g58 g58Var2 = g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var2.j("app_current_language", str10);
                }
                gd8.a(null, new u58(new d0(str10, 13), i3));
                CmsAdSdk.INSTANCE.updateLanguage(str10);
                lf8 lf8Var = lf8.a;
                mf8.a.getClass();
                CmImConfig.lang = str10;
                String str11 = languageActivity.E;
                str11.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("_action", "confirm");
                linkedHashMap2.put("pre_language", str11);
                linkedHashMap2.put(Keys.Auth.LANGUAGE, str10);
                lt8.a.I("m_custom_event", "language_switch_click", linkedHashMap2);
                languageActivity.E = str10;
                f fVar = f.a;
                f.c(str10);
                Lazy lazy3 = o.a;
                o.f();
                m.d = true;
                languageActivity.setResult(-1);
                LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SWITCH_LANGUAGE).post(Boolean.TRUE);
                languageActivity.finish();
                return Unit.a;
            case 6:
                return LegacyLoadUseCase.loadSuccess$lambda$2((LegacyLoadUseCase) this.b, (AdObject) this.c);
            case 7:
                return LegacyLoadUseCase.loadFailure$lambda$3((LegacyLoadUseCase) this.b, (LoadResult.Failure) this.c);
            case 8:
                LoadFailView loadFailView = (LoadFailView) this.b;
                LibraryFragment libraryFragment = (LibraryFragment) this.c;
                if (loadFailView.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.FAIL) {
                    ((com.newleaf.app.android.victor.library.viewmodel.b) libraryFragment.l()).k(true);
                } else {
                    LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).post(0);
                    FragmentActivity activity = libraryFragment.getActivity();
                    if (activity != null && (activity instanceof MyListActivity)) {
                        activity.finish();
                    }
                }
                return Unit.a;
            case 9:
                cs5 cs5Var = (cs5) this.b;
                Function1 function1 = (Function1) this.c;
                for (Object obj4 : cs5Var.e) {
                    if (Intrinsics.b(((bs5) obj4).a, function1)) {
                        obj = obj4;
                        break;
                    }
                }
                bs5 bs5Var = (bs5) obj;
                if (bs5Var == null) {
                    bs5Var = new bs5(function1);
                    cs5Var.e.add(bs5Var);
                }
                return new Triple(bs5Var, Long.valueOf(cs5Var.f), cs5Var.g);
            case 10:
                ((cs5) this.b).d.addIfAbsent((Application.ActivityLifecycleCallbacks) this.c);
                return Unit.a;
            case 11:
                LoginNewActivity.K((LoginNewActivity) this.b, ((pz5) this.c).k);
                return Unit.a;
            case 12:
                LoginNewActivity.K((LoginNewActivity) this.b, ((qz5) this.c).k);
                return Unit.a;
            case 13:
                Function0 function0 = (Function0) this.b;
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) this.c;
                int i8 = LotteryFloatingView.T;
                rv.C("LotteryFloating", "stage=renderer_gone");
                if (function0 != null) {
                    function0.invoke();
                }
                lotteryFloatingView.n(false);
                return Unit.a;
            case 14:
                LotteryPopupConfig lotteryPopupConfig = (LotteryPopupConfig) this.b;
                LotteryWebDialog lotteryWebDialog = (LotteryWebDialog) this.c;
                rv.C("LotteryWebDialog", "stage=web_load_failed,configId=" + lotteryPopupConfig.getConfig_id());
                lotteryWebDialog.H();
                return Unit.a;
            case 15:
                return MaxAdRevenueListener.onMessageReceived$lambda$0((MaxAdRevenueListener) this.b, (Bundle) this.c);
            case 16:
                ((h63) ((ic0) this.b).k).invoke((NegativeFeedBackPanelInfo) this.c);
                return Unit.a;
            case 17:
                NewPlayerPanelView newPlayerPanelView = (NewPlayerPanelView) this.b;
                EpisodeEntity episodeEntity = (EpisodeEntity) this.c;
                xw5 xw5Var = newPlayerPanelView.loadingDialog;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                newPlayerPanelView.A(episodeEntity);
                return Unit.a;
            case 18:
                NewPlayerPanelView newPlayerPanelView2 = (NewPlayerPanelView) this.b;
                RecyclerView recyclerView = (RecyclerView) this.c;
                int i9 = NewPlayerPanelView.z;
                newPlayerPanelView2.v("get_coins_click");
                int i10 = EarnRewardsActivity.H;
                Context context = recyclerView.getContext();
                context.getClass();
                mf9.p((AppCompatActivity) context, "player", 12);
                return Unit.a;
            case 19:
                return NewPlayerPanelView.c((NewPlayerPanelView) this.b, (h) this.c);
            case 20:
                NewSubscribeUnlockDialog newSubscribeUnlockDialog = (NewSubscribeUnlockDialog) this.b;
                y47 y47Var = (y47) this.c;
                EpisodeEntity episodeEntity2 = newSubscribeUnlockDialog.y().F;
                if (episodeEntity2 != null) {
                    h.V(newSubscribeUnlockDialog.y(), episodeEntity2.getBook_id(), true, new r15(y47Var, i4), null, 0, 52);
                }
                return Unit.a;
            case 21:
                NewVipListView newVipListView = (NewVipListView) this.b;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) this.c;
                Function1 function2 = newVipListView.b;
                if (function2 != null) {
                    function2.invoke(vipSkuDetail);
                }
                return Unit.a;
            case 22:
                String str12 = (String) this.b;
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) this.c;
                l lVar = xxa.a;
                if (Intrinsics.b(str12, lVar.A())) {
                    g gVar2 = g.a;
                    int iF = g.f();
                    String strI = do3.i(lVar.A(), "_novel_vip_free_hint_shown_by_day");
                    g58 g58Var3 = g.b;
                    if (g58Var3 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var3.j(strI, String.valueOf(iF));
                    lt8.a.c1("main_scene", "novel_reader", "unlock_with_vip_access");
                }
                novelControlPanelFragment.q = false;
                return Unit.a;
            case 23:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) this.b;
                NovelControlPanelFragment novelControlPanelFragment2 = (NovelControlPanelFragment) this.c;
                bookChapterEntity.setAdult_content_remind(0);
                LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_ADULT_CHANGE).post(new Pair(bookChapterEntity.getBook_id(), Integer.valueOf(bookChapterEntity.getAdult_content_remind())));
                novelControlPanelFragment2.A().Z();
                c.L(novelControlPanelFragment2.A(), bookChapterEntity);
                return Unit.a;
            case 24:
                i iVar = (i) this.b;
                WeakReference weakReference = (WeakReference) this.c;
                iVar.e = null;
                SparseArray sparseArray = rc7.a;
                rc7.c((Activity) weakReference.get(), iVar);
                return Unit.a;
            case 25:
                on7 on7Var = (on7) this.b;
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) this.c;
                Function1 function3 = on7Var.d;
                if (function3 != null) {
                    function3.invoke(vipSkuDetail2);
                }
                return Unit.a;
            case 26:
                com.newleaf.app.android.victor.player.dialog.a aVar2 = (com.newleaf.app.android.victor.player.dialog.a) this.b;
                PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) this.c;
                if (Intrinsics.b(aVar2.b.b0.getValue(), Boolean.TRUE) && (playletEntity = aVar2.b.E) != null) {
                    rp4.a(aVar2.d, "PlayerContainerDialog.shareAction", 6);
                    w parentFragmentManager = playerMoreDialog.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    String share_text = playletEntity.getShare_text();
                    String str13 = share_text == null ? "" : share_text;
                    String book_share_url = playletEntity.getBook_share_url();
                    com.newleaf.app.android.victor.share.ui.a.c(parentFragmentManager, str13, book_share_url == null ? "" : book_share_url, new fv7(aVar2, i4), false, new t97(9, playletEntity, aVar2));
                }
                return Unit.a;
            case 27:
                com.newleaf.app.android.victor.player.dialog.a aVar3 = (com.newleaf.app.android.victor.player.dialog.a) this.b;
                oq8 oq8Var = (oq8) this.c;
                aVar3.d.getR().p();
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                h hVar = aVar3.b;
                EpisodeEntity episodeEntity3 = hVar.F;
                String str14 = (episodeEntity3 == null || (book_id = episodeEntity3.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity4 = hVar.F;
                String str15 = (episodeEntity4 == null || (chapter_id = episodeEntity4.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity5 = hVar.F;
                int serial_number = episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0;
                EpisodeEntity episodeEntity6 = hVar.F;
                cVar.E0(serial_number, "close", str14, str15, (episodeEntity6 == null || (t_book_id = episodeEntity6.getT_book_id()) == null) ? "" : t_book_id, (96 & 32) != 0 ? "" : null, "", String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.g) : null));
                aVar3.g = null;
                return Unit.a;
            case 28:
                com.newleaf.app.android.victor.player.dialog.a aVar4 = (com.newleaf.app.android.victor.player.dialog.a) this.b;
                nc1 nc1Var = (nc1) this.c;
                nc1 nc1Var2 = aVar4.l;
                if (nc1Var2 != null) {
                    nc1Var2.dismiss();
                }
                aVar4.l = null;
                if (aVar4.n == 0) {
                    h hVar2 = aVar4.b;
                    mr6 mr6Var = h.h2;
                    if (!hVar2.w(null)) {
                        String strO = ji1.o(R.string.coins_unlock_free);
                        Context context2 = nc1Var.d;
                        context2.getClass();
                        strO.getClass();
                        aVar4.k = kl4.w((AppCompatActivity) context2, strO, 4, false, new ev7(aVar4, i2), new fv7(aVar4, i3), null, 200);
                    }
                }
                rp4.c(aVar4.d, false, null, false, 7);
                return Unit.a;
            default:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
                PlayerMoreDialog playerMoreDialog2 = (PlayerMoreDialog) this.c;
                if (Intrinsics.b(playerContainerFragment.J().S.getValue(), Boolean.TRUE) && (interactPlayletEntity = playerContainerFragment.J().r) != null) {
                    playerContainerFragment.U("pause_on");
                    w parentFragmentManager2 = playerMoreDialog2.getParentFragmentManager();
                    parentFragmentManager2.getClass();
                    String share_text2 = interactPlayletEntity.getShare_text();
                    String str16 = share_text2 == null ? "" : share_text2;
                    String book_share_url2 = interactPlayletEntity.getBook_share_url();
                    com.newleaf.app.android.victor.share.ui.a.c(parentFragmentManager2, str16, book_share_url2 == null ? "" : book_share_url2, new kv7(playerContainerFragment, i3), false, new t97(i2, interactPlayletEntity, playerContainerFragment));
                }
                return Unit.a;
        }
    }
}
