package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzevp implements zzfdv {
    private final zzher zza;
    private final Context zzb;
    private final zzfmj zzc;

    @Nullable
    private final View zzd;

    public zzevp(zzher zzherVar, Context context, zzfmj zzfmjVar, @Nullable ViewGroup viewGroup) {
        this.zza = zzherVar;
        this.zzb = context;
        this.zzc = zzfmjVar;
        this.zzd = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzbjr.zza(this.zzb);
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 3;
    }

    public final /* synthetic */ zzevq zzc() {
        ArrayList arrayList = new ArrayList();
        View view = this.zzd;
        while (view != null) {
            Object parent = view.getParent();
            if (parent == null) {
                break;
            }
            int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
            Bundle bundle = new Bundle();
            bundle.putString("type", parent.getClass().getName());
            bundle.putInt("index_of_child", iIndexOfChild);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return new zzevq(this.zzb, this.zzc.zzf, arrayList);
    }
}
