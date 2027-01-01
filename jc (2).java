package io.adjoe.core.net;

import defpackage.dd1;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeCampaignMapper;
import io.adjoe.sdk.studio.PlaytimeCampaignsResponse;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jc implements PlaytimeCampaignListener {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;
    public final /* synthetic */ Lambda b;
    public final /* synthetic */ l9 c;
    public final /* synthetic */ Lambda d;

    /* JADX WARN: Multi-variable type inference failed */
    public jc(io.adjoe.sdk.internal.j jVar, Function1 function1, l9 l9Var, Function1 function2) {
        this.a = jVar;
        this.b = (Lambda) function1;
        this.c = l9Var;
        this.d = (Lambda) function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.adjoe.sdk.custom.PlaytimeCampaignListener
    public final void onCampaignsReceived(PlaytimeCampaignResponse playtimeCampaignResponse) {
        Object arrayList;
        List<PlaytimePartnerApp> list;
        List<PlaytimePartnerApp> list2;
        io.adjoe.sdk.internal.j jVar = this.a;
        StringBuilder sb = new StringBuilder("Campaigns received: ");
        sb.append((playtimeCampaignResponse == null || (list2 = playtimeCampaignResponse.partnerApps) == null) ? 0 : list2.size());
        jVar.a(sb.toString());
        this.b.invoke(playtimeCampaignResponse);
        l9 l9Var = this.c;
        ?? r4 = this.d;
        if (playtimeCampaignResponse == null || (list = playtimeCampaignResponse.partnerApps) == null) {
            arrayList = EmptyList.INSTANCE;
        } else {
            arrayList = new ArrayList(dd1.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(PlaytimeCampaignMapper.INSTANCE.constructCampaignFrom((PlaytimePartnerApp) it.next()));
            }
        }
        l9Var.onReceived(new PlaytimeCampaignsResponse((List) r4.invoke(arrayList)));
    }

    @Override // io.adjoe.sdk.custom.PlaytimeCampaignListener
    public final void onCampaignsReceivedError(PlaytimeCampaignResponseError playtimeCampaignResponseError) {
        Exception exc;
        Exception exc2;
        Exception exc3;
        io.adjoe.sdk.internal.j jVar = this.a;
        StringBuilder sb = new StringBuilder("An error occurred while fetching campaigns. ");
        sb.append((playtimeCampaignResponseError == null || (exc3 = playtimeCampaignResponseError.exception) == null) ? null : exc3.getMessage());
        jVar.a(sb.toString());
        if (playtimeCampaignResponseError != null && (exc2 = playtimeCampaignResponseError.exception) != null) {
            exc2.printStackTrace();
        }
        if (playtimeCampaignResponseError == null || (exc = playtimeCampaignResponseError.exception) == null) {
            return;
        }
        l9 l9Var = this.c;
        l9Var.a.onError(new PlaytimeResponseError(exc));
        l9Var.b.finish(true);
    }
}
