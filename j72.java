package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.parser.moshi.a;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewViewHolder;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.BannerTagInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import io.bidmachine.rendering.model.ScaleType;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class j72 implements gm3, p03, ry6, hc0, x73, ch3, kl7, w29, a6b {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public j72(int i2) {
        this.a = i2;
        switch (i2) {
            case 19:
                this.b = new ic4(null);
                this.c = new HashMap();
                break;
            case 20:
                this.b = new HashMap();
                break;
            case 26:
                this.b = new dq5(this);
                break;
            case 27:
                this.c = new HashMap();
                break;
            case 28:
                this.b = new l26();
                this.c = null;
                break;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public static j72 b(View view) {
        int i2 = R.id.img_icon;
        ImageView imageView = (ImageView) qhc.z(R.id.img_icon, view);
        if (imageView != null) {
            i2 = R.id.tv_tip;
            AppCompatTextView appCompatTextView = (AppCompatTextView) qhc.z(R.id.tv_tip, view);
            if (appCompatTextView != null) {
                return new j72((ConstraintLayout) view, imageView, appCompatTextView);
            }
        }
        j2b.o("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006f, TryCatch #0 {IOException -> 0x006f, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    public static j72 v(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            bt0 bt0Var = new bt0();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str2 = strArr[i2];
                String[] strArr2 = a.e;
                bt0Var.m0(34);
                int length = str2.length();
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = str2.charAt(i4);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i3 < i4) {
                                bt0Var.B0(i3, i4, str2);
                            }
                            bt0Var.C0(str);
                            i3 = i4 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i3 < i4) {
                            bt0Var.B0(i3, i4, str2);
                        }
                        bt0Var.C0(str);
                        i3 = i4 + 1;
                    }
                }
                if (i3 < length) {
                    bt0Var.B0(i3, length, str2);
                }
                bt0Var.m0(34);
                bt0Var.readByte();
                byteStringArr[i2] = bt0Var.readByteString(bt0Var.b);
            }
            String[] strArr3 = (String[]) strArr.clone();
            int i5 = jh7.c;
            return new j72(24, strArr3, r32.B(byteStringArr));
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    @Override // defpackage.x73
    public boolean a(CharSequence charSequence, int i2, int i3, bna bnaVar) {
        if ((bnaVar.c & 4) > 0) {
            return true;
        }
        if (((iva) this.b) == null) {
            this.b = new iva(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((xj6) this.c).getClass();
        ((iva) this.b).setSpan(new cna(bnaVar), i2, i3, 33);
        return true;
    }

    @Override // defpackage.gm3
    public void c(File file) {
        aa1 aa1VarH = ou0.h((ou0) this.c, file);
        if (aa1VarH == null || aa1VarH.b != ".cnt") {
            return;
        }
        ((ArrayList) this.b).add(new k72(file, aa1VarH.c));
    }

    @Override // defpackage.p03
    public Drawable d(za1 za1Var) {
        try {
            w34.y();
            if (!(za1Var instanceof v62)) {
                p03 p03Var = (p03) this.c;
                if (p03Var == null || !p03Var.i(za1Var)) {
                    return null;
                }
                return ((p03) this.c).d(za1Var);
            }
            v62 v62Var = (v62) za1Var;
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) this.b, v62Var.e);
            if ((v62Var.g == 0 || v62Var.g == -1) && (v62Var.f4358h == 1 || v62Var.f4358h == 0)) {
                return bitmapDrawable;
            }
            return new wh7(bitmapDrawable, v62Var.g, v62Var.f4358h);
        } finally {
            w34.y();
        }
    }

    @Override // defpackage.kl7
    public Object e(Uri uri, d22 d22Var) {
        on3 on3Var = (on3) ((kl7) this.b).e(uri, d22Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? on3Var : (on3) on3Var.copy(list);
    }

    @Override // defpackage.hc0
    public BaseRecyclerViewViewHolder f(ViewGroup viewGroup) {
        i65 i65Var;
        g65 g65Var;
        switch (this.a) {
            case 6:
                viewGroup.getClass();
                ConcurrentHashMap concurrentHashMap = z58.a;
                Context context = viewGroup.getContext();
                context.getClass();
                View viewB = z58.b(R.layout.item_banner_pad_layout3, viewGroup, com.newleaf.app.android.victor.common.a.b(context));
                if (viewB != null) {
                    w7b w7bVarA = z02.a(viewB);
                    w7bVarA.getClass();
                    i65Var = (i65) w7bVarA;
                } else {
                    w7b w7bVarC = z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_banner_pad_layout3, viewGroup, false);
                    w7bVarC.getClass();
                    i65Var = (i65) w7bVarC;
                }
                return new BaseRecyclerViewViewHolder(i65Var);
            default:
                viewGroup.getClass();
                ConcurrentHashMap concurrentHashMap2 = z58.a;
                Context context2 = viewGroup.getContext();
                context2.getClass();
                View viewB2 = z58.b(R.layout.item_banner_layout4, viewGroup, com.newleaf.app.android.victor.common.a.b(context2));
                if (viewB2 != null) {
                    w7b w7bVarA2 = z02.a(viewB2);
                    w7bVarA2.getClass();
                    g65Var = (g65) w7bVarA2;
                } else {
                    w7b w7bVarC2 = z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_banner_layout4, viewGroup, false);
                    w7bVarC2.getClass();
                    g65Var = (g65) w7bVarC2;
                }
                return new BaseRecyclerViewViewHolder(g65Var);
        }
    }

    @Override // defpackage.ch3
    public int getHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) ((ab6) this.b).b;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) this.c;
        int i2 = extendedFloatingActionButton2.H;
        if (i2 != -1) {
            return (i2 == 0 || i2 == -2) ? extendedFloatingActionButton.getMeasuredHeight() : i2;
        }
        if (!(extendedFloatingActionButton2.getParent() instanceof View)) {
            return extendedFloatingActionButton.getMeasuredHeight();
        }
        View view = (View) extendedFloatingActionButton2.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != -2) {
            return (view.getHeight() - ((!(extendedFloatingActionButton2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton2.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
        }
        return extendedFloatingActionButton.getMeasuredHeight();
    }

    @Override // defpackage.ch3
    public ViewGroup.LayoutParams getLayoutParams() {
        int i2 = ((ExtendedFloatingActionButton) this.c).H;
        if (i2 == 0) {
            i2 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i2);
    }

    @Override // defpackage.ch3
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.c).A;
    }

    @Override // defpackage.ch3
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.c).z;
    }

    @Override // defpackage.x73
    public Object getResult() {
        return (iva) this.b;
    }

    @Override // defpackage.ch3
    public int getWidth() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ab6 ab6Var = (ab6) this.b;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.c;
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return ab6Var.getWidth();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.width != -2) {
            return (view.getWidth() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
        }
        return ab6Var.getWidth();
    }

    @Override // defpackage.p03
    public boolean i(za1 za1Var) {
        return true;
    }

    public void j() {
        this.b = null;
        this.c = null;
    }

    @Override // defpackage.ry6
    public void k(String str, List list) {
        list.getClass();
        str.getClass();
        DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) this.b;
        discoverFirstChannelFragment.u = false;
        if (discoverFirstChannelFragment.isAdded()) {
            qy6 qy6Var = discoverFirstChannelFragment.t;
            if (qy6Var == null || !qy6Var.isShowing()) {
                g gVar = g.a;
                g58 g58Var = g.b;
                Object obj = null;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                if (g58Var.a("show_negative_feedback_tips_dialog", false).booleanValue()) {
                    return;
                }
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                if (nk2.a(tabType).i(wq8.a(qy6.class))) {
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = nk2.a(tabType).b;
                for (Object obj2 : copyOnWriteArrayList) {
                    if (((qk2) obj2) instanceof qy6) {
                        obj = obj2;
                        break;
                    }
                }
                qk2 qk2Var = (qk2) obj;
                if (qk2Var != null) {
                    copyOnWriteArrayList.remove(qk2Var);
                }
                int i2 = qy6.r;
                qy6 qy6VarW = l55.w((Context) this.c, str, list);
                HashMap map2 = nk2.a;
                nk2.a(TabType.HOME).a(qy6VarW);
                discoverFirstChannelFragment.t = qy6VarW;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    public ug0[] l(Handler handler, mf3 mf3Var, mf3 mf3Var2, mf3 mf3Var3, mf3 mf3Var4) {
        ArrayList arrayList = new ArrayList();
        Context context = (Context) this.b;
        ll4 ll4Var = (ll4) this.c;
        arrayList.add(new tc6(context, ll4Var, handler, mf3Var));
        mna mnaVar = new mna(19);
        l20 l20Var = l20.c;
        mnaVar.c = l20Var;
        mnaVar.d = oya.c;
        Intent intentC = iya.C(context, null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i2 = iya.a;
        if (i2 >= 17) {
            String str = iya.c;
            if (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                l20Var = l20.d;
            } else if (i2 < 29 && (iya.x(context) || (i2 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
                l20Var = new l20(i20.a(), 8);
            } else if (intentC != null && intentC.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 0) {
                l20Var = new l20(intentC.getIntArrayExtra("android.media.extra.ENCODINGS"), intentC.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
            }
        } else if (i2 < 29) {
            if (intentC != null) {
                l20Var = new l20(intentC.getIntArrayExtra("android.media.extra.ENCODINGS"), intentC.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
            }
        } else if (intentC != null) {
            l20Var = new l20(intentC.getIntArrayExtra("android.media.extra.ENCODINGS"), intentC.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        l20Var.getClass();
        mnaVar.c = l20Var;
        if (((mna) mnaVar.b) == null) {
            mnaVar.b = new mna(new f30[0]);
        }
        arrayList.add(new vb6((Context) this.b, ll4Var, handler, mf3Var2, new j62(mnaVar)));
        arrayList.add(new uaa(mf3Var3, handler.getLooper()));
        arrayList.add(new com.google.android.exoplayer2.metadata.a(mf3Var4, handler.getLooper()));
        arrayList.add(new gz0());
        return (ug0[]) arrayList.toArray(new ug0[0]);
    }

    @Override // defpackage.hc0
    public void m(c0 c0Var, final int i2) {
        final HallBannerInfo hallBannerInfo;
        String pic_artistic_word;
        String tagName;
        String tagName2;
        List<BannerTagInfo> themeList;
        List<BannerTagInfo> themeList2;
        StartPlay start_play;
        String text;
        String tagName3;
        List<BannerTagInfo> themeList3;
        HallBannerInfo hallBannerInfo2;
        StartPlay start_play2;
        switch (this.a) {
            case 6:
                BaseRecyclerViewViewHolder baseRecyclerViewViewHolder = (BaseRecyclerViewViewHolder) c0Var;
                baseRecyclerViewViewHolder.getClass();
                final nf4 nf4Var = (nf4) this.b;
                HallBookShelf hallBookShelf = nf4Var.b;
                ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
                if (banners != null && (hallBannerInfo = (HallBannerInfo) CollectionsKt.R(i2, banners)) != null) {
                    final uq2 uq2Var = (uq2) this.c;
                    final i65 i65Var = (i65) baseRecyclerViewViewHolder.getDataBinding();
                    ArrayList arrayList = uq2Var.c;
                    final int bs_id = hallBookShelf.getBs_id();
                    hallBookShelf.getBookshelf_name();
                    final int i3 = nf4Var.c;
                    c cVar = uq2Var.b;
                    final int i4 = cVar.n;
                    final String strS = cVar.s();
                    ItemFilterTagLayout itemFilterTagLayout = i65Var.u;
                    FrameLayout frameLayout = i65Var.r;
                    BookMarkView bookMarkView = i65Var.q;
                    ImageView imageView = i65Var.t;
                    TextView textView = i65Var.x;
                    TextView textView2 = i65Var.w;
                    itemFilterTagLayout.setSupportRtl(false);
                    int i5 = z69.i() - z69.a(32.0f);
                    f6c.A(i65Var.s, hallBannerInfo.getPic(), Integer.valueOf(R.drawable.bg_discover_hor_banner_place_img), null, null, new Pair(Integer.valueOf(i5), Integer.valueOf(z69.a(343.0f))), false, Integer.valueOf(i5), 5944);
                    if (xxa.a.N() == 1) {
                        String pic_artistic_word2 = hallBannerInfo.getPic_artistic_word();
                        pic_artistic_word = (pic_artistic_word2 == null || pic_artistic_word2.length() <= 0) ? hallBannerInfo.getPic_word() : hallBannerInfo.getPic_artistic_word();
                    } else {
                        String pic_word = hallBannerInfo.getPic_word();
                        pic_artistic_word = (pic_word == null || pic_word.length() <= 0) ? hallBannerInfo.getPic_artistic_word() : hallBannerInfo.getPic_word();
                    }
                    String str = pic_artistic_word;
                    if (str == null || str.length() == 0) {
                        imageView.getClass();
                        imageView.setVisibility(8);
                    } else {
                        imageView.getClass();
                        imageView.setVisibility(0);
                        f6c.A(i65Var.t, str, Integer.valueOf(R.drawable.bg_transparent), null, null, new Pair(Integer.valueOf(z69.a(343.0f)), Integer.valueOf(z69.a(120.0f))), false, null, 7992);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    BookMarkInfo book_mark = hallBannerInfo.getBook_mark();
                    if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
                        bookMarkView.getClass();
                        bookMarkView.setVisibility(8);
                        BannerJumpParam jump_param = hallBannerInfo.getJump_param();
                        BannerTagInfo bannerTagInfo = (jump_param == null || (themeList2 = jump_param.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList2);
                        c6b.g(textView2, bannerTagInfo != null ? bannerTagInfo.getTagName() : null);
                        BannerJumpParam jump_param2 = hallBannerInfo.getJump_param();
                        BannerTagInfo bannerTagInfo2 = (jump_param2 == null || (themeList = jump_param2.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.R(1, themeList);
                        c6b.g(textView, bannerTagInfo2 != null ? bannerTagInfo2.getTagName() : null);
                        if (bannerTagInfo != null && (tagName2 = bannerTagInfo.getTagName()) != null && tagName2.length() > 0) {
                            String tagName4 = bannerTagInfo.getTagName();
                            if (tagName4 == null) {
                                tagName4 = "";
                            }
                            arrayList2.add(tagName4);
                        }
                        if (bannerTagInfo2 != null && (tagName = bannerTagInfo2.getTagName()) != null && tagName.length() > 0) {
                            String tagName5 = bannerTagInfo2.getTagName();
                            arrayList2.add(tagName5 != null ? tagName5 : "");
                        }
                    } else {
                        bookMarkView.h(hallBannerInfo.getBook_mark());
                        BannerJumpParam jump_param3 = hallBannerInfo.getJump_param();
                        BannerTagInfo bannerTagInfo3 = (jump_param3 == null || (themeList3 = jump_param3.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList3);
                        if (bannerTagInfo3 != null && (tagName3 = bannerTagInfo3.getTagName()) != null && tagName3.length() > 0) {
                            String tagName6 = bannerTagInfo3.getTagName();
                            arrayList2.add(tagName6 != null ? tagName6 : "");
                        }
                        c6b.g(textView2, bannerTagInfo3 != null ? bannerTagInfo3.getTagName() : null);
                        textView.getClass();
                        textView.setVisibility(8);
                    }
                    final int i6 = 0;
                    goa.n(new Function0(hallBannerInfo, i65Var, nf4Var, uq2Var, i2, i4, strS, bs_id, i3, i6) { // from class: tq2
                        public final /* synthetic */ int a;
                        public final /* synthetic */ HallBannerInfo b;
                        public final /* synthetic */ i65 c;
                        public final /* synthetic */ nf4 d;
                        public final /* synthetic */ int e;
                        public final /* synthetic */ int f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ int f4227h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ int f4228i;

                        {
                            this.a = i6;
                            this.e = i2;
                            this.f = i4;
                            this.g = strS;
                            this.f4227h = bs_id;
                            this.f4228i = i3;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String tagId;
                            List<BannerTagInfo> themeList4;
                            String book_id;
                            String tagId2;
                            List<BannerTagInfo> themeList5;
                            String book_id2;
                            int i7 = this.a;
                            nf4 nf4Var2 = this.d;
                            i65 i65Var2 = this.c;
                            HallBannerInfo hallBannerInfo3 = this.b;
                            switch (i7) {
                                case 0:
                                    TextView textView3 = i65Var2.w;
                                    BannerJumpParam jump_param4 = hallBannerInfo3.getJump_param();
                                    String str2 = (jump_param4 == null || (book_id = jump_param4.getBook_id()) == null) ? "" : book_id;
                                    BannerJumpParam jump_param5 = hallBannerInfo3.getJump_param();
                                    BannerTagInfo bannerTagInfo4 = (jump_param5 == null || (themeList4 = jump_param5.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList4);
                                    Context context = textView3.getContext();
                                    context.getClass();
                                    String string = textView3.getText().toString();
                                    String str3 = (bannerTagInfo4 == null || (tagId = bannerTagInfo4.getTagId()) == null) ? "" : tagId;
                                    int i8 = nf4Var2.d;
                                    BannerJumpParam jump_param6 = hallBannerInfo3.getJump_param();
                                    uq2.a(context, string, this.e, str2, str3, i8, this.f, this.g, this.f4227h, this.f4228i, jump_param6 != null ? Integer.valueOf(jump_param6.getBook_type()) : null);
                                    break;
                                default:
                                    TextView textView4 = i65Var2.x;
                                    BannerJumpParam jump_param7 = hallBannerInfo3.getJump_param();
                                    String str4 = (jump_param7 == null || (book_id2 = jump_param7.getBook_id()) == null) ? "" : book_id2;
                                    BannerJumpParam jump_param8 = hallBannerInfo3.getJump_param();
                                    BannerTagInfo bannerTagInfo5 = (jump_param8 == null || (themeList5 = jump_param8.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.R(1, themeList5);
                                    Context context2 = textView4.getContext();
                                    context2.getClass();
                                    String string2 = textView4.getText().toString();
                                    String str5 = (bannerTagInfo5 == null || (tagId2 = bannerTagInfo5.getTagId()) == null) ? "" : tagId2;
                                    int i9 = nf4Var2.d;
                                    BannerJumpParam jump_param9 = hallBannerInfo3.getJump_param();
                                    uq2.a(context2, string2, this.e, str4, str5, i9, this.f, this.g, this.f4227h, this.f4228i, jump_param9 != null ? Integer.valueOf(jump_param9.getBook_type()) : null);
                                    break;
                            }
                            return Unit.a;
                        }
                    }, textView2);
                    final int i7 = 1;
                    goa.n(new Function0(hallBannerInfo, i65Var, nf4Var, uq2Var, i2, i4, strS, bs_id, i3, i7) { // from class: tq2
                        public final /* synthetic */ int a;
                        public final /* synthetic */ HallBannerInfo b;
                        public final /* synthetic */ i65 c;
                        public final /* synthetic */ nf4 d;
                        public final /* synthetic */ int e;
                        public final /* synthetic */ int f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ int f4227h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ int f4228i;

                        {
                            this.a = i7;
                            this.e = i2;
                            this.f = i4;
                            this.g = strS;
                            this.f4227h = bs_id;
                            this.f4228i = i3;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String tagId;
                            List<BannerTagInfo> themeList4;
                            String book_id;
                            String tagId2;
                            List<BannerTagInfo> themeList5;
                            String book_id2;
                            int i8 = this.a;
                            nf4 nf4Var2 = this.d;
                            i65 i65Var2 = this.c;
                            HallBannerInfo hallBannerInfo3 = this.b;
                            switch (i8) {
                                case 0:
                                    TextView textView3 = i65Var2.w;
                                    BannerJumpParam jump_param4 = hallBannerInfo3.getJump_param();
                                    String str2 = (jump_param4 == null || (book_id = jump_param4.getBook_id()) == null) ? "" : book_id;
                                    BannerJumpParam jump_param5 = hallBannerInfo3.getJump_param();
                                    BannerTagInfo bannerTagInfo4 = (jump_param5 == null || (themeList4 = jump_param5.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList4);
                                    Context context = textView3.getContext();
                                    context.getClass();
                                    String string = textView3.getText().toString();
                                    String str3 = (bannerTagInfo4 == null || (tagId = bannerTagInfo4.getTagId()) == null) ? "" : tagId;
                                    int i9 = nf4Var2.d;
                                    BannerJumpParam jump_param6 = hallBannerInfo3.getJump_param();
                                    uq2.a(context, string, this.e, str2, str3, i9, this.f, this.g, this.f4227h, this.f4228i, jump_param6 != null ? Integer.valueOf(jump_param6.getBook_type()) : null);
                                    break;
                                default:
                                    TextView textView4 = i65Var2.x;
                                    BannerJumpParam jump_param7 = hallBannerInfo3.getJump_param();
                                    String str4 = (jump_param7 == null || (book_id2 = jump_param7.getBook_id()) == null) ? "" : book_id2;
                                    BannerJumpParam jump_param8 = hallBannerInfo3.getJump_param();
                                    BannerTagInfo bannerTagInfo5 = (jump_param8 == null || (themeList5 = jump_param8.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.R(1, themeList5);
                                    Context context2 = textView4.getContext();
                                    context2.getClass();
                                    String string2 = textView4.getText().toString();
                                    String str5 = (bannerTagInfo5 == null || (tagId2 = bannerTagInfo5.getTagId()) == null) ? "" : tagId2;
                                    int i10 = nf4Var2.d;
                                    BannerJumpParam jump_param9 = hallBannerInfo3.getJump_param();
                                    uq2.a(context2, string2, this.e, str4, str5, i10, this.f, this.g, this.f4227h, this.f4228i, jump_param9 != null ? Integer.valueOf(jump_param9.getBook_type()) : null);
                                    break;
                            }
                            return Unit.a;
                        }
                    }, textView);
                    String strBookId = hallBannerInfo.getBook_id();
                    if (strBookId == null || strBookId.length() <= 0) {
                        frameLayout.getClass();
                        frameLayout.setVisibility(8);
                    } else {
                        AppCompatTextView appCompatTextView = i65Var.v;
                        appCompatTextView.getClass();
                        lb0.W(appCompatTextView, hallBannerInfo.getBook_type());
                        frameLayout.getClass();
                        frameLayout.setVisibility(0);
                    }
                    goa.n(new sq2(hallBannerInfo, nf4Var, uq2Var, bs_id, i3, i2, i4, arrayList2), i65Var.d);
                    int id = hallBannerInfo.getId();
                    StringBuilder sb = new StringBuilder();
                    sb.append(bs_id);
                    sb.append(id);
                    String string = sb.toString();
                    if (!arrayList.contains(string)) {
                        String strValueOf = String.valueOf(cVar.n);
                        String strS2 = cVar.s();
                        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                        String strD = ji1.D(hallBannerInfo);
                        BookMarkInfo book_mark2 = hallBannerInfo.getBook_mark();
                        com.newleaf.app.android.victor.report.kissreport.c.w(cVar2, "show", "main_scene", "discover", strD, null, null, 0, null, 0, 0, 0, bs_id, strValueOf, arrayList2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, 0, strS2, Integer.valueOf(nf4Var.d), uq2Var.getMLifecycleOwner(), 2032);
                        arrayList.add(string);
                    }
                    ConcurrentLinkedQueue concurrentLinkedQueue = gj.a;
                    BannerJumpParam jump_param4 = hallBannerInfo.getJump_param();
                    gj.b((jump_param4 == null || (start_play = jump_param4.getStart_play()) == null) ? null : start_play.getPlay_info(), "DiscoverNewBannerViewHolder3");
                    break;
                }
                break;
            default:
                BaseRecyclerViewViewHolder baseRecyclerViewViewHolder2 = (BaseRecyclerViewViewHolder) c0Var;
                baseRecyclerViewViewHolder2.getClass();
                of4 of4Var = (of4) this.b;
                HallBookShelf hallBookShelf2 = of4Var.b;
                ArrayList<HallBannerInfo> banners2 = hallBookShelf2.getBanners();
                if (banners2 != null && (hallBannerInfo2 = (HallBannerInfo) CollectionsKt.R(i2, banners2)) != null) {
                    vq2 vq2Var = (vq2) this.c;
                    g65 g65Var = (g65) baseRecyclerViewViewHolder2.getDataBinding();
                    int bs_id2 = hallBookShelf2.getBs_id();
                    hallBookShelf2.getBookshelf_name();
                    int i8 = of4Var.c;
                    c cVar3 = vq2Var.b;
                    int i9 = cVar3.n;
                    f6c.A(g65Var.q, hallBannerInfo2.getPic(), Integer.valueOf(R.drawable.bg_discover_hor_banner_place_img), null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(183.0f))), false, Integer.valueOf(z69.i()), 5944);
                    goa.n(new lq2(hallBannerInfo2, of4Var, vq2Var, bs_id2, i8, i2, i9), g65Var.d);
                    int id2 = hallBannerInfo2.getId();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bs_id2);
                    sb2.append(id2);
                    String string2 = sb2.toString();
                    ArrayList arrayList3 = vq2Var.c;
                    if (!arrayList3.contains(string2)) {
                        com.newleaf.app.android.victor.report.kissreport.c.w(lt8.a, "show", "main_scene", "discover", ji1.D(hallBannerInfo2), null, null, 0, null, 0, 0, 0, bs_id2, String.valueOf(cVar3.n), null, null, 0, cVar3.s(), Integer.valueOf(of4Var.d), vq2Var.getMLifecycleOwner(), 26608);
                        arrayList3.add(string2);
                    }
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = gj.a;
                    BannerJumpParam jump_param5 = hallBannerInfo2.getJump_param();
                    gj.b((jump_param5 == null || (start_play2 = jump_param5.getStart_play()) == null) ? null : start_play2.getPlay_info(), "DiscoverNewBannerViewHolder2");
                    break;
                }
                break;
        }
    }

    public Object n(a38 a38Var) {
        HashMap map = (HashMap) this.c;
        ic4 ic4Var = (ic4) map.get(a38Var);
        if (ic4Var == null) {
            ic4Var = new ic4(a38Var);
            map.put(a38Var, ic4Var);
        } else {
            a38Var.a();
        }
        ic4 ic4Var2 = ic4Var.d;
        ic4Var2.c = ic4Var.c;
        ic4Var.c.d = ic4Var2;
        ic4 ic4Var3 = (ic4) this.b;
        ic4Var.d = ic4Var3;
        ic4 ic4Var4 = ic4Var3.c;
        ic4Var.c = ic4Var4;
        ic4Var4.d = ic4Var;
        ic4Var.d.c = ic4Var;
        ArrayList arrayList = ic4Var.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return ic4Var.b.remove(size - 1);
        }
        return null;
    }

    public ci3 o(Object... objArr) {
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
            return (ci3) constructorA.newInstance(objArr);
        } catch (Exception e2) {
            l2c.q("Unexpected error creating extractor", e2);
            return null;
        }
    }

    @Override // defpackage.w29
    public void onError() {
        iy4 iy4Var = (iy4) this.b;
        new RuntimeException();
        ((heb) iy4Var.a).r.setBackgroundResource(R.drawable.icon_vip_limit_time_discount_float);
    }

    public mv8 p(Context context, com.bumptech.glide.a aVar, qr5 qr5Var, w wVar, boolean z) {
        hya.k();
        hya.k();
        HashMap map = (HashMap) this.b;
        mv8 mv8Var = (mv8) map.get(qr5Var);
        if (mv8Var != null) {
            return mv8Var;
        }
        xr5 xr5Var = new xr5(qr5Var);
        mv8 mv8VarI = ((ov8) this.c).i(aVar, xr5Var, new s62(this, wVar), context);
        map.put(qr5Var, mv8VarI);
        xr5Var.i(new gs5(this, qr5Var));
        if (z) {
            mv8VarI.onStart();
        }
        return mv8VarI;
    }

    public synchronized Map q() {
        try {
            if (((Map) this.c) == null) {
                this.c = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.c;
    }

    public Object r(l26 l26Var) {
        return (kl9) this.c;
    }

    @Override // defpackage.w29
    public void s(d dVar) {
        dVar.getClass();
        SVGAImageView sVGAImageView = (SVGAImageView) this.c;
        sVGAImageView.setImageDrawable(new t29(dVar));
        sVGAImageView.d();
    }

    public Object t(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        l26 l26Var = (l26) this.b;
        l26Var.a = f;
        l26Var.b = f2;
        l26Var.c = obj;
        l26Var.d = obj2;
        l26Var.e = f3;
        l26Var.f = f4;
        l26Var.g = f5;
        return r(l26Var);
    }

    public String toString() {
        switch (this.a) {
            case 19:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                ic4 ic4Var = (ic4) this.b;
                ic4 ic4Var2 = ic4Var.c;
                boolean z = false;
                while (!ic4Var2.equals(ic4Var)) {
                    sb.append('{');
                    sb.append(ic4Var2.a);
                    sb.append(':');
                    ArrayList arrayList = ic4Var2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    ic4Var2 = ic4Var2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u() throws IOException {
        String str = (String) this.b;
        if (((FileChannel) this.c) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.c = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.c;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.c = null;
            l2c.q(yz0.h("Unable to lock file: '", str, "'."), th);
        }
    }

    public void w(a38 a38Var, Object obj) {
        HashMap map = (HashMap) this.c;
        ic4 ic4Var = (ic4) map.get(a38Var);
        if (ic4Var == null) {
            ic4Var = new ic4(a38Var);
            ic4Var.d = ic4Var;
            ic4 ic4Var2 = (ic4) this.b;
            ic4Var.d = ic4Var2.d;
            ic4Var.c = ic4Var2;
            ic4Var2.d = ic4Var;
            ic4Var.d.c = ic4Var;
            map.put(a38Var, ic4Var);
        } else {
            a38Var.a();
        }
        if (ic4Var.b == null) {
            ic4Var.b = new ArrayList();
        }
        ic4Var.b.add(obj);
    }

    public Object x() {
        ic4 ic4Var = (ic4) this.b;
        ic4 ic4Var2 = ic4Var.d;
        while (true) {
            boolean zEquals = ic4Var2.equals(ic4Var);
            Object obj = ic4Var2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = ic4Var2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? ic4Var2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            ic4 ic4Var3 = ic4Var2.d;
            ic4Var3.c = ic4Var2.c;
            ic4Var2.c.d = ic4Var3;
            ((HashMap) this.c).remove(obj);
            ((a38) obj).a();
            ic4Var2 = ic4Var2.d;
        }
    }

    @Override // defpackage.ry6
    public void onError(String str) {
        ((DiscoverFirstChannelFragment) this.b).u = false;
        jl5.t("NegativeFeedBackTipsManager.prepareResources() error = ", str, "DiscoverFirstChannelFragment");
    }

    @Override // defpackage.gm3
    public void g(File file) {
    }

    @Override // defpackage.gm3
    public void h(File file) {
    }

    public /* synthetic */ j72(int i2, boolean z) {
        this.a = i2;
    }

    public /* synthetic */ j72(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.b = obj2;
        this.c = obj;
    }

    public j72(ScaleType scaleType, gb6 gb6Var) {
        this.a = 21;
        scaleType.getClass();
        this.b = scaleType;
        this.c = gb6Var;
    }

    public j72(ov8 ov8Var) {
        this.a = 25;
        this.b = new HashMap();
        this.c = ov8Var;
    }

    public /* synthetic */ j72(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public j72(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView) {
        this.a = 22;
        this.b = imageView;
        this.c = appCompatTextView;
    }

    public j72(String str) {
        this.a = 13;
        this.b = str.concat(".lck");
    }

    public j72(kl9 kl9Var) {
        this.a = 28;
        this.b = new l26();
        this.c = kl9Var;
    }

    public j72(Context context) {
        this.a = 3;
        this.b = context;
        this.c = new ll4(7);
    }

    public j72(Animation animation) {
        this.a = 17;
        this.b = animation;
        this.c = null;
    }

    public j72(Animator animator) {
        this.a = 17;
        this.b = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.play(animator);
    }

    public j72(ou0 ou0Var) {
        this.a = 0;
        this.c = ou0Var;
        this.b = new ArrayList();
    }

    public j72(jc2 jc2Var) {
        this.a = 4;
        this.c = jc2Var;
    }

    public j72(o52 o52Var) {
        this.a = 2;
        this.b = o52Var;
        this.c = new AtomicBoolean(false);
    }
}
