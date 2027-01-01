package io.adjoe.protection;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.facetec.sdk.FaceTecSDK;
import defpackage.mg;
import defpackage.ng;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AdjoeProtectionLibrary {
    private static e a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static io.adjoe.protection.core.u f;
    private static CampaignType g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Callback f3083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static l f3084i;
    private static AdjoeRequestVerification j;
    private static volatile boolean k;
    private static volatile boolean l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Callback {
        void onError(Exception exc);

        void onFinished(String str, String str2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum CampaignType {
        ORGANIC("organic"),
        AFFILIATE("affiliate"),
        INCENT("incent"),
        NETWORK("network"),
        NONE("none");

        private String a;

        CampaignType(String str) {
            this.a = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface FaceVerificationCallback {
        void onAlreadyVerified();

        void onCancel();

        void onError(Exception exc);

        void onLivenessCheckFailed();

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onPendingReview();

        void onSuccess();

        void onTosIsNotAccepted();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface FaceVerificationStatusCallback {
        void onError(Exception exc);

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onNotVerified();

        void onPendingReview();

        void onTosIsNotAccepted();

        void onVerified();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface RequestVerificationCallback {
        void onError(Exception exc);

        void onSuccess(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements AdjoeRequestVerification.RequestVerificationCallback {
        final /* synthetic */ RequestVerificationCallback a;

        public a(RequestVerificationCallback requestVerificationCallback) {
            this.a = requestVerificationCallback;
        }

        @Override // io.adjoe.protection.AdjoeRequestVerification.RequestVerificationCallback
        public final void onError(Exception exc) {
            RequestVerificationCallback requestVerificationCallback = this.a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onError(exc);
            }
        }

        @Override // io.adjoe.protection.AdjoeRequestVerification.RequestVerificationCallback
        public final void onSuccess(String str) {
            RequestVerificationCallback requestVerificationCallback = this.a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onSuccess(str);
            }
        }
    }

    public static void a(Context context, String str, p pVar, boolean z, boolean z2) throws JSONException {
        a.a();
        if (!l) {
            String string = f.a(context, c, d, str, pVar, g.a, f, z, z2).toString();
            m mVarA = n.a(context, new s("", c, b, d, e), f);
            mVarA.a(NotificationCompat.CATEGORY_EVENT, "create");
            a.d(string, new io.adjoe.protection.d(mVarA, context, z));
            return;
        }
        String string2 = f.b(context, c, d, str, pVar, g.a, f, z).toString();
        String string3 = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
        m mVarA2 = n.a(context, new s(string3, c, b, d, e), f);
        mVarA2.a(NotificationCompat.CATEGORY_EVENT, "update");
        a.e(string2, new io.adjoe.protection.c(mVarA2, context, z, string3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Exception exc) {
        f3083h.onError(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Exception exc) {
        if (f3083h != null) {
            io.adjoe.protection.core.b.a().c(new mg(exc, 0));
        }
    }

    public static void faceVerification(Activity activity, FaceVerificationCallback faceVerificationCallback) throws AdjoeFaceVerificationPluginMissingException {
        try {
            Class.forName("com.facetec.sdk.FaceTecSDK");
            j jVar = new j();
            if (!l) {
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onNotInitialized();
                    return;
                }
                return;
            }
            if (!isTosAccepted(activity)) {
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onTosIsNotAccepted();
                    return;
                }
                return;
            }
            s sVar = new s(activity.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, b, d, e);
            m mVarA = n.a(activity, sVar, f);
            a.a("passport_verification_started", mVarA);
            try {
                a.a(f.a(sVar).toString(), (e.d) new c(activity, jVar, faceVerificationCallback, mVarA));
            } catch (JSONException e2) {
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to create the face verification init body", e2);
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new AdjoeFaceVerificationPluginMissingException();
        }
    }

    public static void faceVerificationStatus(Context context, FaceVerificationStatusCallback faceVerificationStatusCallback) throws AdjoeFaceVerificationPluginMissingException {
        try {
            Class.forName("com.facetec.sdk.FaceTecSDK");
            if (!l) {
                if (faceVerificationStatusCallback != null) {
                    faceVerificationStatusCallback.onNotInitialized();
                }
            } else {
                if (!isTosAccepted(context)) {
                    if (faceVerificationStatusCallback != null) {
                        faceVerificationStatusCallback.onTosIsNotAccepted();
                        return;
                    }
                    return;
                }
                String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uuid", string);
                    a.a(jSONObject.toString(), (e.c) new b(faceVerificationStatusCallback));
                } catch (JSONException e2) {
                    if (faceVerificationStatusCallback != null) {
                        faceVerificationStatusCallback.onError(new AdjoeProtectionException("failed to build the face verification status body", e2));
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new AdjoeFaceVerificationPluginMissingException();
        }
    }

    public static void init(Context context, String str, String str2, String str3, CampaignType campaignType, boolean z, boolean z2, Callback callback) {
        try {
            initWithException(context, str, str2, str3, campaignType, z, z2, callback);
        } catch (AdjoeProtectionException e2) {
            if (callback != null) {
                callback.onError(e2);
            }
        }
    }

    public static synchronized void initWithException(Context context, String str, String str2, String str3, CampaignType campaignType, boolean z, boolean z2, Callback callback) throws AdjoeProtectionException {
        String str4;
        if (k) {
            if (callback != null) {
                callback.onError(new AdjoeProtectionException("already initializing"));
            }
            return;
        }
        c = str2;
        a = e.a(str);
        g = campaignType;
        f3083h = callback;
        String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
        String packageName = context.getPackageName();
        e = packageName;
        s sVar = new s(string, c, b, d, packageName);
        int i2 = DeviceUtils.b;
        try {
            str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str4 = null;
        }
        io.adjoe.protection.core.u uVar = new io.adjoe.protection.core.u(str3, str4);
        f = uVar;
        m mVarA = n.a(context, sVar, uVar);
        a.a("init_started", mVarA);
        k = true;
        try {
            Throwable thB = DeviceUtils.b();
            if (thB == null) {
                a(context, z, z2);
            } else {
                a.a("init_error", mVarA, thB);
                k = false;
                throw new AdjoeProtectionNativeException(thB);
            }
        } catch (Exception e2) {
            a.a("init_error", mVarA, e2);
            k = false;
            if (e2 instanceof AdjoeProtectionNativeException) {
                throw e2;
            }
            if (callback != null) {
                callback.onError(new AdjoeProtectionException("Init error", e2));
            }
        }
    }

    public static boolean isTosAccepted(Context context) {
        return context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
    }

    public static void requestVerification(Context context, String str, RequestVerificationCallback requestVerificationCallback) {
        if (j == null) {
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onError(new AdjoeProtectionException("not initialized"));
            }
        } else if (l) {
            j.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, b, d, e), str, new a(requestVerificationCallback));
        } else if (requestVerificationCallback != null) {
            requestVerificationCallback.onError(new AdjoeProtectionException("not initialized"));
        }
    }

    public static void setAdvertisingId(String str) {
        b = str;
    }

    public static void setClientUserId(String str) {
        d = str;
    }

    public static void setTosAccepted(Context context, boolean z) {
        q.a(context, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, String str2) {
        f3083h.onFinished(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2) {
        if (f3083h != null) {
            io.adjoe.protection.core.b.a().c(new ng(str, str2, 0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b extends e.d {
        final /* synthetic */ FaceVerificationStatusCallback a;

        public b(FaceVerificationStatusCallback faceVerificationStatusCallback) {
            this.a = faceVerificationStatusCallback;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                boolean z = jSONObject.getBoolean("verified");
                boolean z2 = jSONObject.getBoolean("pendingReview");
                boolean z3 = jSONObject.getBoolean("maxAttemptsReached");
                FaceVerificationStatusCallback faceVerificationStatusCallback = this.a;
                if (faceVerificationStatusCallback == null) {
                    return;
                }
                if (z2) {
                    faceVerificationStatusCallback.onPendingReview();
                    return;
                }
                if (z3) {
                    faceVerificationStatusCallback.onMaxAttemptsReached();
                } else if (z) {
                    faceVerificationStatusCallback.onVerified();
                } else {
                    faceVerificationStatusCallback.onNotVerified();
                }
            } catch (Exception e) {
                FaceVerificationStatusCallback faceVerificationStatusCallback2 = this.a;
                if (faceVerificationStatusCallback2 != null) {
                    faceVerificationStatusCallback2.onError(new AdjoeProtectionException("face verification status response body error", e));
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            FaceVerificationStatusCallback faceVerificationStatusCallback = this.a;
            if (faceVerificationStatusCallback != null) {
                faceVerificationStatusCallback.onError(new AdjoeProtectionException("face verification status response error", exc));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c extends e.d {
        final /* synthetic */ Activity a;
        final /* synthetic */ j b;
        final /* synthetic */ FaceVerificationCallback c;
        final /* synthetic */ m d;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public class a implements FaceTecSDK.InitializeCallback {
            final /* synthetic */ int a;

            public a(int i2) {
                this.a = i2;
            }

            public final void onCompletion(boolean z) {
                c cVar = c.this;
                if (z) {
                    AdjoeProtectionLibrary.a(cVar.a, cVar.c, this.a);
                    return;
                }
                j jVar = cVar.b;
                FaceVerificationCallback faceVerificationCallback = cVar.c;
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to initialize the face verification");
                jVar.getClass();
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        }

        public c(Activity activity, j jVar, FaceVerificationCallback faceVerificationCallback, m mVar) {
            this.a = activity;
            this.b = jVar;
            this.c = faceVerificationCallback;
            this.d = mVar;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                String string = jSONObject.getString("deviceLicenseKey");
                String string2 = jSONObject.getString("publicFaceMapEncryptionKey");
                String string3 = jSONObject.getString("licenseText");
                int i2 = jSONObject.getInt("verificationMode");
                FaceTecSDK.setCustomization(t.a());
                FaceTecSDK.initializeInProductionMode(this.a, string3, string, string2, new a(i2));
            } catch (Exception e) {
                AdjoeProtectionLibrary.a.a("passport_verification_error_init", this.d, e);
                j jVar = this.b;
                FaceVerificationCallback faceVerificationCallback = this.c;
                AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("face verification error", e);
                jVar.getClass();
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(adjoeProtectionException);
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            AdjoeProtectionLibrary.a.a("passport_verification_error_init", this.d, exc);
            j jVar = this.b;
            FaceVerificationCallback faceVerificationCallback = this.c;
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("Could not init face verification", exc);
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onError(adjoeProtectionException);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class d extends e.d {
        final /* synthetic */ Context a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;
        final /* synthetic */ m e;

        public d(Context context, boolean z, String str, boolean z2, m mVar) {
            this.a = context;
            this.b = z;
            this.c = str;
            this.d = z2;
            this.e = mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(JSONObject jSONObject, Context context, boolean z, String str, boolean z2, m mVar) {
            try {
                Long lValueOf = Long.valueOf(jSONObject.getLong("challenge"));
                RegisterTokenExtra registerTokenExtra = new RegisterTokenExtra();
                DeviceUtils.f fVarA = DeviceUtils.a(context, String.valueOf(lValueOf), registerTokenExtra, z);
                AdjoeProtectionLibrary.a(context, str, new p(lValueOf, fVarA.a(), fVarA.b(), registerTokenExtra.udsNames), z, z2);
            } catch (Throwable th) {
                if (th instanceof UnsatisfiedLinkError) {
                    AdjoeProtectionLibrary.a.a("register_token_error", mVar, th);
                } else {
                    AdjoeProtectionLibrary.a.a("challenge_error", mVar, th);
                }
                AdjoeProtectionLibrary.c(new AdjoeProtectionException("Prepare create error", th));
                AdjoeProtectionLibrary.k = false;
            }
        }

        @Override // io.adjoe.protection.e.d
        public final void a(final JSONObject jSONObject) {
            io.adjoe.protection.core.b bVarA = io.adjoe.protection.core.b.a();
            final Context context = this.a;
            final boolean z = this.b;
            final String str = this.c;
            final boolean z2 = this.d;
            final m mVar = this.e;
            bVarA.a(new Runnable() { // from class: io.adjoe.protection.v
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.d.a(jSONObject, context, z, str, z2, mVar);
                }
            });
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            AdjoeProtectionLibrary.a.a("challenge_error", this.e, exc);
            AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not get register challenge", exc));
            AdjoeProtectionLibrary.k = false;
        }
    }

    private static void a(final Context context, final boolean z, final boolean z2) {
        final m mVarA = n.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, b, d, e), f);
        String str = b;
        if (str != null) {
            try {
                a(context, str, z, z2);
                return;
            } catch (Exception e2) {
                a.a("register_token_error", mVarA, e2);
                c(new AdjoeProtectionException("Prepare advertisingId error", e2));
                k = false;
                return;
            }
        }
        DeviceUtils.a(context, new DeviceUtils.b() { // from class: io.adjoe.protection.u
            @Override // io.adjoe.protection.DeviceUtils.b
            public final void a(String str2) {
                AdjoeProtectionLibrary.a(context, z, z2, mVarA, str2);
            }
        });
    }

    private static void a(Context context, String str, boolean z, boolean z2) throws JSONException {
        a.a(new d(context, z, str, z2, n.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, str, d, e), f)));
    }

    public static void a(Activity activity, FaceVerificationCallback faceVerificationCallback, int i2) {
        j jVar = new j();
        s sVar = new s(activity.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, b, d, e);
        m mVarA = n.a(activity, sVar, f);
        try {
            a.b(f.a(sVar).toString(), (e.d) new io.adjoe.protection.b(i2, sVar, faceVerificationCallback, activity, mVarA, jVar));
        } catch (JSONException e2) {
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("failed to create the face verification init body", e2);
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onError(adjoeProtectionException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context, boolean z, boolean z2, m mVar, String str) {
        b = str;
        try {
            a(context, str, z, z2);
        } catch (Exception e2) {
            a.a("register_token_error", mVar, e2);
            c(new AdjoeProtectionException("Prepare advertisingId error", e2));
            k = false;
        }
    }

    public static void a(Context context, String str, boolean z) {
        k = false;
        l = true;
        if (l && str != null && !str.isEmpty()) {
            l lVarA = l.a(a, f, Long.parseLong(str));
            f3084i = lVarA;
            j = AdjoeRequestVerification.a(lVarA);
        }
        if (f3084i == null) {
            return;
        }
        f3084i.a(context, new s(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), c, b, d, e), z);
    }
}
