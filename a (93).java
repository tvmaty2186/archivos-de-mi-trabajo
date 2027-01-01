package io.bidmachine.analytics.internal.C;

import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import defpackage.dd1;
import defpackage.js1;
import defpackage.px8;
import io.bidmachine.analytics.internal.A.c;
import io.bidmachine.analytics.internal.I.d;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.p008g.b;
import io.bidmachine.analytics.internal.p008g.e;
import io.bidmachine.analytics.internal.p008g.h;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Reader;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.A.a {
    private final String f;
    private final Struct g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f3118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0416a f3119i;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.C.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0416a {
        BytesValue a(e.a aVar);
    }

    public /* synthetic */ a(String str, String str2, Struct struct, List list, InterfaceC0416a interfaceC0416a, f fVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, struct, list, interfaceC0416a, (i2 & 32) != 0 ? f.g.a() : fVar);
    }

    private final Reader.Rule.Builder a(e.a aVar) {
        Reader.Rule.Builder builderNewBuilder = Reader.Rule.newBuilder();
        if (aVar instanceof e.a.C0428a) {
            e.a.C0428a c0428a = (e.a.C0428a) aVar;
            builderNewBuilder.setGeneralRule(Reader.Rule.GeneralRule.newBuilder().setTag(d.c(c0428a.b())).setPath(d.c(c0428a.a())).build());
            return builderNewBuilder;
        }
        if (aVar instanceof e.a.b) {
            e.a.b bVar = (e.a.b) aVar;
            Reader.Rule.PurRule.Builder shouldReport = Reader.Rule.PurRule.newBuilder().setTag(d.c(bVar.d())).setPath(d.c(bVar.a())).setShouldReport(d.a(bVar.c()));
            String strB = bVar.b();
            if (strB != null) {
                shouldReport.setQuery(d.c(strB));
            }
            builderNewBuilder.setPurRule(shouldReport.build());
        }
        return builderNewBuilder;
    }

    @Override // io.bidmachine.analytics.internal.A.a
    public byte[] b() {
        Object next;
        Timestamp timestampA;
        Object objM806constructorimpl;
        try {
            px8 px8Var = Result.Companion;
            Reader.Builder name = Reader.newBuilder().setName(this.f);
            List<e> list = this.f3118h;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            for (e eVar : list) {
                Reader.Record.Builder rule = Reader.Record.newBuilder().setRule(a(eVar.e()));
                h hVarB = eVar.b();
                if (hVarB == null) {
                    try {
                        px8 px8Var2 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(rule.setRawData(this.f3119i.a(eVar.e())));
                    } catch (Throwable th) {
                        px8 px8Var3 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
                    if (thM809exceptionOrNullimpl != null) {
                        hVarB = new h(this.f, thM809exceptionOrNullimpl instanceof b ? true : thM809exceptionOrNullimpl instanceof FileNotFoundException ? h.a.READER_NO_CONTENT : thM809exceptionOrNullimpl instanceof SecurityException ? h.a.READER_NO_ACCESS : h.a.READER_INVALID, g.a(thM809exceptionOrNullimpl));
                    }
                }
                if (hVarB != null) {
                    rule.setError(Error.newBuilder().setName(hVarB.a()).setError(Error.Data.newBuilder().setCode(io.bidmachine.analytics.internal.A.b.a(hVarB.c()).getNumber()).setDescription(hVarB.b()).build()).build());
                }
                arrayList.add(rule.build());
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                name.addRecords((Reader.Record) obj);
            }
            Iterator it = this.f3118h.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long jF = ((e) next).f();
                    do {
                        Object next2 = it.next();
                        long jF2 = ((e) next2).f();
                        if (jF < jF2) {
                            next = next2;
                            jF = jF2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            e eVar2 = (e) next;
            if (eVar2 != null && (timestampA = d.a(eVar2.f())) != null) {
                name.setTimestamp(timestampA);
            }
            return Event.newBuilder().setReader(name.build()).setExtrasPrivate(this.g).build().toByteArray();
        } catch (Throwable th2) {
            px8 px8Var4 = Result.Companion;
            js1.u(th2);
            return null;
        }
    }

    @Override // io.bidmachine.analytics.internal.A.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }

    public a(String str, String str2, Struct struct, List list, InterfaceC0416a interfaceC0416a, f fVar) {
        super(c.Post, str, fVar, null, 8, null);
        this.f = str2;
        this.g = struct;
        this.f3118h = list;
        this.f3119i = interfaceC0416a;
    }
}
