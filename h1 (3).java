package io.adjoe.foundation;

import com.crazymaple.im.config.CmImConfig;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.logging.SDKLoggingService;
import io.adjoe.logging.dto.DiskStorageItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h1 extends Lambda implements Function1 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(SDKLoggingService sDKLoggingService) {
        super(1);
        this.a = sDKLoggingService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        DiskStorageItem diskStorageItem = (DiskStorageItem) obj;
        diskStorageItem.getClass();
        C3053x0 c3053x0Access$getLogEscalationWatcher = SDKLoggingService.access$getLogEscalationWatcher(this.a);
        g1 g1Var = new g1(this.a);
        c3053x0Access$getLogEscalationWatcher.getClass();
        diskStorageItem.getClass();
        if (c3053x0Access$getLogEscalationWatcher.a.getEnableForceSendLogsEscalation()) {
            int i3 = diskStorageItem.b;
            SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider = c3053x0Access$getLogEscalationWatcher.a;
            sDKLoggingRemoteConfigProvider.getClass();
            String minimalEscalationLogsLevel = sDKLoggingRemoteConfigProvider.getMinimalEscalationLogsLevel();
            if (minimalEscalationLogsLevel != null) {
                switch (minimalEscalationLogsLevel.hashCode()) {
                    case 3237038:
                        if (!minimalEscalationLogsLevel.equals("info")) {
                            i2 = 4;
                        } else {
                            i2 = 2;
                        }
                        break;
                    case 3641990:
                        if (!minimalEscalationLogsLevel.equals("warn")) {
                            i2 = 4;
                        } else {
                            i2 = 3;
                        }
                        break;
                    case 95458899:
                        if (!minimalEscalationLogsLevel.equals(CmImConfig.ENV_DEBUG)) {
                            i2 = 4;
                        } else {
                            i2 = 0;
                        }
                        break;
                    case 96784904:
                        minimalEscalationLogsLevel.equals("error");
                        i2 = 4;
                        break;
                    case 97204770:
                        if (!minimalEscalationLogsLevel.equals("fault")) {
                            i2 = 4;
                        } else {
                            i2 = 5;
                        }
                        break;
                    case 110620997:
                        if (!minimalEscalationLogsLevel.equals("trace")) {
                            i2 = 4;
                        } else {
                            i2 = 0;
                        }
                        break;
                    case 1124446108:
                        if (!minimalEscalationLogsLevel.equals("warning")) {
                            i2 = 4;
                        } else {
                            i2 = 3;
                        }
                        break;
                    case 1952151455:
                        if (!minimalEscalationLogsLevel.equals("critical")) {
                            i2 = 4;
                        } else {
                            i2 = 5;
                        }
                        break;
                    default:
                        i2 = 4;
                        break;
                }
            } else {
                i2 = 4;
            }
            if (i3 >= i2) {
                g1Var.invoke();
            }
        }
        return Unit.a;
    }
}
