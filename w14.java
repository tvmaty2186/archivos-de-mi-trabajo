package defpackage;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w14 {
    public int a;
    public Fragment b;
    public boolean c = false;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Lifecycle$State f4431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Lifecycle$State f4432i;

    public w14(Fragment fragment, int i2) {
        this.a = i2;
        this.b = fragment;
        Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
        this.f4431h = lifecycle$State;
        this.f4432i = lifecycle$State;
    }

    public w14(Fragment fragment, int i2, int i3) {
        this.a = i2;
        this.b = fragment;
        Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
        this.f4431h = lifecycle$State;
        this.f4432i = lifecycle$State;
    }
}
