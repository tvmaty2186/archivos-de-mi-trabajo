package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.internal.g1;
import com.facebook.internal.z0;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.hf6;
import defpackage.j2b;
import defpackage.st1;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/facebook/login/GetTokenLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "cancel", "()V", "Lcom/facebook/login/LoginClient$Request;", "request", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "Landroid/os/Bundle;", "result", "getTokenCompleted", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "onComplete", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "describeContents", "()I", "Lcom/facebook/login/p;", "getTokenClient", "Lcom/facebook/login/p;", "", "nameForLogging", "Ljava/lang/String;", "getNameForLogging", "()Ljava/lang/String;", "Companion", "com/facebook/login/q", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    @Nullable
    private p getTokenClient;

    @NotNull
    private final String nameForLogging;

    @NotNull
    public static final q Companion = new q();

    @NotNull
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a(2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        loginClient.getClass();
        this.nameForLogging = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryAuthorize$lambda$1(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        getTokenLoginMethodHandler.getClass();
        request.getClass();
        getTokenLoginMethodHandler.getTokenCompleted(request, bundle);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void cancel() {
        p pVar = this.getTokenClient;
        if (pVar != null) {
            pVar.d = false;
            pVar.c = null;
            this.getTokenClient = null;
        }
    }

    public final void complete(@NotNull LoginClient.Request request, @NotNull Bundle result) {
        request.getClass();
        result.getClass();
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            onComplete(request, result);
            return;
        }
        getLoginClient().notifyBackgroundProcessingStart();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 != null) {
            g1.p(new r(this, request, result), string2);
        } else {
            j2b.h("Required value was null.");
        }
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

    public final void getTokenCompleted(@NotNull LoginClient.Request request, @Nullable Bundle result) {
        request.getClass();
        p pVar = this.getTokenClient;
        if (pVar != null) {
            pVar.c = null;
        }
        this.getTokenClient = null;
        getLoginClient().notifyBackgroundProcessingStop();
        if (result != null) {
            List stringArrayList = result.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = EmptyList.INSTANCE;
            }
            Set<String> permissions = request.getPermissions();
            if (permissions == null) {
                permissions = EmptySet.INSTANCE;
            }
            String string = result.getString("com.facebook.platform.extra.ID_TOKEN");
            if (permissions.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                getLoginClient().tryNextHandler();
                return;
            }
            if (stringArrayList.containsAll(permissions)) {
                complete(request, result);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : permissions) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.setPermissions(hashSet);
        }
        getLoginClient().tryNextHandler();
    }

    public final void onComplete(@NotNull LoginClient.Request request, @NotNull Bundle result) {
        LoginClient.Result resultC;
        request.getClass();
        result.getClass();
        try {
            j0 j0Var = LoginMethodHandler.Companion;
            AccessTokenSource accessTokenSource = AccessTokenSource.FACEBOOK_APPLICATION_SERVICE;
            String applicationId = request.getApplicationId();
            j0Var.getClass();
            AccessToken accessTokenA = j0.a(result, accessTokenSource, applicationId);
            AuthenticationToken authenticationTokenC = j0.c(result, request.getNonce());
            LoginClient.Result.Companion.getClass();
            resultC = new LoginClient.Result(request, LoginClient.Result.Code.SUCCESS, accessTokenA, authenticationTokenC, null, null);
        } catch (FacebookException e) {
            resultC = a0.c(LoginClient.Result.Companion, getLoginClient().getPendingRequest(), null, e.getMessage());
        }
        getLoginClient().completeAndValidate(resultC);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[Catch: all -> 0x007f, TRY_ENTER, TryCatch #1 {all -> 0x007f, blocks: (B:8:0x0022, B:13:0x002b, B:25:0x0054, B:28:0x005e, B:19:0x004b, B:16:0x003b), top: B:42:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #1 {all -> 0x007f, blocks: (B:8:0x0022, B:13:0x002b, B:25:0x0054, B:28:0x005e, B:19:0x004b, B:16:0x003b), top: B:42:0x0022, inners: #0 }] */
    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request request) {
        int i2;
        Intent intentE;
        boolean z;
        request.getClass();
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = com.facebook.j0.a();
        }
        p pVar = new p(activity, request.getApplicationId(), request.getNonce());
        this.getTokenClient = pVar;
        synchronized (pVar) {
            try {
                if (!pVar.d) {
                    int i3 = pVar.f914i;
                    z0 z0Var = z0.a;
                    if (st1.a.contains(z0.class)) {
                        i2 = 0;
                        if (i2 == -1) {
                            intentE = z0.e(pVar.a);
                            if (intentE == null) {
                                z = false;
                            } else {
                                pVar.d = true;
                                pVar.a.bindService(intentE, pVar, 1);
                                z = true;
                            }
                        }
                    } else {
                        try {
                            i2 = z0.a.k(z0.b, new int[]{i3}).b;
                        } catch (Throwable th) {
                            st1.a(z0.class, th);
                            i2 = 0;
                        }
                        if (i2 == -1) {
                            intentE = z0.e(pVar.a);
                            if (intentE == null) {
                                z = false;
                            } else {
                                pVar.d = true;
                                pVar.a.bindService(intentE, pVar, 1);
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z) {
            return 0;
        }
        getLoginClient().notifyBackgroundProcessingStart();
        hf6 hf6Var = new hf6(20, this, request);
        p pVar2 = this.getTokenClient;
        if (pVar2 != null) {
            pVar2.c = hf6Var;
        }
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
        this.nameForLogging = "get_token";
    }
}
