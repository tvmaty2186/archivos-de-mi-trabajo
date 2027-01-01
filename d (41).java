package io.bidmachine.analytics.internal.I;

import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.Value;
import defpackage.js1;
import defpackage.px8;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final Struct a(Map map) {
        Value.Builder numberValue;
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            try {
                px8 px8Var = Result.Companion;
                String strValueOf = String.valueOf(key);
                if (value instanceof List) {
                    numberValue = Value.newBuilder().setListValue(a((List) value));
                } else if (value instanceof Map) {
                    numberValue = Value.newBuilder().setStructValue(a((Map) value));
                } else if (value instanceof Boolean) {
                    numberValue = Value.newBuilder().setBoolValue(((Boolean) value).booleanValue());
                } else {
                    numberValue = value instanceof Number ? Value.newBuilder().setNumberValue(((Number) value).doubleValue()) : Value.newBuilder().setStringValue(String.valueOf(value));
                }
                Result.m806constructorimpl(builderNewBuilder.putFields(strValueOf, numberValue.build()));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        return builderNewBuilder.build();
    }

    public static final BytesValue b(String str) {
        return a(a(str));
    }

    public static final StringValue c(String str) {
        return StringValue.newBuilder().setValue(str).build();
    }

    public static final BoolValue a(boolean z) {
        return BoolValue.newBuilder().setValue(z).build();
    }

    public static final Timestamp a(long j) {
        return Timestamp.newBuilder().setSeconds(j / 1000).setNanos((int) ((j % 1000) * 1000000)).build();
    }

    public static final ListValue a(List list) {
        Value.Builder numberValue;
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        for (Object obj : list) {
            try {
                px8 px8Var = Result.Companion;
                if (obj instanceof List) {
                    numberValue = Value.newBuilder().setListValue(a((List) obj));
                } else if (obj instanceof Map) {
                    numberValue = Value.newBuilder().setStructValue(a((Map) obj));
                } else if (obj instanceof Boolean) {
                    numberValue = Value.newBuilder().setBoolValue(((Boolean) obj).booleanValue());
                } else {
                    numberValue = obj instanceof Number ? Value.newBuilder().setNumberValue(((Number) obj).doubleValue()) : Value.newBuilder().setStringValue(String.valueOf(obj));
                }
                Result.m806constructorimpl(builderNewBuilder.addValues(numberValue.build()));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        return builderNewBuilder.build();
    }

    public static final ByteString a(String str) {
        return ByteString.readFrom(new ByteArrayInputStream(str.getBytes(Charsets.UTF_8)));
    }

    public static final BytesValue a(ByteString byteString) {
        return BytesValue.newBuilder().setValue(byteString).build();
    }
}
