package io.bidmachine;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.ReferrerDetails;
import com.explorestack.protobuf.Timestamp;
import defpackage.az5;
import defpackage.fo4;
import defpackage.fz4;
import defpackage.gf8;
import defpackage.i93;
import defpackage.lb0;
import defpackage.w5c;
import io.bidmachine.protobuf.sdk.App;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lio/bidmachine/InstallInfoProvider;", "", "<init>", "()V", "", "getInstallReferrerUrl", "()Ljava/lang/String;", "getInstallVersion", "Lcom/explorestack/protobuf/Timestamp;", "getInstallReferrerClickTimestamp", "()Lcom/explorestack/protobuf/Timestamp;", "getInstallBeginTimestamp", "getInstallReferrerClickServerTimestamp", "getInstallBeginServerTimestamp", "", "isGooglePlayInstant", "()Ljava/lang/Boolean;", "Landroid/content/Context;", "context", "Lw5c;", "createBySharedPreferences", "(Landroid/content/Context;)Lw5c;", "Lcom/android/installreferrer/api/ReferrerDetails;", "toInstallInfo", "(Lcom/android/installreferrer/api/ReferrerDetails;)Lw5c;", "", "initialize", "(Landroid/content/Context;)V", "Lio/bidmachine/protobuf/sdk/App$Builder;", "appBuilder", "fill", "(Lio/bidmachine/protobuf/sdk/App$Builder;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializeExecuted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installInfo", "Lw5c;", "i93", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InstallInfoProvider {

    @Nullable
    private w5c installInfo;

    @NotNull
    private final AtomicBoolean isInitializeExecuted = new AtomicBoolean(false);

    private final w5c createBySharedPreferences(Context context) {
        Boolean bool;
        String strH = gf8.H(gf8.a(context), "install_referrer_url");
        String strH2 = gf8.H(gf8.a(context), "install_version");
        Long lC = gf8.c(gf8.a(context), "install_referrer_click_sec");
        Long lC2 = gf8.c(gf8.a(context), "install_begin_sec");
        Long lC3 = gf8.c(gf8.a(context), "install_referrer_click_server_sec");
        Long lC4 = gf8.c(gf8.a(context), "install_begin_server_sec");
        int iF = gf8.F(gf8.a(context), "is_google_play_instant", -1);
        if (iF == 1) {
            bool = Boolean.TRUE;
        } else {
            bool = iF == 0 ? Boolean.FALSE : null;
        }
        return new w5c(strH, strH2, lC, lC2, lC3, lC4, bool);
    }

    private final Timestamp getInstallBeginServerTimestamp() {
        Long l;
        w5c w5cVar = this.installInfo;
        if (w5cVar != null && (l = w5cVar.f) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                return lb0.V(jLongValue);
            }
        }
        return null;
    }

    private final Timestamp getInstallBeginTimestamp() {
        Long l;
        w5c w5cVar = this.installInfo;
        if (w5cVar != null && (l = w5cVar.d) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                return lb0.V(jLongValue);
            }
        }
        return null;
    }

    private final Timestamp getInstallReferrerClickServerTimestamp() {
        Long l;
        w5c w5cVar = this.installInfo;
        if (w5cVar != null && (l = w5cVar.e) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                return lb0.V(jLongValue);
            }
        }
        return null;
    }

    private final Timestamp getInstallReferrerClickTimestamp() {
        Long l;
        w5c w5cVar = this.installInfo;
        if (w5cVar != null && (l = w5cVar.c) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                return lb0.V(jLongValue);
            }
        }
        return null;
    }

    private final String getInstallReferrerUrl() {
        String str;
        w5c w5cVar = this.installInfo;
        if (w5cVar == null || (str = w5cVar.a) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    private final String getInstallVersion() {
        String str;
        w5c w5cVar = this.installInfo;
        if (w5cVar == null || (str = w5cVar.b) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(InstallInfoProvider installInfoProvider, Context context) {
        installInfoProvider.getClass();
        context.getClass();
        i93 i93Var = new i93(installInfoProvider, context);
        try {
            ((InstallReferrerClient) i93Var.c).startConnection(new fo4(i93Var));
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    private final Boolean isGooglePlayInstant() {
        w5c w5cVar = this.installInfo;
        if (w5cVar != null) {
            return w5cVar.g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w5c toInstallInfo(ReferrerDetails referrerDetails) {
        return new w5c(referrerDetails.getInstallReferrer(), referrerDetails.getInstallVersion(), Long.valueOf(referrerDetails.getReferrerClickTimestampSeconds()), Long.valueOf(referrerDetails.getInstallBeginTimestampSeconds()), Long.valueOf(referrerDetails.getReferrerClickTimestampServerSeconds()), Long.valueOf(referrerDetails.getInstallBeginTimestampServerSeconds()), Boolean.valueOf(referrerDetails.getGooglePlayInstantParam()));
    }

    public final /* synthetic */ void fill(App.Builder appBuilder) {
        appBuilder.getClass();
        String installReferrerUrl = getInstallReferrerUrl();
        if (installReferrerUrl != null) {
            appBuilder.setInstallReferrerUrl(installReferrerUrl);
        }
        String installVersion = getInstallVersion();
        if (installVersion != null) {
            appBuilder.setInstallVersion(installVersion);
        }
        Timestamp installReferrerClickTimestamp = getInstallReferrerClickTimestamp();
        if (installReferrerClickTimestamp != null) {
            appBuilder.setInstallReferrerClickTimestamp(installReferrerClickTimestamp);
        }
        Timestamp installBeginTimestamp = getInstallBeginTimestamp();
        if (installBeginTimestamp != null) {
            appBuilder.setInstallTime(installBeginTimestamp);
        }
        Timestamp installReferrerClickServerTimestamp = getInstallReferrerClickServerTimestamp();
        if (installReferrerClickServerTimestamp != null) {
            appBuilder.setInstallReferrerClickServerTimestamp(installReferrerClickServerTimestamp);
        }
        Timestamp installBeginServerTimestamp = getInstallBeginServerTimestamp();
        if (installBeginServerTimestamp != null) {
            appBuilder.setInstallBeginServerTimestamp(installBeginServerTimestamp);
        }
        Boolean boolIsGooglePlayInstant = isGooglePlayInstant();
        if (boolIsGooglePlayInstant != null) {
            appBuilder.setIsGooglePlayInstant(boolIsGooglePlayInstant.booleanValue());
        }
    }

    public final void initialize(@NotNull Context context) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        context.getClass();
        int i2 = 0;
        if (this.isInitializeExecuted.compareAndSet(false, true)) {
            w5c w5cVarCreateBySharedPreferences = createBySharedPreferences(context);
            this.installInfo = w5cVarCreateBySharedPreferences;
            if (w5cVarCreateBySharedPreferences == null || w5cVarCreateBySharedPreferences.a == null || w5cVarCreateBySharedPreferences.b == null || (l = w5cVarCreateBySharedPreferences.c) == null || l.longValue() == 0 || (l2 = w5cVarCreateBySharedPreferences.d) == null || l2.longValue() == 0 || (l3 = w5cVarCreateBySharedPreferences.e) == null || l3.longValue() == 0 || (l4 = w5cVarCreateBySharedPreferences.f) == null || l4.longValue() == 0 || w5cVarCreateBySharedPreferences.g == null) {
                new Thread(new fz4(i2, context, this)).start();
            }
        }
    }
}
