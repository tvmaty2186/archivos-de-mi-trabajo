package defpackage;

import android.content.Context;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.BidMachineTrackingObject;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w6c {
    public final Context a;
    public final String b;
    public final LinkedList e;
    public final LinkedList f;
    public byb g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fh5 f4458i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4457h = 0;
    public final BidMachineTrackingObject c = new BidMachineTrackingObject();
    public final cfa d = new cfa(this);

    public w6c(Context context, String str, Queue queue) {
        this.a = context;
        this.b = str;
        this.e = new LinkedList(queue);
        this.f = new LinkedList(queue);
        this.f4458i = new fh5(context);
    }

    public static Value a(String str, String str2, String str3) {
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        Value valueBuild2 = Value.newBuilder().setStringValue(str2).build();
        return Value.newBuilder().setStructValue(Struct.newBuilder().putFields("network", valueBuild).putFields("network_version", valueBuild2).putFields("network_adapter_version", Value.newBuilder().setStringValue(str3).build()).build()).build();
    }
}
