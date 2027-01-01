package androidx.privacysandbox.ads.adservices.java.measurement;

import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.internal.a;
import defpackage.abc;
import defpackage.aqb;
import defpackage.bqb;
import defpackage.ki1;
import defpackage.oa6;
import defpackage.ow2;
import defpackage.pq9;
import defpackage.ra6;
import defpackage.se2;
import defpackage.zu5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class MeasurementManagerFutures$Api33Ext5JavaImpl extends ra6 {
    public final oa6 a;

    public MeasurementManagerFutures$Api33Ext5JavaImpl(oa6 oa6Var) {
        this.a = oa6Var;
    }

    @Override // defpackage.ra6
    @NotNull
    public zu5 b() {
        return a.a(ki1.g(abc.b(ow2.a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1(this, null), 3));
    }

    @Override // defpackage.ra6
    @NotNull
    public zu5 c(@NotNull Uri uri, @Nullable InputEvent inputEvent) {
        uri.getClass();
        return a.a(ki1.g(abc.b(ow2.a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1(this, uri, inputEvent, null), 3));
    }

    @NotNull
    public zu5 d(@NotNull se2 se2Var) {
        throw null;
    }

    @NotNull
    public zu5 e(@NotNull pq9 pq9Var) {
        throw null;
    }

    @NotNull
    public zu5 f(@NotNull Uri uri) {
        uri.getClass();
        return a.a(ki1.g(abc.b(ow2.a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1(this, uri, null), 3));
    }

    @NotNull
    public zu5 g(@NotNull aqb aqbVar) {
        throw null;
    }

    @NotNull
    public zu5 h(@NotNull bqb bqbVar) {
        throw null;
    }
}
