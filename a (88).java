package io.bidmachine.ads.networks.adaptiverendering;

import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.tapjoy.TJAdUnitConstants;
import defpackage.eb0;
import defpackage.eb3;
import defpackage.jr0;
import defpackage.ls0;
import defpackage.ms0;
import defpackage.ps0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final eb0 a(eb3 eb3Var, eb0 eb0Var) {
        eb3Var.getClass();
        eb0Var.getClass();
        return new eb0(eb0Var, -1, eb3Var.a);
    }

    public static final HashMap b(ps0 ps0Var) {
        try {
            List list = ps0Var.e;
            AdaptiveRenderingAdapterKt$a adaptiveRenderingAdapterKt$a = new Function1() { // from class: io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingAdapterKt$a
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Value invoke(ms0 ms0Var) {
                    ms0Var.getClass();
                    ls0 ls0Var = ms0Var.b;
                    Struct.Builder builderNewBuilder = Struct.newBuilder();
                    builderNewBuilder.getClass();
                    jr0.H(builderNewBuilder, "name", ls0Var.a.getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String());
                    jr0.G(builderNewBuilder, TJAdUnitConstants.String.WEIGHT, Float.valueOf(ls0Var.c));
                    jr0.G(builderNewBuilder, "threshold", Float.valueOf(ls0Var.b));
                    Struct structBuild = builderNewBuilder.build();
                    structBuild.getClass();
                    Struct.Builder builderNewBuilder2 = Struct.newBuilder();
                    builderNewBuilder2.getClass();
                    Value.Builder structValue = Value.newBuilder().setStructValue(structBuild);
                    structValue.getClass();
                    Value valueBuild = structValue.build();
                    valueBuild.getClass();
                    builderNewBuilder2.putFields("algorithm", valueBuild);
                    jr0.G(builderNewBuilder2, "result", Integer.valueOf(ms0Var.a ? 1 : 0));
                    jr0.G(builderNewBuilder2, "duration", Long.valueOf(ms0Var.c));
                    Value.Builder structValue2 = Value.newBuilder().setStructValue(builderNewBuilder2);
                    structValue2.getClass();
                    Value valueBuild2 = structValue2.build();
                    valueBuild2.getClass();
                    return valueBuild2;
                }
            };
            adaptiveRenderingAdapterKt$a.getClass();
            ListValue.Builder builderNewBuilder = ListValue.newBuilder();
            builderNewBuilder.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Value value = (Value) adaptiveRenderingAdapterKt$a.invoke(it.next());
                if (value != null) {
                    builderNewBuilder.addValues(value);
                }
            }
            ListValue listValueBuild = builderNewBuilder.build();
            listValueBuild.getClass();
            Struct.Builder builderNewBuilder2 = Struct.newBuilder();
            builderNewBuilder2.getClass();
            jr0.G(builderNewBuilder2, "result", Double.valueOf(ps0Var.a));
            jr0.G(builderNewBuilder2, "phase", Integer.valueOf(ps0Var.b));
            jr0.H(builderNewBuilder2, "component", ps0Var.c);
            jr0.G(builderNewBuilder2, "duration", Long.valueOf(ps0Var.d));
            Value.Builder listValue = Value.newBuilder().setListValue(listValueBuild);
            listValue.getClass();
            Value valueBuild = listValue.build();
            valueBuild.getClass();
            builderNewBuilder2.putFields("algorithms", valueBuild);
            Value.Builder structValue = Value.newBuilder().setStructValue(builderNewBuilder2);
            structValue.getClass();
            Value valueBuild2 = structValue.build();
            valueBuild2.getClass();
            HashMap map = new HashMap();
            map.put("adaptive_rendering_context", valueBuild2);
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }
}
