package defpackage;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0004\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R2\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00070\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lqe;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "date", "", "", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "users", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class qe {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(alternate = {"a"}, value = "date")
    @NotNull
    private final String date;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(alternate = {"b"}, value = "users")
    @NotNull
    private final Map<String, Map<String, Number>> users;

    public qe(String str, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.date = str;
        this.users = linkedHashMap;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getUsers() {
        return this.users;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe)) {
            return false;
        }
        qe qeVar = (qe) obj;
        return Intrinsics.b(this.date, qeVar.date) && Intrinsics.b(this.users, qeVar.users);
    }

    public final int hashCode() {
        return this.users.hashCode() + (this.date.hashCode() * 31);
    }

    public final String toString() {
        return "DailyShowCountCache(date=" + this.date + ", users=" + this.users + ")";
    }

    public qe() {
        this(null, 3);
    }
}
