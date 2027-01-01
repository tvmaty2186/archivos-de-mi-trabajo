package defpackage;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.store.AppDatabase_Impl;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.ad.backup.a;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.notification.BackToReportWorker;
import com.newleaf.app.android.victor.profile.activateVip.AisChangePhoneNumberActivity;
import com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListActivity;
import com.newleaf.app.android.victor.view.ActorOverlapView;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitModuleListeners;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class db implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ db(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ExpandTextView2 expandTextView2 = ((xy3) obj).G;
                mg3 clickableSpan = expandTextView2.getClickableSpan();
                if (clickableSpan != null) {
                    expandTextView2.getClass();
                    clickableSpan.b.invoke();
                }
                return Unit.a;
            case 1:
                return new jb(((ActorOverlapView) obj).c);
            case 2:
                fc fcVar = (fc) obj;
                AdBackupBean adBackupBean = fcVar.f2754h;
                if (adBackupBean == null) {
                    adBackupBean = (AdBackupBean) CollectionsKt.firstOrNull(a.a);
                }
                if (adBackupBean == null) {
                    return null;
                }
                fcVar.j = adBackupBean.getCount_down();
                return adBackupBean;
            case 3:
                qc qcVar = (qc) obj;
                LinkedHashSet linkedHashSet = f.a;
                f.b(qcVar);
                f.d(qcVar, true);
                return Unit.a;
            case 4:
                pc pcVar = (pc) obj;
                LinkedHashSet linkedHashSet2 = f.a;
                String str = pcVar.b;
                String str2 = pcVar.c;
                if (Intrinsics.b(f.b, str)) {
                    f.c = str;
                    if (Intrinsics.b(f.b, str)) {
                        f.b = "";
                    }
                    rv.S("AdJoeOfferWallManager", "warmUpPlaytimeOptions success, ".concat(str2));
                } else {
                    rv.S("AdJoeOfferWallManager", "warmUpPlaytimeOptions success ignored, ".concat(str2));
                }
                return Unit.a;
            case 5:
                return AdServiceConfig.sharedUnitSubSlots_delegate$lambda$0((AdServiceConfig) obj);
            case 6:
                ((g) obj).n(false);
                return Unit.a;
            case 7:
                AisChangePhoneNumberActivity aisChangePhoneNumberActivity = (AisChangePhoneNumberActivity) obj;
                int i3 = AisChangePhoneNumberActivity.F;
                Intent intent = new Intent(aisChangePhoneNumberActivity, (Class<?>) BindPhoneActivity.class);
                intent.putExtra("_pre_page_name", "setting_phone_page");
                intent.putExtra("sceneName", "main_scene");
                intent.putExtra("page_type", (Serializable) 2);
                aisChangePhoneNumberActivity.startActivity(intent);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                l lVar = xxa.a;
                linkedHashMap.put("_app_account_bindtype", lVar.d());
                linkedHashMap.put("_action", "change_num_click");
                linkedHashMap.put("get_sub_type", lVar.u());
                lt8.a.I("m_custom_event", "setting_page_click", linkedHashMap);
                return Unit.a;
            case 8:
                oh ohVar = (oh) obj;
                return cd1.k(new LinearGradient(ohVar.getBounds().right, ohVar.getBounds().top, ohVar.getBounds().left + (ohVar.getBounds().width() * 0.56f), ohVar.getBounds().right, new int[]{Color.parseColor("#3B270C"), Color.parseColor("#170F05"), -16777216}, new float[]{0.0f, 0.36f, 0.6f}, Shader.TileMode.CLAMP));
            case 9:
                ((AisVipActivateDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 10:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$1((NoClassDefFoundError) obj);
            case 11:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$2((ClassNotFoundException) obj);
            case 12:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$3((NoSuchMethodError) obj);
            case 13:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4((AndroidAdQualityVersionDataSource) obj);
            case 14:
                return AndroidDiagnosticEventRepository.configure$lambda$9((AndroidDiagnosticEventRepository) obj);
            case 15:
                return AndroidFullscreenWebViewAdPlayer.adObject_delegate$lambda$1((AndroidFullscreenWebViewAdPlayer) obj);
            case 16:
                return AndroidGatherQuickCapabilities.capabilities_delegate$lambda$2((AndroidGatherQuickCapabilities) obj);
            case 17:
                return AndroidGetClientInfo.baseClientInfo_delegate$lambda$2((AndroidGetClientInfo) obj);
            case 18:
                return ((AndroidGetInitModuleListeners) obj).discover();
            case 19:
                return AndroidGetIsAdActivity.activities_delegate$lambda$1((AndroidGetIsAdActivity) obj);
            case 20:
                return AndroidGoogleAppIdDataSource.googleAppId_delegate$lambda$3((AndroidGoogleAppIdDataSource) obj);
            case 21:
                return AndroidMediationRepository._get_mediationProvider_$lambda$0((AndroidMediationRepository) obj);
            case 22:
                com.crazymaple.apm.runtime.capability.a aVar = (com.crazymaple.apm.runtime.capability.a) obj;
                if (aVar.c != null) {
                    kr.b().execute(new z4(aVar, 9));
                    return Unit.a;
                }
                Intrinsics.h("context");
                throw null;
            case 23:
                return lr.a((VictorApplication) obj);
            case 24:
                ((gs) obj).g();
                return Unit.a;
            case 25:
                return AppDatabase_Impl._adPointDao$lambda$0((AppDatabase_Impl) obj);
            case 26:
                AppDescImageDetailView appDescImageDetailView = (AppDescImageDetailView) obj;
                int i4 = AppDescImageDetailView.f;
                appDescImageDetailView.c(appDescImageDetailView);
                return Unit.a;
            case 27:
                return mq5.M((Object[]) obj);
            case 28:
                int i5 = AutoUnlockListActivity.G;
                ((AutoUnlockListActivity) obj).finish();
                return Unit.a;
            default:
                Intent intent2 = new Intent();
                intent2.setAction("work_manager_action");
                intent2.putExtra("type", "BackToReportWorker");
                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                dd8.a(((BackToReportWorker) obj).getApplicationContext(), intent2);
                return Unit.a;
        }
    }
}
