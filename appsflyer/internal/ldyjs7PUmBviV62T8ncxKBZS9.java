package com.appsflyer.internal;

import java.util.Queue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final /* synthetic */ class ldyjs7PUmBviV62T8ncxKBZS9 implements RejectedExecutionHandler {
    public final /* synthetic */ Queue bOsh5AT0NCg9W7;

    public /* synthetic */ ldyjs7PUmBviV62T8ncxKBZS9(Queue queue) {
        queue = queue;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        AFc1kSDK.getCurrencyIso4217Code(queue, runnable, threadPoolExecutor);
    }
}