package com.mbridge.msdk.config.component.midi;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MidiCpt.a b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(MidiCpt.a aVar, String str, int i2) {
        this.a = i2;
        this.b = aVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        MidiCpt.a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.d(str);
                break;
            default:
                aVar.c(str);
                break;
        }
    }
}
