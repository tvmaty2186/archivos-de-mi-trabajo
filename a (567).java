package com.crazymaple.im.client;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.Publication;
import com.crazymaple.im.model.RPCResult;
import com.crazymaple.im.model.StreamPosition;
import com.google.protobuf.ByteString;
import defpackage.j91;
import defpackage.k91;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ResultCallback d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a(Client client, String str, Object obj, ResultCallback resultCallback, int i2) {
        this.a = i2;
        this.b = client;
        this.c = str;
        this.e = obj;
        this.d = resultCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final ResultCallback resultCallback = this.d;
        Object obj = this.e;
        String str = this.c;
        final Client client = this.b;
        switch (i2) {
            case 0:
                HistoryOptions historyOptions = (HistoryOptions) obj;
                Client.Companion companion = Client.INSTANCE;
                str.getClass();
                historyOptions.getClass();
                resultCallback.getClass();
                Protocol.HistoryRequest.Builder limit = Protocol.HistoryRequest.newBuilder().setChannel(str).setReverse(historyOptions.getReverse()).setLimit(historyOptions.getLimit());
                StreamPosition since = historyOptions.getSince();
                if (since != null) {
                    limit.setSince(since.toProto());
                }
                final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(client.d()).setHistory(limit.build()).build();
                java8.util.concurrent.a aVar = new java8.util.concurrent.a();
                java8.util.concurrent.a aVarK = aVar.k(new j91(4, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$historySynchronized$2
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
                        Protocol.HistoryResult history = reply.getHistory();
                        ArrayList arrayList = new ArrayList();
                        for (Protocol.Publication publication : history.getPublicationsList()) {
                            Publication publication2 = new Publication();
                            publication2.setData(publication.getData().toByteArray());
                            publication2.setOffset(publication.getOffset());
                            publication2.setInfo(ClientInfo.INSTANCE.fromProtocolClientInfo(publication.getInfo()));
                            arrayList.add(publication2);
                        }
                        HistoryResult historyResult = new HistoryResult();
                        historyResult.setPublications(arrayList);
                        historyResult.setOffset(history.getOffset());
                        historyResult.setEpoch(history.getEpoch());
                        resultCallback.onSuccess(historyResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Protocol.Reply) obj2);
                        return Unit.a;
                    }
                }));
                aVarK.g(client.b.getF771h());
                aVarK.e(new k91(client, commandBuild, resultCallback, 3));
                commandBuild.getClass();
                client.c(commandBuild, aVar);
                break;
            default:
                byte[] bArr = (byte[]) obj;
                Client.Companion companion2 = Client.INSTANCE;
                str.getClass();
                bArr.getClass();
                resultCallback.getClass();
                final Protocol.Command commandBuild2 = Protocol.Command.newBuilder().setId(client.d()).setRpc(Protocol.RPCRequest.newBuilder().setData(ByteString.copyFrom(bArr)).setMethod(str).build()).build();
                java8.util.concurrent.a aVar2 = new java8.util.concurrent.a();
                java8.util.concurrent.a aVarK2 = aVar2.k(new j91(3, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$rpcSynchronized$1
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
                            resultCallback.onFail(client.getReplyError(reply));
                            return;
                        }
                        RPCResult rPCResult = new RPCResult();
                        rPCResult.setData(reply.getRpc().getData().toByteArray());
                        resultCallback.onSuccess(rPCResult);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Protocol.Reply) obj2);
                        return Unit.a;
                    }
                }));
                aVarK2.g(client.b.getF771h());
                aVarK2.e(new k91(client, commandBuild2, resultCallback, 2));
                commandBuild2.getClass();
                client.c(commandBuild2, aVar2);
                break;
        }
    }
}
