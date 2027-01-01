package defpackage;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sa4 {
    public final HashSet a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final Account f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f4108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4109i;

    public sa4(GoogleSignInOptions googleSignInOptions) {
        this.a = new HashSet();
        this.f4108h = new HashMap();
        Preconditions.checkNotNull(googleSignInOptions);
        this.a = new HashSet(googleSignInOptions.zah);
        this.b = googleSignInOptions.zak;
        this.c = googleSignInOptions.zal;
        this.d = googleSignInOptions.zaj;
        this.e = googleSignInOptions.zam;
        this.f = googleSignInOptions.zai;
        this.g = googleSignInOptions.zan;
        this.f4108h = GoogleSignInOptions.zam(googleSignInOptions.zao);
        this.f4109i = googleSignInOptions.zap;
    }

    public sa4() {
        this.a = new HashSet();
        this.f4108h = new HashMap();
    }
}
