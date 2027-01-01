package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
import defpackage.st1;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/facebook/login/KatanaProxyLoginMethodHandler;", "Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lcom/facebook/login/LoginClient$Request;", "request", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "", "shouldKeepTrackOfMultipleIntents", "()Z", "describeContents", "()I", "", "nameForLogging", "Ljava/lang/String;", "getNameForLogging", "()Ljava/lang/String;", "Companion", "com/facebook/login/t", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {

    @NotNull
    private final String nameForLogging;

    @NotNull
    public static final t Companion = new t();

    @NotNull
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a(4);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        loginClient.getClass();
        this.nameForLogging = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean shouldKeepTrackOfMultipleIntents() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:38:0x00e4->B:52:?, LOOP_END, SYNTHETIC] */
    @Override // com.facebook.login.NativeAppLoginMethodHandler, com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request request) {
        int i2;
        int i3;
        request.getClass();
        boolean z = com.facebook.j0.n && com.facebook.internal.i.a() != null && request.getLoginBehavior().getAllowsCustomTabAuth();
        LoginClient.Companion.getClass();
        String strA = v.a();
        getLoginClient().getActivity();
        String applicationId = request.getApplicationId();
        Set<String> permissions = request.getPermissions();
        request.getIsRerequest();
        boolean zHasPublishPermission = request.hasPublishPermission();
        DefaultAudience defaultAudience = request.getDefaultAudience();
        if (defaultAudience == null) {
            defaultAudience = DefaultAudience.NONE;
        }
        DefaultAudience defaultAudience2 = defaultAudience;
        String strC = c(request.getAuthId());
        String authType = request.getAuthType();
        String messengerPageId = request.getMessengerPageId();
        boolean resetMessengerState = request.getResetMessengerState();
        boolean isFamilyLogin = request.getIsFamilyLogin();
        boolean shouldSkipAccountDeduplication = request.getShouldSkipAccountDeduplication();
        String nonce = request.getNonce();
        request.getCodeChallenge();
        CodeChallengeMethod codeChallengeMethod = request.getCodeChallengeMethod();
        if (codeChallengeMethod != null) {
            codeChallengeMethod.name();
        }
        z0 z0Var = z0.a;
        ArrayList<Intent> arrayList = null;
        if (st1.a.contains(z0.class)) {
            i2 = 0;
        } else {
            try {
                applicationId.getClass();
                permissions.getClass();
                defaultAudience2.getClass();
                authType.getClass();
                ArrayList arrayList2 = z0.b;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    try {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        ArrayList arrayList4 = arrayList3;
                        int i5 = size;
                        i2 = 0;
                        try {
                            Intent intentD = z0.a.d((y0) obj, applicationId, permissions, strA, zHasPublishPermission, defaultAudience2, strC, authType, z, messengerPageId, resetMessengerState, LoginTargetApp.FACEBOOK, isFamilyLogin, shouldSkipAccountDeduplication, nonce);
                            if (intentD != null) {
                                arrayList4.add(intentD);
                            }
                            arrayList3 = arrayList4;
                            size = i5;
                        } catch (Throwable th) {
                            th = th;
                            st1.a(z0.class, th);
                            a("e2e", strA);
                            i3 = i2;
                            for (Intent intent : arrayList) {
                                i3++;
                                LoginClient.Companion.getClass();
                                CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
                                if (k(intent)) {
                                    return i3;
                                }
                            }
                            return i2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = 0;
                        st1.a(z0.class, th);
                        a("e2e", strA);
                        i3 = i2;
                        while (r0.hasNext()) {
                            i3++;
                            LoginClient.Companion.getClass();
                            CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
                            if (k(intent)) {
                                return i3;
                            }
                        }
                        return i2;
                    }
                }
                i2 = 0;
                arrayList = arrayList3;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        a("e2e", strA);
        i3 = i2;
        while (r0.hasNext()) {
            i3++;
            LoginClient.Companion.getClass();
            CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
            if (k(intent)) {
                return i3;
            }
        }
        return i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
        this.nameForLogging = "katana_proxy_auth";
    }
}
