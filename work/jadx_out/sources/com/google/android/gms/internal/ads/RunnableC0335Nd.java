package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.widget.ImageView;

/* renamed from: com.google.android.gms.internal.ads.Nd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0335Nd implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9459k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0347Pd f9460l;

    public /* synthetic */ RunnableC0335Nd(C0347Pd c0347Pd, int i6) {
        this.f9459k = i6;
        this.f9460l = c0347Pd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9459k) {
            case 0:
                this.f9460l.c("firstFrameRendered", new String[0]);
                return;
            case 1:
                this.f9460l.c("surfaceCreated", new String[0]);
                return;
            case 2:
                this.f9460l.c("surfaceDestroyed", new String[0]);
                return;
            default:
                C0347Pd c0347Pd = this.f9460l;
                if (c0347Pd.f9725r) {
                    ImageView imageView = c0347Pd.f9716A;
                    if (imageView.getParent() != null) {
                        c0347Pd.f9719l.removeView(imageView);
                    }
                }
                AbstractC0329Md abstractC0329Md = c0347Pd.f9724q;
                if (abstractC0329Md != null && c0347Pd.f9733z != null) {
                    A1.r rVar = A1.r.f67A;
                    rVar.f75j.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (abstractC0329Md.getBitmap(c0347Pd.f9733z) != null) {
                        c0347Pd.f9717B = true;
                    }
                    rVar.f75j.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (com.google.android.gms.ads.internal.util.E.l()) {
                        com.google.android.gms.ads.internal.util.E.k("Spinner frame grab took " + elapsedRealtime2 + "ms");
                    }
                    if (elapsedRealtime2 > c0347Pd.f9723p) {
                        E1.k.h("Spinner frame grab crossed jank threshold! Suspending spinner.");
                        c0347Pd.f9728u = false;
                        c0347Pd.f9733z = null;
                        C1513z7 c1513z7 = c0347Pd.f9721n;
                        if (c1513z7 != null) {
                            c1513z7.b("spinner_jank", Long.toString(elapsedRealtime2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
