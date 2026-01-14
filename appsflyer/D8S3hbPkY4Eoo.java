package com.appsflyer;

import com.appsflyer.internal.AFh1ySDK;

/* loaded from: classes.dex */
public final /* synthetic */ class D8S3hbPkY4Eoo implements Runnable {
    public final /* synthetic */ AFh1ySDK[] cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ D8S3hbPkY4Eoo(AFh1ySDK[] aFh1ySDKArr, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = aFh1ySDKArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                AFLogger.AFAdRevenueData(this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            default:
                AFLogger.getMonetizationNetwork(this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
        }
    }
}