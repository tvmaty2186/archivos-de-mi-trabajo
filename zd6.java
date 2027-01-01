package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zd6 {
    public CharSequence a;
    public CharSequence b;
    public CharSequence c;
    public CharSequence d;
    public CharSequence e;
    public byte[] f;
    public Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f4720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f4721i;
    public Integer j;
    public Boolean k;
    public Integer l;
    public Integer m;
    public Integer n;
    public Integer o;
    public Integer p;
    public Integer q;
    public CharSequence r;
    public CharSequence s;
    public CharSequence t;
    public Integer u;
    public Integer v;
    public CharSequence w;
    public CharSequence x;
    public Integer y;
    public ImmutableList z;

    public final void a(int i2, byte[] bArr) {
        if (this.f == null || i2 == 3 || !Objects.equals(this.g, 3)) {
            this.f = (byte[]) bArr.clone();
            this.g = Integer.valueOf(i2);
        }
    }
}
