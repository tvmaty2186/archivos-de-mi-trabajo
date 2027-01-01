package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rfa {
    public static WeakReference c;
    public kc1 a;
    public final ScheduledThreadPoolExecutor b;

    public rfa(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = scheduledThreadPoolExecutor;
    }

    public final synchronized mfa a() {
        String str;
        mfa mfaVar;
        kc1 kc1Var = this.a;
        synchronized (((ArrayDeque) kc1Var.e)) {
            str = (String) ((ArrayDeque) kc1Var.e).peek();
        }
        Pattern pattern = mfa.d;
        mfaVar = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                mfaVar = new mfa(strArrSplit[0], strArrSplit[1]);
            }
        }
        return mfaVar;
    }
}
