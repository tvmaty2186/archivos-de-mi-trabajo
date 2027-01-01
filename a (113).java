package io.bidmachine.analytics.internal.s;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.x20;
import defpackage.yzb;
import defpackage.zg0;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends io.bidmachine.analytics.internal.r.a {
    public static final C0451a j = new C0451a(null);
    private final io.bidmachine.analytics.internal.p002a.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f3141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3142i = "aapp";

    public a(io.bidmachine.analytics.internal.p002a.a aVar) {
        this.g = aVar;
    }

    private final b d() {
        return this.g.d().a();
    }

    @Override // io.bidmachine.analytics.internal.r.a
    public Object a(ReaderConfig.Rule rule, Continuation continuation) {
        Context context = this.f3141h;
        if (context == null) {
            zg0.p("Context is null");
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        String strA = g.a("cXVlcnlJbnRlbnRBY3Rpdml0aWVz");
        Class[] clsArr = {Intent.class, Integer.TYPE};
        Object[] objArr = {new Intent(g.a("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLk1BSU4=")), Boxing.boxInt(0)};
        packageManager.getClass();
        strA.getClass();
        Object objP = yzb.p(packageManager.getClass(), strA, clsArr, objArr, packageManager);
        objP.getClass();
        List list = (List) objP;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.q0(CollectionsKt.s0(arrayList)));
        d().a(arrayList2);
        return String.valueOf(arrayList2.hashCode());
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.s.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0451a {
        public /* synthetic */ C0451a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0451a() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
        this.f3141h = context;
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a */
    public void b(io.bidmachine.analytics.internal.r.a.C0450a c0450a) {
        super.b(c0450a);
        if (c0450a.c().size() == 1) {
            ReaderConfig.Rule rule = (ReaderConfig.Rule) CollectionsKt.P(c0450a.c());
            if (rule instanceof ReaderConfig.Rule.GeneralRule) {
                b bVarD = d();
                Integer num = (Integer) x20.c.Y(g.b(((ReaderConfig.Rule.GeneralRule) rule).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String()), null);
                bVarD.a(num != null ? num.intValue() : 0);
                return;
            }
            j2b.h("Check failed.");
            return;
        }
        throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + c0450a.c().size()).toString());
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.f3142i;
    }
}
