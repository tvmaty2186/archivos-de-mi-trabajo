package io.bidmachine.analytics.internal.B;

import com.explorestack.protobuf.Struct;
import defpackage.dd1;
import defpackage.js1;
import defpackage.px8;
import io.bidmachine.analytics.internal.A.b;
import io.bidmachine.analytics.internal.A.c;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.p008g.d;
import io.bidmachine.analytics.internal.p008g.h;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Monitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.A.a {
    private final String f;
    private final Struct g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f3117h;

    public /* synthetic */ a(String str, String str2, Struct struct, List list, f fVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, struct, list, (i2 & 16) != 0 ? f.g.a() : fVar);
    }

    @Override // io.bidmachine.analytics.internal.A.a
    public byte[] b() {
        try {
            px8 px8Var = Result.Companion;
            Monitor.Builder name = Monitor.newBuilder().setName(this.f);
            List<d> list = this.f3117h;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            for (d dVar : list) {
                Monitor.Record.Builder timestamp = Monitor.Record.newBuilder().setFields(io.bidmachine.analytics.internal.I.d.a(dVar.a())).setTimestamp(io.bidmachine.analytics.internal.I.d.a(dVar.f()));
                h hVarB = dVar.b();
                if (hVarB != null) {
                    timestamp.setError(Error.newBuilder().setName(hVarB.a()).setError(Error.Data.newBuilder().setCode(b.a(hVarB.c()).getNumber()).setDescription(hVarB.b()).build()).build());
                }
                arrayList.add(timestamp.build());
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                name.addRecords((Monitor.Record) obj);
            }
            return Event.newBuilder().setMonitor(name.build()).setExtrasPrivate(this.g).build().toByteArray();
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
            return null;
        }
    }

    @Override // io.bidmachine.analytics.internal.A.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }

    public a(String str, String str2, Struct struct, List list, f fVar) {
        super(c.Post, str, fVar, null, 8, null);
        this.f = str2;
        this.g = struct;
        this.f3117h = list;
    }
}
