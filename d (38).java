package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.BytesValue;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.l8c;
import io.bidmachine.protobuf.sdk.OSLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements io.bidmachine.analytics.internal.C.a.InterfaceC0416a {
    private final io.bidmachine.analytics.internal.t.e a;
    private final io.bidmachine.analytics.internal.t.a b = new io.bidmachine.analytics.internal.t.a();

    public d(io.bidmachine.analytics.internal.t.e eVar) {
        this.a = eVar;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC0416a
    public BytesValue a(io.bidmachine.analytics.internal.g.e.a aVar) throws IOException {
        if (!(aVar instanceof io.bidmachine.analytics.internal.g.e.a.C0428a)) {
            j2b.h("Check failed.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamA = this.a.a(((io.bidmachine.analytics.internal.g.e.a.C0428a) aVar).a());
        if (inputStreamA != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamA, Charsets.UTF_8), 8192);
            try {
                Iterator it = ki1.D(bufferedReader).iterator();
                while (it.hasNext()) {
                    io.bidmachine.analytics.internal.t.a.b bVarA = this.b.a((String) it.next());
                    if (bVarA != null) {
                        arrayList.add(OSLog.Record.newBuilder().setTimestamp(io.bidmachine.analytics.internal.I.d.a(bVarA.d())).setTag(bVarA.c()).setLevel(bVarA.a()).setMessage(bVarA.b()).setSource("").build());
                    }
                }
                Unit unit = Unit.a;
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedReader, th);
                    throw th2;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return BytesValue.newBuilder().setValue(OSLog.newBuilder().addAllRecords(arrayList).build().toByteString()).build();
        }
        l57.r("No records found");
        return null;
    }
}
