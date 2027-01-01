package defpackage;

import android.os.Bundle;
import android.os.Handler;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.TreeBasedTable;
import com.google.common.primitives.a;
import com.google.firebase.datatransport.TransportRegistrar;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import j$.util.DesugarTimeZone;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gha implements ju0, fka, sk1, q44, hi3, kq5 {
    public static final gha b = new gha(2);
    public static final gha c = new gha(3);
    public static final gha d = new gha(4);
    public static final gha e = new gha(5);
    public static final gha f = new gha(6);
    public final /* synthetic */ int a;

    public /* synthetic */ gha(boolean z) {
        this.a = 7;
    }

    public static /* synthetic */ void e() {
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(int i2, int i3) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i2) + ((Object) " at index ") + i3);
    }

    public static /* synthetic */ void g(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void h(long j, String str) {
        throw new IllegalArgumentException(str + j);
    }

    public static /* synthetic */ void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void j(Object obj, int i2, Object obj2, Object obj3, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i2);
        sb.append(obj3);
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void l(Object obj, Throwable th, String str) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void m(String str) throws ParserException {
        throw new ParserException(str);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void o(String str, Object[] objArr) {
        throw new ArrayIndexOutOfBoundsException(String.format(str, objArr));
    }

    public static /* synthetic */ void p(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(int i2, int i3) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i2) + ((Object) " at index ") + i3);
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        return TreeBasedTable.lambda$createColumnKeyIterator$0((Map) obj);
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        switch (this.a) {
            case 0:
                Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
                bundle2.getClass();
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList(Integer.toString(0, 36));
                vga vgaVar = new vga(bundle2.getString(Integer.toString(1, 36), ""), (ox3[]) (parcelableArrayList == null ? ImmutableList.of() : lu0.A(ox3.H, parcelableArrayList)).toArray(new ox3[0]));
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                intArray.getClass();
                return new iha(vgaVar, a.a(intArray));
            default:
                Bundle bundle3 = bundle.getBundle(Integer.toString(0, 36));
                bundle3.getClass();
                ArrayList parcelableArrayList2 = bundle3.getParcelableArrayList(Integer.toString(0, 36));
                vga vgaVar2 = new vga(bundle3.getString(Integer.toString(1, 36), ""), (ox3[]) (parcelableArrayList2 == null ? ImmutableList.of() : lu0.A(ox3.H, parcelableArrayList2)).toArray(new ox3[0]));
                int[] intArray2 = bundle.getIntArray(Integer.toString(1, 36));
                int i2 = vgaVar2.a;
                return new xha(vgaVar2, bundle.getBoolean(Integer.toString(4, 36), false), (int[]) tv.n(intArray2, new int[i2]), (boolean[]) tv.n(bundle.getBooleanArray(Integer.toString(3, 36)), new boolean[i2]));
        }
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        switch (this.a) {
            case 8:
                return TransportRegistrar.lambda$getComponents$0(trVar);
            case 9:
                return TransportRegistrar.lambda$getComponents$1(trVar);
            default:
                return TransportRegistrar.lambda$getComponents$2(trVar);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        return new bi3[]{new bla(1, 1, x1a.n9, new sda(0L), new ec2(0, ImmutableList.of()))};
    }

    @Override // defpackage.kq5
    public Object get() {
        Calendar calendar;
        switch (this.a) {
            case 28:
                Handler handler = rya.a;
                return "Manifest permission not found: android.permission.ACCESS_NETWORK_STATE. Check the integration.";
            default:
                try {
                    try {
                        calendar = Calendar.getInstance();
                    } catch (Throwable unused) {
                        calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT"), Locale.US);
                    }
                    break;
                } catch (Throwable unused2) {
                    calendar = Calendar.getInstance(Locale.US);
                    break;
                }
                return Integer.valueOf(calendar.get(1));
        }
    }

    public /* synthetic */ gha(int i2) {
        this.a = i2;
    }

    @Override // defpackage.fka
    public void d(Exception exc) {
    }
}
