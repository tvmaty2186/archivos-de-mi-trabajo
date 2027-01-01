package defpackage;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.TextFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {
    public static final String[] a = {"io.bidmachine", "com.explorestack"};

    public static Object a(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        try {
            if (fieldDescriptor.isRepeated() && (obj instanceof List)) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(a(fieldDescriptor, it.next()));
                }
                return jSONArray;
            }
            switch (k.a[fieldDescriptor.getJavaType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return obj;
                case 7:
                    return obj instanceof ByteString ? TextFormat.escapeBytes((ByteString) obj) : TextFormat.escapeBytes((byte[]) obj);
                case 8:
                    return ((Descriptors.GenericDescriptor) obj).getName();
                case 9:
                    return b((MessageOrBuilder) obj);
                default:
                    return "Unsupported type";
            }
        } catch (Throwable unused) {
            return "Parsing error";
        }
    }

    public static JSONObject b(MessageOrBuilder messageOrBuilder) {
        if (!(messageOrBuilder instanceof Any)) {
            Map<Descriptors.FieldDescriptor, Object> allFields = messageOrBuilder.getAllFields();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : allFields.entrySet()) {
                Descriptors.FieldDescriptor key = entry.getKey();
                try {
                    jSONObject.put(key.getName(), a(key, entry.getValue()));
                } catch (JSONException unused) {
                }
            }
            return jSONObject;
        }
        Any any = (Any) messageOrBuilder;
        String[] strArrSplit = any.getTypeUrl().split("/");
        String str = strArrSplit[strArrSplit.length - 1];
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                return b(any.unpack(Class.forName(a[i2] + str.substring(str.indexOf(".")))));
            } catch (Exception unused2) {
            }
        }
        return new JSONObject();
    }
}
