package com.appsflyer.internal;

/* loaded from: classes.dex */
public final /* synthetic */ class ckAgR6boIwDSKwParzCNmY implements Runnable {
    public final /* synthetic */ Runnable SGNXB7iorkdua;
    public final /* synthetic */ AFj1rSDK cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ ckAgR6boIwDSKwParzCNmY(AFj1rSDK aFj1rSDK, Runnable runnable, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = aFj1rSDK;
        this.SGNXB7iorkdua = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                this.cI6eXgojI3ZT6ZT0K2Zvm.component4(this.SGNXB7iorkdua);
                break;
            case 1:
                this.cI6eXgojI3ZT6ZT0K2Zvm.getRevenue(this.SGNXB7iorkdua);
                break;
            case 2:
                this.cI6eXgojI3ZT6ZT0K2Zvm.AFAdRevenueData(this.SGNXB7iorkdua);
                break;
            default:
                this.cI6eXgojI3ZT6ZT0K2Zvm.getCurrencyIso4217Code(this.SGNXB7iorkdua);
                break;
        }
    }
}