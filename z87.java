package defpackage;

import android.os.Bundle;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z87 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final PushChannel g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f4709i;
    public final boolean j;
    public final int k;
    public final int l;
    public final String m;
    public final int n;
    public final int o;
    public final int p;
    public final boolean q;

    public z87(String str, String str2, String str3, String str4, String str5, int i2, PushChannel pushChannel, boolean z, Bundle bundle, boolean z2, int i3, int i4, String str6, int i5, int i6, int i7, boolean z3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        pushChannel.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i2;
        this.g = pushChannel;
        this.f4708h = z;
        this.f4709i = bundle;
        this.j = z2;
        this.k = i3;
        this.l = i4;
        this.m = str6;
        this.n = i5;
        this.o = i6;
        this.p = i7;
        this.q = z3;
    }

    public final PushChannel a() {
        return this.g;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString("messageId", this.a);
        bundle.putString("title", this.b);
        bundle.putString("channelName", this.g.getChannelName());
        bundle.putString("content", this.c);
        bundle.putString("image", this.d);
        bundle.putString("btnContent", this.e);
        bundle.putInt("uiStyle", this.f);
        bundle.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, this.f4709i);
        bundle.putInt("tagUiType", this.k);
        bundle.putInt("btnQuantity", this.l);
        bundle.putString("btnContentSecond", this.m);
        bundle.putInt("fullContentUiType", this.n);
        bundle.putInt("pushType", this.o);
        bundle.putInt("progressValue", this.p);
        bundle.putBoolean("noClear", this.f4708h);
        bundle.putBoolean("isCallType", this.j);
        bundle.putBoolean("isSilent", this.q);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z87)) {
            return false;
        }
        z87 z87Var = (z87) obj;
        return Intrinsics.b(this.a, z87Var.a) && Intrinsics.b(this.b, z87Var.b) && Intrinsics.b(this.c, z87Var.c) && Intrinsics.b(this.d, z87Var.d) && Intrinsics.b(this.e, z87Var.e) && this.f == z87Var.f && this.g == z87Var.g && this.f4708h == z87Var.f4708h && Intrinsics.b(this.f4709i, z87Var.f4709i) && this.j == z87Var.j && this.k == z87Var.k && this.l == z87Var.l && Intrinsics.b(this.m, z87Var.m) && this.n == z87Var.n && this.o == z87Var.o && this.p == z87Var.p && this.q == z87Var.q;
    }

    public final int hashCode() {
        int iD = y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iA = qub.a((this.g.hashCode() + ij6.d(this.f, (iD + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31, 31, this.f4708h);
        Bundle bundle = this.f4709i;
        int iD2 = ij6.d(this.l, ij6.d(this.k, qub.a((iA + (bundle == null ? 0 : bundle.hashCode())) * 31, 31, this.j), 31), 31);
        String str2 = this.m;
        return Boolean.hashCode(this.q) + ij6.d(this.p, ij6.d(this.o, ij6.d(this.n, (iD2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("NotificationParams(messageId=", this.a, ", title=", this.b, ", content=");
        dv9.x(sbO, this.c, ", image=", this.d, ", btnContent=");
        yz0.l(this.f, this.e, ", uiStyle=", ", channel=", sbO);
        sbO.append(this.g);
        sbO.append(", noClear=");
        sbO.append(this.f4708h);
        sbO.append(", extras=");
        sbO.append(this.f4709i);
        sbO.append(", isCallType=");
        sbO.append(this.j);
        sbO.append(", tagUiType=");
        dv9.r(this.k, this.l, ", btnNum=", ", btnContent2=", sbO);
        yz0.l(this.n, this.m, ", fullIntentUiType=", ", pushType=", sbO);
        dv9.r(this.o, this.p, ", progressValue=", ", isSilent=", sbO);
        return js1.l(sbO, this.q, ")");
    }

    public /* synthetic */ z87(PushChannel pushChannel) {
        this("", "", "", "", null, 2, pushChannel, true, null, false, 0, 1, null, 0, 99, 0, true);
    }
}
