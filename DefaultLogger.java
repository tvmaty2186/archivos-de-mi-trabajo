package com.jeremyliao.liveeventbus.logger;

import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class DefaultLogger implements Logger {
    private static final String TAG = "[LiveEventBus]";

    @Override // com.jeremyliao.liveeventbus.logger.Logger
    public void log(Level level, String str) {
        if (level == Level.SEVERE) {
            Log.e(TAG, str);
            return;
        }
        if (level == Level.WARNING) {
            return;
        }
        if (level == Level.INFO) {
            Log.i(TAG, str);
        } else {
            if (level == Level.CONFIG) {
                return;
            }
            Level level2 = Level.OFF;
        }
    }

    @Override // com.jeremyliao.liveeventbus.logger.Logger
    public void log(Level level, String str, Throwable th) {
        if (level == Level.SEVERE) {
            Log.e(TAG, str, th);
            return;
        }
        if (level == Level.WARNING) {
            return;
        }
        if (level == Level.INFO) {
            Log.i(TAG, str, th);
        } else {
            if (level == Level.CONFIG) {
                return;
            }
            Level level2 = Level.OFF;
        }
    }
}
