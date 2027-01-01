package io.adjoe.core.net;

import defpackage.hr0;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.localization.Localization;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import io.adjoe.storage.Storage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j4 implements cd {
    public final q4 a;
    public final Localization b;
    public final j0 c;
    public final Storage d;
    public final x1 e;
    public final z4 f;
    public final i0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dd f3053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile hr0 f3054i;
    public boolean j;
    public final ArrayList k;

    public j4(q4 q4Var, Localization localization, j0 j0Var, Storage storage, x1 x1Var, z4 z4Var, i0 i0Var, dd ddVar, SDKMonitor sDKMonitor) {
        q4Var.getClass();
        localization.getClass();
        j0Var.getClass();
        storage.getClass();
        x1Var.getClass();
        z4Var.getClass();
        i0Var.getClass();
        ddVar.getClass();
        sDKMonitor.getClass();
        this.a = q4Var;
        this.b = localization;
        this.c = j0Var;
        this.d = storage;
        this.e = x1Var;
        this.f = z4Var;
        this.g = i0Var;
        this.f3053h = ddVar;
        this.k = new ArrayList();
    }

    public final void a() {
        List listQ0 = CollectionsKt.q0(this.k);
        this.k.clear();
        RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException = new RewardsConnectRegistrationFailureException(new IllegalStateException("Playtime SDK de-initialized"));
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            try {
                ((RewardsConnectRegistrationListener) it.next()).onFailure(rewardsConnectRegistrationFailureException);
            } catch (Exception unused) {
            }
        }
        b();
    }

    public final void b() {
        this.j = false;
        ((JoExecutorScope) g9.a.getValue()).ui(new i4(this));
    }
}
