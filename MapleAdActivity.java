package com.newleaf.app.android.victor.ad.mapleAd;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import com.newleaf.app.android.victor.ad.mapleAd.a;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.database.MapleAdEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.a76;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.c35;
import defpackage.ct1;
import defpackage.f76;
import defpackage.goa;
import defpackage.ji1;
import defpackage.js1;
import defpackage.l8;
import defpackage.lt8;
import defpackage.r34;
import defpackage.si;
import defpackage.u8b;
import defpackage.uc;
import defpackage.xa;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ll8;", "Lf76;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapleAdActivity extends BaseVMActivity<l8, f76> {
    public static final /* synthetic */ int G = 0;
    public int E;
    public xa F;

    public MapleAdActivity() {
        super(0);
        this.E = 15;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_maple_ad;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        f76 f76Var = (f76) D();
        Intent intent = getIntent();
        f76Var.j = (MapleAdEntity) (intent != null ? intent.getSerializableExtra("key_show_maple_ad") : null);
        MapleAdEntity mapleAdEntity = ((f76) D()).j;
        this.E = mapleAdEntity != null ? mapleAdEntity.getDelayTime() : 15;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        final int i2 = 0;
        K(false);
        ((l8) C()).r.setMax(this.E);
        ((l8) C()).r.setContentDescription(ji1.o(R.string.description_episode_progress_bar));
        goa.n(new Function0(this) { // from class: z66
            public final /* synthetic */ MapleAdActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                MapleAdActivity mapleAdActivity = this.b;
                int i4 = MapleAdActivity.G;
                switch (i3) {
                    case 0:
                        MapleAdEntity mapleAdEntity = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity != null) {
                            a aVar = a.a;
                            if (Intrinsics.b(a.k, mapleAdEntity.getId().toString())) {
                                uc ucVar = a.d;
                                if (ucVar != null) {
                                    ucVar.onUserEarnedReward(mapleAdEntity);
                                }
                                c cVar = lt8.a;
                                AdReportInfo adReportInfo = a.g;
                                Integer numValueOf = adReportInfo != null ? Integer.valueOf(adReportInfo.getLocation()) : null;
                                AdReportInfo adReportInfo2 = a.g;
                                String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
                                AdReportInfo adReportInfo3 = a.g;
                                String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
                                AdReportInfo adReportInfo4 = a.g;
                                Integer numValueOf2 = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
                                AdReportInfo adReportInfo5 = a.g;
                                String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
                                String id = mapleAdEntity.getId();
                                AdReportInfo adReportInfo6 = a.g;
                                c.n1(cVar, "ad_reward", 0, numValueOf, "", "", "", storyId, chapterId, numValueOf2, tBookId, "maple ad expired or cache be delete", null, "rs_ad", id, 0, adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            a.m(mapleAdEntity.getId().toString());
                        }
                        mapleAdActivity.finish();
                        break;
                    case 1:
                        f76 f76Var = (f76) mapleAdActivity.D();
                        boolean z = f76Var.f2743h;
                        f76Var.f2743h = !z;
                        float f = !z ? 0.0f : 1.0f;
                        try {
                            f76Var.j().setVolume(f, f);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ImageView imageView = ((l8) mapleAdActivity.C()).u;
                        imageView.getClass();
                        imageView.setImageResource(((f76) mapleAdActivity.D()).f2743h ? R.drawable.icon_hall_white_mute : R.drawable.icon_hall_white_vocal);
                        break;
                    default:
                        MapleAdEntity mapleAdEntity2 = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity2 != null) {
                            a aVar2 = a.a;
                            String string = mapleAdEntity2.getId().toString();
                            string.getClass();
                            if (Intrinsics.b(a.k, string)) {
                                uc ucVar2 = a.d;
                                if (ucVar2 != null) {
                                    uc.f(ucVar2, string, "rs_ad", 4);
                                }
                                c cVar2 = lt8.a;
                                AdReportInfo adReportInfo7 = a.g;
                                Integer numValueOf3 = adReportInfo7 != null ? Integer.valueOf(adReportInfo7.getLocation()) : null;
                                AdReportInfo adReportInfo8 = a.g;
                                String storyId2 = adReportInfo8 != null ? adReportInfo8.getStoryId() : null;
                                AdReportInfo adReportInfo9 = a.g;
                                String chapterId2 = adReportInfo9 != null ? adReportInfo9.getChapterId() : null;
                                AdReportInfo adReportInfo10 = a.g;
                                Integer numValueOf4 = adReportInfo10 != null ? Integer.valueOf(adReportInfo10.getChapOrder()) : null;
                                AdReportInfo adReportInfo11 = a.g;
                                String tBookId2 = adReportInfo11 != null ? adReportInfo11.getTBookId() : null;
                                AdReportInfo adReportInfo12 = a.g;
                                c.n1(cVar2, "click", 0, numValueOf3, "", "", "", storyId2, chapterId2, numValueOf4, tBookId2, "maple ad expired or cache be delete", null, "rs_ad", string, 0, adReportInfo12 != null ? adReportInfo12.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            String jumpUrl = mapleAdEntity2.getJumpUrl();
                            if (mapleAdEntity2.getJumpType() == 2) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(Uri.parse(jumpUrl));
                                    mapleAdActivity.startActivity(intent);
                                } catch (Exception unused) {
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageUrl(jumpUrl);
                                    Unit unit = Unit.a;
                                    Intent intent2 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    mapleAdActivity.startActivity(intent2);
                                }
                            } else {
                                WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                webPageConfig2.setPageUrl(jumpUrl);
                                Unit unit2 = Unit.a;
                                Intent intent3 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                intent3.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                                mapleAdActivity.startActivity(intent3);
                            }
                        }
                        try {
                            ((f76) mapleAdActivity.D()).j().pause();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((l8) C()).q);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: z66
            public final /* synthetic */ MapleAdActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                MapleAdActivity mapleAdActivity = this.b;
                int i5 = MapleAdActivity.G;
                switch (i4) {
                    case 0:
                        MapleAdEntity mapleAdEntity = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity != null) {
                            a aVar = a.a;
                            if (Intrinsics.b(a.k, mapleAdEntity.getId().toString())) {
                                uc ucVar = a.d;
                                if (ucVar != null) {
                                    ucVar.onUserEarnedReward(mapleAdEntity);
                                }
                                c cVar = lt8.a;
                                AdReportInfo adReportInfo = a.g;
                                Integer numValueOf = adReportInfo != null ? Integer.valueOf(adReportInfo.getLocation()) : null;
                                AdReportInfo adReportInfo2 = a.g;
                                String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
                                AdReportInfo adReportInfo3 = a.g;
                                String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
                                AdReportInfo adReportInfo4 = a.g;
                                Integer numValueOf2 = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
                                AdReportInfo adReportInfo5 = a.g;
                                String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
                                String id = mapleAdEntity.getId();
                                AdReportInfo adReportInfo6 = a.g;
                                c.n1(cVar, "ad_reward", 0, numValueOf, "", "", "", storyId, chapterId, numValueOf2, tBookId, "maple ad expired or cache be delete", null, "rs_ad", id, 0, adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            a.m(mapleAdEntity.getId().toString());
                        }
                        mapleAdActivity.finish();
                        break;
                    case 1:
                        f76 f76Var = (f76) mapleAdActivity.D();
                        boolean z = f76Var.f2743h;
                        f76Var.f2743h = !z;
                        float f = !z ? 0.0f : 1.0f;
                        try {
                            f76Var.j().setVolume(f, f);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ImageView imageView = ((l8) mapleAdActivity.C()).u;
                        imageView.getClass();
                        imageView.setImageResource(((f76) mapleAdActivity.D()).f2743h ? R.drawable.icon_hall_white_mute : R.drawable.icon_hall_white_vocal);
                        break;
                    default:
                        MapleAdEntity mapleAdEntity2 = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity2 != null) {
                            a aVar2 = a.a;
                            String string = mapleAdEntity2.getId().toString();
                            string.getClass();
                            if (Intrinsics.b(a.k, string)) {
                                uc ucVar2 = a.d;
                                if (ucVar2 != null) {
                                    uc.f(ucVar2, string, "rs_ad", 4);
                                }
                                c cVar2 = lt8.a;
                                AdReportInfo adReportInfo7 = a.g;
                                Integer numValueOf3 = adReportInfo7 != null ? Integer.valueOf(adReportInfo7.getLocation()) : null;
                                AdReportInfo adReportInfo8 = a.g;
                                String storyId2 = adReportInfo8 != null ? adReportInfo8.getStoryId() : null;
                                AdReportInfo adReportInfo9 = a.g;
                                String chapterId2 = adReportInfo9 != null ? adReportInfo9.getChapterId() : null;
                                AdReportInfo adReportInfo10 = a.g;
                                Integer numValueOf4 = adReportInfo10 != null ? Integer.valueOf(adReportInfo10.getChapOrder()) : null;
                                AdReportInfo adReportInfo11 = a.g;
                                String tBookId2 = adReportInfo11 != null ? adReportInfo11.getTBookId() : null;
                                AdReportInfo adReportInfo12 = a.g;
                                c.n1(cVar2, "click", 0, numValueOf3, "", "", "", storyId2, chapterId2, numValueOf4, tBookId2, "maple ad expired or cache be delete", null, "rs_ad", string, 0, adReportInfo12 != null ? adReportInfo12.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            String jumpUrl = mapleAdEntity2.getJumpUrl();
                            if (mapleAdEntity2.getJumpType() == 2) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(Uri.parse(jumpUrl));
                                    mapleAdActivity.startActivity(intent);
                                } catch (Exception unused) {
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageUrl(jumpUrl);
                                    Unit unit = Unit.a;
                                    Intent intent2 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    mapleAdActivity.startActivity(intent2);
                                }
                            } else {
                                WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                webPageConfig2.setPageUrl(jumpUrl);
                                Unit unit2 = Unit.a;
                                Intent intent3 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                intent3.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                                mapleAdActivity.startActivity(intent3);
                            }
                        }
                        try {
                            ((f76) mapleAdActivity.D()).j().pause();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((l8) C()).u);
        try {
            ((f76) D()).k();
            Unit unit = Unit.a;
        } catch (Throwable th) {
            th.printStackTrace();
            finish();
            Unit unit2 = Unit.a;
        }
        ((l8) C()).s.setSurfaceTextureListener(new si(this, 5));
        ((f76) D()).j().setOnVideoSizeChangedListener(new a76(this, 0));
        final int i4 = 2;
        goa.n(new Function0(this) { // from class: z66
            public final /* synthetic */ MapleAdActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                MapleAdActivity mapleAdActivity = this.b;
                int i6 = MapleAdActivity.G;
                switch (i5) {
                    case 0:
                        MapleAdEntity mapleAdEntity = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity != null) {
                            a aVar = a.a;
                            if (Intrinsics.b(a.k, mapleAdEntity.getId().toString())) {
                                uc ucVar = a.d;
                                if (ucVar != null) {
                                    ucVar.onUserEarnedReward(mapleAdEntity);
                                }
                                c cVar = lt8.a;
                                AdReportInfo adReportInfo = a.g;
                                Integer numValueOf = adReportInfo != null ? Integer.valueOf(adReportInfo.getLocation()) : null;
                                AdReportInfo adReportInfo2 = a.g;
                                String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
                                AdReportInfo adReportInfo3 = a.g;
                                String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
                                AdReportInfo adReportInfo4 = a.g;
                                Integer numValueOf2 = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
                                AdReportInfo adReportInfo5 = a.g;
                                String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
                                String id = mapleAdEntity.getId();
                                AdReportInfo adReportInfo6 = a.g;
                                c.n1(cVar, "ad_reward", 0, numValueOf, "", "", "", storyId, chapterId, numValueOf2, tBookId, "maple ad expired or cache be delete", null, "rs_ad", id, 0, adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            a.m(mapleAdEntity.getId().toString());
                        }
                        mapleAdActivity.finish();
                        break;
                    case 1:
                        f76 f76Var = (f76) mapleAdActivity.D();
                        boolean z = f76Var.f2743h;
                        f76Var.f2743h = !z;
                        float f = !z ? 0.0f : 1.0f;
                        try {
                            f76Var.j().setVolume(f, f);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ImageView imageView = ((l8) mapleAdActivity.C()).u;
                        imageView.getClass();
                        imageView.setImageResource(((f76) mapleAdActivity.D()).f2743h ? R.drawable.icon_hall_white_mute : R.drawable.icon_hall_white_vocal);
                        break;
                    default:
                        MapleAdEntity mapleAdEntity2 = ((f76) mapleAdActivity.D()).j;
                        if (mapleAdEntity2 != null) {
                            a aVar2 = a.a;
                            String string = mapleAdEntity2.getId().toString();
                            string.getClass();
                            if (Intrinsics.b(a.k, string)) {
                                uc ucVar2 = a.d;
                                if (ucVar2 != null) {
                                    uc.f(ucVar2, string, "rs_ad", 4);
                                }
                                c cVar2 = lt8.a;
                                AdReportInfo adReportInfo7 = a.g;
                                Integer numValueOf3 = adReportInfo7 != null ? Integer.valueOf(adReportInfo7.getLocation()) : null;
                                AdReportInfo adReportInfo8 = a.g;
                                String storyId2 = adReportInfo8 != null ? adReportInfo8.getStoryId() : null;
                                AdReportInfo adReportInfo9 = a.g;
                                String chapterId2 = adReportInfo9 != null ? adReportInfo9.getChapterId() : null;
                                AdReportInfo adReportInfo10 = a.g;
                                Integer numValueOf4 = adReportInfo10 != null ? Integer.valueOf(adReportInfo10.getChapOrder()) : null;
                                AdReportInfo adReportInfo11 = a.g;
                                String tBookId2 = adReportInfo11 != null ? adReportInfo11.getTBookId() : null;
                                AdReportInfo adReportInfo12 = a.g;
                                c.n1(cVar2, "click", 0, numValueOf3, "", "", "", storyId2, chapterId2, numValueOf4, tBookId2, "maple ad expired or cache be delete", null, "rs_ad", string, 0, adReportInfo12 != null ? adReportInfo12.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
                            }
                            String jumpUrl = mapleAdEntity2.getJumpUrl();
                            if (mapleAdEntity2.getJumpType() == 2) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(Uri.parse(jumpUrl));
                                    mapleAdActivity.startActivity(intent);
                                } catch (Exception unused) {
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageUrl(jumpUrl);
                                    Unit unit3 = Unit.a;
                                    Intent intent2 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    mapleAdActivity.startActivity(intent2);
                                }
                            } else {
                                WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                webPageConfig2.setPageUrl(jumpUrl);
                                Unit unit4 = Unit.a;
                                Intent intent3 = new Intent(mapleAdActivity, (Class<?>) WebActivity.class);
                                intent3.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                                mapleAdActivity.startActivity(intent3);
                            }
                        }
                        try {
                            ((f76) mapleAdActivity.D()).j().pause();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((l8) C()).s);
        f76 f76Var = (f76) D();
        float f = f76Var.f2743h ? 0.0f : 1.0f;
        try {
            f76Var.j().setVolume(f, f);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a aVar = a.a;
        MapleAdEntity mapleAdEntity = ((f76) D()).j;
        String strValueOf = String.valueOf(mapleAdEntity != null ? mapleAdEntity.getId() : null);
        if (Intrinsics.b(a.k, strValueOf)) {
            uc ucVar = a.d;
            if (ucVar != null) {
                uc.p(ucVar, strValueOf, "rs_ad", null, 4);
            }
            a.f1910h = System.currentTimeMillis();
            c cVar = lt8.a;
            AdReportInfo adReportInfo = a.g;
            Integer numValueOf = adReportInfo != null ? Integer.valueOf(adReportInfo.getLocation()) : null;
            AdReportInfo adReportInfo2 = a.g;
            String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
            AdReportInfo adReportInfo3 = a.g;
            String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
            AdReportInfo adReportInfo4 = a.g;
            Integer numValueOf2 = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
            AdReportInfo adReportInfo5 = a.g;
            String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
            AdReportInfo adReportInfo6 = a.g;
            c.n1(cVar, "start", 0, numValueOf, "", "", "", storyId, chapterId, numValueOf2, tBookId, "maple ad expired or cache be delete", null, "rs_ad", strValueOf, 0, adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null, null, null, null, null, null, null, null, null, null, null, 67061760);
        }
        MapleAdEntity mapleAdEntity2 = ((f76) D()).j;
        if (mapleAdEntity2 != null) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, new MapleAdViewModel$mapleAdExposure$1$1(null), new MapleAdViewModel$mapleAdExposure$1$2(mapleAdEntity2, null));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return f76.class;
    }

    public final void K(boolean z) {
        ProgressBar progressBar = ((l8) C()).r;
        progressBar.getClass();
        progressBar.setVisibility(!z ? 0 : 8);
        TextView textView = ((l8) C()).t;
        textView.getClass();
        textView.setVisibility(!z ? 0 : 8);
        ImageView imageView = ((l8) C()).q;
        imageView.getClass();
        imageView.setVisibility(z ? 0 : 8);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.getClass();
        u8b.j(window, false);
        r34.g(getOnBackPressedDispatcher(), this, new c35(14));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a aVar = a.a;
        MapleAdEntity mapleAdEntity = ((f76) D()).j;
        a.m(String.valueOf(mapleAdEntity != null ? mapleAdEntity.getId() : null));
        MapleAdEntity mapleAdEntity2 = ((f76) D()).j;
        if (mapleAdEntity2 != null) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new MapleAdManger$deleteMapleAd$1(mapleAdEntity2, null));
        }
        try {
            ((f76) D()).j().stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((f76) D()).j().release();
        a aVar2 = a.a;
        a.l(this);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        bt1 bt1Var;
        super.onPause();
        try {
            ((f76) D()).j().pause();
        } catch (Exception e) {
            e.printStackTrace();
        }
        xa xaVar = this.F;
        if (xaVar != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(xaVar);
        }
        this.F = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        bt1 bt1Var;
        super.onResume();
        if (!((f76) D()).f2744i) {
            ((f76) D()).j().start();
        }
        xa xaVar = new xa(this, 25);
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(1000)) {
            Object obj = ab6Var.B().get(1000);
            obj.getClass();
            bt1Var = (bt1) obj;
        } else {
            bt1Var = new bt1(1000);
            ab6Var.B().put(1000, bt1Var);
        }
        bt1Var.b(this, 0L, xaVar);
        this.F = xaVar;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
