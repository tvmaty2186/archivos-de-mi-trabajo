package defpackage;

import android.content.Context;
import android.graphics.Rect;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement;
import com.moloco.sdk.internal.publisher.w;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g90 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2841i;

    public void a(Rect rect, Rect rect2) {
        float f = rect.left;
        Context context = (Context) this.a;
        rect2.set(w.k(context, f), w.k(context, rect.top), w.k(context, rect.right), w.k(context, rect.bottom));
    }

    public h90 b() {
        String strConcat = ((Long) this.a) == null ? " eventTimeMs" : "";
        if (((Long) this.b) == null) {
            strConcat = strConcat.concat(" eventUptimeMs");
        }
        if (((Long) this.c) == null) {
            strConcat = strConcat.concat(" timezoneOffsetSeconds");
        }
        if (strConcat.isEmpty()) {
            return new h90(((Long) this.a).longValue(), (Integer) this.d, (y60) this.e, ((Long) this.b).longValue(), (byte[]) this.f, (String) this.g, ((Long) this.c).longValue(), (k90) this.f2840h, (y80) this.f2841i);
        }
        j2b.h("Missing required properties:".concat(strConcat));
        return null;
    }

    public PublicKeyCredentialRequestOptions c() {
        byte[] bArr = (byte[]) this.f;
        Double d = (Double) this.b;
        String str = (String) this.g;
        List list = (List) this.c;
        Integer num = (Integer) this.d;
        TokenBinding tokenBinding = (TokenBinding) this.e;
        UserVerificationRequirement userVerificationRequirement = (UserVerificationRequirement) this.f2840h;
        return new PublicKeyCredentialRequestOptions(bArr, d, str, list, num, tokenBinding, userVerificationRequirement == null ? null : userVerificationRequirement.toString(), (AuthenticationExtensions) this.f2841i, (Long) this.a, null, null);
    }

    public void d(y60 y60Var) {
        this.e = y60Var;
    }

    public void e(Integer num) {
        this.d = num;
    }

    public void f(long j) {
        this.a = Long.valueOf(j);
    }

    public void g(long j) {
        this.b = Long.valueOf(j);
    }

    public void h(y80 y80Var) {
        this.f2841i = y80Var;
    }

    public void i(k90 k90Var) {
        this.f2840h = k90Var;
    }

    public void j(long j) {
        this.c = Long.valueOf(j);
    }
}
