package defpackage;

import android.content.pm.ApkChecksum;
import android.media.AudioFocusRequest;
import android.media.AudioProfile;
import android.os.RemoteException;
import com.applovin.impl.w3;
import com.applovin.impl.y3;
import com.google.ads.interactivemedia.v3.internal.zzadc;
import com.google.ads.interactivemedia.v3.internal.zzadd;
import com.google.android.gms.internal.ads.zzfmq;
import com.google.android.gms.internal.ads.zziht;
import com.google.android.gms.internal.ads.zzihu;
import com.google.android.gms.internal.play_billing.zzgc;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x7c implements w3.b {
    public static /* bridge */ /* synthetic */ ApkChecksum b(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* bridge */ /* synthetic */ AudioFocusRequest c(Object obj) {
        return (AudioFocusRequest) obj;
    }

    public static /* bridge */ /* synthetic */ AudioProfile d(Object obj) {
        return (AudioProfile) obj;
    }

    public static /* synthetic */ void e() throws zzadc {
        throw new zzadc("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void f(int i2, int i3) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append((Object) "serialized size must be non-negative, was ");
        sb.append(i3);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void g(int i2, int i3, int i4) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append((Object) "Length too large: ");
        sb.append(i3);
        sb.append(i4);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void h(int i2, int i3, Object obj) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append((Object) "Source subfield ");
        sb.append(i3);
        sb.append((Object) " is present but null: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void i(int i2, Object obj, int i3) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(obj);
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void k(String str) throws zzadd {
        throw new zzadd(str);
    }

    public static /* synthetic */ void l(String str, double d) {
        throw new IllegalArgumentException(str + d);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2) {
        throw new NullPointerException(str + obj + obj2);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void o(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void p(Throwable th) throws zzfmq {
        throw new zzfmq(th);
    }

    public static /* synthetic */ void q() throws zziht {
        throw new zziht("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void r(int i2, int i3) {
        throw new IllegalArgumentException("Length too large: " + i2 + i3);
    }

    public static /* synthetic */ void s(String str) throws zzgc {
        throw new zzgc(str);
    }

    public static /* synthetic */ void t(String str, Throwable th) throws GeneralSecurityException {
        throw new GeneralSecurityException(str, th);
    }

    public static /* synthetic */ void u() throws RemoteException {
        throw new RemoteException();
    }

    public static /* synthetic */ void v(String str) throws zzihu {
        throw new zzihu(str);
    }

    @Override // com.applovin.impl.w3.b
    public Object a(Object obj) {
        return y3.a((Long) obj);
    }
}
