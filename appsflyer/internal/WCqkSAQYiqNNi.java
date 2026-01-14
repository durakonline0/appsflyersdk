package com.appsflyer.internal;

/* loaded from: classes.dex */
public final /* synthetic */ class WCqkSAQYiqNNi implements Runnable {
    public final /* synthetic */ AFd1ySDK cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ WCqkSAQYiqNNi(AFd1ySDK aFd1ySDK, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = aFd1ySDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                AFd1ySDK.getRevenue(this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            case 1:
                AFd1ySDK.getMediationNetwork(this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            default:
                AFd1ySDK.getCurrencyIso4217Code(this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
        }
    }
}