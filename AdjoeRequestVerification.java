package io.adjoe.protection;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AdjoeRequestVerification {
    private final l a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface RequestVerificationCallback {
        void onError(Exception exc);

        void onSuccess(String str);
    }

    private AdjoeRequestVerification(l lVar) {
        this.a = lVar;
    }

    public static AdjoeRequestVerification getInstance(Context context, String str, String str2, long j) {
        String str3;
        e eVarA = e.a(str);
        int i2 = DeviceUtils.b;
        try {
            str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str3 = null;
        }
        return new AdjoeRequestVerification(l.a(eVarA, new io.adjoe.protection.core.u(str2, str3), j));
    }

    public final void a(Context context, s sVar, String str, RequestVerificationCallback requestVerificationCallback) {
        l lVar = this.a;
        if (lVar != null) {
            lVar.a(context, sVar, str, new a(requestVerificationCallback));
        } else if (requestVerificationCallback != null) {
            requestVerificationCallback.onError(new AdjoeProtectionException("not initialized"));
        }
    }

    public final void requestVerification(Context context, String str, String str2, @Nullable String str3, String str4, RequestVerificationCallback requestVerificationCallback) {
        a(context, new s(str2, str2, str, str3, context.getPackageName()), str4, requestVerificationCallback);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends l.b {
        final /* synthetic */ RequestVerificationCallback a;

        public a(RequestVerificationCallback requestVerificationCallback) {
            this.a = requestVerificationCallback;
        }

        @Override // io.adjoe.protection.l.b
        public final void a(Exception exc) {
            RequestVerificationCallback requestVerificationCallback = this.a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onError(new AdjoeProtectionException("request verification error"));
            }
        }

        @Override // io.adjoe.protection.l.b
        public final void a(String str) {
            RequestVerificationCallback requestVerificationCallback = this.a;
            if (requestVerificationCallback != null) {
                requestVerificationCallback.onSuccess(str);
            }
        }
    }

    public static AdjoeRequestVerification a(l lVar) {
        return new AdjoeRequestVerification(lVar);
    }
}
