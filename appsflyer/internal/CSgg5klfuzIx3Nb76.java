package com.appsflyer.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class CSgg5klfuzIx3Nb76 implements Runnable {
    public final /* synthetic */ AFc1bSDK NsUHGx5J9PZgs0YjHo9Nau6fx;
    public final /* synthetic */ Runnable SGNXB7iorkdua;
    public final /* synthetic */ Context cI6eXgojI3ZT6ZT0K2Zvm;

    public /* synthetic */ CSgg5klfuzIx3Nb76(Context context, Runnable runnable, AFc1bSDK aFc1bSDK) {
        context = context;
        runnable = runnable;
        aFc1bSDK = aFc1bSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.sWlaWq0EE2Mw2.getRevenue(context, runnable, aFc1bSDK);
    }
}