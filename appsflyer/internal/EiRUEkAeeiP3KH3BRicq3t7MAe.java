package com.appsflyer.internal;

/* loaded from: classes.dex */
public final /* synthetic */ class EiRUEkAeeiP3KH3BRicq3t7MAe implements Runnable {
    public final /* synthetic */ AFj1oSDK cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ EiRUEkAeeiP3KH3BRicq3t7MAe(AFj1oSDK aFj1oSDK, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = aFj1oSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                this.cI6eXgojI3ZT6ZT0K2Zvm.areAllFieldsValid();
                break;
            case 1:
                this.cI6eXgojI3ZT6ZT0K2Zvm.component1();
                break;
            default:
                this.cI6eXgojI3ZT6ZT0K2Zvm.component3();
                break;
        }
    }
}