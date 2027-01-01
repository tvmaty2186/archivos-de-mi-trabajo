package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.Intent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.w;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzpk;
import com.google.android.gms.internal.measurement.zzpl;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.iap.d;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class k53 implements b53, mp9, u83, iza, jz5, vn, wj3, BillingClientStateListener, fm6, OnUserEarnedRewardListener, ycc {
    public static final k53 b = new k53(1);
    public static final k53 c = new k53(2);
    public static final k53 d = new k53(3);
    public final /* synthetic */ int a;

    public /* synthetic */ k53(int i2) {
        this.a = i2;
    }

    public static void m(w wVar) {
        OtpPhoneLoginConfig otpPhoneLoginConfig = k.k.j;
        wVar.getClass();
        AisVipActivateDialog aisVipActivateDialog = new AisVipActivateDialog();
        aisVipActivateDialog.setArguments(r32.e(new Pair("title", otpPhoneLoginConfig != null ? otpPhoneLoginConfig.getVip_popup_title() : null), new Pair(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, otpPhoneLoginConfig != null ? otpPhoneLoginConfig.getVip_popup_description() : null), new Pair("logo_url", otpPhoneLoginConfig != null ? otpPhoneLoginConfig.getVip_popup_logo_url() : null)));
        aisVipActivateDialog.x(wVar);
    }

    public static void r(Context context, String str, int i2, String str2) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) UgcPlaylistPublishActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("extra_mode", i2);
        intent.putExtra("extra_playlist_id", str2);
        context.startActivity(intent);
    }

    @Override // defpackage.iza
    public int a(Object obj) {
        return ((za1) obj).A();
    }

    @Override // defpackage.fm6
    public Object b(qb8 qb8Var) {
        qb8Var.getClass();
        return qb8Var.a.invoke();
    }

    @Override // defpackage.wj3
    public void c(Object obj) {
        ((List) obj).clear();
    }

    public boolean k() {
        return this instanceof x76;
    }

    public void l(float f, float f2, float f3, th9 th9Var) {
        th9Var.d(f, 0.0f);
    }

    @Override // defpackage.u83
    public boolean o(Object obj, File file, ih7 ih7Var) throws Throwable {
        try {
            hv0.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        zy5.a.f("cms_pay", "US pay init fail disconnect  666");
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        billingResult.getClass();
        if (billingResult.getResponseCode() != 0) {
            pa4 pa4Var = d.g;
            if (pa4Var != null) {
                pa4Var.O();
            }
            zy5.a.f("cms_pay", jl5.f(billingResult.getResponseCode(), "与Google Play connect  US pay fail 555 code:", ",info:", billingResult.getDebugMessage()));
            return;
        }
        zy5.a.f("cms_pay", jl5.f(billingResult.getResponseCode(), "与Google Play connect  US pay success code:", ",info:", billingResult.getDebugMessage()));
        BillingClient billingClient = d.a;
        if (billingClient != null) {
            billingClient.isBillingProgramAvailableAsync(1, new ho3(27));
        }
    }

    @Override // defpackage.vn
    public TimeInterpolator x() {
        switch (this.a) {
            case 9:
                return new DecelerateInterpolator();
            default:
                return new LinearInterpolator();
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzpk.zza());
            case 20:
                return Long.valueOf(zznu.zzba());
            case 21:
                return Integer.valueOf((int) zzot.zzc());
            case 22:
                return Integer.valueOf((int) zznu.zzah());
            default:
                return Boolean.valueOf(zzpl.zzd());
        }
    }

    @Override // defpackage.b53
    public float i(float f) {
        return f;
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }
}
