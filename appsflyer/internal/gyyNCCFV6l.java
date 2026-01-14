package com.appsflyer.internal;

/* loaded from: classes.dex */
public final /* synthetic */ class gyyNCCFV6l implements Runnable {
    public final /* synthetic */ Object cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ gyyNCCFV6l(Object obj, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                AFb1lSDK.getRevenue((AFb1lSDK) this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            case 1:
                AFa1uSDK.getMediationNetwork((AFc1bSDK) this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            default:
                ((AFd1oSDK) this.cI6eXgojI3ZT6ZT0K2Zvm).getRevenue();
                break;
        }
    }
}