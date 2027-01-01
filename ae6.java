package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ae6 {
    public Integer A;
    public CharSequence B;
    public CharSequence C;
    public CharSequence D;
    public Bundle E;
    public CharSequence a;
    public CharSequence b;
    public CharSequence c;
    public CharSequence d;
    public CharSequence e;
    public CharSequence f;
    public CharSequence g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ju1 f56h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ju1 f57i;
    public byte[] j;
    public Integer k;
    public Uri l;
    public Integer m;
    public Integer n;
    public Integer o;
    public Boolean p;
    public Integer q;
    public Integer r;
    public Integer s;
    public Integer t;
    public Integer u;
    public Integer v;
    public CharSequence w;
    public CharSequence x;
    public CharSequence y;
    public Integer z;

    public final void a(int i2, byte[] bArr) {
        if (this.j != null) {
            Integer numValueOf = Integer.valueOf(i2);
            int i3 = iya.a;
            if (!numValueOf.equals(3) && iya.a(this.k, 3)) {
                return;
            }
        }
        this.j = (byte[]) bArr.clone();
        this.k = Integer.valueOf(i2);
    }
}
