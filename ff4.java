package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ff4 extends ke0 {
    public final boolean m;
    public final boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff4(int i2, HallBookBean hallBookBean, int i3, int i4, int i5, String str, int i6, int i7, boolean z, boolean z2) {
        super(i2, hallBookBean, i3, i4, "-1", str, i5, i6, false, false, i7, 1792);
        hallBookBean.getClass();
        str.getClass();
        this.m = z;
        this.n = z2;
    }

    public /* synthetic */ ff4(int i2, HallBookBean hallBookBean, int i3, int i4, int i5, String str, int i6, int i7, int i8) {
        this(i2, hallBookBean, i3, i4, i5, str, i6, i7, false, (i8 & 1024) == 0);
    }
}
