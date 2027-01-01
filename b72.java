package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.node.d;
import androidx.recyclerview.widget.c0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewViewHolder;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.BannerTagInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.cmsrn.b;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b72 implements a22, hc0, cq4, hk4, qg6, za4, ah2, tw8 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public b72(int i2) {
        this.a = i2;
        switch (i2) {
            case 4:
                this.b = new LinkedList();
                this.c = new wc2(this, 0);
                break;
            case 7:
                this.b = new HashMap();
                this.c = new opb(20);
                break;
            case 9:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case 11:
                this.b = a.b(new nt2(19));
                break;
            case 12:
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                this.b = map;
                this.c = map2;
                break;
            case 20:
                this.b = new HashMap();
                break;
            case 24:
                HashMap map3 = new HashMap();
                SparseArray sparseArray = new SparseArray();
                this.b = map3;
                this.c = sparseArray;
                break;
            default:
                this.c = new ArrayList();
                break;
        }
    }

    public static final void g(b72 b72Var, int i2) {
        String shareUrl;
        String reportInfo;
        String userScene;
        String traceId;
        String tBookId;
        String chapterId;
        String bookId;
        String pageName;
        String sceneName;
        b72Var.getClass();
        b72 b72Var2 = xi9.a;
        ShareReportParams shareReportParams = (ShareReportParams) b72Var.c;
        String str = (shareReportParams == null || (sceneName = shareReportParams.getSceneName()) == null) ? "" : sceneName;
        ShareReportParams shareReportParams2 = (ShareReportParams) b72Var.c;
        String str2 = (shareReportParams2 == null || (pageName = shareReportParams2.getPageName()) == null) ? "" : pageName;
        ShareReportParams shareReportParams3 = (ShareReportParams) b72Var.c;
        String str3 = (shareReportParams3 == null || (bookId = shareReportParams3.getBookId()) == null) ? "" : bookId;
        ShareReportParams shareReportParams4 = (ShareReportParams) b72Var.c;
        String str4 = (shareReportParams4 == null || (chapterId = shareReportParams4.getChapterId()) == null) ? "" : chapterId;
        ShareReportParams shareReportParams5 = (ShareReportParams) b72Var.c;
        int chapOrder = shareReportParams5 != null ? shareReportParams5.getChapOrder() : -1;
        ShareReportParams shareReportParams6 = (ShareReportParams) b72Var.c;
        String str5 = (shareReportParams6 == null || (tBookId = shareReportParams6.getTBookId()) == null) ? "" : tBookId;
        ShareReportParams shareReportParams7 = (ShareReportParams) b72Var.c;
        String str6 = (shareReportParams7 == null || (traceId = shareReportParams7.getTraceId()) == null) ? "" : traceId;
        ShareReportParams shareReportParams8 = (ShareReportParams) b72Var.c;
        String str7 = (shareReportParams8 == null || (userScene = shareReportParams8.getUserScene()) == null) ? "" : userScene;
        ShareReportParams shareReportParams9 = (ShareReportParams) b72Var.c;
        String str8 = (shareReportParams9 == null || (reportInfo = shareReportParams9.getReportInfo()) == null) ? "" : reportInfo;
        ShareReportParams shareReportParams10 = (ShareReportParams) b72Var.c;
        if (shareReportParams10 == null || (shareUrl = shareReportParams10.getShareUrl()) == null) {
            shareUrl = "";
        }
        String strA = xi9.a(shareUrl, "fb");
        ShareReportParams shareReportParams11 = (ShareReportParams) b72Var.c;
        String watchListId = shareReportParams11 != null ? shareReportParams11.getWatchListId() : null;
        xi9.c("status_callback", str, str2, str3, str4, chapOrder, str5, str6, str7, str8, "fb", strA, i2, watchListId == null ? "" : watchListId);
    }

    public bi3 A(Object... objArr) {
        Constructor constructorA;
        synchronized (((AtomicBoolean) this.c)) {
            try {
                if (!((AtomicBoolean) this.c).get()) {
                    try {
                        constructorA = ((o52) this.b).a();
                    } catch (ClassNotFoundException unused) {
                        ((AtomicBoolean) this.c).set(true);
                        constructorA = null;
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating extension", e);
                    }
                }
                constructorA = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (constructorA == null) {
            return null;
        }
        try {
            return (bi3) constructorA.newInstance(objArr);
        } catch (Exception e2) {
            l2c.q("Unexpected error creating extractor", e2);
            return null;
        }
    }

    @Override // defpackage.cq4
    public void B(TextureView textureView, int i2, String str, oq8 oq8Var) {
        str.getClass();
        oq8Var.getClass();
        RoundImageView roundImageView = ((po5) this.c).s;
        roundImageView.getClass();
        roundImageView.setVisibility(8);
    }

    public synchronized Map D() {
        try {
            if (((Map) this.c) == null) {
                this.c = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.c;
    }

    public void E(String str) {
        AtomicInteger atomicInteger;
        synchronized (((HashMap) this.b)) {
            atomicInteger = (AtomicInteger) ((HashMap) this.b).get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (((HashMap) this.b)) {
                ((HashMap) this.b).put(str, atomicInteger);
            }
        }
        atomicInteger.incrementAndGet();
    }

    public void I(String str) {
        qv2 qv2Var;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.b).get(str);
                in7.q(obj, "Argument must not be null");
                qv2Var = (qv2) obj;
                int i2 = qv2Var.b;
                if (i2 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + qv2Var.b);
                }
                int i3 = i2 - 1;
                qv2Var.b = i3;
                if (i3 == 0) {
                    qv2 qv2Var2 = (qv2) ((HashMap) this.b).remove(str);
                    if (!qv2Var2.equals(qv2Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + qv2Var + ", but actually removed: " + qv2Var2 + ", safeKey: " + str);
                    }
                    opb opbVar = (opb) this.c;
                    synchronized (((ArrayDeque) opbVar.b)) {
                        try {
                            if (((ArrayDeque) opbVar.b).size() < 10) {
                                ((ArrayDeque) opbVar.b).offer(qv2Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        qv2Var.a.unlock();
    }

    public void J() {
        Looper.myQueue().addIdleHandler((wc2) this.c);
    }

    @Override // defpackage.cq4
    public void K(String str) {
        str.getClass();
        wi wiVarB = ((ExitPlayRetainDialog) this.b).B();
        if (wiVarB != null) {
            nq8.f(wiVarB, 0, null, 6);
        }
    }

    @Override // defpackage.qg6
    public int b(m48 m48Var) {
        return ((qg6) this.b).b(m48Var);
    }

    @Override // defpackage.qg6
    public u62 c(Object obj, u62 u62Var) {
        ((tg6) this.c).K(obj);
        return ((qg6) this.b).c(obj, u62Var);
    }

    @Override // defpackage.a22
    /* JADX INFO: renamed from: createDataSource */
    public c22 mo1createDataSource() {
        return new d72((Context) this.b, ((ad7) this.c).mo1createDataSource());
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        e36 e36Var = (e36) this.c;
        it1 it1Var = (it1) this.b;
        synchronized (e36Var) {
            synchronized (e36Var) {
                gf8.n(it1Var.c > 0);
                it1Var.c--;
            }
            u62.p(e36Var.i(it1Var));
            e36Var.g();
            e36Var.f();
        }
        synchronized (e36Var) {
            try {
                if (!it1Var.d && it1Var.c == 0) {
                    ((wj1) e36Var.b).o(it1Var.a, it1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        u62.p(e36Var.i(it1Var));
        e36Var.g();
        e36Var.f();
    }

    @Override // defpackage.qg6
    public boolean e(kw3 kw3Var) {
        return ((qg6) this.b).e(kw3Var);
    }

    @Override // defpackage.hc0
    public BaseRecyclerViewViewHolder f(ViewGroup viewGroup) {
        h65 h65Var;
        f65 f65Var;
        switch (this.a) {
            case 5:
                viewGroup.getClass();
                ConcurrentHashMap concurrentHashMap = z58.a;
                Context context = viewGroup.getContext();
                context.getClass();
                View viewB = z58.b(R.layout.item_banner_layout, viewGroup, com.newleaf.app.android.victor.common.a.b(context));
                if (viewB != null) {
                    w7b w7bVarA = z02.a(viewB);
                    w7bVarA.getClass();
                    h65Var = (h65) w7bVarA;
                } else {
                    w7b w7bVarC = z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_banner_layout, viewGroup, false);
                    w7bVarC.getClass();
                    h65Var = (h65) w7bVarC;
                }
                return new BaseRecyclerViewViewHolder(h65Var);
            default:
                viewGroup.getClass();
                ConcurrentHashMap concurrentHashMap2 = z58.a;
                Context context2 = viewGroup.getContext();
                context2.getClass();
                View viewB2 = z58.b(R.layout.item_banner_layout3, viewGroup, com.newleaf.app.android.victor.common.a.b(context2));
                if (viewB2 != null) {
                    w7b w7bVarA2 = z02.a(viewB2);
                    w7bVarA2.getClass();
                    f65Var = (f65) w7bVarA2;
                } else {
                    w7b w7bVarC2 = z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_banner_layout3, viewGroup, false);
                    w7bVarC2.getClass();
                    f65Var = (f65) w7bVarC2;
                }
                int i2 = ((z69.i() - z69.a(32.0f)) * 421) / 343;
                FrameLayout frameLayout = f65Var.r;
                frameLayout.getClass();
                u8b.a(frameLayout, -1, -1);
                ImageView imageView = f65Var.t;
                imageView.getClass();
                u8b.a(imageView, -1, Integer.valueOf(i2));
                return new BaseRecyclerViewViewHolder(f65Var);
        }
    }

    @Override // defpackage.qg6
    public u62 get(Object obj) {
        u62 u62Var = ((qg6) this.b).get(obj);
        tg6 tg6Var = (tg6) this.c;
        if (u62Var == null) {
            tg6Var.s(obj);
            return u62Var;
        }
        tg6Var.m(obj);
        return u62Var;
    }

    @Override // defpackage.hk4
    public kl7 h(ek4 ek4Var, ak4 ak4Var) {
        return new j72(14, ((hk4) this.b).h(ek4Var, ak4Var), (List) this.c);
    }

    @Override // defpackage.za4
    public Shader i(float f, float f2) throws Throwable {
        Throwable th;
        double d;
        double degrees;
        float[] fArr;
        Pair pair;
        Pair pair2;
        e94 e94Var = (e94) this.b;
        if (e94Var instanceof us5) {
            degrees = ((us5) e94Var).f4319h;
            th = null;
            d = 270.0d;
        } else {
            if (!(e94Var instanceof vs5)) {
                l2c.g();
                return null;
            }
            double d2 = f;
            th = null;
            d = 270.0d;
            double d3 = f2;
            int i2 = xs5.$EnumSwitchMapping$0[((vs5) e94Var).f4413h.ordinal()];
            if (i2 == 1) {
                degrees = 90.0d - Math.toDegrees(Math.atan(d2 / d3));
            } else if (i2 == 2) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 90.0d;
            } else if (i2 == 3) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 270.0d;
            } else {
                if (i2 != 4) {
                    l2c.g();
                    return null;
                }
                degrees = Math.toDegrees(Math.atan(d3 / d2)) + 180.0d;
            }
        }
        double d4 = degrees % 360.0d;
        if (d4 < 0.0d) {
            d4 += 360.0d;
        }
        if (d4 == 0.0d) {
            pair = new Pair(new float[]{0.0f, f2}, new float[]{0.0f, 0.0f});
        } else {
            if (d4 == 90.0d) {
                pair2 = new Pair(new float[]{0.0f, 0.0f}, new float[]{f, 0.0f});
            } else if (d4 == 180.0d) {
                pair = new Pair(new float[]{0.0f, 0.0f}, new float[]{0.0f, f2});
            } else if (d4 == d) {
                pair2 = new Pair(new float[]{f, 0.0f}, new float[]{0.0f, 0.0f});
            } else {
                float fTan = (float) Math.tan(Math.toRadians(90.0d - d4));
                float f3 = (-1.0f) / fTan;
                float f4 = f2 / 2.0f;
                float f5 = f / 2.0f;
                if (d4 < 90.0d) {
                    fArr = new float[]{f5, f4};
                } else if (d4 < 180.0d) {
                    fArr = new float[]{f5, -f4};
                } else {
                    fArr = d4 < d ? new float[]{-f5, -f4} : new float[]{-f5, f4};
                }
                float f6 = fArr[1] - (fArr[0] * f3);
                float f7 = f6 / (fTan - f3);
                float f8 = (f3 * f7) + f6;
                pair = new Pair(new float[]{f5 - f7, f4 + f8}, new float[]{f5 + f7, f4 - f8});
            }
            pair = pair2;
        }
        float[] fArr2 = (float[]) pair.component1();
        float[] fArr3 = (float[]) pair.component2();
        float f9 = fArr3[0] - fArr2[0];
        float f10 = fArr3[1] - fArr2[1];
        ArrayList arrayListN = n39.n((ArrayList) this.c, (float) Math.sqrt((f10 * f10) + (f9 * f9)));
        int[] iArr = new int[arrayListN.size()];
        float[] fArr4 = new float[arrayListN.size()];
        int size = arrayListN.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListN.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw th;
            }
            v78 v78Var = (v78) obj;
            Integer num = v78Var.a;
            Float f11 = v78Var.b;
            if (num != null && f11 != null) {
                iArr[i3] = num.intValue();
                fArr4[i3] = f11.floatValue();
            }
            i3 = i5;
        }
        return new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr4, Shader.TileMode.CLAMP);
    }

    @Override // defpackage.hk4
    public kl7 j() {
        return new j72(14, ((hk4) this.b).j(), (List) this.c);
    }

    public void k(long j, List list) {
        Object obj;
        list.getClass();
        du4 du4Var = (du4) this.c;
        int size = list.size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            g28 g28Var = (g28) list.get(i2);
            if (z) {
                es6 es6Var = (es6) du4Var.a;
                int i3 = es6Var.c;
                if (i3 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = es6Var.a;
                int i4 = 0;
                while (true) {
                    obj = objArr[i4];
                    if (Intrinsics.b(((y57) obj).b, g28Var)) {
                        break;
                    }
                    i4++;
                    if (i4 >= i3) {
                        obj = null;
                        break;
                    }
                }
                y57 y57Var = (y57) obj;
                if (y57Var != null) {
                    es6 es6Var2 = y57Var.c;
                    y57Var.f4611h = true;
                    if (!es6Var2.f(new b28(j))) {
                        es6Var2.b(new b28(j));
                    }
                    du4Var = y57Var;
                } else {
                    z = false;
                    y57 y57Var2 = new y57(g28Var);
                    y57Var2.c.b(new b28(j));
                    ((es6) du4Var.a).b(y57Var2);
                    du4Var = y57Var2;
                }
            } else {
                y57 y57Var3 = new y57(g28Var);
                y57Var3.c.b(new b28(j));
                ((es6) du4Var.a).b(y57Var3);
                du4Var = y57Var3;
            }
        }
    }

    @Override // defpackage.hc0
    public void m(c0 c0Var, final int i2) {
        HallBannerInfo hallBannerInfo;
        String pic_artistic_word;
        int i3;
        String play_url;
        int i4;
        List<String> book_theme;
        List<String> book_theme2;
        final HallBannerInfo hallBannerInfo2;
        int i5;
        boolean z;
        final qq2 qq2Var;
        StartPlay start_play;
        int i6;
        UserTestGroupInfo userTestGroupInfo;
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        String text;
        List<String> book_theme3;
        HallBannerInfo hallBannerInfo3;
        String pic_artistic_word2;
        String tagName;
        String tagName2;
        List<BannerTagInfo> themeList;
        List<BannerTagInfo> themeList2;
        StartPlay start_play2;
        String text2;
        String tagName3;
        List<BannerTagInfo> themeList3;
        switch (this.a) {
            case 5:
                BaseRecyclerViewViewHolder baseRecyclerViewViewHolder = (BaseRecyclerViewViewHolder) c0Var;
                baseRecyclerViewViewHolder.getClass();
                final mf4 mf4Var = (mf4) this.b;
                HallBookShelf hallBookShelf = mf4Var.b;
                ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
                if (banners != null && (hallBannerInfo = (HallBannerInfo) CollectionsKt.R(i2, banners)) != null) {
                    qq2 qq2Var2 = (qq2) this.c;
                    h65 h65Var = (h65) baseRecyclerViewViewHolder.getDataBinding();
                    ArrayList arrayList = qq2Var2.c;
                    final int bs_id = hallBookShelf.getBs_id();
                    hallBookShelf.getBookshelf_name();
                    final int i7 = mf4Var.c;
                    c cVar = qq2Var2.b;
                    int i8 = cVar.n;
                    ImageView imageView = h65Var.t;
                    ImageView imageView2 = h65Var.s;
                    FrameLayout frameLayout = h65Var.r;
                    AppCompatTextView appCompatTextView = h65Var.A;
                    TextView textView = h65Var.C;
                    TextView textView2 = h65Var.B;
                    BookMarkView bookMarkView = h65Var.q;
                    ImageView imageView3 = h65Var.v;
                    LinearLayout linearLayout = h65Var.y;
                    LinearLayout linearLayout2 = h65Var.x;
                    ExoTextureView exoTextureView = h65Var.D;
                    imageView.setVisibility(i7 == 0 ? 0 : 8);
                    f6c.A(h65Var.u, hallBannerInfo.getPic(), Integer.valueOf(R.drawable.bg_new_banner_default), null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(460.0f))), false, Integer.valueOf(z69.i()), 5944);
                    l lVar = xxa.a;
                    if (lVar.N() == 1) {
                        String pic_artistic_word3 = hallBannerInfo.getPic_artistic_word();
                        pic_artistic_word = (pic_artistic_word3 == null || pic_artistic_word3.length() <= 0) ? hallBannerInfo.getPic_word() : hallBannerInfo.getPic_artistic_word();
                    } else {
                        String pic_word = hallBannerInfo.getPic_word();
                        pic_artistic_word = (pic_word == null || pic_word.length() <= 0) ? hallBannerInfo.getPic_artistic_word() : hallBannerInfo.getPic_word();
                    }
                    String str = pic_artistic_word;
                    if (str == null || str.length() == 0) {
                        imageView3.getClass();
                        i3 = 8;
                        imageView3.setVisibility(8);
                    } else {
                        f6c.A(h65Var.v, str, Integer.valueOf(R.drawable.bg_transparent), null, null, new Pair(Integer.valueOf(z69.a(343.0f)), Integer.valueOf(z69.a(120.0f))), false, null, 7992);
                        imageView3.getClass();
                        imageView3.setVisibility(0);
                        i3 = 8;
                    }
                    exoTextureView.setTag(R.id.list_auto_player_video, null);
                    if (r32.f() == 0 || (play_url = hallBannerInfo.getPlay_url()) == null || play_url.length() == 0) {
                        exoTextureView.setVisibility(i3);
                        i4 = 0;
                    } else {
                        exoTextureView.setTag(R.id.list_auto_player_video, hallBannerInfo);
                        i4 = 1;
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    BookMarkInfo book_mark = hallBannerInfo.getBook_mark();
                    if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
                        bookMarkView.getClass();
                        bookMarkView.setVisibility(8);
                        BannerJumpParam jump_param = hallBannerInfo.getJump_param();
                        String str2 = (jump_param == null || (book_theme2 = jump_param.getBook_theme()) == null) ? null : (String) CollectionsKt.firstOrNull(book_theme2);
                        c6b.g(textView2, str2);
                        BannerJumpParam jump_param2 = hallBannerInfo.getJump_param();
                        String str3 = (jump_param2 == null || (book_theme = jump_param2.getBook_theme()) == null) ? null : (String) CollectionsKt.R(1, book_theme);
                        c6b.g(textView, str3);
                        if (str2 != null && str2.length() != 0) {
                            arrayList2.add(str2);
                        }
                        if (str3 != null && str3.length() != 0) {
                            arrayList2.add(str3);
                        }
                    } else {
                        bookMarkView.h(hallBannerInfo.getBook_mark());
                        BannerJumpParam jump_param3 = hallBannerInfo.getJump_param();
                        String str4 = (jump_param3 == null || (book_theme3 = jump_param3.getBook_theme()) == null) ? null : (String) CollectionsKt.firstOrNull(book_theme3);
                        if (str4 != null && str4.length() != 0) {
                            arrayList2.add(str4);
                        }
                        c6b.g(textView2, str4);
                        textView.getClass();
                        textView.setVisibility(8);
                    }
                    String strBookId = hallBannerInfo.getBook_id();
                    if (strBookId == null || strBookId.length() <= 0) {
                        hallBannerInfo2 = hallBannerInfo;
                        i5 = i8;
                        z = false;
                        qq2Var = qq2Var2;
                        linearLayout2.getClass();
                        linearLayout2.setVisibility(8);
                    } else {
                        try {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
                                userTestGroupInfo = null;
                            } else {
                                int size = test_group.size();
                                int i9 = 0;
                                do {
                                    if (i9 >= size) {
                                        userTestGroupInfo2 = null;
                                        break;
                                    } else {
                                        userTestGroupInfo2 = test_group.get(i9);
                                        i9++;
                                    }
                                } while (!"HallBannerPlayType".equals(userTestGroupInfo2.getName()));
                                userTestGroupInfo = userTestGroupInfo2;
                            }
                            i6 = (userTestGroupInfo != null && (group = userTestGroupInfo.getGroup()) != null) ? Integer.parseInt(group) : 1;
                            break;
                        } catch (Exception unused) {
                        }
                        if (i6 == 1) {
                            hallBannerInfo2 = hallBannerInfo;
                            i5 = i8;
                            qq2Var = qq2Var2;
                            appCompatTextView.getClass();
                            lb0.W(appCompatTextView, hallBannerInfo2.getBook_type());
                            linearLayout2.getClass();
                            z = false;
                            linearLayout2.setVisibility(0);
                            frameLayout.getClass();
                            frameLayout.setVisibility(0);
                            linearLayout.getClass();
                            linearLayout.setVisibility(8);
                        } else if (i6 != 2) {
                            linearLayout2.getClass();
                            linearLayout2.setVisibility(8);
                            hallBannerInfo2 = hallBannerInfo;
                            i5 = i8;
                            z = false;
                            qq2Var = qq2Var2;
                        } else {
                            appCompatTextView.getClass();
                            lb0.W(appCompatTextView, hallBannerInfo.getBook_type());
                            linearLayout2.getClass();
                            linearLayout2.setVisibility(0);
                            frameLayout.getClass();
                            frameLayout.setVisibility(0);
                            linearLayout.getClass();
                            linearLayout.setVisibility(0);
                            h65Var.w.setImageResource(hallBannerInfo.is_collect() == 1 ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_empty);
                            h65Var.z.setText(hallBannerInfo.is_collect() == 1 ? ji1.o(R.string.banner_button_added) : ji1.o(R.string.banner_button_add));
                            hallBannerInfo2 = hallBannerInfo;
                            i5 = i8;
                            qq2Var = qq2Var2;
                            goa.n(new lq2(hallBannerInfo2, qq2Var2, i7, bs_id, i2, i5, h65Var), linearLayout);
                            z = false;
                        }
                    }
                    boolean z2 = hallBannerInfo2.getPlay_button() != 1 ? z : true;
                    int i10 = z69.i();
                    if (z69.c) {
                        int i11 = z2 ? 200 : 120;
                        int i12 = (i10 * 147) / EventTypeExtended.EVENT_TYPE_EXTENDED_COMPLETE_VALUE;
                        int i13 = (i10 * i11) / EventTypeExtended.EVENT_TYPE_EXTENDED_COMPLETE_VALUE;
                        if (imageView.getMeasuredHeight() != i12) {
                            u8b.a(imageView, -1, Integer.valueOf(i12));
                        }
                        if (imageView2.getMeasuredHeight() != i13) {
                            u8b.a(imageView2, -1, Integer.valueOf(i13));
                        }
                    } else {
                        int i14 = (i10 * 147) / 375;
                        int i15 = (i10 * (z2 ? 160 : 120)) / 375;
                        if (imageView.getMeasuredHeight() != i14) {
                            u8b.a(imageView, -1, Integer.valueOf(i14));
                        }
                        if (imageView2.getMeasuredHeight() != i15) {
                            u8b.a(imageView2, -1, Integer.valueOf(i15));
                        }
                    }
                    View view = h65Var.d;
                    final int i16 = i5;
                    final int i17 = i4;
                    goa.n(new Function0() { // from class: mq2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            HallBannerInfo hallBannerInfo4 = hallBannerInfo2;
                            StartPlay startPlay = hallBannerInfo4.getStartPlay();
                            BookMarkInfo book_mark2 = hallBannerInfo4.getBook_mark();
                            Integer numValueOf = book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null;
                            mf4 mf4Var2 = mf4Var;
                            int i18 = mf4Var2.d;
                            c cVar2 = qq2Var.b;
                            int i19 = cVar2.n;
                            String strS = cVar2.s();
                            int i20 = bs_id;
                            i.a(hallBannerInfo4, i20, null, null, i7, i2, i16, startPlay, numValueOf, "homeBanner", null, i18, i19, strS, null, null, 100380);
                            String strValueOf = String.valueOf(cVar2.n);
                            String strS2 = cVar2.s();
                            com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                            String strD = ji1.D(hallBannerInfo4);
                            BookMarkInfo book_mark3 = hallBannerInfo4.getBook_mark();
                            Integer numValueOf2 = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null;
                            com.newleaf.app.android.victor.report.kissreport.c.w(cVar3, "click", "main_scene", "discover", strD, null, null, 0, null, 0, 0, 0, i20, strValueOf, arrayList2, numValueOf2, Integer.valueOf(i17), strS2, Integer.valueOf(mf4Var2.d), null, 264176);
                            return Unit.a;
                        }
                    }, view);
                    int id = hallBannerInfo2.getId();
                    StringBuilder sb = new StringBuilder();
                    sb.append(bs_id);
                    sb.append(id);
                    String string = sb.toString();
                    if (!arrayList.contains(string)) {
                        String strValueOf = String.valueOf(cVar.n);
                        String strS = cVar.s();
                        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                        String strD = ji1.D(hallBannerInfo2);
                        BookMarkInfo book_mark2 = hallBannerInfo2.getBook_mark();
                        com.newleaf.app.android.victor.report.kissreport.c.w(cVar2, "show", "main_scene", "discover", strD, null, null, 0, null, 0, 0, 0, bs_id, strValueOf, arrayList2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, Integer.valueOf(i17), strS, Integer.valueOf(mf4Var.d), qq2Var.getMLifecycleOwner(), 2032);
                        arrayList.add(string);
                    }
                    ConcurrentLinkedQueue concurrentLinkedQueue = gj.a;
                    BannerJumpParam jump_param4 = hallBannerInfo2.getJump_param();
                    gj.b((jump_param4 == null || (start_play = jump_param4.getStart_play()) == null) ? null : start_play.getPlay_info(), "DiscoverNewBannerViewHolder2");
                    break;
                }
                break;
            default:
                BaseRecyclerViewViewHolder baseRecyclerViewViewHolder2 = (BaseRecyclerViewViewHolder) c0Var;
                baseRecyclerViewViewHolder2.getClass();
                nf4 nf4Var = (nf4) this.c;
                HallBookShelf hallBookShelf2 = nf4Var.b;
                ArrayList<HallBannerInfo> banners2 = hallBookShelf2.getBanners();
                if (banners2 != null && (hallBannerInfo3 = (HallBannerInfo) CollectionsKt.R(i2, banners2)) != null) {
                    uq2 uq2Var = (uq2) this.b;
                    f65 f65Var = (f65) baseRecyclerViewViewHolder2.getDataBinding();
                    ArrayList arrayList3 = uq2Var.c;
                    int bs_id2 = hallBookShelf2.getBs_id();
                    hallBookShelf2.getBookshelf_name();
                    int i18 = nf4Var.c;
                    c cVar3 = uq2Var.b;
                    int i19 = cVar3.n;
                    String strS2 = cVar3.s();
                    int i20 = z69.i() - z69.a(32.0f);
                    ImageView imageView4 = f65Var.t;
                    FrameLayout frameLayout2 = f65Var.s;
                    BookMarkView bookMarkView2 = f65Var.q;
                    ImageView imageView5 = f65Var.u;
                    TextView textView3 = f65Var.x;
                    TextView textView4 = f65Var.w;
                    f6c.A(imageView4, hallBannerInfo3.getPic(), Integer.valueOf(R.drawable.bg_new_banner_default), null, null, new Pair(Integer.valueOf(i20), Integer.valueOf(z69.a(343.0f))), false, Integer.valueOf(i20), 5944);
                    if (xxa.a.N() == 1) {
                        String pic_artistic_word4 = hallBannerInfo3.getPic_artistic_word();
                        pic_artistic_word2 = (pic_artistic_word4 == null || pic_artistic_word4.length() <= 0) ? hallBannerInfo3.getPic_word() : hallBannerInfo3.getPic_artistic_word();
                    } else {
                        String pic_word2 = hallBannerInfo3.getPic_word();
                        pic_artistic_word2 = (pic_word2 == null || pic_word2.length() <= 0) ? hallBannerInfo3.getPic_artistic_word() : hallBannerInfo3.getPic_word();
                    }
                    String str5 = pic_artistic_word2;
                    if (str5 == null || str5.length() == 0) {
                        imageView5.getClass();
                        imageView5.setVisibility(8);
                    } else {
                        imageView5.getClass();
                        imageView5.setVisibility(0);
                        f6c.A(f65Var.u, str5, Integer.valueOf(R.drawable.bg_transparent), null, null, new Pair(Integer.valueOf(z69.a(343.0f)), Integer.valueOf(z69.a(120.0f))), false, null, 7992);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    BookMarkInfo book_mark3 = hallBannerInfo3.getBook_mark();
                    if (book_mark3 == null || (text2 = book_mark3.getText()) == null || text2.length() <= 0) {
                        bookMarkView2.getClass();
                        bookMarkView2.setVisibility(8);
                        BannerJumpParam jump_param5 = hallBannerInfo3.getJump_param();
                        BannerTagInfo bannerTagInfo = (jump_param5 == null || (themeList2 = jump_param5.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList2);
                        c6b.g(textView4, bannerTagInfo != null ? bannerTagInfo.getTagName() : null);
                        BannerJumpParam jump_param6 = hallBannerInfo3.getJump_param();
                        BannerTagInfo bannerTagInfo2 = (jump_param6 == null || (themeList = jump_param6.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.R(1, themeList);
                        c6b.g(textView3, bannerTagInfo2 != null ? bannerTagInfo2.getTagName() : null);
                        if (bannerTagInfo != null && (tagName2 = bannerTagInfo.getTagName()) != null && tagName2.length() > 0) {
                            String tagName4 = bannerTagInfo.getTagName();
                            if (tagName4 == null) {
                                tagName4 = "";
                            }
                            arrayList4.add(tagName4);
                        }
                        if (bannerTagInfo2 != null && (tagName = bannerTagInfo2.getTagName()) != null && tagName.length() > 0) {
                            String tagName5 = bannerTagInfo2.getTagName();
                            arrayList4.add(tagName5 != null ? tagName5 : "");
                        }
                    } else {
                        bookMarkView2.h(hallBannerInfo3.getBook_mark());
                        BannerJumpParam jump_param7 = hallBannerInfo3.getJump_param();
                        BannerTagInfo bannerTagInfo3 = (jump_param7 == null || (themeList3 = jump_param7.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList3);
                        if (bannerTagInfo3 != null && (tagName3 = bannerTagInfo3.getTagName()) != null && tagName3.length() > 0) {
                            String tagName6 = bannerTagInfo3.getTagName();
                            arrayList4.add(tagName6 != null ? tagName6 : "");
                        }
                        c6b.g(textView4, bannerTagInfo3 != null ? bannerTagInfo3.getTagName() : null);
                        textView3.getClass();
                        textView3.setVisibility(8);
                    }
                    goa.n(new rq2(hallBannerInfo3, f65Var, nf4Var, uq2Var, i2, i19, strS2, bs_id2, i18, 0), textView4);
                    goa.n(new rq2(hallBannerInfo3, f65Var, nf4Var, uq2Var, i2, i19, strS2, bs_id2, i18, 1), textView3);
                    String strBookId2 = hallBannerInfo3.getBook_id();
                    if (strBookId2 == null || strBookId2.length() <= 0) {
                        frameLayout2.getClass();
                        frameLayout2.setVisibility(8);
                    } else {
                        AppCompatTextView appCompatTextView2 = f65Var.v;
                        appCompatTextView2.getClass();
                        lb0.W(appCompatTextView2, hallBannerInfo3.getBook_type());
                        frameLayout2.getClass();
                        frameLayout2.setVisibility(0);
                    }
                    goa.n(new sq2(uq2Var, hallBannerInfo3, nf4Var, bs_id2, i18, i2, i19, arrayList4), f65Var.d);
                    int id2 = hallBannerInfo3.getId();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bs_id2);
                    sb2.append(id2);
                    String string2 = sb2.toString();
                    if (!arrayList3.contains(string2)) {
                        String strValueOf2 = String.valueOf(cVar3.n);
                        String strS3 = cVar3.s();
                        com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                        String strD2 = ji1.D(hallBannerInfo3);
                        BookMarkInfo book_mark4 = hallBannerInfo3.getBook_mark();
                        com.newleaf.app.android.victor.report.kissreport.c.w(cVar4, "show", "main_scene", "discover", strD2, null, null, 0, null, 0, 0, 0, bs_id2, strValueOf2, arrayList4, book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : null, 0, strS3, Integer.valueOf(nf4Var.d), uq2Var.getMLifecycleOwner(), 2032);
                        arrayList3.add(string2);
                    }
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = gj.a;
                    BannerJumpParam jump_param8 = hallBannerInfo3.getJump_param();
                    gj.b((jump_param8 == null || (start_play2 = jump_param8.getStart_play()) == null) ? null : start_play2.getPlay_info(), "DiscoverNewBannerViewHolder3");
                    break;
                }
                break;
        }
    }

    public void n(b bVar) {
        ((LinkedList) this.b).add(bVar);
    }

    public void o() {
        this.b = null;
        this.c = null;
    }

    public tg0[] q(Handler handler, lf3 lf3Var, lf3 lf3Var2, lf3 lf3Var3, lf3 lf3Var4) {
        ArrayList arrayList = new ArrayList();
        Context context = (Context) this.b;
        qc6 qc6Var = new qc6(context);
        n92 n92Var = (n92) this.c;
        qc6Var.c = n92Var;
        qc6Var.d = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        qc6Var.e = handler;
        qc6Var.f = lf3Var;
        qc6Var.g = 50;
        bxb.m(!qc6Var.b);
        Handler handler2 = qc6Var.e;
        bxb.m((handler2 == null && qc6Var.f == null) || !(handler2 == null || qc6Var.f == null));
        qc6Var.b = true;
        arrayList.add(new sc6(qc6Var));
        y52 y52Var = new y52(context);
        bxb.m(!y52Var.a);
        y52Var.a = true;
        if (((mna) y52Var.d) == null) {
            y52Var.d = new mna(new e30[0]);
        }
        if (((pz) y52Var.g) == null) {
            y52Var.g = new pz((Object) context);
        }
        arrayList.add(new ub6((Context) this.b, n92Var, handler, lf3Var2, new i62(y52Var)));
        arrayList.add(new taa(lf3Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        arrayList.add(new dk6(lf3Var4, looper));
        arrayList.add(new dk6(lf3Var4, looper));
        arrayList.add(new fz0());
        arrayList.add(new st4(fs4.j9));
        return (tg0[]) arrayList.toArray(new tg0[0]);
    }

    public void r(String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (((HashMap) this.b)) {
            atomicInteger = (AtomicInteger) ((HashMap) this.b).get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        synchronized (((HashMap) this.c)) {
            try {
                thread = (Thread) ((HashMap) this.c).get(str);
                if (thread != null) {
                    ((HashMap) this.c).remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (thread != null) {
            atomicInteger.toString();
            LockSupport.unpark(thread);
        }
        synchronized (((HashMap) this.b)) {
            ((HashMap) this.b).remove(str);
        }
    }

    @Override // defpackage.cq4
    public void u(String str) {
        str.getClass();
        ((ExitPlayRetainDialog) this.b).C("complete_play");
    }

    public boolean v(hm9 hm9Var, boolean z) {
        boolean z2;
        boolean z3;
        du4 du4Var = (du4) this.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) hm9Var.c;
        no5 no5Var = (no5) this.b;
        boolean zP = du4Var.p(linkedHashMap, no5Var, hm9Var, z);
        es6 es6Var = (es6) du4Var.a;
        if (zP) {
            int i2 = es6Var.c;
            if (i2 > 0) {
                Object[] objArr = es6Var.a;
                int i3 = 0;
                z2 = false;
                do {
                    z2 = ((y57) objArr[i3]).y(linkedHashMap, no5Var, hm9Var, z) || z2;
                    i3++;
                } while (i3 < i2);
            } else {
                z2 = false;
            }
            int i4 = es6Var.c;
            if (i4 > 0) {
                Object[] objArr2 = es6Var.a;
                int i5 = 0;
                z3 = false;
                do {
                    z3 = ((y57) objArr2[i5]).x(hm9Var) || z3;
                    i5++;
                } while (i5 < i4);
            } else {
                z3 = false;
            }
            du4Var.q(hm9Var);
            if (z3 || z2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ah2
    public int w(Object obj, String str) {
        JSONObject jSONObject = (JSONObject) obj;
        String strOptString = jSONObject.optString("endpoint");
        String strOptString2 = jSONObject.optString("project");
        try {
            if (new JSONObject(str).optInt("httpCode", 0) != 200) {
                return 0;
            }
            ((iy5) this.c).a = strOptString;
            ((iy5) this.c).b = strOptString2;
            synchronized (this.b) {
                this.b.notify();
            }
            return 0;
        } catch (JSONException e) {
            kd4.k(e);
            return 0;
        }
    }

    public byte[] z(vc3 vc3Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(vc3Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(vc3Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(vc3Var.c);
            dataOutputStream.writeLong(vc3Var.d);
            dataOutputStream.write(vc3Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            kd4.k(e);
            return null;
        }
    }

    public /* synthetic */ b72(int i2, boolean z) {
        this.a = i2;
    }

    public /* synthetic */ b72(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public b72(d dVar) {
        this.a = 19;
        dVar.getClass();
        this.b = dVar;
        this.c = new du4();
    }

    public b72(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 2:
                this.b = context;
                this.c = new n92(context);
                break;
            default:
                ad7 ad7Var = new ad7(5);
                this.b = context.getApplicationContext();
                this.c = ad7Var;
                break;
        }
    }

    public b72(ArrayList arrayList, ArrayList arrayList2) {
        this.a = 18;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            ((int[]) this.b)[i2] = ((Integer) arrayList.get(i2)).intValue();
            ((float[]) this.c)[i2] = ((Float) arrayList2.get(i2)).floatValue();
        }
    }

    public /* synthetic */ b72(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public b72(int i2, int i3) {
        this.a = 18;
        this.b = new int[]{i2, i3};
        this.c = new float[]{0.0f, 1.0f};
    }

    public b72(int i2, int i3, int i4) {
        this.a = 18;
        this.b = new int[]{i2, i3, i4};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public b72(EditText editText) {
        this.a = 8;
        this.b = editText;
        c83 c83Var = new c83(editText);
        this.c = c83Var;
        editText.addTextChangedListener(c83Var);
        if (r73.b == null) {
            synchronized (r73.a) {
                try {
                    if (r73.b == null) {
                        r73 r73Var = new r73();
                        try {
                            r73.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, r73.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        r73.b = r73Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(r73.b);
    }

    public b72(zc6 zc6Var, List list) {
        this.a = 29;
        list.getClass();
        this.b = zc6Var;
        this.c = list;
    }

    public b72(o52 o52Var) {
        this.a = 1;
        this.b = o52Var;
        this.c = new AtomicBoolean(false);
    }
}
