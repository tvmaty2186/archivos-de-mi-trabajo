package com.crazymaple.im.client;

import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.model.PresenceResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.google.protobuf.ByteString;
import defpackage.cd;
import defpackage.j91;
import defpackage.k91;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(Client client, Serializable serializable, Object obj, int i2) {
        this.a = i2;
        this.b = client;
        this.c = serializable;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        final Client client = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj2;
                final ResultCallback resultCallback = (ResultCallback) obj;
                Client.Companion companion = Client.INSTANCE;
                str.getClass();
                resultCallback.getClass();
                final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(client.d()).setPresence(Protocol.PresenceRequest.newBuilder().setChannel(str).build()).build();
                java8.util.concurrent.a aVar = new java8.util.concurrent.a();
                java8.util.concurrent.a aVarK = aVar.k(new j91(5, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$presenceSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Protocol.Reply reply) {
                        Client client2 = client;
                        Protocol.Command command = commandBuild;
                        command.getClass();
                        client2.a(command);
                        if (reply.getError().getCode() != 0) {
                            resultCallback.onFail(client.getReplyError(reply));
                            return;
                        }
                        HashMap map = new HashMap();
                        Map<String, Protocol.ClientInfo> presenceMap = reply.getPresence().getPresenceMap();
                        presenceMap.getClass();
                        for (Map.Entry<String, Protocol.ClientInfo> entry : presenceMap.entrySet()) {
                            String key = entry.getKey();
                            ClientInfo clientInfoFromProtocolClientInfo = ClientInfo.INSTANCE.fromProtocolClientInfo(entry.getValue());
                            if (clientInfoFromProtocolClientInfo != null) {
                                key.getClass();
                                map.put(key, clientInfoFromProtocolClientInfo);
                            }
                        }
                        resultCallback.onSuccess(new PresenceResult(map));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Protocol.Reply) obj3);
                        return Unit.a;
                    }
                }));
                aVarK.g(client.b.getF771h());
                aVarK.e(new k91(client, commandBuild, resultCallback, 4));
                commandBuild.getClass();
                client.c(commandBuild, aVar);
                break;
            case 1:
                String str2 = (String) obj2;
                final ResultCallback resultCallback2 = (ResultCallback) obj;
                Client.Companion companion2 = Client.INSTANCE;
                str2.getClass();
                resultCallback2.getClass();
                final Protocol.Command commandBuild2 = Protocol.Command.newBuilder().setId(client.d()).setPresenceStats(Protocol.PresenceStatsRequest.newBuilder().setChannel(str2).build()).build();
                java8.util.concurrent.a aVar2 = new java8.util.concurrent.a();
                java8.util.concurrent.a aVarK2 = aVar2.k(new j91(9, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$presenceStatsSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Protocol.Reply reply) {
                        Client client2 = client;
                        Protocol.Command command = commandBuild2;
                        command.getClass();
                        client2.a(command);
                        if (reply.getError().getCode() != 0) {
                            resultCallback2.onFail(client.getReplyError(reply));
                            return;
                        }
                        PresenceStatsResult presenceStatsResult = new PresenceStatsResult();
                        presenceStatsResult.setNumClients(Integer.valueOf(reply.getPresenceStats().getNumClients()));
                        presenceStatsResult.setNumUsers(Integer.valueOf(reply.getPresenceStats().getNumUsers()));
                        resultCallback2.onSuccess(presenceStatsResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Protocol.Reply) obj3);
                        return Unit.a;
                    }
                }));
                aVarK2.g(client.b.getF771h());
                aVarK2.e(new k91(client, commandBuild2, resultCallback2, 5));
                commandBuild2.getClass();
                client.c(commandBuild2, aVar2);
                break;
            default:
                byte[] bArr = (byte[]) obj2;
                final CompletionCallback completionCallback = (CompletionCallback) obj;
                Client.Companion companion3 = Client.INSTANCE;
                bArr.getClass();
                completionCallback.getClass();
                final Protocol.Command commandBuild3 = Protocol.Command.newBuilder().setId(client.d()).setSend(Protocol.SendRequest.newBuilder().setData(ByteString.copyFrom(bArr)).build()).build();
                java8.util.concurrent.a aVar3 = new java8.util.concurrent.a();
                client.f.put(Integer.valueOf(commandBuild3.getId()), aVar3);
                java8.util.concurrent.a aVarK3 = aVar3.k(new j91(6, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$sendSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Protocol.Reply reply) {
                        Client client2 = client;
                        Protocol.Command command = commandBuild3;
                        command.getClass();
                        client2.a(command);
                        completionCallback.onSuccess();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Protocol.Reply) obj3);
                        return Unit.a;
                    }
                }));
                aVarK3.g(client.b.getF771h());
                aVarK3.e(new cd(client, 2, commandBuild3, completionCallback));
                if (client.getJ() != ClientState.CONNECTED) {
                    client.f765h.put(Integer.valueOf(commandBuild3.getId()), commandBuild3);
                } else if (!client.n(commandBuild3)) {
                    aVar3.c(new IOException());
                } else {
                    aVar3.b(null);
                }
                break;
        }
    }
}
