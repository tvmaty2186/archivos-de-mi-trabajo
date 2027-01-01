package com.google.android.gms.internal.ads;

import defpackage.m55;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgej extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzgdm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgej(zzgdm zzgdmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgdmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgej zzgejVar = new zzgej(this.zzb, continuation);
        zzgejVar.zza = obj;
        return zzgejVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgej) create((zzgdp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        b.b(obj);
        zzgdr zzgdrVarZza = zzgdq.zza((zzgdo) ((zzgdp) this.zza).zzcd());
        zzijz zzijzVarZzb = zzgdrVarZza.zzb();
        zzgdm zzgdmVar = this.zzb;
        String strZza = zzgdmVar.zza();
        strZza.getClass();
        zzgdrVarZza.zzc(zzijzVarZzb, strZza, zzgdmVar);
        return zzgdrVarZza.zza();
    }
}
