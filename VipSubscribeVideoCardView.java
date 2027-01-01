package com.newleaf.app.android.victor.player.ad.view;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent;
import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import defpackage.bbb;
import defpackage.c81;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fo8;
import defpackage.goa;
import defpackage.j72;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.le1;
import defpackage.lt8;
import defpackage.m15;
import defpackage.nhb;
import defpackage.nw7;
import defpackage.oc2;
import defpackage.ohb;
import defpackage.pf5;
import defpackage.pq;
import defpackage.px8;
import defpackage.q0a;
import defpackage.qhb;
import defpackage.qpa;
import defpackage.qx1;
import defpackage.rea;
import defpackage.rhb;
import defpackage.rx1;
import defpackage.tx1;
import defpackage.u8b;
import defpackage.ux1;
import defpackage.v69;
import defpackage.vr9;
import defpackage.wj1;
import defpackage.wq8;
import defpackage.wx1;
import defpackage.x3b;
import defpackage.x94;
import defpackage.xx1;
import defpackage.y02;
import defpackage.yz0;
import defpackage.z6;
import defpackage.z69;
import defpackage.zg0;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u001b\u0018\u00002\u00020\u0001:\u0001(B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\fR\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/VipSubscribeVideoCardView;", "Lcom/newleaf/app/android/victor/player/ad/view/BaseVideoCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/newleaf/app/android/victor/player/ad/VipSubscribeVideoCardContent;", "item", "", "setHeadBackground", "(Lcom/newleaf/app/android/victor/player/ad/VipSubscribeVideoCardContent;)V", "setSubscribeButtonStyle", "setButtonBackground", "Lpf5;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lpf5;", "mBinding", "t", "Lcom/newleaf/app/android/victor/player/ad/VipSubscribeVideoCardContent;", "getItem", "()Lcom/newleaf/app/android/victor/player/ad/VipSubscribeVideoCardContent;", "setItem", "rhb", "B", "getMPayCallBack", "()Lrhb;", "mPayCallBack", "Lcom/newleaf/app/android/victor/player/view/h;", "getMViewModel", "()Lcom/newleaf/app/android/victor/player/view/h;", "mViewModel", "", "getReportOrderSrc", "()Ljava/lang/String;", "reportOrderSrc", "q0a", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipSubscribeVideoCardView extends BaseVideoCardView {
    public static final /* synthetic */ int C = 0;
    public final long A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Lazy mPayCallBack;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public VipSubscribeVideoCardContent item;
    public final String u;
    public VipSkuDetail v;
    public ReportBean w;
    public long x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipSubscribeVideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new nw7(this, 22));
        this.u = "";
        this.A = 500L;
        this.mPayCallBack = a.b(new ohb(this, 1));
    }

    public static EpisodeEntity D(h hVar) {
        EpisodeEntity episodeEntityK;
        if (hVar != null && (episodeEntityK = hVar.K()) != null) {
            return episodeEntityK;
        }
        if (hVar != null) {
            return hVar.F;
        }
        return null;
    }

    public static String F(VipSubscribeVideoCardContent vipSubscribeVideoCardContent) {
        String vip_sub;
        String gname;
        String vipTitle;
        VipSkuDetail product = vipSubscribeVideoCardContent.getProduct();
        String str = null;
        if (product != null && (vipTitle = product.getVipTitle()) != null) {
            if (vipTitle.length() <= 0) {
                vipTitle = null;
            }
            if (vipTitle != null) {
                return vipTitle;
            }
        }
        if (product == null || (vip_sub = product.getVip_sub()) == null || vip_sub.length() <= 0) {
            vip_sub = null;
        }
        if (vip_sub != null) {
            return vip_sub;
        }
        if (product != null && (gname = product.getGname()) != null && gname.length() > 0) {
            str = gname;
        }
        return str == null ? "" : str;
    }

    public static void M(VipSubscribeVideoCardView vipSubscribeVideoCardView, View view, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i2) {
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            num3 = null;
        }
        if ((i2 & 16) != 0) {
            num4 = null;
        }
        if ((i2 & 32) != 0) {
            num5 = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = num.intValue();
        if (num2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = num2.intValue();
        }
        if (num3 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = num3.intValue();
        }
        if (num4 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = num4.intValue();
        }
        if (num5 != null) {
            int iIntValue = num5.intValue();
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iIntValue;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = iIntValue;
            layoutParams2.setMarginStart(iIntValue);
            layoutParams2.setMarginEnd(iIntValue);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pf5 getMBinding() {
        return (pf5) this.mBinding.getValue();
    }

    private final rhb getMPayCallBack() {
        return (rhb) this.mPayCallBack.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h getMViewModel() {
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
                return (h) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
            }
            zg0.p("Local and anonymous classes can not be ViewModels");
        }
        return null;
    }

    private final String getReportOrderSrc() {
        return "multifunctional_full_screen_info_card";
    }

    private final void setButtonBackground(VipSubscribeVideoCardContent item) {
        String button_background_img = item.getButton_background_img();
        AppCompatImageView appCompatImageView = getMBinding().s;
        appCompatImageView.getClass();
        TextView textView = getMBinding().z;
        textView.getClass();
        n(button_background_img, appCompatImageView, textView);
    }

    private final void setHeadBackground(VipSubscribeVideoCardContent item) {
        Set set = x94.a;
        String normal_background_img = item.getNormal_background_img();
        ImageView imageView = getMBinding().t;
        imageView.getClass();
        Integer numValueOf = Integer.valueOf(R.drawable.bg_video_card_vip_sub_head);
        x94.g(normal_background_img, imageView, numValueOf, numValueOf, null, null, false, false, false, null, 8048);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    private final void setSubscribeButtonStyle(VipSubscribeVideoCardContent item) {
        String price;
        String immediately_text;
        String strConcat;
        Object objH;
        TextView textView = getMBinding().z;
        VipSkuDetail product = item.getProduct();
        if (product != null && (price = product.getPromotion_price()) != null) {
            if (price.length() <= 0 || price.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL) || price.equals("null")) {
                price = null;
            }
            if (price == null) {
                if (product != null) {
                    price = null;
                } else {
                    price = null;
                }
            }
        } else if (product != null || (price = product.getPrice()) == null || price.length() <= 0 || price.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL) || price.equals("null")) {
            price = null;
        }
        String button_text = item.getButton_text();
        if (button_text == null) {
            if (product != null || (immediately_text = product.getImmediately_text()) == null) {
                button_text = null;
            } else {
                if (immediately_text.length() <= 0) {
                    immediately_text = null;
                }
                button_text = immediately_text;
            }
            if (button_text == null) {
                if (price != null) {
                    button_text = yz0.h("$", price, " for VIP");
                } else {
                    button_text = null;
                }
                if (button_text == null) {
                    button_text = F(item);
                }
            }
        } else {
            if (button_text.length() <= 0) {
                button_text = null;
            }
            if (button_text == null) {
                if (product != null) {
                    button_text = null;
                } else {
                    button_text = null;
                }
                if (button_text == null) {
                    if (price != null) {
                        button_text = yz0.h("$", price, " for VIP");
                    } else {
                        button_text = null;
                    }
                    if (button_text == null) {
                        button_text = F(item);
                    }
                }
            }
        }
        textView.setText(button_text);
        TextView textView2 = getMBinding().z;
        String button_text_color = item.getButton_text_color();
        if (button_text_color == null) {
            strConcat = "#401A06";
        } else {
            strConcat = button_text_color.length() > 0 ? button_text_color : null;
            if (strConcat == null) {
                strConcat = "#401A06";
            }
        }
        if (!d.y(strConcat, SubSlotAdStatusManager.SPLIT_S, false)) {
            strConcat = SubSlotAdStatusManager.SPLIT_S.concat(strConcat);
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(strConcat)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            objH = Integer.valueOf(Color.parseColor("#401A06"));
        }
        textView2.setTextColor(((Number) objH).intValue());
        setButtonBackground(item);
    }

    public static Unit u(VipSubscribeVideoCardView vipSubscribeVideoCardView, VipSubscribeVideoCardContent vipSubscribeVideoCardContent) {
        if (vipSubscribeVideoCardView.y) {
            return Unit.a;
        }
        vipSubscribeVideoCardView.c();
        VipSkuDetail product = vipSubscribeVideoCardContent.getProduct();
        AppCompatActivity activity = vipSubscribeVideoCardView.getActivity();
        if (activity != null) {
            if (product == null) {
                rea.g(R.string.network_exception_des);
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - vipSubscribeVideoCardView.x >= vipSubscribeVideoCardView.A) {
                    vipSubscribeVideoCardView.x = jElapsedRealtime;
                    vipSubscribeVideoCardView.k("pay_click");
                    vipSubscribeVideoCardView.v = product;
                    ReportBean reportBeanC = vipSubscribeVideoCardView.C();
                    vipSubscribeVideoCardView.w = reportBeanC;
                    com.newleaf.app.android.victor.paylib.a.l.h(activity, vipSubscribeVideoCardView.v, reportBeanC, vipSubscribeVideoCardView.getMPayCallBack());
                }
            }
        }
        return Unit.a;
    }

    public static Unit v(VipSubscribeVideoCardView vipSubscribeVideoCardView, VipSubscribeVideoCardContent vipSubscribeVideoCardContent, int i2) {
        vipSubscribeVideoCardContent.getClass();
        vipSubscribeVideoCardView.item = vipSubscribeVideoCardContent;
        vipSubscribeVideoCardView.setCountdownValue(i2);
        vipSubscribeVideoCardView.g();
        vipSubscribeVideoCardView.J();
        vipSubscribeVideoCardView.m();
        vipSubscribeVideoCardView.I();
        j72 j72Var = vipSubscribeVideoCardView.getMBinding().r;
        j72Var.getClass();
        vipSubscribeVideoCardView.p(j72Var);
        return Unit.a;
    }

    public static final void y(VipSubscribeVideoCardView vipSubscribeVideoCardView) {
        AppCompatActivity activity = vipSubscribeVideoCardView.getActivity();
        if (activity == null) {
            return;
        }
        VipSkuDetail vipSkuDetail = vipSubscribeVideoCardView.v;
        if (vipSkuDetail == null) {
            rea.h(activity, R.string.pay_cancel);
            return;
        }
        h mViewModel = vipSubscribeVideoCardView.getMViewModel();
        EpisodeEntity episodeEntityD = D(mViewModel);
        wj1 wj1Var = null;
        EnterStoreBookData enterStoreBookData = episodeEntityD != null ? new EnterStoreBookData(episodeEntityD.getBook_id(), episodeEntityD.getT_book_id(), episodeEntityD.getChapter_id(), episodeEntityD.getSerial_number()) : null;
        ReportBean reportBeanC = vipSubscribeVideoCardView.w;
        if (reportBeanC == null) {
            reportBeanC = vipSubscribeVideoCardView.C();
        }
        ReportBean reportBean = reportBeanC;
        reportBean.setPopPosition(PopPosition.PLAYER.getValue());
        p pVar = p.a;
        int vip_type = vipSkuDetail.getVip_type();
        m15 m15Var = new m15(activity, 1);
        le1 le1Var = new le1(vipSubscribeVideoCardView, mViewModel, activity, episodeEntityD, 5);
        if (mViewModel != null) {
            wj1Var = new wj1(108, b.a(mViewModel, episodeEntityD), 4);
        }
        p.t(activity, reportBean, vip_type, enterStoreBookData, m15Var, le1Var, wj1Var, null, 128);
    }

    public static final void z(VipSubscribeVideoCardView vipSubscribeVideoCardView, AppCompatActivity appCompatActivity, WebPayConfig webPayConfig, Integer num) {
        EpisodeEntity episodeEntityD = D(vipSubscribeVideoCardView.getMViewModel());
        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
        purchaseFailReportInfo.setSceneName("chap_play_scene");
        purchaseFailReportInfo.setPageName("player");
        purchaseFailReportInfo.setBookId(episodeEntityD != null ? episodeEntityD.getBook_id() : null);
        purchaseFailReportInfo.setChapterId(episodeEntityD != null ? episodeEntityD.getChapter_id() : null);
        purchaseFailReportInfo.setChapterOrderId(episodeEntityD != null ? Integer.valueOf(episodeEntityD.getSerial_number()) : null);
        purchaseFailReportInfo.setSkuPayType(13);
        new oc2(appCompatActivity, purchaseFailReportInfo, webPayConfig, num, vipSubscribeVideoCardView.getMPayCallBack()).s();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final void A() {
        boolean z;
        if (z69.c) {
            Context context = getContext();
            context.getClass();
            if (u8b.o(context)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        getMBinding().C.setVisibility(z ? 0 : 8);
        getMBinding().D.setVisibility(z ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = getMBinding().E.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
            layoutParams2.f198i = getMBinding().A.getId();
            layoutParams2.j = -1;
            layoutParams2.l = getMBinding().A.getId();
            layoutParams2.k = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -z69.a(44.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = -z69.a(98.0f);
            getMBinding().E.setLayoutParams(layoutParams2);
        }
        if (z69.c) {
            Context context2 = getContext();
            context2.getClass();
            if (!u8b.o(context2)) {
                FrameLayout frameLayout = getMBinding().q;
                frameLayout.getClass();
                M(this, frameLayout, Integer.valueOf(z69.a(484.0f)), Integer.valueOf(z69.a(484.0f)), null, null, null, 56);
                View view = getMBinding().B;
                view.getClass();
                M(this, view, Integer.valueOf(z69.a(485.0f)), Integer.valueOf(z69.a(320.0f)), null, null, null, 56);
                TextView textView = getMBinding().A;
                textView.getClass();
                M(this, textView, Integer.valueOf(z69.a(453.0f)), null, Integer.valueOf(z69.a(439.0f)), null, 0, 20);
                ImageView imageView = getMBinding().u;
                imageView.getClass();
                M(this, imageView, Integer.valueOf(z69.a(329.0f)), Integer.valueOf(z69.a(10.0f)), Integer.valueOf(z69.a(36.0f)), null, null, 48);
                AutoPollRecyclerView autoPollRecyclerView = getMBinding().x;
                autoPollRecyclerView.getClass();
                M(this, autoPollRecyclerView, Integer.valueOf(z69.a(767.0f)), Integer.valueOf(z69.a(112.0f)), Integer.valueOf(z69.a(36.0f)), null, null, 48);
                AppCompatImageView appCompatImageView = getMBinding().s;
                appCompatImageView.getClass();
                M(this, appCompatImageView, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(20.0f)), Integer.valueOf(z69.a(16.0f)), 8);
                TextView textView2 = getMBinding().z;
                textView2.getClass();
                M(this, textView2, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(20.0f)), Integer.valueOf(z69.a(16.0f)), 8);
                return;
            }
        }
        FrameLayout frameLayout2 = getMBinding().q;
        frameLayout2.getClass();
        M(this, frameLayout2, Integer.valueOf(z69.a(375.0f)), Integer.valueOf(z69.a(375.0f)), null, null, null, 56);
        View view2 = getMBinding().B;
        view2.getClass();
        M(this, view2, -1, Integer.valueOf(z69.a(320.0f)), null, null, null, 56);
        TextView textView3 = getMBinding().A;
        textView3.getClass();
        M(this, textView3, 0, null, Integer.valueOf(z69.a(340.0f)), null, Integer.valueOf(z69.a(16.0f)), 20);
        ImageView imageView2 = getMBinding().u;
        imageView2.getClass();
        M(this, imageView2, Integer.valueOf(z69.a(329.0f)), Integer.valueOf(z69.a(10.0f)), Integer.valueOf(z69.a(17.0f)), null, null, 48);
        AutoPollRecyclerView autoPollRecyclerView2 = getMBinding().x;
        autoPollRecyclerView2.getClass();
        M(this, autoPollRecyclerView2, Integer.valueOf(z69.a(519.0f)), Integer.valueOf(z69.a(140.0f)), Integer.valueOf(z69.a(24.0f)), null, null, 48);
        AppCompatImageView appCompatImageView2 = getMBinding().s;
        appCompatImageView2.getClass();
        M(this, appCompatImageView2, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
        TextView textView4 = getMBinding().z;
        textView4.getClass();
        M(this, textView4, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
    }

    public final void B() {
        K();
        G();
        A();
        requestLayout();
        getMBinding().d.requestLayout();
        VipSubscribeVideoCardContent vipSubscribeVideoCardContent = this.item;
        if (vipSubscribeVideoCardContent != null) {
            setSubscribeButtonStyle(vipSubscribeVideoCardContent);
            getMBinding().x.post(new nhb(this, 0));
        }
    }

    public final ReportBean C() {
        String book_id;
        String chapter_id;
        UnlockModelBean unlockModelBean;
        String t_book_id;
        h mViewModel = getMViewModel();
        EpisodeEntity episodeEntityD = D(mViewModel);
        ReportBean reportBean = new ReportBean();
        String str = "";
        if (episodeEntityD == null || (book_id = episodeEntityD.getBook_id()) == null) {
            book_id = "";
        }
        reportBean.setBookId(book_id);
        if (episodeEntityD == null || (chapter_id = episodeEntityD.getChapter_id()) == null) {
            chapter_id = "";
        }
        reportBean.setChapterId(chapter_id);
        reportBean.setChapterOrderId(Integer.valueOf(episodeEntityD != null ? episodeEntityD.getSerial_number() : 0));
        if (episodeEntityD != null && (t_book_id = episodeEntityD.getT_book_id()) != null) {
            str = t_book_id;
        }
        reportBean.setTBookId(str);
        Integer numValueOf = null;
        reportBean.setPlayTraceId(mViewModel != null ? mViewModel.R0 : null);
        reportBean.setTraceId(this.u);
        reportBean.setReportInfo(mViewModel != null ? mViewModel.x1 : null);
        reportBean.setPageName("player");
        reportBean.setSceneName("chap_play_scene");
        reportBean.setOrderSrc(getReportOrderSrc());
        reportBean.setPopPosition(PopPosition.FULL_SCREEN_CARD.getValue());
        if (mViewModel != null && (unlockModelBean = mViewModel.l1) != null) {
            numValueOf = Integer.valueOf(unlockModelBean.getUnlock_flow());
        }
        reportBean.setUnlockFlow(numValueOf);
        reportBean.setPayMode(-1);
        reportBean.setQuickBuy(1);
        reportBean.setUiStyle(-1);
        return reportBean;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final void G() {
        float f;
        if (z69.c) {
            Context context = getContext();
            context.getClass();
            if (u8b.o(context)) {
                f = 0.56f;
            } else {
                f = 0.88f;
            }
        } else {
            f = 0.56f;
        }
        getMBinding().F.setBackground(new x3b(f));
        getMBinding().E.setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.0f), new qx1(Color.parseColor("#000000"), 0.7f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
        getMBinding().B.setBackground(new wx1(cd1.k(new ux1(cd1.k(new tx1(Color.parseColor("#000000"), 0.0f), new tx1(Color.parseColor("#340400"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.g(16.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_BOTTOM, null, 0.0f, 56));
        AppCompatImageView appCompatImageView = getMBinding().s;
        appCompatImageView.getClass();
        TextView textView = getMBinding().z;
        textView.getClass();
        n(null, appCompatImageView, textView);
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#FF000000"), 0.46292f), new qx1(Color.parseColor("#00000000"), 1.0f));
        getMBinding().C.setBackground(new xx1(cd1.k(new rx1(arrayListK, CustomBackgroundLinearDrawable$Angle.LEFT_TO_RIGHT)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
        getMBinding().D.setBackground(new xx1(cd1.k(new rx1(arrayListK, CustomBackgroundLinearDrawable$Angle.RIGHT_TO_LEFT)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
    }

    public final void H() {
        e eVarW;
        this.y = true;
        N();
        h mViewModel = getMViewModel();
        if (mViewModel == null || (eVarW = mViewModel.W()) == null) {
            return;
        }
        eVarW.o("subscribe", false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0026  */
    public final void I() {
        VipSubscribeVideoCardContent vipSubscribeVideoCardContent;
        VipSkuDetail product;
        List listB;
        if (this.z || (vipSubscribeVideoCardContent = this.item) == null || (product = vipSubscribeVideoCardContent.getProduct()) == null) {
            return;
        }
        String report = product.getReport();
        if (report == null) {
            listB = EmptyList.INSTANCE;
        } else {
            if (report.length() <= 0) {
                report = null;
            }
            if (report != null) {
                listB = kotlin.collections.a.b(report);
            } else {
                listB = EmptyList.INSTANCE;
            }
        }
        List list = listB;
        if (list.isEmpty()) {
            return;
        }
        this.z = true;
        lt8.a.w0("chap_play_scene", "player", list, PopPosition.FULL_SCREEN_CARD.getValue(), -1, getReportOrderSrc(), -1);
    }

    public final void J() {
        try {
            AutoPollRecyclerView autoPollRecyclerView = getMBinding().x;
            if (autoPollRecyclerView.c) {
                autoPollRecyclerView.c = false;
                autoPollRecyclerView.removeCallbacks(autoPollRecyclerView.autoPollTask);
            }
            autoPollRecyclerView.d = true;
            autoPollRecyclerView.c = true;
            autoPollRecyclerView.postDelayed(autoPollRecyclerView.autoPollTask, autoPollRecyclerView.firstInterval);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void K() {
        try {
            AutoPollRecyclerView autoPollRecyclerView = getMBinding().x;
            autoPollRecyclerView.c = false;
            autoPollRecyclerView.removeCallbacks(autoPollRecyclerView.autoPollTask);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void L() {
        EpisodeEntity episodeEntityD;
        H();
        h mViewModel = getMViewModel();
        if (mViewModel == null || (episodeEntityD = D(mViewModel)) == null) {
            return;
        }
        PlayletEntity playletEntity = mViewModel.E;
        if (playletEntity != null) {
            playletEntity.setVip_status(1);
        }
        String book_id = episodeEntityD.getBook_id();
        String chapter_id = episodeEntityD.getChapter_id();
        int serial_number = episodeEntityD.getSerial_number();
        Observable<Object> observable = LiveEventBus.get("recharge_success");
        if (book_id == null) {
            book_id = "";
        }
        observable.post(new fo8(book_id, chapter_id == null ? "" : chapter_id, "player_dialog", serial_number, true, "normal"));
    }

    public final void N() {
        float f = this.y ? 0.3f : 1.0f;
        getMBinding().s.setAlpha(f);
        getMBinding().z.setAlpha(f);
        getMBinding().z.setEnabled(!this.y);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void f(v69 v69Var) {
        v69Var.getClass();
        post(new nhb(this, 1));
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
    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void g() {
        SubScribeSuccessPopupInfo subSuccessPopup;
        ImageView imageView = getMBinding().y.r;
        imageView.getClass();
        imageView.setVisibility(8);
        ImageView imageView2 = getMBinding().y.q;
        imageView2.getClass();
        imageView2.setVisibility(8);
        ImageView imageView3 = getMBinding().y.q;
        imageView3.getClass();
        jr0.L(new ohb(this, 0), imageView3);
        G();
        A();
        VipSubscribeVideoCardContent vipSubscribeVideoCardContent = this.item;
        if (vipSubscribeVideoCardContent == null) {
            FrameLayout frameLayout = getMBinding().v;
            frameLayout.getClass();
            frameLayout.setVisibility(0);
            getMBinding().w.i();
            return;
        }
        if (getMBinding().w.e.j()) {
            getMBinding().w.h();
        }
        FrameLayout frameLayout2 = getMBinding().v;
        frameLayout2.getClass();
        frameLayout2.setVisibility(8);
        setHeadBackground(vipSubscribeVideoCardContent);
        getMBinding().A.setText(F(vipSubscribeVideoCardContent));
        setSubscribeButtonStyle(vipSubscribeVideoCardContent);
        N();
        TextView textView = getMBinding().z;
        textView.getClass();
        jr0.L(new vr9(17, this, vipSubscribeVideoCardContent), textView);
        K();
        VipSkuDetail product = vipSubscribeVideoCardContent.getProduct();
        List<InterestDetail> benefitsList = (product == null || (subSuccessPopup = product.getSubSuccessPopup()) == null) ? null : subSuccessPopup.getBenefitsList();
        if (benefitsList == null) {
            benefitsList = EmptyList.INSTANCE;
        }
        if (benefitsList.isEmpty()) {
            AutoPollRecyclerView autoPollRecyclerView = getMBinding().x;
            autoPollRecyclerView.getClass();
            autoPollRecyclerView.setVisibility(8);
            return;
        }
        AutoPollRecyclerView autoPollRecyclerView2 = getMBinding().x;
        autoPollRecyclerView2.getClass();
        autoPollRecyclerView2.setVisibility(0);
        q0a q0aVar = new q0a(benefitsList, 1);
        q0aVar.register(InterestDetail.class, (ItemViewDelegate) new qhb(null, 0, R.layout.item_subscribed_vip_interest_list_layout, 1, null));
        boolean zX = ji1.x();
        getMBinding().x.setLayoutDirection(zX ? 1 : 0);
        getMBinding().x.setFirstInterval(800L);
        getMBinding().x.setDistanceOnce(zX ? -z69.a(50.0f) : z69.a(50.0f));
        getMBinding().x.setNestedScrollingEnabled(false);
        getMBinding().x.setAdapter(q0aVar);
        getMBinding().x.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        getMBinding().x.getViewTreeObserver().addOnGlobalLayoutListener(new z6(this, 10));
        getMBinding().x.scrollToPosition(1073741823);
    }

    @Nullable
    public final VipSubscribeVideoCardContent getItem() {
        return this.item;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void h() {
        ImageView imageView = getMBinding().y.q;
        imageView.getClass();
        goa.s(imageView);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void i() {
        super.i();
        s();
        K();
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void j() {
        super.j();
        if (this.item != null) {
            j72 j72Var = getMBinding().r;
            j72Var.getClass();
            p(j72Var);
            J();
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void o() {
        super.o();
        this.z = false;
        if (this.item == null) {
            com.newleaf.app.android.victor.player.ad.d videoCardManager = getVideoCardManager();
            if (videoCardManager != null) {
                videoCardManager.G(getCacheData(), new qpa(this, 5), new ohb(this, 2));
                return;
            }
            return;
        }
        I();
        J();
        j72 j72Var = getMBinding().r;
        j72Var.getClass();
        p(j72Var);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        K();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        B();
    }

    public final void setItem(@Nullable VipSubscribeVideoCardContent vipSubscribeVideoCardContent) {
        this.item = vipSubscribeVideoCardContent;
    }
}
