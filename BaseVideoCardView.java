package com.newleaf.app.android.victor.player.ad.view;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.player.ad.VideoCardData;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.ab6;
import defpackage.b0;
import defpackage.bbb;
import defpackage.bt1;
import defpackage.c81;
import defpackage.cd1;
import defpackage.ct1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.ebb;
import defpackage.goa;
import defpackage.j72;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.l2c;
import defpackage.lg;
import defpackage.lt8;
import defpackage.m96;
import defpackage.ph0;
import defpackage.pq;
import defpackage.qh0;
import defpackage.qr5;
import defpackage.qx1;
import defpackage.rh0;
import defpackage.rv;
import defpackage.rx1;
import defpackage.u3b;
import defpackage.u8b;
import defpackage.v10;
import defpackage.v69;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xx1;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zg0;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u000bR$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109¨\u0006?"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/BaseVideoCardView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getReportStoryId", "()Ljava/lang/String;", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "Landroid/widget/TextView;", "textView", "", "setVideoCardButtonFallbackBackground", "(Landroid/widget/TextView;)V", "", "getCurrentEpisodeAspectRatio", "()F", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getReportSourceEpisode", "()Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getSwipeHintText", "Lu3b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lu3b;", "getCacheData", "()Lu3b;", "setCacheData", "(Lu3b;)V", "cacheData", "Lcom/newleaf/app/android/victor/player/ad/d;", "e", "Lcom/newleaf/app/android/victor/player/ad/d;", "getVideoCardManager", "()Lcom/newleaf/app/android/victor/player/ad/d;", "setVideoCardManager", "(Lcom/newleaf/app/android/victor/player/ad/d;)V", "videoCardManager", "", "f", "I", "getCountdownValue", "()I", "setCountdownValue", "(I)V", "countdownValue", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "getOnCompleted", "()Lkotlin/jvm/functions/Function0;", "setOnCompleted", "(Lkotlin/jvm/functions/Function0;)V", "onCompleted", "h", "getOnError", "setOnError", "onError", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseVideoCardView extends FrameLayout implements LifecycleEventObserver {
    public static final /* synthetic */ int r = 0;
    public rh0 a;
    public boolean b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public u3b cacheData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public d videoCardManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int countdownValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Function0 onCompleted;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Function0 onError;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2172i;
    public boolean j;
    public boolean k;
    public final LinkedHashSet l;
    public ValueAnimator m;
    public boolean n;
    public final boolean o;
    public boolean p;
    public boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.countdownValue = 5;
        this.l = new LinkedHashSet();
        this.p = u8b.o(context);
        this.q = z69.c;
        if (this.o) {
            return;
        }
        this.o = true;
        rv.X(this, new b0(this, 22));
    }

    private final float getCurrentEpisodeAspectRatio() {
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            ebb viewModelStore = activity.getViewModelStore();
            bbb defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
            cw1 defaultViewModelCreationExtras = activity.getDefaultViewModelCreationExtras();
            viewModelStore.getClass();
            defaultViewModelProviderFactory.getClass();
            defaultViewModelCreationExtras.getClass();
            pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
            c81 c81VarA = wq8.a(h.class);
            String qualifiedName = c81VarA.getQualifiedName();
            if (qualifiedName == null) {
                zg0.p("Local and anonymous classes can not be ViewModels");
                return 0.0f;
            }
            EpisodeEntity episodeEntity = ((h) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName))).F;
            if (episodeEntity != null) {
                return episodeEntity.getAspectRatio();
            }
        }
        return 0.0f;
    }

    private final EpisodeEntity getReportSourceEpisode() {
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            ebb viewModelStore = activity.getViewModelStore();
            bbb defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
            cw1 defaultViewModelCreationExtras = activity.getDefaultViewModelCreationExtras();
            viewModelStore.getClass();
            defaultViewModelProviderFactory.getClass();
            defaultViewModelCreationExtras.getClass();
            pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
            c81 c81VarA = wq8.a(h.class);
            String qualifiedName = c81VarA.getQualifiedName();
            if (qualifiedName != null) {
                h hVar = (h) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
                EpisodeEntity episodeEntityK = hVar.K();
                return episodeEntityK == null ? hVar.F : episodeEntityK;
            }
            zg0.p("Local and anonymous classes can not be ViewModels");
        }
        return null;
    }

    private final String getSwipeHintText() {
        VideoCardData videoCardData;
        String swipe_hint_text;
        u3b u3bVar = this.cacheData;
        if (u3bVar != null && (videoCardData = u3bVar.a) != null && (swipe_hint_text = videoCardData.getSwipe_hint_text()) != null) {
            if (swipe_hint_text.length() <= 0) {
                swipe_hint_text = null;
            }
            if (swipe_hint_text != null) {
                return swipe_hint_text;
            }
        }
        String strO = ji1.o(R.string.skip);
        strO.getClass();
        return strO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVideoCardButtonFallbackBackground(TextView textView) {
        textView.setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#FFF0DC"), 0.0f), new qx1(Color.parseColor("#F4C07D"), 1.0f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), z69.b(4.0f), null, 0.0f, 0.0f, null, 0.0f, 0.0f, 508));
    }

    public final void b(j72 j72Var) {
        ((ImageView) j72Var.b).setImageResource(R.drawable.icon_native_ad_move_arrow);
        ((AppCompatTextView) j72Var.c).setText(getSwipeHintText());
        if (this.b) {
            return;
        }
        this.b = true;
        Function0 function0 = this.onCompleted;
        if (function0 != null) {
            function0.invoke();
        }
        h();
    }

    public final void c() {
        if (this.a == null || this.b || this.countdownValue <= 0) {
            return;
        }
        this.c = true;
    }

    public final void d() {
        t();
        r();
        d dVar = this.videoCardManager;
        if (dVar != null && dVar.n == this) {
            dVar.z(this);
        }
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this);
        }
    }

    public final String e(int i2) {
        VideoCardData videoCardData;
        u3b u3bVar = this.cacheData;
        String request_delay_text = (u3bVar == null || (videoCardData = u3bVar.a) == null) ? null : videoCardData.getRequest_delay_text();
        return (request_delay_text == null || request_delay_text.length() == 0) ? dv9.f(i2, "s") : kotlin.text.d.u(request_delay_text, "-F_P-", String.valueOf(i2), false);
    }

    public void f(v69 v69Var) {
        v69Var.getClass();
    }

    @Nullable
    public final AppCompatActivity getActivity() {
        Context context = getContext();
        context.getClass();
        Activity activityB = a.b(context);
        if (activityB instanceof AppCompatActivity) {
            return (AppCompatActivity) activityB;
        }
        return null;
    }

    @Nullable
    public final u3b getCacheData() {
        return this.cacheData;
    }

    public final int getCountdownValue() {
        return this.countdownValue;
    }

    @Nullable
    public final Function0<Unit> getOnCompleted() {
        return this.onCompleted;
    }

    @Nullable
    public final Function0<Unit> getOnError() {
        return this.onError;
    }

    @Nullable
    public String getReportStoryId() {
        return null;
    }

    @Nullable
    public final d getVideoCardManager() {
        return this.videoCardManager;
    }

    public void i() {
        t();
        d dVar = this.videoCardManager;
        if (dVar == null || dVar.n != this) {
            return;
        }
        dVar.y = true;
        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = dVar.r;
        if (aVar != null) {
            try {
                if (aVar.isPlaying()) {
                    aVar.pause();
                }
            } catch (Exception e) {
                yz0.n(e, "card audio bgm pause error=", "VideoCardManager");
            }
        }
    }

    public void j() {
        this.c = false;
        if (this.n) {
            q();
        }
        d dVar = this.videoCardManager;
        if (dVar == null || dVar.n != this) {
            return;
        }
        dVar.y = false;
        String str = dVar.p;
        if (str == null || str.length() == 0) {
            dVar.u(this);
            return;
        }
        if (dVar.r != null) {
            if (dVar.s) {
                dVar.C();
            }
        } else {
            String str2 = dVar.o;
            if (str2 == null) {
                return;
            }
            dVar.w(this, str2, str);
        }
    }

    public final void k(String str) {
        String book_id;
        Object linkedHashMap;
        VideoCardData videoCardData;
        String chapter_id;
        EpisodeEntity reportSourceEpisode = getReportSourceEpisode();
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        String str2 = "";
        if (reportSourceEpisode == null || (book_id = reportSourceEpisode.getBook_id()) == null) {
            book_id = "";
        }
        linkedHashMapN.put("referrer_story_id", book_id);
        if (reportSourceEpisode != null && (chapter_id = reportSourceEpisode.getChapter_id()) != null) {
            str2 = chapter_id;
        }
        linkedHashMapN.put("referrer_chap_id", str2);
        linkedHashMapN.put("referrer_chap_order_id", Integer.valueOf(reportSourceEpisode != null ? reportSourceEpisode.getSerial_number() : 0));
        String reportStoryId = getReportStoryId();
        if (reportStoryId != null) {
            if (reportStoryId.length() <= 0) {
                reportStoryId = null;
            }
            if (reportStoryId != null) {
                linkedHashMapN.put("_story_id", reportStoryId);
            }
        }
        u3b u3bVar = this.cacheData;
        if (u3bVar == null || (videoCardData = u3bVar.a) == null || (linkedHashMap = videoCardData.getCard_data()) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMapN.put("card_info", linkedHashMap);
        lt8.a.I("m_custom_event", "full_screen_card_click", linkedHashMapN);
    }

    public final void l() {
        if (this.k) {
            return;
        }
        this.k = true;
        k("load_fail_3s");
    }

    public final void m() {
        VideoCardData videoCardData;
        if (this.j) {
            return;
        }
        u3b u3bVar = this.cacheData;
        if (((u3bVar == null || (videoCardData = u3bVar.a) == null) ? null : videoCardData.getCard_data()) == null) {
            return;
        }
        this.j = true;
        k("show");
    }

    public final void n(String str, AppCompatImageView appCompatImageView, TextView textView) {
        appCompatImageView.getClass();
        textView.getClass();
        View[] viewArr = {appCompatImageView, textView};
        boolean z = false;
        for (int i2 = 0; i2 < 2; i2++) {
            z = this.l.add(viewArr[i2]) || z;
        }
        if (z && this.n) {
            q();
        }
        String str2 = (str == null || str.length() <= 0) ? null : str;
        float fB = z69.b(4.0f);
        jr0.O(appCompatImageView, fB);
        jr0.O(textView, fB);
        setVideoCardButtonFallbackBackground(textView);
        appCompatImageView.setImageDrawable(null);
        appCompatImageView.setTag(R.id.key_tag_video_card_button_bg_url, str2);
        if (str2 == null) {
            appCompatImageView.setVisibility(4);
            return;
        }
        appCompatImageView.setVisibility(4);
        Set set = x94.a;
        x94.g(str2, appCompatImageView, null, null, new qh0(appCompatImageView, str2, this, textView), null, false, false, false, null, 8172);
    }

    public void o() {
        qr5 lifecycle;
        this.j = false;
        this.k = false;
        this.n = true;
        q();
        m();
        this.b = false;
        AppCompatActivity activity = getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.c(this);
            lifecycle.a(this);
        }
        d dVar = this.videoCardManager;
        if (dVar != null) {
            dVar.u(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.gravity != 1) {
            layoutParams2.gravity = 1;
            setLayoutParams(layoutParams2);
        }
        if (this.f2172i) {
            return;
        }
        this.f2172i = true;
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        qr5 lifecycle;
        super.onDetachedFromWindow();
        t();
        r();
        d dVar = this.videoCardManager;
        if (dVar != null && dVar.n == this) {
            dVar.z(this);
        }
        AppCompatActivity activity = getActivity();
        if (activity == null || (lifecycle = activity.getLifecycle()) == null) {
            return;
        }
        lifecycle.c(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size;
        int iIntValue;
        Context context = getContext();
        context.getClass();
        if (u8b.o(context)) {
            float currentEpisodeAspectRatio = getCurrentEpisodeAspectRatio();
            if (currentEpisodeAspectRatio > 0.0f && (size = View.MeasureSpec.getSize(i3)) > 0) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (currentEpisodeAspectRatio > 1.0f) {
                    currentEpisodeAspectRatio = 0.48200515f;
                }
                int iC = m96.c(size * currentEpisodeAspectRatio);
                int i4 = iC >= 1 ? iC : 1;
                Integer numValueOf = Integer.valueOf(size2);
                if (size2 <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : iC;
                if (i4 <= iIntValue) {
                    iIntValue = i4;
                }
            } else {
                iIntValue = goa.e(375.0f);
            }
            i2 = View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824);
        }
        super.onMeasure(i2, i3);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        switch (ph0.$EnumSwitchMapping$0[lifecycle$Event.ordinal()]) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
                break;
            case 3:
                j();
                break;
            case 4:
                i();
                break;
            default:
                l2c.g();
                break;
        }
    }

    public final void p(j72 j72Var) {
        bt1 bt1Var;
        j72Var.getClass();
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        r();
        if (this.countdownValue <= 0) {
            b(j72Var);
            return;
        }
        this.b = false;
        ImageView imageView = (ImageView) j72Var.b;
        AppCompatTextView appCompatTextView = (AppCompatTextView) j72Var.c;
        imageView.setImageResource(R.drawable.icon_native_ad_lock);
        appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        appCompatTextView.setText(e(this.countdownValue));
        rh0 rh0Var = new rh0(this, j72Var);
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(1000)) {
            bt1Var = (bt1) js1.g(1000, ab6Var.B());
        } else {
            bt1Var = new bt1(1000);
            ab6Var.B().put(1000, bt1Var);
        }
        bt1Var.b(activity, 0L, rh0Var);
        this.a = rh0Var;
    }

    public final void q() {
        LinkedHashSet<View> linkedHashSet = this.l;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        t();
        for (View view : linkedHashSet) {
            view.setScaleX(0.98f);
            view.setScaleY(0.98f);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.98f, 1.04f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new lg(this, 1));
        valueAnimatorOfFloat.start();
        this.m = valueAnimatorOfFloat;
    }

    public final void r() {
        bt1 bt1Var;
        rh0 rh0Var = this.a;
        if (rh0Var != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(rh0Var);
        }
        this.a = null;
        this.c = false;
    }

    public final void s() {
        if (!this.c || this.a == null) {
            r();
        }
    }

    public final void setCacheData(@Nullable u3b u3bVar) {
        this.cacheData = u3bVar;
    }

    public final void setCountdownValue(int i2) {
        this.countdownValue = i2;
    }

    public final void setOnCompleted(@Nullable Function0<Unit> function0) {
        this.onCompleted = function0;
    }

    public final void setOnError(@Nullable Function0<Unit> function0) {
        this.onError = function0;
    }

    public final void setVideoCardManager(@Nullable d dVar) {
        this.videoCardManager = dVar;
    }

    public final void t() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.m = null;
        for (View view : this.l) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    public void g() {
    }

    public void h() {
    }
}
