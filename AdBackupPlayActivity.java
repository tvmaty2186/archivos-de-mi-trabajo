package com.newleaf.app.android.victor.ad.backup;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.aa4;
import defpackage.ab6;
import defpackage.ac;
import defpackage.bc;
import defpackage.bt1;
import defpackage.cb;
import defpackage.ct1;
import defpackage.dc;
import defpackage.ec;
import defpackage.ei1;
import defpackage.fc;
import defpackage.goa;
import defpackage.i6;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.kc;
import defpackage.lc;
import defpackage.lt8;
import defpackage.n39;
import defpackage.os6;
import defpackage.q;
import defpackage.r34;
import defpackage.rv;
import defpackage.sg;
import defpackage.tt8;
import defpackage.uc;
import defpackage.w34;
import defpackage.wi;
import defpackage.x94;
import defpackage.xxa;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/ad/backup/AdBackupPlayActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Li6;", "Lfc;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdBackupPlayActivity extends BaseVMActivity<i6, fc> {
    public static final /* synthetic */ int J = 0;
    public final kc E;
    public final Lazy F;
    public final Lazy G;
    public ec H;
    public long I;

    public AdBackupPlayActivity() {
        super(0);
        this.E = new kc(lc.g, "backup_ad");
        this.F = kotlin.a.b(new ac(this, 1));
        this.G = kotlin.a.b(new q(6));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_ad_backup_play;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        if (!xxa.a.b()) {
            getWindow().addFlags(8192);
        }
        getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 33) {
            fc fcVar = (fc) D();
            Intent intent = getIntent();
            fcVar.g = intent != null ? (AdReportInfo) intent.getSerializableExtra("report_info", AdReportInfo.class) : null;
            fc fcVar2 = (fc) D();
            Intent intent2 = getIntent();
            fcVar2.f2754h = intent2 != null ? (AdBackupBean) intent2.getSerializableExtra("extra_param_content_ad", AdBackupBean.class) : null;
            return;
        }
        fc fcVar3 = (fc) D();
        Intent intent3 = getIntent();
        Serializable serializableExtra = intent3 != null ? intent3.getSerializableExtra("report_info") : null;
        fcVar3.g = serializableExtra instanceof AdReportInfo ? (AdReportInfo) serializableExtra : null;
        fc fcVar4 = (fc) D();
        Intent intent4 = getIntent();
        Serializable serializableExtra2 = intent4 != null ? intent4.getSerializableExtra("extra_param_content_ad") : null;
        fcVar4.f2754h = serializableExtra2 instanceof AdBackupBean ? (AdBackupBean) serializableExtra2 : null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        Lazy lazy = g.u;
        sg sgVar = n39.o().t;
        if (sgVar != null) {
            uc.p(sgVar, "", K(), null, 4);
        }
        r34.g(getOnBackPressedDispatcher(), this, new cb(2));
        L().q = new dc(this);
        TextureView textureViewM = L().m();
        ((i6) C()).q.addView(textureViewM, new FrameLayout.LayoutParams(-1, -1));
        L().e(-1, "ad_backup");
        L().g((ei1) this.G.getValue());
        final AdBackupBean adBackupBeanJ = ((fc) D()).j();
        if (adBackupBeanJ != null) {
            if (com.newleaf.app.android.victor.common.a.d(this, adBackupBeanJ.getScreen_mode()) == 0) {
                L().v(ReelScaleMode.SCALE_ASPECT_FIT);
            } else {
                L().v(ReelScaleMode.SCALE_ASPECT_FILL);
            }
            int i2 = 0;
            if (adBackupBeanJ.getType() == 2) {
                i6 i6Var = (i6) C();
                LinearLayout linearLayout = i6Var.t;
                linearLayout.getClass();
                linearLayout.setVisibility(8);
                AppCompatTextView appCompatTextView = i6Var.y;
                appCompatTextView.getClass();
                appCompatTextView.setVisibility(8);
                TextView textView = i6Var.D;
                textView.getClass();
                textView.setVisibility(8);
                ItemFilterTagLayout itemFilterTagLayout = i6Var.w;
                itemFilterTagLayout.getClass();
                itemFilterTagLayout.setVisibility(8);
                jr0.L(new ac(this, i2), textureViewM);
            } else {
                TextView textView2 = ((i6) C()).D;
                String book_title = adBackupBeanJ.getBook_title();
                if (book_title == null) {
                    book_title = "";
                }
                textView2.setText(book_title);
                AppCompatTextView appCompatTextView2 = ((i6) C()).z;
                String special_desc = adBackupBeanJ.getSpecial_desc();
                appCompatTextView2.setText(special_desc != null ? special_desc : "");
                AppCompatTextView appCompatTextView3 = ((i6) C()).z;
                appCompatTextView3.getClass();
                w34.g(appCompatTextView3);
                List<String> tag = adBackupBeanJ.getTag();
                String str = tag != null ? (String) CollectionsKt.R(0, tag) : null;
                if (str != null) {
                    ((i6) C()).B.setText(str);
                    TextView textView3 = ((i6) C()).B;
                    textView3.getClass();
                    textView3.setVisibility(0);
                } else {
                    TextView textView4 = ((i6) C()).B;
                    textView4.getClass();
                    textView4.setVisibility(8);
                }
                List<String> tag2 = adBackupBeanJ.getTag();
                String str2 = tag2 != null ? (String) CollectionsKt.R(1, tag2) : null;
                if (str2 != null) {
                    ((i6) C()).C.setText(str2);
                    TextView textView5 = ((i6) C()).C;
                    textView5.getClass();
                    textView5.setVisibility(0);
                } else {
                    TextView textView6 = ((i6) C()).C;
                    textView6.getClass();
                    textView6.setVisibility(8);
                }
                Set set = x94.a;
                String book_pic = adBackupBeanJ.getBook_pic();
                RoundImageView roundImageView = ((i6) C()).s;
                roundImageView.getClass();
                x94.g(book_pic, roundImageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(z69.a(33.0f)), Integer.valueOf(z69.a(44.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(33.0f)), null, null, 6, null), 4048);
                N(adBackupBeanJ.is_collect());
                goa.n(new bc(this, adBackupBeanJ, i2), ((i6) C()).u);
                LinearLayout linearLayout2 = ((i6) C()).v;
                linearLayout2.getClass();
                jr0.L(new Function0() { // from class: com.newleaf.app.android.victor.ad.backup.b
                    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
                    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
                    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj;
                        String book_id;
                        String chapter_id;
                        AdBackupPlayActivity adBackupPlayActivity;
                        AdBackupBean adBackupBean;
                        c cVar;
                        String str3;
                        sg sgVar2;
                        AdBackupPlayActivity adBackupPlayActivity2 = this.a;
                        AdBackupBean adBackupBean2 = adBackupBeanJ;
                        int i3 = AdBackupPlayActivity.J;
                        adBackupPlayActivity2.M("click");
                        Lazy lazy2 = g.u;
                        sg sgVar3 = n39.o().t;
                        if (sgVar3 != null) {
                            uc.f(sgVar3, "", adBackupPlayActivity2.K(), 4);
                        }
                        AdReportInfo adReportInfo = ((fc) adBackupPlayActivity2.D()).g;
                        if (adReportInfo != null && adReportInfo.getLocation() == 20002 && adReportInfo.isVideoBook()) {
                            String storyId = adReportInfo.getStoryId();
                            String chapterId = adReportInfo.getChapterId();
                            storyId.getClass();
                            chapterId.getClass();
                            Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, "api/video/book/requestAdvUnlock", null, new AdBackupPlayViewModel$requestAdvUnlock$1(storyId, chapterId, null));
                        }
                        AdReportInfo adReportInfo2 = ((fc) adBackupPlayActivity2.D()).g;
                        int i4 = Intrinsics.b(adReportInfo2 != null ? adReportInfo2.getAdName() : null, "content_ad") ? 95101 : 95100;
                        String strJ = ji1.j(-1, i4, -1);
                        c cVar2 = lt8.a;
                        if (!"player".equals(cVar2.a) || adBackupBean2.getBook_type() == 2) {
                            obj = "player";
                            book_id = adBackupBean2.getBook_id();
                            if (book_id == null) {
                                book_id = "";
                            }
                            int book_type = adBackupBean2.getBook_type();
                            chapter_id = adBackupBean2.getChapter_id();
                            if (chapter_id == null) {
                                chapter_id = "";
                            }
                            StartPlay start_play = adBackupBean2.getStart_play();
                            adBackupPlayActivity = adBackupPlayActivity2;
                            adBackupBean = adBackupBean2;
                            cVar = cVar2;
                            str3 = "";
                            com.newleaf.app.android.victor.common.a.f(adBackupPlayActivity, book_id, book_type, chapter_id, null, "", false, i4, strJ, start_play, null, null, adBackupBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                        } else {
                            if (((fc) adBackupPlayActivity2.D()).g != null) {
                                AdReportInfo adReportInfo3 = ((fc) adBackupPlayActivity2.D()).g;
                                adReportInfo3.getClass();
                                if (!adReportInfo3.isVideoBook()) {
                                    obj = "player";
                                    book_id = adBackupBean2.getBook_id();
                                    if (book_id == null) {
                                        book_id = "";
                                    }
                                    int book_type2 = adBackupBean2.getBook_type();
                                    chapter_id = adBackupBean2.getChapter_id();
                                    if (chapter_id == null) {
                                        chapter_id = "";
                                    }
                                    StartPlay start_play2 = adBackupBean2.getStart_play();
                                    adBackupPlayActivity = adBackupPlayActivity2;
                                    adBackupBean = adBackupBean2;
                                    cVar = cVar2;
                                    str3 = "";
                                    com.newleaf.app.android.victor.common.a.f(adBackupPlayActivity, book_id, book_type2, chapter_id, null, "", false, i4, strJ, start_play2, null, null, adBackupBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                                }
                            }
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id2 = adBackupBean2.getBook_id();
                            if (book_id2 == null) {
                                book_id2 = "";
                            }
                            obj = "player";
                            observable.post(new SwitchBookBean(book_id2, adBackupBean2.getStart_play(), 0L, i4, strJ, adBackupBean2.getReport(), 4, null));
                            adBackupBean = adBackupBean2;
                            adBackupPlayActivity = adBackupPlayActivity2;
                            cVar = cVar2;
                            str3 = "";
                        }
                        adBackupPlayActivity.finish();
                        ArrayList arrayList = a.a;
                        a.a(adBackupBean.getAd_id());
                        adBackupPlayActivity.M(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                        if (!obj.equals(cVar.a) && (sgVar2 = n39.o().t) != null) {
                            uc.q(sgVar2, str3, adBackupPlayActivity.K(), null, 4);
                        }
                        return Unit.a;
                    }
                }, linearLayout2);
            }
        }
        D().h(null, null, new AdBackupPlayActivity$startPlayer$1(this, null));
        M("start");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return fc.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: cc
            public final /* synthetic */ AdBackupPlayActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                AdBackupPlayActivity adBackupPlayActivity = this.b;
                String str = (String) obj;
                switch (i3) {
                    case 0:
                        int i4 = AdBackupPlayActivity.J;
                        adBackupPlayActivity.O(str, true);
                        break;
                    default:
                        int i5 = AdBackupPlayActivity.J;
                        adBackupPlayActivity.O(str, false);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: cc
            public final /* synthetic */ AdBackupPlayActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                AdBackupPlayActivity adBackupPlayActivity = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = AdBackupPlayActivity.J;
                        adBackupPlayActivity.O(str, true);
                        break;
                    default:
                        int i6 = AdBackupPlayActivity.J;
                        adBackupPlayActivity.O(str, false);
                        break;
                }
            }
        });
    }

    public final String K() {
        AdReportInfo adReportInfo = ((fc) D()).g;
        return Intrinsics.b(adReportInfo != null ? adReportInfo.getAdName() : null, "content_ad") ? "content_ad" : "pocket";
    }

    public final wi L() {
        return (wi) this.F.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x013a A[PHI: r2
      0x013a: PHI (r2v34 java.lang.Integer) = (r2v5 java.lang.Integer), (r2v10 java.lang.Integer) binds: [B:76:0x0138, B:82:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
    public final void M(String str) {
        Integer numValueOf;
        String chapterId;
        String storyId;
        String adUnitId;
        int iIntValue;
        String playTraceId;
        String tBookId;
        if (str.equals("start")) {
            this.I = System.currentTimeMillis();
        }
        String ad_id = null;
        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || this.I == 0) {
            numValueOf = null;
        } else {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.I);
            this.I = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        }
        c cVar = lt8.a;
        AdReportInfo adReportInfo = ((fc) D()).g;
        String adName = "content_ad";
        if (Intrinsics.b(adReportInfo != null ? adReportInfo.getAdName() : null, "content_ad")) {
            AdReportInfo adReportInfo2 = ((fc) D()).g;
            if ((adReportInfo2 != null ? adReportInfo2.getAdType() : null) != null) {
                AdReportInfo adReportInfo3 = ((fc) D()).g;
                String adName2 = adReportInfo3 != null ? adReportInfo3.getAdName() : null;
                AdReportInfo adReportInfo4 = ((fc) D()).g;
                adName = adName2 + "_" + (adReportInfo4 != null ? adReportInfo4.getAdType() : null);
            }
        } else {
            AdReportInfo adReportInfo5 = ((fc) D()).g;
            if (adReportInfo5 == null || (adName = adReportInfo5.getAdName()) == null) {
                adName = "pocket";
            }
        }
        String str2 = adName;
        AdReportInfo adReportInfo6 = ((fc) D()).g;
        int location = adReportInfo6 != null ? adReportInfo6.getLocation() : 0;
        AdReportInfo adReportInfo7 = ((fc) D()).g;
        int changeAmount = adReportInfo7 != null ? adReportInfo7.getChangeAmount() : 0;
        AdReportInfo adReportInfo8 = ((fc) D()).g;
        if (adReportInfo8 == null || (chapterId = adReportInfo8.getChapterId()) == null) {
            chapterId = "";
        }
        AdReportInfo adReportInfo9 = ((fc) D()).g;
        String str3 = (adReportInfo9 == null || (tBookId = adReportInfo9.getTBookId()) == null) ? "" : tBookId;
        AdReportInfo adReportInfo10 = ((fc) D()).g;
        if (adReportInfo10 == null || (storyId = adReportInfo10.getStoryId()) == null) {
            storyId = "";
        }
        AdBackupBean adBackupBeanJ = ((fc) D()).j();
        if (adBackupBeanJ == null || adBackupBeanJ.getType() != 2) {
            AdReportInfo adReportInfo11 = ((fc) D()).g;
            if (adReportInfo11 == null || (adUnitId = adReportInfo11.getAdUnitId()) == null) {
                adUnitId = "";
            }
        } else {
            adUnitId = "pocket_rs_ad";
        }
        AdReportInfo adReportInfo12 = ((fc) D()).g;
        int chapOrder = adReportInfo12 != null ? adReportInfo12.getChapOrder() : 0;
        if (numValueOf == null) {
            AdReportInfo adReportInfo13 = ((fc) D()).g;
            numValueOf = adReportInfo13 != null ? Integer.valueOf(adReportInfo13.getDuration()) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        }
        AdReportInfo adReportInfo14 = ((fc) D()).g;
        String str4 = (adReportInfo14 == null || (playTraceId = adReportInfo14.getPlayTraceId()) == null) ? "" : playTraceId;
        AdBackupBean adBackupBeanJ2 = ((fc) D()).j();
        Integer numValueOf2 = adBackupBeanJ2 != null ? Integer.valueOf(adBackupBeanJ2.getCount_down()) : null;
        AdBackupBean adBackupBeanJ3 = ((fc) D()).j();
        String book_id = adBackupBeanJ3 != null ? adBackupBeanJ3.getBook_id() : null;
        AdBackupBean adBackupBeanJ4 = ((fc) D()).j();
        if (adBackupBeanJ4 == null || adBackupBeanJ4.getType() != 2) {
            ad_id = "";
        } else {
            AdBackupBean adBackupBeanJ5 = ((fc) D()).j();
            if (adBackupBeanJ5 != null) {
                ad_id = adBackupBeanJ5.getAd_id();
            }
        }
        c.n1(cVar, str, Integer.valueOf(changeAmount), Integer.valueOf(location), adUnitId, null, null, storyId, chapterId, Integer.valueOf(chapOrder), str3, null, Integer.valueOf(iIntValue), str2, ad_id, 0, str4, null, null, null, null, numValueOf2, book_id, null, null, null, null, 63915056);
    }

    public final void N(int i2) {
        if (i2 == 1) {
            ((i6) C()).r.setImageResource(R.drawable.icon_collect_16);
            ((i6) C()).y.setText(ji1.o(R.string.banner_button_added));
        } else {
            ((i6) C()).r.setImageResource(R.drawable.icon_collect_none_16);
            ((i6) C()).y.setText(ji1.o(R.string.banner_button_add));
        }
    }

    public final void O(String str, boolean z) {
        String book_id;
        AdBackupBean adBackupBeanJ = ((fc) D()).j();
        if (adBackupBeanJ == null || (book_id = adBackupBeanJ.getBook_id()) == null || str == null || str.length() == 0) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b((String) it.next(), book_id)) {
                adBackupBeanJ.set_collect(z ? 1 : 0);
                N(adBackupBeanJ.is_collect());
                return;
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getInitAliPlayerSDK() != 2) {
            boolean zI = os6.a.i();
            rv.C("PlayCommon", "AliSDK not init. error " + zI);
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("AliYunNot", 4);
            linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(appConfig.getInitAliPlayerSDK()));
            linkedHashMap.put("Main", Boolean.valueOf(zI));
            linkedHashMap.put("uuidKey", "ad_book");
            linkedHashMap.put("currentController", Controller.AD_BACKUP);
            linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis()));
            Unit unit = Unit.a;
            aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
            if (appConfig.getInitAliPlayerSDK() == 0) {
                rv.C("PlayCommon", "AliSDK init. again");
                Application application = appConfig.getApplication();
                VictorApplication victorApplication = application instanceof VictorApplication ? (VictorApplication) application : null;
                if (victorApplication != null) {
                    victorApplication.a();
                }
            }
            finish();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        wi wiVarL = L();
        Lazy lazy = this.G;
        wiVarL.B((ei1) lazy.getValue(), false);
        L().h();
        ((ei1) lazy.getValue()).a();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        bt1 bt1Var;
        super.onPause();
        L().o();
        ec ecVar = this.H;
        if (ecVar != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(ecVar);
        }
        this.H = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        bt1 bt1Var;
        super.onResume();
        L().s();
        AdBackupBean adBackupBeanJ = ((fc) D()).j();
        if (adBackupBeanJ != null) {
            ((i6) C()).A.setText(((fc) D()).j + "s");
            ec ecVar = new ec(0, this, adBackupBeanJ);
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.b(this, 0L, ecVar);
            this.H = ecVar;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (isFinishing()) {
            return;
        }
        this.E.c();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        this.E.b();
        super.onStop();
    }
}
