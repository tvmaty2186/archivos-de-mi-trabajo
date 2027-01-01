package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r94 implements ll5 {
    public final ai4 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4021h;

    public r94(String str) {
        aq5 aq5Var = ai4.a;
        this.c = null;
        if (TextUtils.isEmpty(str)) {
            zg0.p("Must not be null or empty");
            throw null;
        }
        this.d = str;
        in7.q(aq5Var, "Argument must not be null");
        this.b = aq5Var;
    }

    public final String a() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        in7.q(url, "Argument must not be null");
        return url.toString();
    }

    public final String b() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.c;
                in7.q(url, "Argument must not be null");
                string = url.toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof r94) {
            r94 r94Var = (r94) obj;
            if (a().equals(r94Var.a()) && this.b.equals(r94Var.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        if (this.f4021h == 0) {
            int iHashCode = a().hashCode();
            this.f4021h = iHashCode;
            this.f4021h = this.b.hashCode() + (iHashCode * 31);
        }
        return this.f4021h;
    }

    public final String toString() {
        return a();
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = a().getBytes(ll5.a);
        }
        messageDigest.update(this.g);
    }

    public r94(URL url) {
        aq5 aq5Var = ai4.a;
        in7.q(url, "Argument must not be null");
        this.c = url;
        this.d = null;
        in7.q(aq5Var, "Argument must not be null");
        this.b = aq5Var;
    }
}
