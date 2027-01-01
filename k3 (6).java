package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class k3 extends w2 {
    private final i3 e;
    private List f;
    private final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f570i;
    private final List j;
    private SpannedString k;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    public k3(i3 i3Var, Context context) {
        super(context);
        this.e = i3Var;
        if (i3Var.q() == i3.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.k = new SpannedString(spannableString);
        } else {
            this.k = new SpannedString("");
        }
        this.f = g();
        this.g = b(i3Var.n());
        this.f569h = e();
        this.f570i = a(i3Var.f());
        this.j = j();
        notifyDataSetChanged();
    }

    private v2 a(String str, String str2, boolean z, boolean z2) {
        return v2.a(z ? v2.c.RIGHT_DETAIL : v2.c.DETAIL).d(str).a(z ? null : this.k).b("Instructions").a(str2).a(z ? R.drawable.applovin_ic_check_mark_bordered : c(z2)).b(z ? this.a.getColor(R.color.applovin_sdk_checkmarkColor) : d(z2)).a(!z).a();
    }

    private List b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                u4 u4Var = (u4) it.next();
                arrayList.add(a(u4Var.b(), u4Var.a(), u4Var.c(), true));
            }
        }
        return arrayList;
    }

    private String f(int i2) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() == i2 || MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() == i2 || MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() == i2) {
            return "Initialized";
        }
        if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i2) {
            return "Failure";
        }
        return MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i2 ? "Initializing..." : "Not Initialized";
    }

    private List g() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(i(), arrayList);
        CollectionUtils.addObjectIfExists(d(), arrayList);
        CollectionUtils.addObjectIfExists(f(), arrayList);
        return arrayList;
    }

    private v2 i() {
        v2.b bVarC = v2.a().d("SDK").c(this.e.p());
        if (TextUtils.isEmpty(this.e.p())) {
            bVarC.a(a(this.e.F())).b(b(this.e.F()));
        }
        return bVarC.a();
    }

    private List j() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.e.v())) {
            arrayList.add(v2.a(v2.c.DETAIL).d(this.e.v()).a());
        }
        if (this.e.y() == i3.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.e.s() != null) {
            arrayList.add(c(this.e.s()));
        }
        arrayList.add(a(this.e.y()));
        return arrayList;
    }

    @Override // com.applovin.impl.w2
    public List c(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.f;
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.g;
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.f569h;
        }
        return i2 == a.DEPENDENCIES.ordinal() ? this.f570i : this.j;
    }

    @Override // com.applovin.impl.w2
    public int d(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.f.size();
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.g.size();
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.f569h.size();
        }
        return i2 == a.DEPENDENCIES.ordinal() ? this.f570i.size() : this.j.size();
    }

    @Override // com.applovin.impl.w2
    public v2 e(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return new a5("INTEGRATIONS");
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return new a5("PERMISSIONS");
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return new a5("CONFIGURATION");
        }
        return i2 == a.DEPENDENCIES.ordinal() ? new a5("DEPENDENCIES") : new a5("TEST ADS");
    }

    public i3 h() {
        return this.e;
    }

    public void k() {
        this.f = g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    private v2 c(List list) {
        return v2.a().d("Region/VPN Required").c(CollectionUtils.implode(list, ", ", list.size())).a();
    }

    private int c(boolean z) {
        return z ? R.drawable.applovin_ic_x_mark : R.drawable.applovin_ic_warning;
    }

    private v2 f() {
        if (this.e.H()) {
            return null;
        }
        return v2.a().d("Initialization Status").c(f(this.e.i())).a(false).a();
    }

    @Override // com.applovin.impl.w2
    public int b() {
        return a.COUNT.ordinal();
    }

    private int b(boolean z) {
        return this.a.getColor(z ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor);
    }

    private v2 d() {
        v2.b bVarC = v2.a().d("Adapter").c(this.e.c());
        if (TextUtils.isEmpty(this.e.c())) {
            bVarC.a(a(this.e.z())).b(b(this.e.z()));
        }
        return bVarC.a();
    }

    private List e() {
        ArrayList arrayList = new ArrayList(1);
        if (this.e.D()) {
            arrayList.add(a("Java 8", "For optimal performance, please enable Java 8 support. See: https://support.axon.ai/en/max/android/overview/integration", com.applovin.impl.sdk.l.I0(), true));
        }
        return arrayList;
    }

    private int d(boolean z) {
        return this.a.getColor(z ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor);
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                l1 l1Var = (l1) it.next();
                arrayList.add(a(l1Var.b(), l1Var.a(), l1Var.c(), true));
            }
        }
        return arrayList;
    }

    private v2 a(i3.b bVar) {
        v2.b bVarA = v2.a();
        if (bVar == i3.b.READY) {
            bVarA.a(this.a);
        }
        return bVarA.d("Test Mode").c(bVar.c()).c(bVar.d()).b("Restart Required").a(bVar.b()).a(true).a();
    }

    public boolean a(n2 n2Var) {
        return n2Var.b() == a.TEST_ADS.ordinal() && n2Var.a() == this.j.size() - 1;
    }

    private int a(boolean z) {
        return z ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
    }
}
