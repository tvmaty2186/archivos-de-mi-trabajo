package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ke0 {
    public int a;
    public final HallBookBean b;
    public final int c;
    public int d;
    public final String e;
    public final String f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3481i;
    public final boolean j;
    public final boolean k;
    public final int l;

    public ke0(int i2, HallBookBean hallBookBean, int i3, int i4, String str, String str2, int i5, int i6, int i7, boolean z, boolean z2, int i8) {
        hallBookBean.getClass();
        str.getClass();
        str2.getClass();
        this.a = i2;
        this.b = hallBookBean;
        this.c = i3;
        this.d = i4;
        this.e = str;
        this.f = str2;
        this.g = i5;
        this.f3480h = i6;
        this.f3481i = i7;
        this.j = z;
        this.k = z2;
        this.l = i8;
    }

    public /* synthetic */ ke0(int i2, HallBookBean hallBookBean, int i3, int i4, String str, String str2, int i5, int i6, boolean z, boolean z2, int i7, int i8) {
        this(i2, hallBookBean, i3, i4, str, str2, i5, i6, 0, (i8 & 512) != 0 ? false : z, (i8 & 1024) != 0 ? false : z2, i7);
    }
}
