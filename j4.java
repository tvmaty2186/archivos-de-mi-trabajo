package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j4 implements u12 {
    public final Object a;

    public /* synthetic */ j4(Object obj) {
        this.a = obj;
    }

    public static j4 a(int i2, int i3, int i4, boolean z) {
        return new j4(AccessibilityNodeInfo.CollectionInfo.obtain(i2, i3, z, i4));
    }

    @Override // defpackage.u12
    public Object d() {
        return this.a;
    }

    @Override // defpackage.u12
    public void b() {
    }
}
