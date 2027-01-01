package defpackage;

import android.app.ApplicationStartInfo;
import android.content.ContentResolver;
import android.graphics.drawable.AnimatedImageDrawable;
import android.icu.number.LocalizedNumberFormatter;
import android.provider.Settings;
import com.applovin.impl.m5;
import com.applovin.impl.o3;
import com.applovin.impl.sdk.m;
import com.vungle.ads.internal.util.n;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l2c implements m.d, com.vungle.ads.internal.util.m, d54, kq5 {
    public final /* synthetic */ int a;

    public /* synthetic */ l2c(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ ApplicationStartInfo b(Object obj) {
        return (ApplicationStartInfo) obj;
    }

    public static /* bridge */ /* synthetic */ AnimatedImageDrawable d(Object obj) {
        return (AnimatedImageDrawable) obj;
    }

    public static /* bridge */ /* synthetic */ LocalizedNumberFormatter e(Object obj) {
        return (LocalizedNumberFormatter) obj;
    }

    public static /* synthetic */ void g() {
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void j(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void l(String str, Throwable th) {
        throw new IllegalArgumentException(str, th);
    }

    public static /* synthetic */ void m(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj, Object obj2, Object obj3) {
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void o() {
        throw new AssertionError();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void q(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* bridge */ /* synthetic */ boolean r(Object obj) {
        return obj instanceof AnimatedImageDrawable;
    }

    @Override // com.applovin.impl.sdk.m.d
    public String a(ContentResolver contentResolver, String str) {
        switch (this.a) {
            case 18:
                return Settings.System.getString(contentResolver, str);
            case 19:
                return Settings.Secure.getString(contentResolver, str);
            default:
                return Settings.Global.getString(contentResolver, str);
        }
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        return o3.a((m5) obj);
    }

    @Override // defpackage.kq5
    public Object get() {
        List list = w7c.c;
        return "Access to platform data before init";
    }

    @Override // com.vungle.ads.internal.util.m
    public ObjectInputStream a(InputStream inputStream) {
        return n.a(inputStream);
    }
}
