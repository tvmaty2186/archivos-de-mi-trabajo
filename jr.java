package defpackage;

import com.crazymaple.eventtracking.ApmUploader;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jr {
    public final uq a;
    public final cr b;
    public br c;
    public ApmUploader d;
    public String e;
    public final Regex f;

    public jr(uq uqVar, cr crVar) {
        uqVar.getClass();
        crVar.getClass();
        this.a = uqVar;
        this.b = crVar;
        this.e = "";
        this.f = new Regex("[A-Za-z0-9._-]{1,64}");
    }
}
