package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n1c {
    public final s6c a;
    public final String b;
    public final TaskCompletionSource c;
    public final s57 d;
    public final mzb e;

    public n1c(Context context, s6c s6cVar, s57 s57Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.c = taskCompletionSource;
        this.b = context.getPackageName();
        this.a = s6cVar;
        this.d = s57Var;
        mzb mzbVar = new mzb(context, s6cVar, "ExpressIntegrityService", o1c.a, new oya(18));
        this.e = mzbVar;
        mzbVar.a().post(new hzb(this, taskCompletionSource, context));
    }

    public static Bundle a(n1c n1cVar, du9 du9Var, long j, long j2) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", n1cVar.b);
        bundle.putLong("cloud.prj", j);
        bundle.putString(AuthenticationTokenClaims.JSON_KEY_NONCE, ((v4c) du9Var).a);
        bundle.putLong("warm.up.sid", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(((v4c) du9Var).b));
        ArrayList arrayList = new ArrayList();
        iw6.g(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(iw6.b(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Bundle b(n1c n1cVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", n1cVar.b);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        iw6.g(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(iw6.b(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean c(n1c n1cVar) {
        return n1cVar.c.getTask().isSuccessful() && ((Integer) n1cVar.c.getTask().getResult()).intValue() < 83420000;
    }

    public static /* bridge */ /* synthetic */ boolean d(n1c n1cVar) {
        return n1cVar.c.getTask().isSuccessful() && ((Integer) n1cVar.c.getTask().getResult()).intValue() == 0;
    }
}
