package com.appsflyer;

import eBEzg2.ftgaN8.kJEHR2.g2;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class fpcM3pwq6uh implements Runnable {
    public final /* synthetic */ Object cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ fpcM3pwq6uh(Object obj, int i) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                AFLogger.getMediationNetwork((Function1) this.cI6eXgojI3ZT6ZT0K2Zvm);
                break;
            default:
                ((g2) this.cI6eXgojI3ZT6ZT0K2Zvm).b();
                break;
        }
    }
}