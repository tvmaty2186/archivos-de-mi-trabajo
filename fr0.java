package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fr0 implements o1a {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public final Object d;
    public final Object e;

    public fr0() {
        this.a = 1;
        this.d = new t1a(1);
        this.e = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ((ArrayDeque) this.e).addFirst(new h31(this, 1));
        }
        this.b = 0;
    }

    @Override // defpackage.f42
    public void a(t1a t1aVar) {
        jna.h(!this.c);
        jna.h(this.b == 1);
        jna.d(((t1a) this.d) == t1aVar);
        this.b = 2;
    }

    public void b(int i2) {
        int i3 = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (i3) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj2;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i2;
                    if (!this.c) {
                        WeakHashMap weakHashMap = d7b.a;
                        ((View) bottomSheetBehavior.U.get()).postOnAnimation((c6) obj);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj2;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i2;
                    if (!this.c) {
                        WeakHashMap weakHashMap2 = d7b.a;
                        ((View) sideSheetBehavior.p.get()).postOnAnimation((yz7) obj);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f42
    public Object dequeueInputBuffer() {
        jna.h(!this.c);
        if (this.b != 0) {
            return null;
        }
        this.b = 1;
        return (t1a) this.d;
    }

    @Override // defpackage.f42
    public Object dequeueOutputBuffer() {
        ArrayDeque arrayDeque = (ArrayDeque) this.e;
        t1a t1aVar = (t1a) this.d;
        jna.h(!this.c);
        if (this.b != 2 || arrayDeque.isEmpty()) {
            return null;
        }
        h31 h31Var = (h31) arrayDeque.removeFirst();
        if (t1aVar.e(4)) {
            h31Var.a(4);
        } else {
            long j = t1aVar.f;
            ByteBuffer byteBuffer = t1aVar.d;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
            parcelObtain.setDataPosition(0);
            Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
            parcelObtain.recycle();
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
            parcelableArrayList.getClass();
            h31Var.h(t1aVar.f, new hg3(j, lu0.A(bx1.s, parcelableArrayList)), 0L);
        }
        t1aVar.g();
        this.b = 0;
        return h31Var;
    }

    @Override // defpackage.f42
    public void flush() {
        jna.h(!this.c);
        ((t1a) this.d).g();
        this.b = 0;
    }

    @Override // defpackage.f42
    public void release() {
        this.c = true;
    }

    @Override // defpackage.o1a
    public void setPositionUs(long j) {
    }

    public fr0(SideSheetBehavior sideSheetBehavior) {
        this.a = 2;
        this.e = sideSheetBehavior;
        this.d = new yz7(this, 22);
    }

    public fr0(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 0;
        this.e = bottomSheetBehavior;
        this.d = new c6(this, 7);
    }
}
